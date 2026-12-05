package p۰۸۹z1;

import A1.a;
import B.C۰۰۱۵l;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۶۷t2.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f۱۲۴۶۲o = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f۱۲۴۶۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f۱۲۴۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۰۱۵l f۱۲۴۶۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f۱۲۴۶۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۱۲۴۶۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f۱۲۴۶۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۱۲۴۶۹n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, String str, final c cVar, final C۰۰۱۵l r11) {
        super(context, str, null, r11.f۳۲۰a, new DatabaseErrorHandler() { // from class: z1.d
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                String path;
                String path2;
                j.f(r11, "$callback");
                c cVar2 = cVar;
                j.f(cVar2, "$dbRef");
                int i3 = f.f۱۲۴۶۲o;
                j.e(sQLiteDatabase, "dbObj");
                b bVarF = i.f(cVar2, sQLiteDatabase);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVarF + ".path");
                SQLiteDatabase sQLiteDatabase2 = bVarF.f۱۲۴۵۶h;
                if (sQLiteDatabase2.isOpen()) {
                    List<Pair<String, String>> attachedDbs = null;
                    try {
                        try {
                            attachedDbs = sQLiteDatabase2.getAttachedDbs();
                        } finally {
                            if (attachedDbs != null) {
                                Iterator<T> it = attachedDbs.iterator();
                                while (it.hasNext()) {
                                    Object obj = ((Pair) it.next()).second;
                                    j.e(obj, "p.second");
                                    C۰۰۱۵l.e((String) obj);
                                }
                            } else {
                                path = sQLiteDatabase2.getPath();
                                if (path != null) {
                                    C۰۰۱۵l.e(path);
                                }
                            }
                        }
                    } catch (SQLiteException unused) {
                    }
                    try {
                        bVarF.close();
                    } catch (IOException unused2) {
                    }
                    if (attachedDbs != null) {
                        while (zHasNext) {
                            Object obj2 = ((Pair) attachedDbs.iterator().next()).second;
                            j.e(obj2, "p.second");
                            C۰۰۱۵l.e((String) obj2);
                        }
                        return;
                    }
                    if (path == null) {
                        return;
                    }
                } else {
                    path2 = sQLiteDatabase2.getPath();
                    if (path2 == null) {
                        return;
                    }
                }
                C۰۰۱۵l.e(path2);
            }
        });
        j.f(context, "context");
        j.f(r11, "callback");
        this.f۱۲۴۶۳h = context;
        this.f۱۲۴۶۴i = cVar;
        this.f۱۲۴۶۵j = r11;
        this.f۱۲۴۶۶k = false;
        if (str == null) {
            str = UUID.randomUUID().toString();
            j.e(str, "randomUUID().toString()");
        }
        this.f۱۲۴۶۸m = new a(context.getCacheDir(), str);
    }

    public final p۰۸۵y1.a a(boolean z3) {
        a aVar = this.f۱۲۴۶۸m;
        try {
            aVar.a((this.f۱۲۴۶۹n || getDatabaseName() == null) ? false : true);
            this.f۱۲۴۶۷l = false;
            SQLiteDatabase sQLiteDatabaseF = f(z3);
            if (!this.f۱۲۴۶۷l) {
                return b(sQLiteDatabaseF);
            }
            close();
            return a(z3);
        } finally {
            aVar.b();
        }
    }

    public final b b(SQLiteDatabase sQLiteDatabase) {
        j.f(sQLiteDatabase, "sqLiteDatabase");
        return i.f(this.f۱۲۴۶۴i, sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        a aVar = this.f۱۲۴۶۸m;
        try {
            HashMap map = a.f۹۱d;
            aVar.getClass();
            aVar.a(false);
            super.close();
            this.f۱۲۴۶۴i.f۱۲۴۵۷a = null;
            this.f۱۲۴۶۹n = false;
        } finally {
            aVar.b();
        }
    }

    public final SQLiteDatabase e(boolean z3) {
        SQLiteDatabase writableDatabase = z3 ? getWritableDatabase() : getReadableDatabase();
        j.e(writableDatabase, "{\n                super.…eDatabase()\n            }");
        return writableDatabase;
    }

    public final SQLiteDatabase f(boolean z3) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z4 = this.f۱۲۴۶۹n;
        Context context = this.f۱۲۴۶۳h;
        if (databaseName != null && !z4 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return e(z3);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return e(z3);
            } catch (Throwable th) {
                super.close();
                if (th instanceof e) {
                    e eVar = th;
                    int iC = AbstractC۰۶۲۱j.c(eVar.f۱۲۴۶۰h);
                    Throwable th2 = eVar.f۱۲۴۶۱i;
                    if (iC == 0 || iC == 1 || iC == 2 || iC == 3 || !(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else if (!(th instanceof SQLiteException) || databaseName == null || !this.f۱۲۴۶۶k) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    return e(z3);
                } catch (e e3) {
                    throw e3.f۱۲۴۶۱i;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        j.f(sQLiteDatabase, "db");
        boolean z3 = this.f۱۲۴۶۷l;
        C۰۰۱۵l r3 = this.f۱۲۴۶۵j;
        if (!z3 && r3.f۳۲۰a != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            b(sQLiteDatabase);
            r3.getClass();
        } catch (Throwable th) {
            throw new e(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        j.f(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.f۱۲۴۶۵j.g(b(sQLiteDatabase));
        } catch (Throwable th) {
            throw new e(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        j.f(sQLiteDatabase, "db");
        this.f۱۲۴۶۷l = true;
        try {
            C۰۰۱۵l r3 = this.f۱۲۴۶۵j;
            b bVarB = b(sQLiteDatabase);
            r3.getClass();
            r3.i(bVarB, i3, i4);
        } catch (Throwable th) {
            throw new e(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        j.f(sQLiteDatabase, "db");
        if (!this.f۱۲۴۶۷l) {
            try {
                this.f۱۲۴۶۵j.h(b(sQLiteDatabase));
            } catch (Throwable th) {
                throw new e(5, th);
            }
        }
        this.f۱۲۴۶۹n = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        j.f(sQLiteDatabase, "sqLiteDatabase");
        this.f۱۲۴۶۷l = true;
        try {
            this.f۱۲۴۶۵j.i(b(sQLiteDatabase), i3, i4);
        } catch (Throwable th) {
            throw new e(3, th);
        }
    }
}
