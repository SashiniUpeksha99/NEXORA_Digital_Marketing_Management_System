package lk.ijse.nexora.model.core;

public final class AppContext {
    private static Database database;
    private static Backend backend;
    private static Backend.Session session;

    private AppContext() {

    }

    public static synchronized Backend backend() {
        if(backend==null) {
            Database configured=Database.configured();
            Backend initialized=new Backend(configured);
            database=configured;
            backend=initialized;
        }
        return backend;
    }

    public static Database database() {
        backend();
        return database;
    }

    public static Backend.Session session() {
        return session;
    }

    public static void signIn(Backend.Session value) {
        session=value;
    }

    public static void signOut() {
        backend().logout(session);
        session=null;
    }

}
