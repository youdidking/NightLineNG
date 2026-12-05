package p۰۶۱s;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.C۰۶۲۴m;
import p۰۴۲m.P;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class u extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۰۴۳۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v f۱۰۴۳۵i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, d dVar) {
        super(2, dVar);
        this.f۱۰۴۳۵i = vVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new u(this.f۱۰۴۳۵i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۰۴۳۴h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۶۲۴m r6 = this.f۱۰۴۳۵i.f۱۰۴۵۸v;
            Float f3 = new Float(0.0f);
            P pH = AbstractC۰۶۱۶e.h(400.0f, new Float(0.5f), 1);
            this.f۱۰۴۳۴h = 1;
            if (AbstractC۰۶۱۶e.d(r6, f3, pH, this) == aVar) {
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
