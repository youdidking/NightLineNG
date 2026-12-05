package E;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: E.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۱۲r0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۶۶۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D1 f۱۶۶۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۱۲r0(D1 d3, c2.d dVar) {
        super(2, dVar);
        this.f۱۶۶۸i = d3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۱۱۲r0(this.f۱۶۶۸i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۱۱۲r0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۶۶۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۱۶۶۷h = 1;
            if (this.f۱۶۶۸i.d(this) == aVar) {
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
