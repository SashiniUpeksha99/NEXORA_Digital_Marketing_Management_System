package lk.ijse.nexora.model.core;

import java.sql.*;
import java.nio.file.*;
import java.util.*;

/** A connection per operation; complete writes and their audit entries commit together. */

public final class Database {

    @FunctionalInterface
    public interface Work<T> {
        T run(Connection connection) throws SQLException;
    }

    private final String url, username, password;

    public Database(String url, String username, String password) {
        if (!(url.startsWith("jdbc:h2:") || url.startsWith("jdbc:mysql:")))
            throw new BackendException("Use an H2 or MySQL database URL.");

        this.url = url;
        this.username = username;
        this.password = password;
    }

    public static Database configured() {
        String url = config("nexora.db.url", "jdbc:mysql://localhost:3306/nexora_db?useSSL=false&serverTimezone=Asia/Colombo&allowPublicKeyRetrieval=true&connectTimeout=3000", "NEXORA_DB_URL");
        if (url.startsWith("jdbc:h2:file:")) {
            try {
                Files.createDirectories(Path.of("data"));
            }
            catch (Exception e) {
                throw new BackendException("Cannot create the local data folder.", e);
            }
        }

        boolean mysql=url.startsWith("jdbc:mysql:");

        return new Database(url,
            config("nexora.db.user", mysql?"root":"sa", "NEXORA_DB_USER", "NEXORA_DB_USERNAME"),
            config("nexora.db.password", mysql?"1234":"", "NEXORA_DB_PASSWORD"));
    }


    private static String config(String property, String fallback, String... envs) {
        String value=System.getProperty(property);
        if(value!=null)return value;
        for(String env:envs) {
            value=System.getenv(env);
            if(value!=null)return value;
        }
        return fallback;
    }

    public String displayName() {
        if(url.startsWith("jdbc:mysql://")) {
            int slash=url.indexOf('/',"jdbc:mysql://".length());
            String name=slash<0?"(no database)":url.substring(slash+1).split("[?;]",2)[0];
            return "MySQL · "+name;
        }
        return "H2 · "+url.substring("jdbc:h2:".length()).split(";",2)[0];
    }

    public Connection open() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    public synchronized void initialize() {
        read(c -> {
            try (Statement st = c.createStatement()) {
                st.execute("CREATE TABLE IF NOT EXISTS `NexoraMigration` (`version` INT PRIMARY KEY, `applied_at` TIMESTAMP NOT NULL)");
                try(ResultSet versions=st.executeQuery("SELECT MAX(`version`) FROM `NexoraMigration`")) {
                    versions.next();int version=versions.getInt(1);
                    if(version>1)throw new BackendException("This database was created by a newer NEXORA version.");
                    if(version==1)return null;
                }
                for (String sql : Schema.SQL.replaceAll("(?m)^\\s*--.*$", "").split(";"))
                    if (!sql.isBlank()) st.execute(sql);
                st.execute("INSERT INTO `NexoraMigration` (`version`,`applied_at`) VALUES (1,CURRENT_TIMESTAMP)");
            }
            return null;
        });
    }

    public <T> T read(Work<T> work) {
        try (Connection c = open()) {
            return work.run(c);
        }
        catch (SQLException e) {
            throw failure(e);
        }
    }

    public synchronized <T> T write(Work<T> work) {
        try (Connection c = open()) {
            c.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            c.setAutoCommit(false);

            try {
                T result = work.run(c); c.commit();
                return result;

            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw failure(e);
        }
    }

    private BackendException failure(SQLException e) {
        String state = Objects.toString(e.getSQLState(), "");
        if (state.startsWith("08")) return new BackendException("Cannot connect to "+displayName()+". Check that the database server is running and the connection settings are correct.", e);
        if (state.startsWith("23")) return new BackendException("A duplicate value or linked record prevents this change. Check the selected relationships.", e);
        if (state.startsWith("40")) return new BackendException("Another operation changed this record. Refresh and try again.", e);
        return new BackendException("The database operation failed. Check database configuration and availability.", e);
    }
}
