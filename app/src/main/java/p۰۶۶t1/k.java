package p۰۶۶t1;

import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import R.r;
import Y1.n;
import c2.d;
import java.util.List;
import java.util.Set;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import s1.h;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۱۴۷۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f۱۱۴۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ r f۱۱۴۷۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(InterfaceC۰۱۸۲d0 r3, o oVar, r rVar, d dVar) {
        super(2, dVar);
        this.f۱۱۴۷۰h = r3;
        this.f۱۱۴۷۱i = oVar;
        this.f۱۱۴۷۲j = rVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new k((InterfaceC۰۱۸۲d0) this.f۱۱۴۷۰h, this.f۱۱۴۷۱i, this.f۱۱۴۷۲j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        k kVar = (k) create((InterfaceC۰۸۸۲y) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        kVar.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        for (h hVar : (Set) this.f۱۱۴۷۰h.getValue()) {
            o oVar = this.f۱۱۴۷۱i;
            if (!((List) oVar.b().f۱۰۸۰۷e.f۱۲۴۷۸h.getValue()).contains(hVar) && !this.f۱۱۴۷۲j.contains(hVar)) {
                oVar.b().b(hVar);
            }
        }
        return n.f۶۷۷۲a;
    }
}
