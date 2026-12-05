package T;

import A2.y;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f۶۴۳۶a = new f(-1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f۶۴۳۷b = new f(1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f۶۴۳۸c = new e(-1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f۶۴۳۹d = new e(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final StackTraceElement[] f۶۴۴۰e = new StackTraceElement[0];

    public static final boolean a(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static final q b(q qVar, p۰۴۱l2.f fVar) {
        return qVar.j(new l(fVar));
    }

    public static final q c(C۰۲۰۷q r3, q qVar) {
        if (qVar.a(m.f۶۴۶۸i)) {
            return qVar;
        }
        r3.a0(1219399079);
        q qVar2 = (q) qVar.b(n.f۶۴۶۹b, new y(9, r3));
        r3.r(false);
        return qVar2;
    }

    public static final q d(C۰۲۰۷q r3, q qVar) {
        r3.Z(439770924);
        q qVarC = c(r3, qVar);
        r3.r(false);
        return qVarC;
    }
}
