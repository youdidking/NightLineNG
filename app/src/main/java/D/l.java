package D;

import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.AbstractC۰۶۳۵y;
import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.l0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۷۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f۷۷۶i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, c2.d dVar) {
        super(2, dVar);
        this.f۷۷۶i = pVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new l(this.f۷۷۶i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۷۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۶۱۵d r3 = this.f۷۷۶i.f۷۹۰h;
            Float f3 = new Float(1.0f);
            l0 l0VarI = AbstractC۰۶۱۶e.i(225, 0, AbstractC۰۶۳۵y.f۹۱۹۷c, 2);
            this.f۷۷۵h = 1;
            if (C۰۶۱۵d.c(r3, f3, l0VarI, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
