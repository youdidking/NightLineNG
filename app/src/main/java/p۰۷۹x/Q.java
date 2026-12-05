package p۰۷۹x;

import A2.y;
import B.B;
import B.f0;
import X.k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۵۴p.A;
import p۰۵۴p.C۰۷۱۴z;
import p۰۵۴p.E;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۸۴۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C f۱۱۸۴۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f۱۱۸۴۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(C c3, X x3, d dVar) {
        super(2, dVar);
        this.f۱۱۸۴۵i = c3;
        this.f۱۱۸۴۶j = x3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new Q(this.f۱۱۸۴۵i, this.f۱۱۸۴۶j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۸۴۴h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۱۱۸۴۴h = 1;
            X x3 = this.f۱۱۸۴۶j;
            B b3 = new B(x3, 1);
            T t3 = new T(x3, 0);
            T t4 = new T(x3, 1);
            y yVar = new y(17, x3);
            float f3 = E.f۹۶۶۱a;
            Object objM = k.m(this.f۱۱۸۴۵i, new A(C۰۷۱۴z.f۹۹۸۷i, null, new y(11, b3), yVar, t4, new f0(t3, 3), null), this);
            if (objM != aVar) {
                objM = nVar;
            }
            if (objM != aVar) {
                objM = nVar;
            }
            if (objM != aVar) {
                objM = nVar;
            }
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
