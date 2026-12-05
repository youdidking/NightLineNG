package p۰۴۶n;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۶۸u.k;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۳۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ J f۹۳۴۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(J j3, d dVar) {
        super(2, dVar);
        this.f۹۳۴۴i = j3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new I(this.f۹۳۴۴i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۳۴۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۹۳۴۳h = 1;
            if (k.k(this.f۹۳۴۴i, null, this) == aVar) {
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
