package F;

import B.InterfaceC۰۰۱۷n;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import p۰۷۹x.AbstractC۰۸۸۷d;

/* JADX INFO: loaded from: classes.dex */
public final class I extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۹۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۱۹۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۹۱۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۹۱۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f۱۹۱۶m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(long j3, B0.J j4, p۰۴۱l2.e eVar, int i3, int i4) {
        super(2);
        this.f۱۹۱۲i = i4;
        this.f۱۹۱۳j = j3;
        this.f۱۹۱۴k = j4;
        this.f۱۹۱۵l = eVar;
        this.f۱۹۱۶m = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۱۹۱۲i) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C۰۱۸۱d.Z(this.f۱۹۱۶m | 1);
                B0.J j3 = (B0.J) this.f۱۹۱۴k;
                p۰۴۱l2.e eVar = (p۰۴۱l2.e) this.f۱۹۱۵l;
                AbstractC۰۱۵۶t.a(this.f۱۹۱۳j, j3, eVar, (C۰۲۰۷q) obj, iZ);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C۰۱۸۱d.Z(this.f۱۹۱۶m | 1);
                B0.J j4 = (B0.J) this.f۱۹۱۴k;
                p۰۴۱l2.e eVar2 = (p۰۴۱l2.e) this.f۱۹۱۵l;
                U.b(this.f۱۹۱۳j, j4, eVar2, (C۰۲۰۷q) obj, iZ2);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ3 = C۰۱۸۱d.Z(this.f۱۹۱۶m | 1);
                long j5 = this.f۱۹۱۳j;
                AbstractC۰۸۸۷d.a((InterfaceC۰۰۱۷n) this.f۱۹۱۴k, (T.q) this.f۱۹۱۵l, j5, (C۰۲۰۷q) obj, iZ3);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(InterfaceC۰۰۱۷n r3, T.q qVar, long j3, int i3) {
        super(2);
        this.f۱۹۱۲i = 2;
        this.f۱۹۱۴k = r3;
        this.f۱۹۱۵l = qVar;
        this.f۱۹۱۳j = j3;
        this.f۱۹۱۶m = i3;
    }
}
