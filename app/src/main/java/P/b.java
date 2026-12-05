package P;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import p۰۴۵m2.j;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f۶۱۱۶a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f۶۱۱۷b = new f(0, new long[0], new Object[0]);

    public static final int a(int i3, int i4) {
        return i3 << (((i4 % 10) * 3) + 1);
    }

    public static final a b(C۰۲۰۷q r5, int i3, k kVar) {
        a aVar;
        r5.V(Integer.rotateLeft(i3, 1), 0, f۶۱۱۶a, null);
        Object objP = r5.P();
        if (objP == C۰۱۹۹m.f۲۷۷۱a) {
            aVar = new a(i3, kVar, true);
            r5.j0(aVar);
        } else {
            j.d(objP, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            aVar = (a) objP;
            aVar.d(kVar);
        }
        r5.r(false);
        return aVar;
    }

    public static final a c(int i3, Y1.c cVar, C۰۲۰۷q r4) {
        Object objP = r4.P();
        if (objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new a(i3, cVar, true);
            r4.j0(objP);
        }
        a aVar = (a) objP;
        aVar.d(cVar);
        return aVar;
    }

    public static final boolean d(C۰۲۱۵u0 r3, C۰۲۱۵u0 r4) {
        return r3 == null || ((r3 instanceof C۰۲۱۵u0) && (!r3.b() || r3.equals(r4) || j.a(r3.f۲۸۶۲c, r4.f۲۸۶۲c)));
    }
}
