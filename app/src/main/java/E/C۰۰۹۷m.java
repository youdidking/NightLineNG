package E;

import p۰۴۲m.C۰۶۱۵d;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: E.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۹۷m extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۵۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۱۵۶۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۱۵۶۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۵۶۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۵۵q.j f۱۵۶۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۹۷m(C۰۶۱۵d r3, float f3, boolean z3, AbstractC۰۰۷۱d0 r4, p۰۵۵q.j jVar, c2.d dVar) {
        super(2, dVar);
        this.f۱۵۶۰i = r3;
        this.f۱۵۶۱j = f3;
        this.f۱۵۶۲k = z3;
        this.f۱۵۶۳l = jVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۰۹۷m(this.f۱۵۶۰i, this.f۱۵۶۱j, this.f۱۵۶۲k, null, this.f۱۵۶۳l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۰۹۷m) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۵۵۹h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۶۱۵d r6 = this.f۱۵۶۰i;
            float f3 = ((N0.e) r6.f۹۰۶۷e.getValue()).f۴۵۹۷h;
            float f4 = this.f۱۵۶۱j;
            if (!N0.e.a(f3, f4)) {
                if (this.f۱۵۶۲k) {
                    float f5 = ((N0.e) r6.f۹۰۶۷e.getValue()).f۴۵۹۷h;
                    throw null;
                }
                N0.e eVar = new N0.e(f4);
                this.f۱۵۵۹h = 1;
                if (r6.e(this, eVar) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
