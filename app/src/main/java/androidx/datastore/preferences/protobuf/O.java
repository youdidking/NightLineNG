package androidx.datastore.preferences.protobuf;

import B.C۰۰۱۸o;

/* JADX INFO: loaded from: classes.dex */
public final class O implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC۰۴۶۳a f۷۳۰۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f۷۳۰۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۴۷۶n f۷۳۰۷c;

    public O(i0 i0Var, C۰۴۷۶n r3, AbstractC۰۴۶۳a r4) {
        this.f۷۳۰۶b = i0Var;
        r3.getClass();
        this.f۷۳۰۷c = r3;
        this.f۷۳۰۵a = r4;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean a(Object obj) {
        this.f۷۳۰۷c.getClass();
        p۰۳۸l.H.h(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void b(Object obj, C۰۰۱۸o r3, C۰۴۷۵m r4) {
        this.f۷۳۰۶b.getClass();
        i0.a(obj);
        this.f۷۳۰۷c.getClass();
        p۰۳۸l.H.h(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void c(Object obj, Object obj2) {
        Y.B(this.f۷۳۰۶b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void d(Object obj, G g3) {
        this.f۷۳۰۷c.getClass();
        p۰۳۸l.H.h(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean e(Object obj, Object obj2) {
        i0 i0Var = this.f۷۳۰۶b;
        i0Var.getClass();
        h0 h0Var = ((AbstractC۰۴۸۲u) obj).unknownFields;
        i0Var.getClass();
        return h0Var.equals(((AbstractC۰۴۸۲u) obj2).unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int f(Object obj) {
        this.f۷۳۰۶b.getClass();
        h0 h0Var = ((AbstractC۰۴۸۲u) obj).unknownFields;
        int i3 = h0Var.f۷۳۶۶d;
        if (i3 != -1) {
            return i3;
        }
        int iM = 0;
        for (int i4 = 0; i4 < h0Var.f۷۳۶۳a; i4++) {
            int i5 = h0Var.f۷۳۶۴b[i4] >>> 3;
            iM += C۰۴۷۳k.m(3, (C۰۴۶۹g) h0Var.f۷۳۶۵c[i4]) + C۰۴۷۳k.E(2, i5) + (C۰۴۷۳k.D(1) * 2);
        }
        h0Var.f۷۳۶۶d = iM;
        return iM;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final AbstractC۰۴۸۲u g() {
        AbstractC۰۴۶۳a r3 = this.f۷۳۰۵a;
        return r3 instanceof AbstractC۰۴۸۲u ? ((AbstractC۰۴۸۲u) r3).l() : ((AbstractC۰۴۸۰s) ((AbstractC۰۴۸۲u) r3).f(5)).b();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void h(Object obj) {
        this.f۷۳۰۶b.getClass();
        i0.b(obj);
        this.f۷۳۰۷c.getClass();
        p۰۳۸l.H.h(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int i(Object obj) {
        this.f۷۳۰۶b.getClass();
        return ((AbstractC۰۴۸۲u) obj).unknownFields.hashCode();
    }
}
