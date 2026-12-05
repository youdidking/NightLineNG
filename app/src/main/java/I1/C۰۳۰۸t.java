package I1;

import android.content.Context;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۰۸t extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۹۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۳۹۲۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۰۸t(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۳۹۲۰i = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۳۰۸t r3 = new C۰۳۰۸t(this.f۳۹۲۰i, dVar);
        r3.f۳۹۱۹h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۰۸t) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            objS = new Integer(C۰۳۱۱u.a(this.f۳۹۲۰i));
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return objS instanceof Y1.i ? new Integer(0) : objS;
    }
}
