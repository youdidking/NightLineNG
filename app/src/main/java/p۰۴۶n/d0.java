package p۰۴۶n;

import E.C0;
import N0.b;
import N0.k;
import T.n;
import T.q;
import Z.c;
import Z.d;
import Z.f;
import p۰۰۱a0.I;
import p۰۰۱a0.O;
import p۰۱۱d2.a;
import p۰۵۴p.A0;
import p۰۵۴p.C۰۷۱۳y0;
import p۰۶۲s0.G;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements P, g0, O {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d0 f۹۴۲۰i = new d0(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d0 f۹۴۲۱j = new d0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۹۴۲۲h;

    public /* synthetic */ d0(int i3) {
        this.f۹۴۲۲h = i3;
    }

    @Override // p۰۴۶n.P
    public void a(G g3) {
        g3.a();
    }

    @Override // p۰۰۱a0.O
    public I b(long j3, k kVar, b bVar) {
        switch (this.f۹۴۲۲h) {
            case 3:
                float fL = bVar.l(AbstractC۰۶۶۳y.f۹۵۳۹a);
                return new p۰۰۱a0.G(new d(0.0f, -fL, f.d(j3), f.b(j3) + fL));
            default:
                float fL2 = bVar.l(AbstractC۰۶۶۳y.f۹۵۳۹a);
                return new p۰۰۱a0.G(new d(-fL2, 0.0f, f.d(j3) + fL2, f.b(j3)));
        }
    }

    @Override // p۰۴۶n.g0
    public q c() {
        return n.f۶۴۶۹b;
    }

    @Override // p۰۴۶n.g0
    public Object d(long j3, C۰۷۱۳y0 r4, c2.d dVar) {
        C۰۷۱۳y0 r3 = new C۰۷۱۳y0(r4.f۹۹۸۶k, dVar);
        r3.f۹۹۸۵j = j3;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object objInvokeSuspend = r3.invokeSuspend(nVar);
        return objInvokeSuspend == a.f۸۰۵۰h ? objInvokeSuspend : nVar;
    }

    @Override // p۰۴۶n.g0
    public long e(long j3, int i3, C0 c3) {
        c3.getClass();
        A0 a1 = (A0) c3.f۹۰۷j;
        return new c(A0.a(a1, a1.f۹۶۳۴h, j3, a1.f۹۶۳۳g)).f۶۷۹۴a;
    }

    @Override // p۰۴۶n.g0
    public boolean f() {
        return false;
    }
}
