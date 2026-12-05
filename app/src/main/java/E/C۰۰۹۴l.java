package E;

import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: renamed from: E.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۹۴l extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۵۴۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۵۵q.k f۱۵۴۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ R.r f۱۵۴۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۹۴l(p۰۵۵q.l lVar, R.r rVar, c2.d dVar) {
        super(2, dVar);
        this.f۱۵۴۱i = lVar;
        this.f۱۵۴۲j = rVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۰۹۴l((p۰۵۵q.l) this.f۱۵۴۱i, this.f۱۵۴۲j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۰۹۴l) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۵۴۰h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۹۱۶e r6 = this.f۱۵۴۱i.a();
            C۰۰۹۱k r3 = new C۰۰۹۱k(0, this.f۱۵۴۲j);
            this.f۱۵۴۰h = 1;
            if (r6.k(r3, this) == aVar) {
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
