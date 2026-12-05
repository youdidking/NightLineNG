package androidx.room;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public final int version;

    public y(int i3) {
        this.version = i3;
    }

    public abstract void createAllTables(p۰۸۵y1.a aVar);

    public abstract void dropAllTables(p۰۸۵y1.a aVar);

    public abstract void onCreate(p۰۸۵y1.a aVar);

    public abstract void onOpen(p۰۸۵y1.a aVar);

    public abstract void onPostMigrate(p۰۸۵y1.a aVar);

    public abstract void onPreMigrate(p۰۸۵y1.a aVar);

    public abstract z onValidateSchema(p۰۸۵y1.a aVar);

    @Y1.a
    public void validateMigration(p۰۸۵y1.a aVar) {
        p۰۴۵m2.j.f(aVar, "db");
        throw new UnsupportedOperationException("validateMigration is deprecated");
    }
}
