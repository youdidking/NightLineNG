package p۰۷۹x;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class S extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۸۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C f۱۱۸۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f۱۱۸۴۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(C c3, X x3, d dVar) {
        super(2, dVar);
        this.f۱۱۸۴۸i = c3;
        this.f۱۱۸۴۹j = x3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        S s3 = new S(this.f۱۱۸۴۸i, this.f۱۱۸۴۹j, dVar);
        s3.f۱۱۸۴۷h = obj;
        return s3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((S) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        InterfaceC۰۸۸۲y r7 = (InterfaceC۰۸۸۲y) this.f۱۱۸۴۷h;
        C c3 = this.f۱۱۸۴۸i;
        X x3 = this.f۱۱۸۴۹j;
        AbstractC۰۸۸۳z.r(r7, null, 4, new P(c3, x3, null), 1);
        return AbstractC۰۸۸۳z.r(r7, null, 4, new Q(c3, x3, null), 1);
    }
}
