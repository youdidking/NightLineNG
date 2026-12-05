package E;

import B.C۰۰۲۶x;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import p۰۴۲m.C۰۶۱۵d;

/* JADX INFO: loaded from: classes.dex */
public final class P extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۵۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۱۰۵۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۵۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۵۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۵۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۶۰n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P(Object obj, Object obj2, Object obj3, Y1.c cVar, int i3, int i4) {
        super(2);
        this.f۱۰۵۵i = i4;
        this.f۱۰۵۸l = obj;
        this.f۱۰۵۹m = obj2;
        this.f۱۰۶۰n = obj3;
        this.f۱۰۵۶j = cVar;
        this.f۱۰۵۷k = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۱۰۵۵i) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C۰۱۸۱d.Z(this.f۱۰۵۷k | 1);
                C۰۱۳۱x1 r3 = (C۰۱۳۱x1) this.f۱۰۵۹m;
                P.a aVar = (P.a) ((p۰۴۱l2.e) this.f۱۰۵۶j);
                Q.a((r) this.f۱۰۵۸l, r3, (i2) this.f۱۰۶۰n, aVar, (C۰۲۰۷q) obj, iZ);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C۰۱۸۱d.Z(this.f۱۰۵۷k | 1);
                M0 m3 = (M0) this.f۱۰۵۹m;
                P.a aVar2 = (P.a) ((p۰۴۱l2.e) this.f۱۰۵۶j);
                AbstractC۰۰۷۱d0.e((p۰۴۱l2.a) this.f۱۰۵۸l, m3, (C۰۶۱۵d) this.f۱۰۶۰n, aVar2, (C۰۲۰۷q) obj, iZ2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iZ3 = C۰۱۸۱d.Z(this.f۱۰۵۷k | 1);
                p۰۵۰o.g gVar = (p۰۵۰o.g) ((Q0.z) this.f۱۰۵۸l);
                C۰۰۲۶x r4 = (C۰۰۲۶x) ((p۰۴۱l2.c) this.f۱۰۵۶j);
                p۰۵۰o.p.c(gVar, (p۰۴۱l2.a) this.f۱۰۵۹m, (T.q) this.f۱۰۶۰n, r4, (C۰۲۰۷q) obj, iZ3);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ4 = C۰۱۸۱d.Z(this.f۱۰۵۷k | 1);
                T.q qVar = (T.q) this.f۱۰۵۹m;
                X.k.e((p۰۶۳s2.c) ((p۰۴۱l2.a) this.f۱۰۵۸l), qVar, (p۰۶۴t.y) this.f۱۰۶۰n, (p۰۴۱l2.e) this.f۱۰۵۶j, (C۰۲۰۷q) obj, iZ4);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
