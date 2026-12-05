package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class G0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۶۷۹h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(C۰۶۶۶a0 r3, d dVar) {
        super(2, dVar);
        this.f۹۶۷۹h = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new G0(this.f۹۶۷۹h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        G0 g3 = (G0) create((InterfaceC۰۸۸۲y) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        g3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        C۰۶۶۶a0 r3 = this.f۹۶۷۹h;
        r3.f۹۸۲۱j = true;
        r3.f۹۸۲۲k.e(null);
        return n.f۶۷۷۲a;
    }
}
