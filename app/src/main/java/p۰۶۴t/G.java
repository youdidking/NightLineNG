package p۰۶۴t;

import B.C۰۰۰۴a;
import G0.C۰۱۷۲l;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.X;
import H.Z0;
import P.a;
import Q.c;
import Q.j;
import Q.k;
import Q.l;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class G implements j, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f۱۰۹۱۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۹۱۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f۱۰۹۱۸c;

    public G(j jVar, Map map) {
        E e3 = new E(jVar, 0);
        Z0 z3 = l.f۶۱۶۵a;
        this.f۱۰۹۱۶a = new k(map, e3);
        this.f۱۰۹۱۷b = C۰۱۸۱d.O(null, X.f۲۷۲۶m);
        this.f۱۰۹۱۸c = new LinkedHashSet();
    }

    @Override // Q.c
    public final void a(Object obj, a aVar, C۰۲۰۷q r10, int i3) {
        int i4;
        r10.b0(-697180401);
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
            c cVar = (c) this.f۱۰۹۱۷b.getValue();
            if (cVar == null) {
                throw new IllegalArgumentException("null wrappedHolder".toString());
            }
            cVar.a(obj, aVar, r10, i4 & 126);
            boolean zI = r10.i(this) | r10.i(obj);
            Object objP = r10.P();
            if (zI || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new p۰۴۶n.G(this, 8, obj);
                r10.j0(objP);
            }
            C۰۱۸۱d.d(obj, (p۰۴۱l2.c) objP, r10);
        }
        C۰۲۱۵u0 r11 = r10.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new C۰۰۰۴a(this, obj, aVar, i3, 8);
        }
    }

    @Override // Q.c
    public final void b(Object obj) {
        c cVar = (c) this.f۱۰۹۱۷b.getValue();
        if (cVar == null) {
            throw new IllegalArgumentException("null wrappedHolder".toString());
        }
        cVar.b(obj);
    }

    @Override // Q.j
    public final boolean c(Object obj) {
        return this.f۱۰۹۱۶a.c(obj);
    }

    @Override // Q.j
    public final C۰۱۷۲l d(String str, p۰۴۱l2.a aVar) {
        return this.f۱۰۹۱۶a.d(str, aVar);
    }

    @Override // Q.j
    public final Map e() {
        c cVar = (c) this.f۱۰۹۱۷b.getValue();
        if (cVar != null) {
            Iterator it = this.f۱۰۹۱۸c.iterator();
            while (it.hasNext()) {
                cVar.b(it.next());
            }
        }
        return this.f۱۰۹۱۶a.e();
    }

    @Override // Q.j
    public final Object f(String str) {
        return this.f۱۰۹۱۶a.f(str);
    }
}
