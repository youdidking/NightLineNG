package p۰۶۵t0;

import B1.c;
import E.C۰۰۹۱k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.T;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۲۳۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T f۱۱۲۳۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۸۵۸z0 f۱۱۲۳۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(T t3, C۰۸۵۸z0 r3, d dVar) {
        super(2, dVar);
        this.f۱۱۲۳۴i = t3;
        this.f۱۱۲۳۵j = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new g1(this.f۱۱۲۳۴i, this.f۱۱۲۳۵j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((g1) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۲۳۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۰۹۱k r5 = new C۰۰۹۱k(6, this.f۱۱۲۳۵j);
            this.f۱۱۲۳۳h = 1;
            if (this.f۱۱۲۳۴i.k(r5, this) == aVar) {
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
