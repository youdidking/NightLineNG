package androidx.room;

import java.util.concurrent.Callable;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Callable f۷۵۶۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۶۴f f۷۵۶۷i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Callable callable, C۰۸۶۵g r3, c2.d dVar) {
        super(2, dVar);
        this.f۷۵۶۶h = callable;
        this.f۷۵۶۷i = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new g(this.f۷۵۶۶h, (C۰۸۶۵g) this.f۷۵۶۷i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        g gVar = (g) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        gVar.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۸۶۴f r3 = this.f۷۵۶۷i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            r3.resumeWith(this.f۷۵۶۶h.call());
        } catch (Throwable th) {
            r3.resumeWith(Y0.d.s(th));
        }
        return Y1.n.f۶۷۷۲a;
    }
}
