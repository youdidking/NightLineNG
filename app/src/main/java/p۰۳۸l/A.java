package p۰۳۸l;

import N0.h;
import Y1.n;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۷c0.d;
import p۰۰۷c0.e;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۵۳o2.a;
import p۰۵۶q0.O;
import p۰۵۶q0.P;
import p۰۶۲s0.G;

/* JADX INFO: loaded from: classes.dex */
public final class A extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۷۳۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۸۷۳۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۸۷۳۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۸۷۳۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۸۷۳۴m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(Object obj, long j3, long j4, Object obj2, int i3) {
        super(1);
        this.f۸۷۳۰i = i3;
        this.f۸۷۳۳l = obj;
        this.f۸۷۳۱j = j3;
        this.f۸۷۳۲k = j4;
        this.f۸۷۳۴m = obj2;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۸۷۳۰i) {
            case 0:
                O o3 = (O) obj;
                long j3 = this.f۸۷۳۱j;
                long j4 = this.f۸۷۳۲k;
                o3.getClass();
                long j5 = a.j(((int) (j3 >> 32)) + ((int) (j4 >> 32)), ((int) (j3 & 4294967295L)) + ((int) (j4 & 4294967295L)));
                P p3 = (P) this.f۸۷۳۳l;
                O.a(o3, p3);
                p3.e0(h.c(j5, p3.f۱۰۰۴۸l), 0.0f, (c) this.f۸۷۳۴m);
                break;
            default:
                G g3 = (G) obj;
                g3.a();
                d.h0(g3, (AbstractC۰۴۵۹p) this.f۸۷۳۳l, this.f۸۷۳۱j, this.f۸۷۳۲k, 0.0f, (e) this.f۸۷۳۴m, 104);
                break;
        }
        return n.f۶۷۷۲a;
    }
}
