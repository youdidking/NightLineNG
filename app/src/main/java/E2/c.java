package E2;

import B2.v;
import B2.x;
import Y1.n;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.w0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC۰۸۶۴f, w0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۸۶۵g f۱۸۸۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۱۸۸۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ d f۱۸۸۲j;

    public c(d dVar, C۰۸۶۵g r3, Object obj) {
        this.f۱۸۸۲j = dVar;
        this.f۱۸۸۰h = r3;
        this.f۱۸۸۱i = obj;
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final boolean a() {
        return this.f۱۸۸۰h.a();
    }

    @Override // p۰۷۸w2.w0
    public final void b(v vVar, int i3) {
        this.f۱۸۸۰h.b(vVar, i3);
    }

    @Override // c2.d
    public final c2.i getContext() {
        return this.f۱۸۸۰h.f۱۱۷۲۸l;
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final x h(Object obj, p۰۴۱l2.c cVar) {
        d dVar = this.f۱۸۸۲j;
        b bVar = new b(dVar, this, 1);
        x xVarH = this.f۱۸۸۰h.h((n) obj, bVar);
        if (xVarH != null) {
            d.f۱۸۸۳h.set(dVar, this.f۱۸۸۱i);
        }
        return xVarH;
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final void n(AbstractC۰۸۷۸u r3) {
        this.f۱۸۸۰h.n(r3);
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final void p(Object obj) {
        this.f۱۸۸۰h.p(obj);
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final boolean q(Throwable th) {
        return this.f۱۸۸۰h.q(th);
    }

    @Override // c2.d
    public final void resumeWith(Object obj) {
        this.f۱۸۸۰h.resumeWith(obj);
    }
}
