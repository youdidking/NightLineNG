package Q;

import B.C۰۰۰۴a;
import B2.q;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f۶۱۵۵d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f۶۱۵۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f۶۱۵۷b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f۶۱۵۸c;

    static {
        d dVar = d.f۶۱۴۲j;
        e eVar = e.f۶۱۴۵j;
        s sVar = n.f۶۱۶۶a;
        f۶۱۵۵d = new s(dVar, 12, eVar);
    }

    public h(Map map) {
        this.f۶۱۵۶a = map;
    }

    @Override // Q.c
    public final void a(Object obj, P.a aVar, C۰۲۰۷q r10, int i3) {
        int i4;
        r10.b0(-1198538093);
        if ((i3 & 6) == 0) {
            i4 = (r10.i(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r10.i(aVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r10.i(this) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r10.F()) {
            r10.U();
        } else {
            r10.c0(obj);
            Object objP = r10.P();
            Object obj2 = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == obj2) {
                j jVar = this.f۶۱۵۸c;
                if (!(jVar != null ? jVar.c(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objP = new f(this, obj);
                r10.j0(objP);
            }
            f fVar = (f) objP;
            C۰۱۸۱d.a(l.f۶۱۶۵a.a(fVar.f۶۱۵۰c), aVar, r10, (i4 & 112) | 8);
            Y1.n nVar = Y1.n.f۶۷۷۲a;
            boolean zI = r10.i(this) | r10.i(obj) | r10.i(fVar);
            Object objP2 = r10.P();
            if (zI || objP2 == obj2) {
                objP2 = new q(this, obj, fVar, 3);
                r10.j0(objP2);
            }
            C۰۱۸۱d.d(nVar, (p۰۴۱l2.c) objP2, r10);
            r10.w();
        }
        C۰۲۱۵u0 r11 = r10.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new C۰۰۰۴a(this, obj, aVar, i3, 4);
        }
    }

    @Override // Q.c
    public final void b(Object obj) {
        f fVar = (f) this.f۶۱۵۷b.get(obj);
        if (fVar != null) {
            fVar.f۶۱۴۹b = false;
        } else {
            this.f۶۱۵۶a.remove(obj);
        }
    }
}
