package I1;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۸۹m0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۷۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۳۲۴z0 f۳۷۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۳۷۶۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۸۹m0(AbstractC۰۳۲۴z0 r3, String str, c2.d dVar) {
        super(2, dVar);
        this.f۳۷۶۲i = r3;
        this.f۳۷۶۳j = str;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۲۸۹m0(this.f۳۷۶۲i, this.f۳۷۶۳j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۸۹m0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۷۶۱h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۳۷۶۱h = 1;
            if (AbstractC۰۳۲۴z0.c(this.f۳۷۶۲i, this.f۳۷۶۳j, this) == aVar) {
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
