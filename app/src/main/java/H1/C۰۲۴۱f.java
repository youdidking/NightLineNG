package H1;

import p۰۲۲g1.InterfaceC۰۵۶۹i;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: H1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۴۱f extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۱۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۱۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۵۶۹i f۳۱۶۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J1.p f۳۱۶۴k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۴۱f(InterfaceC۰۵۶۹i r3, J1.p pVar, c2.d dVar) {
        super(2, dVar);
        this.f۳۱۶۳j = r3;
        this.f۳۱۶۴k = pVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۲۴۱f r3 = new C۰۲۴۱f(this.f۳۱۶۳j, this.f۳۱۶۴k, dVar);
        r3.f۳۱۶۲i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۴۱f) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۱۶۱h;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                InterfaceC۰۵۶۹i r6 = this.f۳۱۶۳j;
                C۰۲۴۰e r3 = new C۰۲۴۰e(this.f۳۱۶۴k, null);
                this.f۳۱۶۱h = 1;
                obj = r6.b(new p۰۳۷k1.f(r3, null), this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
