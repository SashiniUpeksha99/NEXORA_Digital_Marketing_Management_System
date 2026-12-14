package lk.ijse.nexora.model.core;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

/** Immutable allowlist shared by persistence, validation, and the desktop forms. */
public final class Schema {

    public record Column(String name, String type, boolean required, boolean generated, String defaultValue, int length) {

        public boolean number() {
            return type.matches("INT|BIGINT|DECIMAL");
        }

        public boolean decimal() {
            return type.equals("DECIMAL");
        }

    }

    public record Reference(String column, String table, String target) {

    }

    public record Entity(String name, List<Column> columns, List<String> keys, List<Reference> references) {

        public Column column(String name) {

            return columns.stream().filter(c -> c.name().equals(name)).findFirst()
                .orElseThrow(() -> new BackendException("Unknown field: " + name));
        }

        public boolean generated() {
            return columns.stream().anyMatch(Column::generated);
        }

        public String label() {
            return name.replaceAll("([a-z])([A-Z])", "$1 $2");
        }

    }


    public static final String SQL = resource("schema.sql") + "\n" + resource("extensions.sql");
    private static final Map<String, Entity> ENTITIES = parse();

    private Schema() {

    }

    private static String resource(String name) {

        try (InputStream in = Schema.class.getResourceAsStream("/db/" + name)) {

            if (in == null) throw new IOException("Missing database resource " + name);
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);

        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private static Map<String, Entity> parse() {
        Map<String, Entity> result = new LinkedHashMap<>();

        Matcher tables = Pattern.compile("CREATE TABLE IF NOT EXISTS `([^`]+)` \\(([\\s\\S]*?)\\);" ).matcher(SQL);

        while (tables.find()) {

            String body = tables.group(2);
            List<Column> columns = new ArrayList<>();
            Matcher fields = Pattern.compile("(?m)^\\s*`([^`]+)` (\\w+)(\\([^)]*\\))?([^\\n]*)").matcher(body);

            while (fields.find()) {
                String tail = fields.group(4);

                Matcher def = Pattern.compile("DEFAULT ([^,\\s]+)").matcher(tail);

                int length = fields.group(3) != null && fields.group(2).matches("VARCHAR|CHAR")
                    ? Integer.parseInt(fields.group(3).replaceAll("[()]", "")) : 0;

                columns.add(new Column(fields.group(1), fields.group(2), tail.contains("NOT NULL"),
                    tail.contains("AUTO_INCREMENT"), def.find() ? def.group(1) : null, length));
            }

            Matcher pk = Pattern.compile("PRIMARY KEY \\(([^)]+)\\)").matcher(body);

            if (!pk.find()) throw new IllegalStateException("Missing primary key");

            List<String> keys = Arrays.stream(pk.group(1).split(",")).map(x ->
                    x.replace("`", "").trim()).toList();

            List<Reference> refs = new ArrayList<>();

            Matcher fk = Pattern.compile("FOREIGN KEY \\(`([^`]+)`\\) REFERENCES `([^`]+)` \\(`([^`]+)`\\)").matcher(body);

            while (fk.find()) refs.add(new Reference(fk.group(1), fk.group(2), fk.group(3)));

            result.put(tables.group(1), new Entity(tables.group(1), List.copyOf(columns), keys, List.copyOf(refs)));

        }
        return Collections.unmodifiableMap(result);
    }

    public static Collection<Entity> entities() {
        return ENTITIES.values();
    }

    public static Entity entity(String name) {

        Entity e = ENTITIES.get(name);
        if (e == null) throw new BackendException("Unknown module: " + name);
        return e;
    }

    public static String quote(String identifier) {
        return "`" + identifier.replace("`", "``") + "`";
    }

}
