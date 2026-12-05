package R;

import H.C۰۱۸۱d;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f۶۳۳۷a = new Object();

    public static final void a(int i3, int i4) {
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException("index (" + i3 + ") is out of bound of [0, " + i4 + ')');
        }
    }

    public static final int b(int[] iArr, int i3) {
        int length = iArr.length - 1;
        int i4 = 0;
        while (i4 <= length) {
            int i5 = (i4 + length) >>> 1;
            int i6 = iArr[i5];
            if (i3 > i6) {
                i4 = i5 + 1;
            } else {
                if (i3 >= i6) {
                    return i5;
                }
                length = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static g c() {
        return (g) n.f۶۳۱۹a.g();
    }

    public static g d(g gVar) {
        if (gVar instanceof B) {
            B b3 = (B) gVar;
            if (b3.f۶۲۷۰t == C۰۱۸۱d.C()) {
                b3.f۶۲۶۸r = null;
                return gVar;
            }
        }
        if (gVar instanceof C) {
            C c3 = (C) gVar;
            if (c3.f۶۲۷۵i == C۰۱۸۱d.C()) {
                c3.f۶۲۷۴h = null;
                return gVar;
            }
        }
        g gVarH = n.h(gVar, null, false);
        gVarH.j();
        return gVarH;
    }

    public static Object e(p۰۴۱l2.a aVar, p۰۴۱l2.c cVar) {
        g b3;
        if (cVar == null) {
            return aVar.invoke();
        }
        g gVar = (g) n.f۶۳۱۹a.g();
        if (gVar instanceof B) {
            B b4 = (B) gVar;
            if (b4.f۶۲۷۰t == C۰۱۸۱d.C()) {
                p۰۴۱l2.c cVar2 = b4.f۶۲۶۸r;
                p۰۴۱l2.c cVar3 = b4.f۶۲۶۹s;
                try {
                    ((B) gVar).f۶۲۶۸r = n.l(cVar, cVar2, true);
                    ((B) gVar).f۶۲۶۹s = n.b(null, cVar3);
                    return aVar.invoke();
                } finally {
                    b4.f۶۲۶۸r = cVar2;
                    b4.f۶۲۶۹s = cVar3;
                }
            }
        }
        if (gVar == null || (gVar instanceof C۰۴۳۴c)) {
            b3 = new B(gVar instanceof C۰۴۳۴c ? (C۰۴۳۴c) gVar : null, cVar, null, true, false);
        } else {
            if (cVar == null) {
                return aVar.invoke();
            }
            b3 = gVar.t(cVar);
        }
        try {
            g gVarJ = b3.j();
            try {
                Object objInvoke = aVar.invoke();
                g.p(gVarJ);
                b3.c();
                return objInvoke;
            } catch (Throwable th) {
                g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            b3.c();
            throw th2;
        }
    }

    public static void f(g gVar, g gVar2, p۰۴۱l2.c cVar) {
        if (gVar != gVar2) {
            gVar2.getClass();
            g.p(gVar);
            gVar2.c();
        } else if (gVar instanceof B) {
            ((B) gVar).f۶۲۶۸r = cVar;
        } else if (gVar instanceof C) {
            ((C) gVar).f۶۲۷۴h = cVar;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + gVar).toString());
        }
    }

    public static final void g() {
        throw new UnsupportedOperationException();
    }
}
