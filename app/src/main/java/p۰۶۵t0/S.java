package p۰۶۵t0;

import B1.c;
import H0.B;
import H0.G;
import H0.v;
import X.k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public final class S extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۱۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۱۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T f۱۱۱۴۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(T t3, d dVar) {
        super(2, dVar);
        this.f۱۱۱۴۹j = t3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        S s3 = new S(this.f۱۱۱۴۹j, dVar);
        s3.f۱۱۱۴۸i = obj;
        return s3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((S) create((C۰۸۵۰v0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۱۴۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۸۵۰v0 r7 = (C۰۸۵۰v0) this.f۱۱۱۴۸i;
            this.f۱۱۱۴۸i = r7;
            T t3 = this.f۱۱۱۴۹j;
            this.f۱۱۱۴۷h = 1;
            C۰۸۶۵g r3 = new C۰۸۶۵g(1, k.C(this));
            r3.t();
            B b3 = t3.f۱۱۱۵۱i;
            v vVar = b3.f۲۹۲۲a;
            vVar.h();
            b3.f۲۹۲۳b.set(new G(b3, vVar));
            r3.v(new p۰۴۶n.G(r7, 12, t3));
            if (r3.s() == aVar) {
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
