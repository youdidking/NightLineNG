package p۰۴۲m;

import B.C۰۰۲۶x;
import B2.e;
import E.f2;
import H.AbstractC۰۱۷۷b;
import H.C۰۱۸۱d;
import H.C۰۱۹۴j0;
import H.C۰۱۹۸l0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.C۰۲۲۴z;
import H.M0;
import H.X;
import R.n;
import R.r;
import p۰۳۸l.C۰۶۱۰o;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f۹۱۱۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f۹۱۱۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۹۱۱۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۱۱۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۱۱۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۱۹۴j0 f۹۱۱۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۱۹۴j0 f۹۱۱۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۱۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f۹۱۲۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f۹۱۲۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۱۲۲k;

    public g0(K k2, g0 g0Var, String str) {
        this.f۹۱۱۲a = k2;
        this.f۹۱۱۳b = g0Var;
        this.f۹۱۱۴c = str;
        Object objC = c();
        X x3 = X.f۲۷۲۶m;
        this.f۹۱۱۵d = C۰۱۸۱d.O(objC, x3);
        this.f۹۱۱۶e = C۰۱۸۱d.O(new c0(c(), c()), x3);
        int i3 = AbstractC۰۱۷۷b.f۲۷۳۷b;
        this.f۹۱۱۷f = new C۰۱۹۴j0(0L);
        this.f۹۱۱۸g = new C۰۱۹۴j0(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f۹۱۱۹h = C۰۱۸۱d.O(bool, x3);
        this.f۹۱۲۰i = new r();
        this.f۹۱۲۱j = new r();
        this.f۹۱۲۲k = C۰۱۸۱d.O(bool, x3);
        C۰۱۸۱d.F(new C۰۶۱۰o(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    public final void a(Object obj, C۰۲۰۷q r11, int i3) {
        int i4;
        Object objP;
        X x3;
        InterfaceC۰۸۸۲y r3;
        boolean zI;
        Object objP2;
        r11.b0(-1493585151);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? r11.g(obj) : r11.i(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r11.g(this) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && r11.F()) {
            r11.U();
        } else {
            if (g()) {
                r11.Z(1823861403);
            } else {
                r11.Z(1822376658);
                l(obj);
                if (j.a(obj, c())) {
                    C۰۱۹۴j0 r4 = this.f۹۱۱۸g;
                    if ((((M0) n.t(r4.f۲۷۶۷i, r4)).f۲۶۶۵c != Long.MIN_VALUE) || ((Boolean) this.f۹۱۱۹h.getValue()).booleanValue()) {
                        r11.Z(1822607949);
                        objP = r11.P();
                        x3 = C۰۱۹۹m.f۲۷۷۱a;
                        if (objP == x3) {
                            C۰۲۲۴z r6 = new C۰۲۲۴z(C۰۱۸۱d.B(r11));
                            r11.j0(r6);
                            objP = r6;
                        }
                        r3 = ((C۰۲۲۴z) objP).f۲۹۰۹h;
                        zI = r11.i(r3) | ((i4 & 112) == 32);
                        objP2 = r11.P();
                        if (zI || objP2 == x3) {
                            objP2 = new C۰۰۲۶x((e) r3, 24, this);
                            r11.j0(objP2);
                        }
                        C۰۱۸۱d.c(r3, this, (c) objP2, r11);
                    } else {
                        r11.Z(1823851483);
                    }
                } else {
                    r11.Z(1822607949);
                    objP = r11.P();
                    x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (objP == x3) {
                        C۰۲۲۴z r7 = new C۰۲۲۴z(C۰۱۸۱d.B(r11));
                        r11.j0(r7);
                        objP = r7;
                    }
                    r3 = ((C۰۲۲۴z) objP).f۲۹۰۹h;
                    zI = r11.i(r3) | ((i4 & 112) == 32);
                    objP2 = r11.P();
                    if (zI) {
                        objP2 = new C۰۰۲۶x((e) r3, 24, this);
                        r11.j0(objP2);
                    } else {
                        objP2 = new C۰۰۲۶x((e) r3, 24, this);
                        r11.j0(objP2);
                    }
                    C۰۱۸۱d.c(r3, this, (c) objP2, r11);
                }
                r11.r(false);
            }
            r11.r(false);
        }
        C۰۲۱۵u0 r12 = r11.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new f2(i3, 4, this, obj);
        }
    }

    public final long b() {
        r rVar = this.f۹۱۲۰i;
        int size = rVar.size();
        long jMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            C۰۱۹۴j0 r6 = ((d0) rVar.get(i3)).f۹۰۸۳q;
            jMax = Math.max(jMax, ((M0) n.t(r6.f۲۷۶۷i, r6)).f۲۶۶۵c);
        }
        r rVar2 = this.f۹۱۲۱j;
        int size2 = rVar2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            jMax = Math.max(jMax, ((g0) rVar2.get(i4)).b());
        }
        return jMax;
    }

    public final Object c() {
        return this.f۹۱۱۲a.f۸۹۶۲b.getValue();
    }

    public final boolean d() {
        r rVar = this.f۹۱۲۰i;
        int size = rVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((d0) rVar.get(i3)).getClass();
        }
        r rVar2 = this.f۹۱۲۱j;
        int size2 = rVar2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            if (((g0) rVar2.get(i4)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        g0 g0Var = this.f۹۱۱۳b;
        if (g0Var != null) {
            return g0Var.e();
        }
        C۰۱۹۴j0 r3 = this.f۹۱۱۷f;
        return ((M0) n.t(r3.f۲۷۶۷i, r3)).f۲۶۶۵c;
    }

    public final b0 f() {
        return (b0) this.f۹۱۱۶e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.f۹۱۲۲k.getValue()).booleanValue();
    }

    public final void h(long j3, boolean z3) {
        C۰۱۹۴j0 r3 = this.f۹۱۱۸g;
        long j4 = ((M0) n.t(r3.f۲۷۶۷i, r3)).f۲۶۶۵c;
        K k2 = this.f۹۱۱۲a;
        if (j4 == Long.MIN_VALUE) {
            r3.h(j3);
            k2.f۸۹۶۱a.setValue(Boolean.TRUE);
        } else if (!((Boolean) k2.f۸۹۶۱a.getValue()).booleanValue()) {
            k2.f۸۹۶۱a.setValue(Boolean.TRUE);
        }
        this.f۹۱۱۹h.setValue(Boolean.FALSE);
        r rVar = this.f۹۱۲۰i;
        int size = rVar.size();
        boolean z4 = true;
        for (int i3 = 0; i3 < size; i3++) {
            d0 d0Var = (d0) rVar.get(i3);
            boolean zBooleanValue = ((Boolean) d0Var.f۹۰۷۸l.getValue()).booleanValue();
            C۰۱۹۸l0 r7 = d0Var.f۹۰۷۸l;
            if (!zBooleanValue) {
                long jC = z3 ? d0Var.b().c() : j3;
                d0Var.f۹۰۸۱o.setValue(d0Var.b().b(jC));
                d0Var.f۹۰۸۲p = d0Var.b().g(jC);
                if (d0Var.b().f(jC)) {
                    r7.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) r7.getValue()).booleanValue()) {
                z4 = false;
            }
        }
        r rVar2 = this.f۹۱۲۱j;
        int size2 = rVar2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            g0 g0Var = (g0) rVar2.get(i4);
            if (!j.a(g0Var.f۹۱۱۵d.getValue(), g0Var.c())) {
                g0Var.h(j3, z3);
            }
            if (!j.a(g0Var.f۹۱۱۵d.getValue(), g0Var.c())) {
                z4 = false;
            }
        }
        if (z4) {
            i();
        }
    }

    public final void i() {
        this.f۹۱۱۸g.h(Long.MIN_VALUE);
        K k2 = this.f۹۱۱۲a;
        if (k2 instanceof K) {
            k2.f۸۹۶۲b.setValue(this.f۹۱۱۵d.getValue());
        }
        if (this.f۹۱۱۳b == null) {
            this.f۹۱۱۷f.h(0L);
        }
        k2.f۸۹۶۱a.setValue(Boolean.FALSE);
        r rVar = this.f۹۱۲۱j;
        int size = rVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((g0) rVar.get(i3)).i();
        }
    }

    public final void j() {
        r rVar = this.f۹۱۲۰i;
        int size = rVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((d0) rVar.get(i3)).f۹۰۷۹m.i(-2.0f);
        }
        r rVar2 = this.f۹۱۲۱j;
        int size2 = rVar2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((g0) rVar2.get(i4)).j();
        }
    }

    public final void k(Object obj, Object obj2) {
        this.f۹۱۱۸g.h(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        K k2 = this.f۹۱۱۲a;
        k2.f۸۹۶۱a.setValue(bool);
        boolean zG = g();
        C۰۱۹۸l0 r3 = this.f۹۱۱۵d;
        if (!zG || !j.a(c(), obj) || !j.a(r3.getValue(), obj2)) {
            if (!j.a(c(), obj) && (k2 instanceof K)) {
                k2.f۸۹۶۲b.setValue(obj);
            }
            r3.setValue(obj2);
            this.f۹۱۲۲k.setValue(Boolean.TRUE);
            this.f۹۱۱۶e.setValue(new c0(obj, obj2));
        }
        r rVar = this.f۹۱۲۱j;
        int size = rVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            g0 g0Var = (g0) rVar.get(i3);
            j.d(g0Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (g0Var.g()) {
                g0Var.k(g0Var.c(), g0Var.f۹۱۱۵d.getValue());
            }
        }
        r rVar2 = this.f۹۱۲۰i;
        int size2 = rVar2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((d0) rVar2.get(i4)).c();
        }
    }

    public final void l(Object obj) {
        C۰۱۹۸l0 r3 = this.f۹۱۱۵d;
        if (j.a(r3.getValue(), obj)) {
            return;
        }
        this.f۹۱۱۶e.setValue(new c0(r3.getValue(), obj));
        if (!j.a(c(), r3.getValue())) {
            this.f۹۱۱۲a.f۸۹۶۲b.setValue(r3.getValue());
        }
        r3.setValue(obj);
        C۰۱۹۴j0 r5 = this.f۹۱۱۸g;
        if (((M0) n.t(r5.f۲۷۶۷i, r5)).f۲۶۶۵c == Long.MIN_VALUE) {
            this.f۹۱۱۹h.setValue(Boolean.TRUE);
        }
        j();
    }

    public final String toString() {
        r rVar = this.f۹۱۲۰i;
        int size = rVar.size();
        String str = "Transition animation values: ";
        for (int i3 = 0; i3 < size; i3++) {
            str = str + ((d0) rVar.get(i3)) + ", ";
        }
        return str;
    }
}
