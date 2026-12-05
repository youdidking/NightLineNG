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

/* JADX INFO: renamed from: n.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۷h extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۱w f۹۴۳۳h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۷h(C۰۶۶۱w r3, d dVar) {
        super(2, dVar);
        this.f۹۴۳۳h = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۴۷h(this.f۹۴۳۳h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۶۴۷h r3 = (C۰۶۴۷h) create((InterfaceC۰۸۸۲y) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        C۰۶۶۱w r6 = this.f۹۴۳۳h;
        h hVar = r6.f۹۵۲۷H;
        if (hVar != null) {
            p۰۵۵q.i iVar = new p۰۵۵q.i(hVar);
            l lVar = r6.f۹۵۳۳w;
            if (lVar != null) {
                AbstractC۰۸۸۳z.r(r6.w0(), null, 0, new C۰۶۴۱b(lVar, iVar, null), 3);
            }
            r6.f۹۵۲۷H = null;
        }
        return n.f۶۷۷۲a;
    }
}
