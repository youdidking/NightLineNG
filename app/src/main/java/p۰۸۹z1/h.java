package p۰۸۹z1;

import android.database.sqlite.SQLiteProgram;
import p۰۴۵m2.j;
import p۰۸۵y1.c;

/* JADX INFO: loaded from: classes.dex */
public class h implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SQLiteProgram f۱۲۴۷۵h;

    public h(SQLiteProgram sQLiteProgram) {
        j.f(sQLiteProgram, "delegate");
        this.f۱۲۴۷۵h = sQLiteProgram;
    }

    @Override // p۰۸۵y1.c
    public final void D(int i3, byte[] bArr) {
        this.f۱۲۴۷۵h.bindBlob(i3, bArr);
    }

    @Override // p۰۸۵y1.c
    public final void F(int i3) {
        this.f۱۲۴۷۵h.bindNull(i3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f۱۲۴۷۵h.close();
    }

    @Override // p۰۸۵y1.c
    public final void p(int i3, String str) {
        j.f(str, "value");
        this.f۱۲۴۷۵h.bindString(i3, str);
    }

    @Override // p۰۸۵y1.c
    public final void s(int i3, long j3) {
        this.f۱۲۴۷۵h.bindLong(i3, j3);
    }

    @Override // p۰۸۵y1.c
    public final void u(double d3, int i3) {
        this.f۱۲۴۷۵h.bindDouble(i3, d3);
    }
}
