package p۰۴۶n;

import X.k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;

/* JADX INFO: renamed from: n.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۵۱l extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۴۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۴۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۵۲m f۹۴۴۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۵۱l(C۰۶۵۲m r3, d dVar) {
        super(2, dVar);
        this.f۹۴۴۹j = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۵۱l r3 = new C۰۶۵۱l(this.f۹۴۴۹j, dVar);
        r3.f۹۴۴۸i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۵۱l) create((C) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۴۴۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C c3 = (C) this.f۹۴۴۸i;
            C۰۶۵۰k r3 = new C۰۶۵۰k(this.f۹۴۴۹j, null);
            this.f۹۴۴۷h = 1;
            if (k.m(c3, r3, this) == aVar) {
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
