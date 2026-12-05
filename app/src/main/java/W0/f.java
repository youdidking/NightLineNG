package W0;

import B.X;
import B0.p;
import I1.N;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import p۰۳۱j.H;
import p۰۳۱j.n;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p۰۳۶k0.c f۶۶۲۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f۶۶۳۰b;

    static {
        p۰۳۶k0.c hVar;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            hVar = new k();
        } else if (i3 >= 28) {
            hVar = new j();
        } else if (i3 >= 26) {
            hVar = new i();
        } else {
            Method method = h.f۶۶۳۸l;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            hVar = method != null ? new h() : new g();
        }
        f۶۶۲۹a = hVar;
        f۶۶۳۰b = new n();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    public static Typeface a(Context context, V0.e eVar, Resources resources, int i3, String str, int i4, s sVar) {
        Typeface typefaceT;
        Typeface typefaceCreate;
        if (eVar instanceof V0.h) {
            V0.h hVar = (V0.h) eVar;
            String str2 = hVar.f۶۵۹۲b;
            Typeface typeface = null;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (sVar != null) {
                    new Handler(Looper.getMainLooper()).post(new N(sVar, 3, typefaceCreate));
                }
                return typefaceCreate;
            }
            boolean z3 = sVar == null;
            Handler handler = new Handler(Looper.getMainLooper());
            X x3 = new X();
            x3.f۲۳۱h = sVar;
            p pVar = hVar.f۶۵۹۱a;
            s sVar2 = new s(x3, 15, handler);
            if (z3) {
                n nVar = Z0.f.f۶۸۲۰a;
                String strK = A.k.k(new StringBuilder(), (String) pVar.f۴۹۷b, "-0");
                typefaceT = (Typeface) Z0.f.f۶۸۲۰a.a(strK);
                if (typefaceT != null) {
                    handler.post(new B2.i(x3, 1, typefaceT));
                } else {
                    Z0.e eVarA = Z0.f.a(strK, context, pVar);
                    sVar2.I(eVarA);
                    typefaceT = eVarA.f۶۸۱۸a;
                }
            } else {
                n nVar2 = Z0.f.f۶۸۲۰a;
                String strK2 = A.k.k(new StringBuilder(), (String) pVar.f۴۹۷b, "-0");
                Typeface typeface2 = (Typeface) Z0.f.f۶۸۲۰a.a(strK2);
                if (typeface2 != null) {
                    handler.post(new B2.i(x3, 1, typeface2));
                    typeface = typeface2;
                } else {
                    Z0.c cVar = new Z0.c(0, sVar2);
                    synchronized (Z0.f.f۶۸۲۲c) {
                        try {
                            H h3 = Z0.f.f۶۸۲۳d;
                            ArrayList arrayList = (ArrayList) h3.get(strK2);
                            if (arrayList != null) {
                                arrayList.add(cVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(cVar);
                                h3.put(strK2, arrayList2);
                                Z0.d dVar = new Z0.d(strK2, context, pVar);
                                ThreadPoolExecutor threadPoolExecutor = Z0.f.f۶۸۲۱b;
                                Z0.c cVar2 = new Z0.c(1, strK2);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                Z0.j jVar = new Z0.j();
                                jVar.f۶۸۳۲h = dVar;
                                jVar.f۶۸۳۳i = cVar2;
                                jVar.f۶۸۳۴j = handler2;
                                threadPoolExecutor.execute(jVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                typefaceT = typeface;
            }
        } else {
            typefaceT = f۶۶۲۹a.T(context, (V0.f) eVar, resources);
            if (sVar != null) {
                if (typefaceT != null) {
                    new Handler(Looper.getMainLooper()).post(new N(sVar, 3, typefaceT));
                } else {
                    sVar.s(-3);
                }
            }
        }
        if (typefaceT != null) {
            f۶۶۳۰b.b(b(resources, i3, str, i4), typefaceT);
        }
        return typefaceT;
    }

    public static String b(Resources resources, int i3, String str, int i4) {
        return resources.getResourcePackageName(i3) + '-' + str + '-' + i4 + '-' + i3 + "-0";
    }
}
