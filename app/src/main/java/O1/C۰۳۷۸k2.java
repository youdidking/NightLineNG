package O1;

import I1.C۰۳۱۱u;
import android.content.Context;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۷۸k2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۵۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۵۵۷۲i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۷۸k2(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۵۷۲i = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۷۸k2(this.f۵۵۷۲i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۷۸k2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۵۷۱h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۳۱۱u r4 = C۰۳۱۱u.f۳۹۳۵h;
            this.f۵۵۷۱h = 1;
            if (r4.e(this.f۵۵۷۲i, this) == aVar) {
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
