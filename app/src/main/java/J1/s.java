package J1;

import I1.C۰۲۶۵e0;
import I1.C۰۳۱۷w;
import I1.L;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۲۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۴۲۰۷i;

    public /* synthetic */ s(int i3, p۰۴۱l2.c cVar) {
        this.f۴۲۰۶h = i3;
        this.f۴۲۰۷i = cVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        p۰۴۱l2.c cVar = this.f۴۲۰۷i;
        switch (this.f۴۲۰۶h) {
            case 0:
                String str = (String) obj;
                p۰۴۵m2.j.f(str, "line");
                if (!p۰۷۱u2.g.H(str)) {
                    w wVar = w.f۴۲۱۰a;
                    String strB = w.f۴۲۲۳n.b(w.f۴۲۲۲m.c(p۰۷۱u2.g.d0(str).toString(), new C۰۳۱۷w(13)), "<redacted>");
                    w.g(strB);
                    L.f۳۵۲۶a.b("AETHER", strB);
                    try {
                        cVar.i(strB);
                    } catch (Throwable th) {
                        Y0.d.s(th);
                    }
                    break;
                }
                return nVar;
            case 1:
                K1.f fVar = (K1.f) obj;
                p۰۴۵m2.j.f(fVar, "it");
                cVar.i("fragment:" + fVar.f۴۲۷۰a);
                return nVar;
            case 2:
                K1.f fVar2 = (K1.f) obj;
                p۰۴۵m2.j.f(fVar2, "it");
                cVar.i("bridge:" + fVar2.f۴۲۷۰a);
                return nVar;
            default:
                H1.o oVar = (H1.o) obj;
                p۰۴۵m2.j.f(oVar, "s");
                return H1.o.a(oVar, false, false, null, null, null, null, 0L, 0, 0, 0, null, null, 0L, null, null, null, false, 0, 0L, 0, null, false, 0, null, null, null, false, 0, false, false, 0, null, null, null, false, false, false, 0, 0, false, 0, 0, null, false, false, false, false, null, 0, false, false, false, 0, (C۰۲۶۵e0) cVar.i(oVar.f۳۲۱۶b0), false, false, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, -1, -2097153, 16383);
        }
    }
}
