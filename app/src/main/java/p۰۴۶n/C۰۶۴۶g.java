package p۰۴۶n;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۵q.h;
import p۰۵۵q.l;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: n.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۶g extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۱w f۹۴۳۲h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۶g(C۰۶۶۱w r3, d dVar) {
        super(2, dVar);
        this.f۹۴۳۲h = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۴۶g(this.f۹۴۳۲h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۶۴۶g r3 = (C۰۶۴۶g) create((InterfaceC۰۸۸۲y) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        C۰۶۶۱w r7 = this.f۹۴۳۲h;
        if (r7.f۹۵۲۷H == null) {
            h hVar = new h();
            l lVar = r7.f۹۵۳۳w;
            if (lVar != null) {
                AbstractC۰۸۸۳z.r(r7.w0(), null, 0, new C۰۶۴۰a(lVar, hVar, null), 3);
            }
            r7.f۹۵۲۷H = hVar;
        }
        return n.f۶۷۷۲a;
    }
}
