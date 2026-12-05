package p۰۲۲g1;

import B1.c;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.B;

/* JADX INFO: loaded from: classes.dex */
public final class r extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۴۳۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P f۸۴۳۹i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(P p3, d dVar) {
        super(2, dVar);
        this.f۸۴۳۹i = p3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new r(this.f۸۴۳۹i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((r) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۴۳۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            B b3 = this.f۸۴۳۹i.f۸۳۴۹k;
            C۰۵۷۷q r3 = C۰۵۷۷q.f۸۴۳۷h;
            this.f۸۴۳۸h = 1;
            if (b3.f۱۲۴۷۷h.k(r3, this) == aVar) {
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
