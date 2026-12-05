package Q0;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۷۴i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۷۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۷۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۷۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۷۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۷۹n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object obj, int i3, p۰۶۴t.v vVar, P.a aVar, int i4) {
        super(2);
        this.f۶۱۷۷l = obj;
        this.f۶۱۷۵j = i3;
        this.f۶۱۷۸m = vVar;
        this.f۶۱۷۹n = aVar;
        this.f۶۱۷۶k = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۶۱۷۴i) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C۰۱۸۱d.Z(this.f۶۱۷۵j | 1);
                int i3 = this.f۶۱۷۶k;
                P.a aVar = (P.a) ((p۰۴۱l2.e) this.f۶۱۷۹n);
                p۰۰۰a.a.g((p۰۴۱l2.a) this.f۶۱۷۷l, (s) this.f۶۱۷۸m, aVar, (C۰۲۰۷q) obj, iZ, i3);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C۰۱۸۱d.Z(this.f۶۱۷۶k | 1);
                Object obj3 = this.f۶۱۷۸m;
                Y0.d.h((p۰۶۱s.i) this.f۶۱۷۷l, obj3, this.f۶۱۷۵j, this.f۶۱۷۹n, (C۰۲۰۷q) obj, iZ2);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ3 = C۰۱۸۱d.Z(this.f۶۱۷۶k | 1);
                int i4 = this.f۶۱۷۵j;
                P.a aVar2 = (P.a) ((p۰۴۱l2.e) this.f۶۱۷۹n);
                Y0.d.c(this.f۶۱۷۷l, i4, (p۰۶۴t.v) this.f۶۱۷۸m, aVar2, (C۰۲۰۷q) obj, iZ3);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p۰۴۱l2.a aVar, s sVar, P.a aVar2, int i3, int i4) {
        super(2);
        this.f۶۱۷۷l = aVar;
        this.f۶۱۷۸m = sVar;
        this.f۶۱۷۹n = aVar2;
        this.f۶۱۷۵j = i3;
        this.f۶۱۷۶k = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p۰۶۱s.i iVar, Object obj, int i3, Object obj2, int i4) {
        super(2);
        this.f۶۱۷۷l = iVar;
        this.f۶۱۷۸m = obj;
        this.f۶۱۷۵j = i3;
        this.f۶۱۷۹n = obj2;
        this.f۶۱۷۶k = i4;
    }
}
