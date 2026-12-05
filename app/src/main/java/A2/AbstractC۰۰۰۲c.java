package A2;

import B2.AbstractC۰۰۴۱a;

/* JADX INFO: renamed from: A2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۰۲c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c2.d[] f۱۰۹a = new c2.d[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B2.x f۱۱۰b = new B2.x("NULL", 0);

    public static final Object a(c2.i iVar, Object obj, Object obj2, p۰۴۱l2.e eVar, c2.d dVar) {
        Object objL = AbstractC۰۰۴۱a.l(iVar, obj2);
        try {
            A a3 = new A(dVar, iVar);
            p۰۴۵m2.x.d(2, eVar);
            Object objInvoke = eVar.invoke(obj, a3);
            AbstractC۰۰۴۱a.g(iVar, objL);
            if (objInvoke == p۰۱۱d2.a.f۸۰۵۰h) {
                p۰۴۵m2.j.f(dVar, "frame");
            }
            return objInvoke;
        } catch (Throwable th) {
            AbstractC۰۰۴۱a.g(iVar, objL);
            throw th;
        }
    }
}
