package B;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: renamed from: B.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۱۰g extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۹۶i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۲۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۲۹۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۲۹۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۳۰۰m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۱۰g(T.q qVar, p۰۴۱l2.a aVar, boolean z3, int i3) {
        super(2);
        this.f۲۹۹l = qVar;
        this.f۳۰۰m = aVar;
        this.f۲۹۷j = z3;
        this.f۲۹۸k = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۲۹۶i;
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                int iZ = C۰۱۸۱d.Z(this.f۲۹۸k | 1);
                p۰۵۳o2.a.q((T.q) this.f۲۹۹l, (p۰۴۱l2.a) this.f۳۰۰m, this.f۲۹۷j, r4, iZ);
                break;
            default:
                int iZ2 = C۰۱۸۱d.Z(this.f۲۹۸k | 1);
                p۰۰۰a.a.H(this.f۲۹۷j, (M0.h) this.f۲۹۹l, (Z) this.f۳۰۰m, r4, iZ2);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۱۰g(boolean z3, M0.h hVar, Z z4, int i3) {
        super(2);
        this.f۲۹۷j = z3;
        this.f۲۹۹l = hVar;
        this.f۳۰۰m = z4;
        this.f۲۹۸k = i3;
    }
}
