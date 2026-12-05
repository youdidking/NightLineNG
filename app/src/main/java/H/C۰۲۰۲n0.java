package H;

import B.C۰۰۲۶x;
import android.view.Choreographer;
import java.util.List;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: renamed from: H.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۰۲n0 implements Y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۲۷۷۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۲۷۷۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۲۷۸۰j;

    public C۰۲۰۲n0(Y y3) {
        this.f۲۷۷۸h = 0;
        this.f۲۷۷۹i = y3;
        this.f۲۷۸۰j = new U();
    }

    @Override // c2.i
    public final c2.i A(c2.h hVar) {
        switch (this.f۲۷۷۸h) {
            case 0:
                break;
        }
        return X.k.F(this, hVar);
    }

    @Override // c2.i
    public final Object G(Object obj, p۰۴۱l2.e eVar) {
        switch (this.f۲۷۷۸h) {
            case 0:
                break;
        }
        return eVar.invoke(obj, this);
    }

    @Override // c2.i
    public final c2.g O(c2.h hVar) {
        switch (this.f۲۷۷۸h) {
            case 0:
                break;
        }
        return X.k.y(this, hVar);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    @Override // H.Y
    public final Object i(p۰۴۱l2.c cVar, c2.d dVar) throws Throwable {
        C۰۲۰۰m0 r3;
        boolean z3;
        Object objS;
        C۰۲۰۲n0 r4;
        p۰۴۶n.G g3;
        p۰۶۵t0.X x3 = null;
        switch (this.f۲۷۷۸h) {
            case 0:
                if (dVar instanceof C۰۲۰۰m0) {
                    r3 = (C۰۲۰۰m0) dVar;
                    int i3 = r3.f۲۷۷۶l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        r3.f۲۷۷۶l = i3 - Integer.MIN_VALUE;
                    } else {
                        r3 = new C۰۲۰۰m0(this, dVar);
                    }
                } else {
                    r3 = new C۰۲۰۰m0(this, dVar);
                }
                Object objI = r3.f۲۷۷۴j;
                p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
                int i4 = r3.f۲۷۷۶l;
                if (i4 != 0) {
                    if (i4 == 1) {
                        cVar = r3.f۲۷۷۳i;
                        r4 = r3.f۲۷۷۲h;
                        Y0.d.T(objI);
                    } else {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Y0.d.T(objI);
                    }
                    return objI;
                }
                Y0.d.T(objI);
                U u3 = (U) this.f۲۷۸۰j;
                r3.f۲۷۷۲h = this;
                r3.f۲۷۷۳i = cVar;
                r3.f۲۷۷۶l = 1;
                synchronized (u3.f۲۷۰۰b) {
                    z3 = u3.f۲۶۹۹a;
                }
                if (z3) {
                    objS = Y1.n.f۶۷۷۲a;
                } else {
                    C۰۸۶۵g r5 = new C۰۸۶۵g(1, X.k.C(r3));
                    r5.t();
                    synchronized (u3.f۲۷۰۰b) {
                        ((List) u3.f۲۷۰۱c).add(r5);
                    }
                    r5.v(new C۰۰۲۶x(u3, 11, r5));
                    objS = r5.s();
                    if (objS != aVar) {
                        objS = Y1.n.f۶۷۷۲a;
                    }
                }
                if (objS == aVar) {
                    return aVar;
                }
                r4 = this;
                Y y3 = (Y) r4.f۲۷۷۹i;
                r3.f۲۷۷۲h = null;
                r3.f۲۷۷۳i = null;
                r3.f۲۷۷۶l = 2;
                objI = y3.i(cVar, r3);
                if (objI == aVar) {
                    return aVar;
                }
                return objI;
            default:
                p۰۶۵t0.X x4 = (p۰۶۵t0.X) this.f۲۷۸۰j;
                if (x4 == null) {
                    c2.g gVarO = dVar.getContext().O(c2.e.f۷۹۱۶h);
                    if (gVarO instanceof p۰۶۵t0.X) {
                        x3 = (p۰۶۵t0.X) gVarO;
                    }
                } else {
                    x3 = x4;
                }
                C۰۸۶۵g r6 = new C۰۸۶۵g(1, X.k.C(dVar));
                r6.t();
                D d3 = new D(r6, this, cVar);
                if (x3 == null || !p۰۴۵m2.j.a(x3.f۱۱۱۸۱j, (Choreographer) this.f۲۷۷۹i)) {
                    ((Choreographer) this.f۲۷۷۹i).postFrameCallback(d3);
                    g3 = new p۰۴۶n.G(this, 14, d3);
                } else {
                    synchronized (x3.f۱۱۱۸۳l) {
                        x3.f۱۱۱۸۵n.add(d3);
                        if (!x3.f۱۱۱۸۸q) {
                            x3.f۱۱۱۸۸q = true;
                            x3.f۱۱۱۸۱j.postFrameCallback(x3.f۱۱۱۸۹r);
                        }
                        break;
                    }
                    g3 = new p۰۴۶n.G(x3, 13, d3);
                }
                r6.v(g3);
                Object objS2 = r6.s();
                p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
                return objS2;
        }
    }

    @Override // c2.i
    public final c2.i k(c2.i iVar) {
        switch (this.f۲۷۷۸h) {
            case 0:
                break;
        }
        return X.k.I(this, iVar);
    }

    public C۰۲۰۲n0(Choreographer choreographer, p۰۶۵t0.X x3) {
        this.f۲۷۷۸h = 1;
        this.f۲۷۷۹i = choreographer;
        this.f۲۷۸۰j = x3;
    }
}
