package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: renamed from: E.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۷۹g extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۰۸۲h f۱۴۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T.q f۱۴۰۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f۱۴۱۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f۱۴۱۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۰۱a0.O f۱۴۱۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f۱۴۱۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۱۴۱۴o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۷۹g(C۰۰۸۲h r3, T.q qVar, float f3, float f4, p۰۰۱a0.O o3, long j3, int i3) {
        super(2);
        this.f۱۴۰۸i = r3;
        this.f۱۴۰۹j = qVar;
        this.f۱۴۱۰k = f3;
        this.f۱۴۱۱l = f4;
        this.f۱۴۱۲m = o3;
        this.f۱۴۱۳n = j3;
        this.f۱۴۱۴o = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C۰۱۸۱d.Z(this.f۱۴۱۴o | 1);
        float f3 = this.f۱۴۱۰k;
        float f4 = this.f۱۴۱۱l;
        this.f۱۴۰۸i.a(this.f۱۴۰۹j, f3, f4, this.f۱۴۱۲m, this.f۱۴۱۳n, (C۰۲۰۷q) obj, iZ);
        return Y1.n.f۶۷۷۲a;
    }
}
