package p۰۸۹z1;

import android.database.sqlite.SQLiteStatement;
import p۰۸۵y1.e;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SQLiteStatement f۱۲۴۷۶i;

    public i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f۱۲۴۷۶i = sQLiteStatement;
    }

    @Override // p۰۸۵y1.e
    public final long K() {
        return this.f۱۲۴۷۶i.executeInsert();
    }

    @Override // p۰۸۵y1.e
    public final int v() {
        return this.f۱۲۴۷۶i.executeUpdateDelete();
    }
}
