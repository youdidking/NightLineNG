package D;

import B.K;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: renamed from: D.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۵۹g extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۷۶۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۵۵q.k f۷۶۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ v f۷۶۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۵۹g(p۰۵۵q.k kVar, C۰۰۵۳a r3, c2.d dVar) {
        super(2, dVar);
        this.f۷۶۱j = kVar;
        this.f۷۶۲k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۰۵۹g r3 = new C۰۰۵۹g(this.f۷۶۱j, (C۰۰۵۳a) this.f۷۶۲k, dVar);
        r3.f۷۶۰i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۰۵۹g) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۵۹h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r7 = (InterfaceC۰۸۸۲y) this.f۷۶۰i;
            InterfaceC۰۹۱۶e r3 = this.f۷۶۱j.a();
            K k2 = new K((C۰۰۵۳a) this.f۷۶۲k, 1, r7);
            this.f۷۵۹h = 1;
            if (r3.k(k2, this) == aVar) {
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
