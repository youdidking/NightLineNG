package E;

import p۰۴۲m.C۰۶۱۵d;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: E.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۸۰g0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۴۱۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۱۴۱۶i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۸۰g0(C۰۶۱۵d r3, c2.d dVar) {
        super(2, dVar);
        this.f۱۴۱۶i = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۰۸۰g0(this.f۱۴۱۶i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۰۸۰g0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۴۱۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            Float f3 = new Float(0.0f);
            this.f۱۴۱۵h = 1;
            if (C۰۶۱۵d.c(this.f۱۴۱۶i, f3, null, null, this, 14) == aVar) {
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
