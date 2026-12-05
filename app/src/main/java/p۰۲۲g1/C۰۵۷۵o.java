package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.X;
import p۰۷۸w2.n0;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: renamed from: g1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۷۵o extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X f۸۴۳۵h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۷۵o(n0 n0Var, d dVar) {
        super(2, dVar);
        this.f۸۴۳۵h = n0Var;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۵۷۵o((n0) this.f۸۴۳۵h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۵۷۵o r3 = (C۰۵۷۵o) create((InterfaceC۰۹۱۷f) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        this.f۸۴۳۵h.m();
        return n.f۶۷۷۲a;
    }
}
