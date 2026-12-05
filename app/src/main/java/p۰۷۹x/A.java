package p۰۷۹x;

import B.Z;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class A extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۷۷۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۷۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f۱۱۷۷۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z f۱۱۷۸۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(X x3, Z z3, d dVar) {
        super(2, dVar);
        this.f۱۱۷۷۹j = x3;
        this.f۱۱۷۸۰k = z3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        A a3 = new A(this.f۱۱۷۷۹j, this.f۱۱۷۸۰k, dVar);
        a3.f۱۱۷۷۸i = obj;
        return a3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A) create((C) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۷۷۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۹۰۸z r3 = new C۰۹۰۸z((C) this.f۱۱۷۷۸i, this.f۱۱۷۷۹j, this.f۱۱۷۸۰k, null);
            this.f۱۱۷۷۷h = 1;
            if (AbstractC۰۸۸۳z.e(r3, this) == aVar) {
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
