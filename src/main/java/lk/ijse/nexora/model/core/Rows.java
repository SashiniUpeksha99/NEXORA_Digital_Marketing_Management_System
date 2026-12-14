package lk.ijse.nexora.model.core;

import java.sql.*;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

/** JDBC implementation details. Callers use Backend so authorization cannot be skipped by the UI. */
final class Rows {

    private Rows() {

    }

    static Map<String,Object> values(Object... pairs) {
        Map<String,Object> map = new LinkedHashMap<>();

        for (int i=0;i<pairs.length;i+=2) map.put((String)pairs[i], pairs[i+1]);
        return map;
    }

    static List<Map<String,Object>> query(Connection c, String sql, Object... args) throws SQLException {
        try (PreparedStatement st = c.prepareStatement(sql)) {
            bind(st, Arrays.asList(args));
            try (ResultSet rs = st.executeQuery()) {
                List<Map<String,Object>> result = new ArrayList<>();
                while (rs.next()) {
                    Map<String,Object> row = new LinkedHashMap<>();
                    for (int i=1;i<=rs.getMetaData().getColumnCount();i++) {
                        Object v = rs.getObject(i);
                        if (v instanceof Clob clob) v = clob.getSubString(1,(int)clob.length());
                        if (v instanceof java.sql.Date d) v = d.toLocalDate();
                        if (v instanceof Timestamp t) v = t.toLocalDateTime();
                        row.put(rs.getMetaData().getColumnLabel(i).toLowerCase(Locale.ROOT),v);
                    }
                    result.add(row);
                }
                return result;
            }
        }
    }

    static List<Map<String,Object>> all(Connection c, String entity) throws SQLException {
        Schema.Entity e = Schema.entity(entity);
        return query(c,"SELECT * FROM "+Schema.quote(e.name())+" ORDER BY "+Schema.quote(e.keys().getFirst()));
    }

    static Map<String,Object> get(Connection c, String entity, Map<String,Object> key) throws SQLException {
        Schema.Entity e = Schema.entity(entity);
        List<Map<String,Object>> rows = query(c,"SELECT * FROM "+Schema.quote(e.name())+where(e), keyValues(e,key).toArray());
        if (rows.isEmpty()) throw new BackendException("This record no longer exists. Refresh the list.");
        return rows.getFirst();
    }

    static Map<String,Object> get(Connection c, String entity, Object id) throws SQLException {
        Schema.Entity e = Schema.entity(entity);
        return get(c,entity,values(e.keys().getFirst(),id));
    }

    static Map<String,Object> lock(Connection c,String entity,Object id) throws SQLException {
        return lock(c,entity,values(Schema.entity(entity).keys().getFirst(),id));
    }

    static Map<String,Object> lock(Connection c,String entity,Map<String,Object> key) throws SQLException {
        Schema.Entity e=Schema.entity(entity);
        var rows=query(c,"SELECT * FROM "+Schema.quote(entity)+where(e)+" FOR UPDATE",keyValues(e,key).toArray());
        if(rows.isEmpty())throw new BackendException("This record no longer exists.");
        return rows.getFirst();
    }

    static Map<String,Object> insert(Connection c, String entity, Map<String,Object> values) throws SQLException {
        Schema.Entity e = Schema.entity(entity);
        values.keySet().forEach(e::column);
        String columns = values.keySet().stream().map(Schema::quote).collect(Collectors.joining(","));
        String params = String.join(",",Collections.nCopies(values.size(),"?"));
        Map<String,Object> key = new LinkedHashMap<>(values);
        try (PreparedStatement st=c.prepareStatement("INSERT INTO "+Schema.quote(entity)+" ("+columns+") VALUES ("+params+")",Statement.RETURN_GENERATED_KEYS)) {
            bind(st,new ArrayList<>(values.values())); st.executeUpdate();
            if (e.generated()) try (ResultSet rs=st.getGeneratedKeys()) { if (rs.next()) key.put(e.keys().getFirst(),rs.getLong(1)); }
        }
        return get(c,entity,key);
    }

    static void update(Connection c,String entity,Map<String,Object> key,Map<String,Object> values) throws SQLException {
        Schema.Entity e=Schema.entity(entity); values.keySet().forEach(e::column);
        if (values.isEmpty()) return;
        String set=values.keySet().stream().map(k->Schema.quote(k)+"=?").collect(Collectors.joining(","));
        List<Object> args=new ArrayList<>(values.values());args.addAll(keyValues(e,key));
        execute(c,"UPDATE "+Schema.quote(entity)+" SET "+set+where(e),args.toArray());
    }

    static void delete(Connection c,String entity,Map<String,Object> key) throws SQLException {
        Schema.Entity e=Schema.entity(entity); execute(c,"DELETE FROM "+Schema.quote(entity)+where(e),keyValues(e,key).toArray());
    }

    static void execute(Connection c,String sql,Object... args) throws SQLException {
        try (PreparedStatement st=c.prepareStatement(sql)) {bind(st,Arrays.asList(args));st.executeUpdate();}
    }

    private static String where(Schema.Entity e) {
        return " WHERE "+e.keys().stream().map(k->Schema.quote(k)+"=?").collect(Collectors.joining(" AND "));
    }

    private static List<Object> keyValues(Schema.Entity e,Map<String,Object> key) {
        return e.keys().stream().map(k->{Object v=key.get(k);
            if(v==null)throw new BackendException("Select a record first.");
                return v;
            }
        ).toList();
    }

    private static void bind(PreparedStatement st,List<Object> values) throws SQLException {
        for(int i=0;i<values.size();i++) st.setObject(i+1,values.get(i));
    }
}
