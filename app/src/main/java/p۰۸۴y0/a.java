package p۰۸۴y0;

import C0.q;
import Y1.n;
import c2.d;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۱۷۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f۱۲۱۷۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Runnable f۱۲۱۷۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, Runnable runnable, d dVar) {
        super(2, dVar);
        this.f۱۲۱۷۳i = fVar;
        this.f۱۲۱۷۴j = runnable;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new a(this.f۱۲۱۷۳i, this.f۱۲۱۷۴j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۲۱۷۲h;
        n nVar = n.f۶۷۷۲a;
        f fVar = this.f۱۲۱۷۳i;
        if (i3 == 0) {
            Y0.d.T(obj);
            q qVar = fVar.f۱۲۲۰۰e;
            this.f۱۲۱۷۲h = 1;
            Object objB = qVar.b(0.0f - qVar.f۷۰۱b, this);
            if (objB != aVar) {
                objB = nVar;
            }
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        k kVar = fVar.f۱۲۱۹۸c;
        kVar.f۱۲۲۰۹a.setValue(Boolean.FALSE);
        this.f۱۲۱۷۴j.run();
        return nVar;
    }
}
