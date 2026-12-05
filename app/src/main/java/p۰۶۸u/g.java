package p۰۶۸u;

import E.C۰۱۳۶z0;
import Y1.n;
import c2.d;
import p۰۱۵e2.i;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.b0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۵۴۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f۱۱۵۵۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f۱۱۵۵۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, C۰۱۳۶z0 r3, d dVar) {
        super(2, dVar);
        this.f۱۱۵۵۰i = iVar;
        this.f۱۱۵۵۱j = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new g(this.f۱۱۵۵۰i, (C۰۱۳۶z0) this.f۱۱۵۵۱j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a jVar;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۱۵۴۹h;
        if (i3 == 0) {
            Y0.d.T(obj);
            i iVar = this.f۱۱۵۵۰i;
            if (iVar.f۶۴۸۲t) {
                if (iVar.f۶۴۷۰h.f۶۴۸۲t) {
                    jVar = (a) AbstractC۰۷۷۲g.j(iVar, i.f۱۱۵۵۷w);
                    if (jVar == null) {
                        jVar = new j(iVar);
                    }
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    b0 b0VarS = AbstractC۰۷۷۲g.s(iVar);
                    this.f۱۱۵۴۹h = 1;
                    if (jVar.A(b0VarS, this.f۱۱۵۵۱j, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return n.f۶۷۷۲a;
    }
}
