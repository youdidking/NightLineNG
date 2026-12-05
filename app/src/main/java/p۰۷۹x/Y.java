package p۰۷۹x;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۷z.l;
import p۰۸۷z.m;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۸۹۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f۱۱۸۹۲i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(m mVar, d dVar) {
        super(2, dVar);
        this.f۱۱۸۹۲i = mVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new Y(this.f۱۱۸۹۲i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Y) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۸۹۱h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۱۱۸۹۱h = 1;
            m mVar = this.f۱۱۸۹۲i;
            mVar.getClass();
            Object objE = AbstractC۰۸۸۳z.e(new l(mVar, null), this);
            if (objE != aVar) {
                objE = nVar;
            }
            if (objE == aVar) {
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
