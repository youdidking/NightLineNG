package E;

import p۰۶۲s0.AbstractC۰۷۷۲g;

/* JADX INFO: loaded from: classes.dex */
public final class B implements p۰۰۱a0.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۸۹۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۸۹۹b;

    public /* synthetic */ B(int i3, Object obj) {
        this.f۸۹۸a = i3;
        this.f۸۹۹b = obj;
    }

    @Override // p۰۰۱a0.v
    public final long a() {
        switch (this.f۸۹۸a) {
            case 0:
                D d3 = (D) this.f۸۹۹b;
                long jA = d3.f۹۱۷z.a();
                if (jA != 16) {
                    return jA;
                }
                C۰۱۰۲n1 r3 = (C۰۱۰۲n1) AbstractC۰۷۷۲g.i(d3, AbstractC۰۱۰۵o1.f۱۵۹۲b);
                if (r3 != null) {
                    long j3 = r3.f۱۵۸۴a;
                    if (j3 != 16) {
                        return j3;
                    }
                }
                return ((p۰۰۱a0.u) AbstractC۰۷۷۲g.i(d3, A.f۸۸۹a)).f۶۹۸۴a;
            default:
                return ((C۰۱۰۸p1) this.f۸۹۹b).f۱۶۰۵c;
        }
    }
}
