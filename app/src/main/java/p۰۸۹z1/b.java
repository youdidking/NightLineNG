package p۰۸۹z1;

import J0.c;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import p۰۴۵m2.j;
import p۰۸۵y1.a;
import p۰۸۵y1.d;
import p۰۸۵y1.e;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f۱۲۴۵۵i = new String[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SQLiteDatabase f۱۲۴۵۶h;

    public b(SQLiteDatabase sQLiteDatabase) {
        j.f(sQLiteDatabase, "delegate");
        this.f۱۲۴۵۶h = sQLiteDatabase;
    }

    @Override // p۰۸۵y1.a
    public final Cursor E(d dVar, CancellationSignal cancellationSignal) {
        j.f(dVar, "query");
        String strG = dVar.g();
        String[] strArr = f۱۲۴۵۵i;
        j.c(cancellationSignal);
        a aVar = new a(0, dVar);
        SQLiteDatabase sQLiteDatabase = this.f۱۲۴۵۶h;
        j.f(sQLiteDatabase, "sQLiteDatabase");
        j.f(strG, "sql");
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(aVar, strG, strArr, null, cancellationSignal);
        j.e(cursorRawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
        return cursorRawQueryWithFactory;
    }

    @Override // p۰۸۵y1.a
    public final Cursor M(String str) {
        j.f(str, "query");
        return x(new s(str));
    }

    @Override // p۰۸۵y1.a
    public final boolean N() {
        return this.f۱۲۴۵۶h.inTransaction();
    }

    @Override // p۰۸۵y1.a
    public final void c() {
        this.f۱۲۴۵۶h.endTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f۱۲۴۵۶h.close();
    }

    @Override // p۰۸۵y1.a
    public final void d() {
        this.f۱۲۴۵۶h.beginTransaction();
    }

    @Override // p۰۸۵y1.a
    public final boolean h() {
        SQLiteDatabase sQLiteDatabase = this.f۱۲۴۵۶h;
        j.f(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    @Override // p۰۸۵y1.a
    public final boolean isOpen() {
        return this.f۱۲۴۵۶h.isOpen();
    }

    @Override // p۰۸۵y1.a
    public final void o(String str) {
        j.f(str, "sql");
        this.f۱۲۴۵۶h.execSQL(str);
    }

    @Override // p۰۸۵y1.a
    public final void t() {
        this.f۱۲۴۵۶h.setTransactionSuccessful();
    }

    @Override // p۰۸۵y1.a
    public final e w(String str) {
        j.f(str, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f۱۲۴۵۶h.compileStatement(str);
        j.e(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new i(sQLiteStatementCompileStatement);
    }

    @Override // p۰۸۵y1.a
    public final Cursor x(d dVar) {
        j.f(dVar, "query");
        Cursor cursorRawQueryWithFactory = this.f۱۲۴۵۶h.rawQueryWithFactory(new a(1, new c(2, dVar)), dVar.g(), f۱۲۴۵۵i, null);
        j.e(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    @Override // p۰۸۵y1.a
    public final void y() {
        this.f۱۲۴۵۶h.beginTransactionNonExclusive();
    }
}
