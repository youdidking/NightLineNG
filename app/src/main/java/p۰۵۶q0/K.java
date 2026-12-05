package p۰۵۶q0;

import Z.f;

/* JADX INFO: loaded from: classes.dex */
public final class K implements b0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final K f۱۰۰۳۷i = new K(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۰۳۸h;

    public /* synthetic */ K(int i3) {
        this.f۱۰۰۳۸h = i3;
    }

    public long a(long j3, long j4) {
        switch (this.f۱۰۰۳۸h) {
            case 1:
                float fMin = Math.min(f.d(j4) / f.d(j3), f.b(j4) / f.b(j3));
                return V.a(fMin, fMin);
            default:
                if (f.d(j3) <= f.d(j4) && f.b(j3) <= f.b(j4)) {
                    return V.a(1.0f, 1.0f);
                }
                float fMin2 = Math.min(f.d(j4) / f.d(j3), f.b(j4) / f.b(j3));
                return V.a(fMin2, fMin2);
        }
    }

    @Override // p۰۵۶q0.b0
    public boolean f(Object obj, Object obj2) {
        return false;
    }

    @Override // p۰۵۶q0.b0
    public void l(a0 a0Var) {
        a0Var.clear();
    }

    public String toString() {
        switch (this.f۱۰۰۳۸h) {
            case 3:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
