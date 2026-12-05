package p۰۴۲m;

import H.AbstractC۰۱۷۷b;
import H.C۰۱۸۱d;
import H.C۰۱۹۰h0;
import H.C۰۱۹۴j0;
import H.C۰۱۹۸l0;
import H.M0;
import H.X;
import H.Y0;
import R.n;
import R.r;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Y0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m0 f۹۰۷۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۰۷۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۰۷۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۰۷۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۰۷۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C۰۱۹۰h0 f۹۰۷۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۹۰۸۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۰۸۱o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f۹۰۸۲p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C۰۱۹۴j0 f۹۰۸۳q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f۹۰۸۴r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final P f۹۰۸۵s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ g0 f۹۰۸۶t;

    public d0(g0 g0Var, Object obj, r rVar, m0 m0Var) {
        this.f۹۰۸۶t = g0Var;
        this.f۹۰۷۴h = m0Var;
        X x3 = X.f۲۷۲۶m;
        C۰۱۹۸l0 r3 = C۰۱۸۱d.O(obj, x3);
        this.f۹۰۷۵i = r3;
        Object objI = null;
        C۰۱۹۸l0 r4 = C۰۱۸۱d.O(AbstractC۰۶۱۶e.h(0.0f, null, 7), x3);
        this.f۹۰۷۶j = r4;
        this.f۹۰۷۷k = C۰۱۸۱d.O(new Y((InterfaceC۰۶۳۶z) r4.getValue(), m0Var, obj, r3.getValue(), rVar), x3);
        this.f۹۰۷۸l = C۰۱۸۱d.O(Boolean.TRUE, x3);
        this.f۹۰۷۹m = C۰۱۸۱d.M(-1.0f);
        this.f۹۰۸۱o = C۰۱۸۱d.O(obj, x3);
        this.f۹۰۸۲p = rVar;
        long jC = b().c();
        int i3 = AbstractC۰۱۷۷b.f۲۷۳۷b;
        this.f۹۰۸۳q = new C۰۱۹۴j0(jC);
        Float f3 = (Float) t0.f۹۱۸۰a.get(m0Var);
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            r rVar2 = (r) m0Var.f۹۱۴۹a.i(obj);
            int iB = rVar2.b();
            for (int i4 = 0; i4 < iB; i4++) {
                rVar2.e(fFloatValue, i4);
            }
            objI = this.f۹۰۷۴h.f۹۱۵۰b.i(rVar2);
        }
        this.f۹۰۸۵s = AbstractC۰۶۱۶e.h(0.0f, objI, 3);
    }

    public final Y b() {
        return (Y) this.f۹۰۷۷k.getValue();
    }

    public final void c() {
        if (this.f۹۰۷۹m.h() == -1.0f) {
            this.f۹۰۸۴r = true;
            boolean zA = j.a(b().f۹۰۳۲c, b().f۹۰۳۳d);
            C۰۱۹۸l0 r3 = this.f۹۰۸۱o;
            if (zA) {
                r3.setValue(b().f۹۰۳۲c);
            } else {
                r3.setValue(b().b(0L));
                this.f۹۰۸۲p = b().g(0L);
            }
        }
    }

    public final void e(Object obj, boolean z3) {
        C۰۱۹۸l0 r3 = this.f۹۰۷۵i;
        boolean zA = j.a(null, r3.getValue());
        C۰۱۹۴j0 r4 = this.f۹۰۸۳q;
        C۰۱۹۸l0 r5 = this.f۹۰۷۷k;
        if (zA) {
            r5.setValue(new Y(this.f۹۰۸۵s, this.f۹۰۷۴h, obj, obj, this.f۹۰۸۲p.c()));
            this.f۹۰۸۰n = true;
            r4.h(b().c());
            return;
        }
        C۰۱۹۸l0 r6 = this.f۹۰۷۶j;
        InterfaceC۰۶۳۶z r7 = (!z3 || this.f۹۰۸۴r || (((InterfaceC۰۶۳۶z) r6.getValue()) instanceof P)) ? (InterfaceC۰۶۳۶z) r6.getValue() : this.f۹۰۸۵s;
        g0 g0Var = this.f۹۰۸۶t;
        long jMax = 0;
        r5.setValue(new Y(g0Var.e() <= 0 ? r7 : new Q(r7, g0Var.e()), this.f۹۰۷۴h, obj, r3.getValue(), this.f۹۰۸۲p));
        r4.h(b().c());
        this.f۹۰۸۰n = false;
        Boolean bool = Boolean.TRUE;
        C۰۱۹۸l0 r8 = g0Var.f۹۱۱۹h;
        r8.setValue(bool);
        if (g0Var.g()) {
            r rVar = g0Var.f۹۱۲۰i;
            int size = rVar.size();
            for (int i3 = 0; i3 < size; i3++) {
                d0 d0Var = (d0) rVar.get(i3);
                C۰۱۹۴j0 r9 = d0Var.f۹۰۸۳q;
                jMax = Math.max(jMax, ((M0) n.t(r9.f۲۷۶۷i, r9)).f۲۶۶۵c);
                d0Var.c();
            }
            r8.setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2, InterfaceC۰۶۳۶z r4) {
        this.f۹۰۷۵i.setValue(obj2);
        this.f۹۰۷۶j.setValue(r4);
        if (j.a(b().f۹۰۳۳d, obj) && j.a(b().f۹۰۳۲c, obj2)) {
            return;
        }
        e(obj, false);
    }

    public final void g(Object obj, InterfaceC۰۶۳۶z r9) {
        if (this.f۹۰۸۰n && j.a(obj, null)) {
            return;
        }
        C۰۱۹۸l0 r3 = this.f۹۰۷۵i;
        boolean zA = j.a(r3.getValue(), obj);
        C۰۱۹۰h0 r4 = this.f۹۰۷۹m;
        if (zA && r4.h() == -1.0f) {
            return;
        }
        r3.setValue(obj);
        this.f۹۰۷۶j.setValue(r9);
        float fH = r4.h();
        C۰۱۹۸l0 r5 = this.f۹۰۸۱o;
        Object value = fH == -3.0f ? obj : r5.getValue();
        C۰۱۹۸l0 r6 = this.f۹۰۷۸l;
        e(value, !((Boolean) r6.getValue()).booleanValue());
        r6.setValue(Boolean.valueOf(r4.h() == -3.0f));
        if (r4.h() < 0.0f) {
            if (r4.h() == -3.0f) {
            }
            this.f۹۰۸۰n = false;
            r4.i(-1.0f);
        }
        obj = b().b((long) (r4.h() * b().c()));
        r5.setValue(obj);
        this.f۹۰۸۰n = false;
        r4.i(-1.0f);
    }

    @Override // H.Y0
    public final Object getValue() {
        return this.f۹۰۸۱o.getValue();
    }

    public final String toString() {
        return "current value: " + this.f۹۰۸۱o.getValue() + ", target: " + this.f۹۰۷۵i.getValue() + ", spec: " + ((InterfaceC۰۶۳۶z) this.f۹۰۷۶j.getValue());
    }
}
