package p۰۷۹x;

import B.Z;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: x.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۰۸z extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۱۳۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C f۱۲۱۳۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f۱۲۱۳۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z f۱۲۱۳۴k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۰۸z(C c3, X x3, Z z3, d dVar) {
        super(2, dVar);
        this.f۱۲۱۳۲i = c3;
        this.f۱۲۱۳۳j = x3;
        this.f۱۲۱۳۴k = z3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۹۰۸z r3 = new C۰۹۰۸z(this.f۱۲۱۳۲i, this.f۱۲۱۳۳j, this.f۱۲۱۳۴k, dVar);
        r3.f۱۲۱۳۱h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۹۰۸z r3 = (C۰۹۰۸z) create((InterfaceC۰۸۸۲y) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        InterfaceC۰۸۸۲y r7 = (InterfaceC۰۸۸۲y) this.f۱۲۱۳۱h;
        C c3 = this.f۱۲۱۳۲i;
        AbstractC۰۸۸۳z.r(r7, null, 4, new C۰۹۰۶x(c3, this.f۱۲۱۳۳j, null), 1);
        AbstractC۰۸۸۳z.r(r7, null, 4, new C۰۹۰۷y(c3, this.f۱۲۱۳۴k, null), 1);
        return n.f۶۷۷۲a;
    }
}
