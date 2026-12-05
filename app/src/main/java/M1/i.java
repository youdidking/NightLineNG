package M1;

import B.K;
import E.N1;
import H.InterfaceC۰۱۸۲d0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.G;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۴۵۲۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ N1 f۴۵۲۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۵۲۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(N1 n3, InterfaceC۰۱۸۲d0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۴۵۲۷i = n3;
        this.f۴۵۲۸j = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new i(this.f۴۵۲۷i, this.f۴۵۲۸j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((i) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
        return p۰۱۱d2.a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۵۲۶h;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            throw new B1.c();
        }
        Y0.d.T(obj);
        G g3 = w.f۴۵۶۳b;
        K k2 = new K(this.f۴۵۲۷i, 4, this.f۴۵۲۸j);
        this.f۴۵۲۶h = 1;
        g3.getClass();
        G.m(g3, k2, this);
        return aVar;
    }
}
