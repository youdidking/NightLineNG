package p۰۴۶n;

import A2.m;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.s;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: renamed from: n.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۶۴z extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۵۴۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A f۹۵۴۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۶۴z(A a3, d dVar) {
        super(2, dVar);
        this.f۹۵۴۳i = a3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۶۴z(this.f۹۵۴۳i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۶۴z) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۵۴۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            s sVar = new s();
            s sVar2 = new s();
            s sVar3 = new s();
            A a3 = this.f۹۵۴۳i;
            InterfaceC۰۹۱۶e r10 = a3.f۹۳۱۴u.a();
            m mVar = new m(sVar, sVar2, sVar3, a3, 1);
            this.f۹۵۴۲h = 1;
            if (r10.k(mVar, this) == aVar) {
                return aVar;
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
