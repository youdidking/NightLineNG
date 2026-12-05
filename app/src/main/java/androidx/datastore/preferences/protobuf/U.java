package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final U f۷۳۱۰c = new U();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f۷۳۱۲b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f۷۳۱۱a = new G();

    public final X a(Class cls) {
        P p3;
        E e3;
        i0 i0Var;
        J j3;
        C۰۴۷۶n r7;
        X xZ;
        O o3;
        Class cls2;
        AbstractC۰۴۸۴w.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f۷۳۱۲b;
        X x3 = (X) concurrentHashMap.get(cls);
        if (x3 != null) {
            return x3;
        }
        G g3 = this.f۷۳۱۱a;
        g3.getClass();
        Class cls3 = Y.f۷۳۲۰a;
        if (!AbstractC۰۴۸۲u.class.isAssignableFrom(cls) && (cls2 = Y.f۷۳۲۰a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        W wB = ((L) g3.f۷۲۸۰a).b(cls);
        if ((wB.f۷۳۱۹d & 2) == 2) {
            boolean zIsAssignableFrom = AbstractC۰۴۸۲u.class.isAssignableFrom(cls);
            AbstractC۰۴۶۳a r3 = wB.f۷۳۱۶a;
            if (zIsAssignableFrom) {
                o3 = new O(Y.f۷۳۲۳d, AbstractC۰۴۷۷o.f۷۳۹۰a, r3);
            } else {
                i0 i0Var2 = Y.f۷۳۲۱b;
                C۰۴۷۶n r4 = AbstractC۰۴۷۷o.f۷۳۹۱b;
                if (r4 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                o3 = new O(i0Var2, r4, r3);
            }
            xZ = o3;
        } else {
            if (AbstractC۰۴۸۲u.class.isAssignableFrom(cls)) {
                if (wB.d() == 1) {
                    p3 = Q.f۷۳۰۹b;
                    e3 = E.f۷۲۷۷b;
                    i0Var = Y.f۷۳۲۳d;
                    r7 = AbstractC۰۴۷۷o.f۷۳۹۰a;
                    j3 = K.f۷۲۸۷b;
                } else {
                    p3 = Q.f۷۳۰۹b;
                    e3 = E.f۷۲۷۷b;
                    i0Var = Y.f۷۳۲۳d;
                    j3 = K.f۷۲۸۷b;
                    r7 = null;
                }
            } else if (wB.d() == 1) {
                p3 = Q.f۷۳۰۸a;
                C c3 = E.f۷۲۷۶a;
                i0Var = Y.f۷۳۲۱b;
                r7 = AbstractC۰۴۷۷o.f۷۳۹۱b;
                if (r7 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                j3 = K.f۷۲۸۶a;
                e3 = c3;
            } else {
                p3 = Q.f۷۳۰۸a;
                e3 = E.f۷۲۷۶a;
                i0Var = Y.f۷۳۲۲c;
                j3 = K.f۷۲۸۶a;
                r7 = null;
            }
            xZ = N.z(wB, p3, e3, i0Var, r7, j3);
        }
        X x4 = (X) concurrentHashMap.putIfAbsent(cls, xZ);
        return x4 != null ? x4 : xZ;
    }
}
