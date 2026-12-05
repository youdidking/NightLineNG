package p۰۸۹z1;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import p۰۴۱l2.g;
import p۰۴۵m2.j;
import p۰۸۵y1.d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements SQLiteDatabase.CursorFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۴۵۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۱۲۴۵۴b;

    public /* synthetic */ a(int i3, Object obj) {
        this.f۱۲۴۵۳a = i3;
        this.f۱۲۴۵۴b = obj;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        switch (this.f۱۲۴۵۳a) {
            case 0:
                d dVar = (d) this.f۱۲۴۵۴b;
                j.f(dVar, "$query");
                j.c(sQLiteQuery);
                dVar.z(new h(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            default:
                g gVar = (g) this.f۱۲۴۵۴b;
                j.f(gVar, "$tmp0");
                return (Cursor) gVar.e(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
        }
    }
}
