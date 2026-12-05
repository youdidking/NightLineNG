package B;

import G0.C۰۱۷۲l;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۶m;

/* JADX INFO: renamed from: B.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۱۱h extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۳۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۳۰۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۴۵۰g f۳۰۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C۰۴۵۶m f۳۰۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۱۱h(p۰۴۱l2.a aVar, boolean z3, C۰۴۵۰g r3, C۰۴۵۶m r4) {
        super(1);
        this.f۳۰۴i = aVar;
        this.f۳۰۵j = z3;
        this.f۳۰۶k = r3;
        this.f۳۰۷l = r4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        p۰۶۲s0.G g3 = (p۰۶۲s0.G) obj;
        g3.a();
        if (((Boolean) this.f۳۰۴i.invoke()).booleanValue()) {
            boolean z3 = this.f۳۰۵j;
            C۰۴۵۶m r3 = this.f۳۰۷l;
            C۰۴۵۰g r4 = this.f۳۰۶k;
            if (z3) {
                p۰۰۷c0.b bVar = g3.f۱۰۵۰۹h;
                long jY = bVar.y();
                C۰۱۷۲l r5 = bVar.f۷۸۸۲i;
                long jN = r5.n();
                r5.h().f();
                try {
                    ((X) r5.f۲۴۴۱b).q(-1.0f, 1.0f, jY);
                    g3.E(r4, 0L, 1.0f, p۰۰۷c0.g.f۷۸۸۶a, r3, 3);
                } finally {
                    r5.h().b();
                    r5.A(jN);
                }
            } else {
                g3.E(r4, 0L, 1.0f, p۰۰۷c0.g.f۷۸۸۶a, r3, 3);
            }
        }
        return Y1.n.f۶۷۷۲a;
    }
}
