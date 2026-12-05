package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class D extends E {
    @Override // androidx.datastore.preferences.protobuf.E
    public final void a(long j3, Object obj) {
        ((AbstractC۰۴۶۴b) ((InterfaceC۰۴۸۳v) q0.f۷۴۰۳c.i(j3, obj))).f۷۳۳۱h = false;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void b(long j3, Object obj, Object obj2) {
        p0 p0Var = q0.f۷۴۰۳c;
        InterfaceC۰۴۸۳v r3 = (InterfaceC۰۴۸۳v) p0Var.i(j3, obj);
        InterfaceC۰۴۸۳v r8 = (InterfaceC۰۴۸۳v) p0Var.i(j3, obj2);
        int size = r3.size();
        int size2 = r8.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC۰۴۶۴b) r3).f۷۳۳۱h) {
                r3 = r3.e(size2 + size);
            }
            r3.addAll(r8);
        }
        if (size > 0) {
            r8 = r3;
        }
        q0.s(j3, obj, r8);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final List c(long j3, Object obj) {
        InterfaceC۰۴۸۳v r3 = (InterfaceC۰۴۸۳v) q0.f۷۴۰۳c.i(j3, obj);
        if (((AbstractC۰۴۶۴b) r3).f۷۳۳۱h) {
            return r3;
        }
        int size = r3.size();
        InterfaceC۰۴۸۳v r4 = r3.e(size == 0 ? 10 : size * 2);
        q0.s(j3, obj, r4);
        return r4;
    }
}
