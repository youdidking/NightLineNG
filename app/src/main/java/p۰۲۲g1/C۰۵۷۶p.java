package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.f;
import p۰۷۸w2.X;
import p۰۷۸w2.n0;

/* JADX INFO: renamed from: g1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۷۶p extends i implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X f۸۴۳۶h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۷۶p(n0 n0Var, d dVar) {
        super(3, dVar);
        this.f۸۴۳۶h = n0Var;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) throws Throwable {
        C۰۵۷۶p r3 = new C۰۵۷۶p((n0) this.f۸۴۳۶h, (d) obj3);
        n nVar = n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        this.f۸۴۳۶h.b(null);
        return n.f۶۷۷۲a;
    }
}
