package E;

import android.window.BackEvent;
import p۰۴۲m.C۰۶۱۵d;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: E.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۸۳h0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۴۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۱۴۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BackEvent f۱۴۶۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۸۳h0(C۰۶۱۵d r3, BackEvent backEvent, c2.d dVar) {
        super(2, dVar);
        this.f۱۴۶۳i = r3;
        this.f۱۴۶۴j = backEvent;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۰۸۳h0(this.f۱۴۶۳i, this.f۱۴۶۴j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۰۸۳h0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۴۶۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            Float f3 = new Float(F.H.f۱۹۱۱a.a(this.f۱۴۶۴j.getProgress()));
            this.f۱۴۶۲h = 1;
            if (this.f۱۴۶۳i.e(this, f3) == aVar) {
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
