package p۰۷۰u1;

import R0.g;
import R0.h;
import V2.d;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f۱۱۵۹۴a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f۱۱۵۹۵b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d f۱۱۵۹۶c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return (Build.VERSION.SDK_INT >= 33 ? h.a(packageManager, context) : packageManager.getPackageInfo(context.getPackageName(), 0)).lastUpdateTime;
    }

    public static d b() {
        d dVar = new d(28);
        f۱۱۵۹۶c = dVar;
        h hVar = f۱۱۵۹۴a;
        hVar.getClass();
        if (g.f۶۳۸۶f.G(hVar, null, dVar)) {
            g.b(hVar);
        }
        return f۱۱۵۹۶c;
    }

    public static void c(Context context, boolean z3) {
        i iVarA;
        int i3;
        if (z3 || f۱۱۵۹۶c == null) {
            synchronized (f۱۱۵۹۵b) {
                if (!z3) {
                    try {
                        if (f۱۱۵۹۶c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 28 && i4 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i5 = 0;
                    boolean z4 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z5 = file2.exists() && length2 > 0;
                    try {
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                iVarA = i.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            iVarA = null;
                        }
                        if (iVarA != null && iVarA.f۱۱۵۹۲c == jA && (i3 = iVarA.f۱۱۵۹۱b) != 2) {
                            i5 = i3;
                        } else if (z4) {
                            i5 = 1;
                        } else if (z5) {
                            i5 = 2;
                        }
                        if (z3 && z5 && i5 != 1) {
                            i5 = 2;
                        }
                        i iVar = new i(1, (iVarA == null || iVarA.f۱۱۵۹۱b != 2 || i5 != 1 || length >= iVarA.f۱۱۵۹۳d) ? i5 : 3, jA, length2);
                        if (iVarA == null || !iVarA.equals(iVar)) {
                            try {
                                iVar.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
