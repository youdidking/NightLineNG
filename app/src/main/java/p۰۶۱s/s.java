package p۰۶۱s;

import D.F;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۴p.InterfaceC۰۶۶۸b0;
import p۰۶۲s0.E;

/* JADX INFO: loaded from: classes.dex */
public final class s extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v f۱۰۴۲۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۴۳۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۴۳۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar, int i3, int i4, d dVar) {
        super(2, dVar);
        this.f۱۰۴۲۹h = vVar;
        this.f۱۰۴۳۰i = i3;
        this.f۱۰۴۳۱j = i4;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new s(this.f۱۰۴۲۹h, this.f۱۰۴۳۰i, this.f۱۰۴۳۱j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        s sVar = (s) create((InterfaceC۰۶۶۸b0) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        sVar.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        v vVar = this.f۱۰۴۲۹h;
        F f3 = vVar.f۱۰۴۴۰d;
        int iB = f3.b();
        int i3 = this.f۱۰۴۳۰i;
        int i4 = this.f۱۰۴۳۱j;
        if (iB != i3 || f3.c() != i4) {
            vVar.f۱۰۴۴۹m.d();
        }
        f3.g(i3, i4);
        f3.f۷۳۰d = null;
        E e3 = vVar.f۱۰۴۴۶j;
        if (e3 != null) {
            e3.k();
        }
        return n.f۶۷۷۲a;
    }
}
