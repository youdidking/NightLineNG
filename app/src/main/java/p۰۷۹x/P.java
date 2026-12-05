package p۰۷۹x;

import X.k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class P extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۸۴۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C f۱۱۸۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f۱۱۸۴۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(C c3, X x3, d dVar) {
        super(2, dVar);
        this.f۱۱۸۴۲i = c3;
        this.f۱۱۸۴۳j = x3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new P(this.f۱۱۸۴۲i, this.f۱۱۸۴۳j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((P) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۸۴۱h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۱۱۸۴۱h = 1;
            Object objM = k.m(this.f۱۱۸۴۲i, new U(this.f۱۱۸۴۳j, null), this);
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
