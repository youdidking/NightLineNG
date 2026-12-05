package B;

import p۰۴۲m.C۰۶۱۵d;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class J extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۸۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۱۹۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۱۹۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(C۰۶۱۵d r3, long j3, c2.d dVar) {
        super(2, dVar);
        this.f۱۹۰i = r3;
        this.f۱۹۱j = j3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new J(this.f۱۹۰i, this.f۱۹۱j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۸۹h;
        if (i3 == 0) {
            Y0.d.T(obj);
            Z.c cVar = new Z.c(this.f۱۹۱j);
            p۰۴۲m.P p3 = M.f۲۰۲d;
            this.f۱۸۹h = 1;
            if (C۰۶۱۵d.c(this.f۱۹۰i, cVar, p3, null, this, 12) == aVar) {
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
