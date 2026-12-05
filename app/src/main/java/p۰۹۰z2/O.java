package p۰۹۰z2;

import A2.B;
import B.K;
import B1.c;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.q;

/* JADX INFO: loaded from: classes.dex */
public final class O extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۵۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۵۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T f۱۲۵۱۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(B b3, d dVar) {
        super(2, dVar);
        this.f۱۲۵۱۵j = b3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        O o3 = new O((B) this.f۱۲۵۱۵j, dVar);
        o3.f۱۲۵۱۴i = obj;
        return o3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((O) create((InterfaceC۰۹۱۷f) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۵۱۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            K k2 = new K(new q(), 7, (InterfaceC۰۹۱۷f) this.f۱۲۵۱۴i);
            this.f۱۲۵۱۳h = 1;
            if (this.f۱۲۵۱۵j.k(k2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        throw new c();
    }
}
