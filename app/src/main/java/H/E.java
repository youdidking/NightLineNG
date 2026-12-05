package H;

import android.view.Choreographer;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public final class E implements Y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final E f۲۵۸۸h = new E();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Choreographer f۲۵۸۹i;

    static {
        D2.d dVar = p۰۷۸w2.F.f۱۱۶۷۶a;
        f۲۵۸۹i = (Choreographer) AbstractC۰۸۸۳z.u(B2.p.f۶۲۸a.f۱۲۱۵۸m, new C(2, null));
    }

    @Override // c2.i
    public final c2.i A(c2.h hVar) {
        return X.k.F(this, hVar);
    }

    @Override // c2.i
    public final Object G(Object obj, p۰۴۱l2.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // c2.i
    public final c2.g O(c2.h hVar) {
        return X.k.y(this, hVar);
    }

    @Override // H.Y
    public final Object i(p۰۴۱l2.c cVar, c2.d dVar) {
        C۰۸۶۵g r3 = new C۰۸۶۵g(1, X.k.C(dVar));
        r3.t();
        D d3 = new D(cVar, r3);
        f۲۵۸۹i.postFrameCallback(d3);
        r3.v(new E.C0(6, d3));
        Object objS = r3.s();
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        return objS;
    }

    @Override // c2.i
    public final c2.i k(c2.i iVar) {
        return X.k.I(this, iVar);
    }
}
