package p۰۶۸u;

import E.C۰۱۳۶z0;
import Y1.n;
import c2.d;
import p۰۱۵e2.i;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۵۶q0.r;
import p۰۶۲s0.b0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۵۵۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f۱۱۵۵۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ r f۱۱۵۵۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a f۱۱۵۵۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a f۱۱۵۵۶l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, b0 b0Var, a aVar, C۰۱۳۶z0 r4, d dVar) {
        super(2, dVar);
        this.f۱۱۵۵۳i = iVar;
        this.f۱۱۵۵۴j = b0Var;
        this.f۱۱۵۵۵k = aVar;
        this.f۱۱۵۵۶l = r4;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        h hVar = new h(this.f۱۱۵۵۳i, (b0) this.f۱۱۵۵۴j, this.f۱۱۵۵۵k, (C۰۱۳۶z0) this.f۱۱۵۵۶l, dVar);
        hVar.f۱۱۵۵۲h = obj;
        return hVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        InterfaceC۰۸۸۲y r7 = (InterfaceC۰۸۸۲y) this.f۱۱۵۵۲h;
        b0 b0Var = (b0) this.f۱۱۵۵۴j;
        i iVar = this.f۱۱۵۵۳i;
        AbstractC۰۸۸۳z.r(r7, null, 0, new f(iVar, b0Var, this.f۱۱۵۵۵k, null), 3);
        return AbstractC۰۸۸۳z.r(r7, null, 0, new g(iVar, (C۰۱۳۶z0) this.f۱۱۵۵۶l, null), 3);
    }
}
