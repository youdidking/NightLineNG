package Z0;

import B0.p;
import M.m;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p۰۳۱j.H;
import p۰۳۱j.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f۶۸۲۰a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f۶۸۲۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f۶۸۲۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H f۶۸۲۳d;

    static {
        i iVar = new i();
        iVar.f۶۸۳۰a = "fonts-androidx";
        iVar.f۶۸۳۱b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), iVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f۶۸۲۱b = threadPoolExecutor;
        f۶۸۲۲c = new Object();
        f۶۸۲۳d = new H();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static e a(String str, Context context, p pVar) {
        n nVar = f۶۸۲۰a;
        Typeface typeface = (Typeface) nVar.a(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            m mVarA = b.a(context, pVar);
            int i3 = 1;
            g[] gVarArr = (g[]) mVarA.f۴۴۶۵c;
            int i4 = mVarA.f۴۴۶۴b;
            if (i4 != 0) {
                if (i4 != 1) {
                    i3 = -3;
                    break;
                }
                i3 = -2;
            } else if (gVarArr != null && gVarArr.length != 0) {
                i3 = 0;
                for (g gVar : gVarArr) {
                    int i5 = gVar.f۶۸۲۸e;
                    if (i5 != 0) {
                        if (i5 >= 0) {
                            i3 = i5;
                            break;
                        }
                        i3 = -3;
                        break;
                    }
                }
            }
            if (i3 != 0) {
                return new e(i3);
            }
            Typeface typefaceU = W0.f.f۶۶۲۹a.U(context, gVarArr);
            if (typefaceU == null) {
                return new e(-3);
            }
            nVar.b(str, typefaceU);
            return new e(typefaceU);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }
}
