package p۰۲۱g0;

import B.X;
import E.C0;
import G0.C۰۱۷۲l;
import Z1.w;
import java.util.ArrayList;
import java.util.List;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.E;
import p۰۰۱a0.K;
import p۰۰۱a0.Q;
import p۰۰۱a0.u;
import p۰۰۷c0.d;
import p۰۴۱l2.c;

/* JADX INFO: renamed from: g0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۵۳c extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f۸۱۵۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f۸۱۵۱c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۸۱۵۲d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f۸۱۵۳e = u.f۶۹۸۲g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f۸۱۵۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۸۱۵۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۴۵۳j f۸۱۵۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f۸۱۵۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0 f۸۱۵۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f۸۱۵۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f۸۱۶۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f۸۱۶۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f۸۱۶۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f۸۱۶۳o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f۸۱۶۴p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f۸۱۶۵q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f۸۱۶۶r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f۸۱۶۷s;

    public C۰۵۵۳c() {
        int i3 = G.f۸۱۲۱a;
        this.f۸۱۵۴f = w.f۶۸۷۷h;
        this.f۸۱۵۵g = true;
        this.f۸۱۵۸j = new C0(17, this);
        this.f۸۱۵۹k = "";
        this.f۸۱۶۳o = 1.0f;
        this.f۸۱۶۴p = 1.0f;
        this.f۸۱۶۷s = true;
    }

    @Override // p۰۲۱g0.C
    public final void a(d dVar) {
        if (this.f۸۱۶۷s) {
            float[] fArrA = this.f۸۱۵۰b;
            if (fArrA == null) {
                fArrA = E.a();
                this.f۸۱۵۰b = fArrA;
            } else {
                E.d(fArrA);
            }
            E.h(fArrA, this.f۸۱۶۵q + this.f۸۱۶۱m, this.f۸۱۶۶r + this.f۸۱۶۲n, 0.0f);
            E.e(fArrA, this.f۸۱۶۰l);
            E.f(fArrA, this.f۸۱۶۳o, this.f۸۱۶۴p, 1.0f);
            E.h(fArrA, -this.f۸۱۶۱m, -this.f۸۱۶۲n, 0.0f);
            this.f۸۱۶۷s = false;
        }
        if (this.f۸۱۵۵g) {
            if (!this.f۸۱۵۴f.isEmpty()) {
                C۰۴۵۳j r3 = this.f۸۱۵۶h;
                if (r3 == null) {
                    r3 = K.h();
                    this.f۸۱۵۶h = r3;
                }
                AbstractC۰۵۵۲b.d(this.f۸۱۵۴f, r3);
            }
            this.f۸۱۵۵g = false;
        }
        C۰۱۷۲l r4 = dVar.a0();
        long jN = r4.n();
        r4.h().f();
        try {
            X x3 = (X) r4.f۲۴۴۱b;
            float[] fArr = this.f۸۱۵۰b;
            if (fArr != null) {
                ((C۰۱۷۲l) x3.f۲۳۱h).h().o(fArr);
            }
            C۰۴۵۳j r6 = this.f۸۱۵۶h;
            if ((!this.f۸۱۵۴f.isEmpty()) && r6 != null) {
                ((C۰۱۷۲l) x3.f۲۳۱h).h().q(r6, 1);
            }
            ArrayList arrayList = this.f۸۱۵۱c;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((C) arrayList.get(i3)).a(dVar);
            }
        } finally {
            r4.h().b();
            r4.A(jN);
        }
    }

    @Override // p۰۲۱g0.C
    public final c b() {
        return this.f۸۱۵۷i;
    }

    @Override // p۰۲۱g0.C
    public final void d(C0 c3) {
        this.f۸۱۵۷i = c3;
    }

    public final void e(int i3, C c3) {
        ArrayList arrayList = this.f۸۱۵۱c;
        if (i3 < arrayList.size()) {
            arrayList.set(i3, c3);
        } else {
            arrayList.add(c3);
        }
        g(c3);
        c3.d(this.f۸۱۵۸j);
        c();
    }

    public final void f(long j3) {
        if (this.f۸۱۵۲d && j3 != 16) {
            long j4 = this.f۸۱۵۳e;
            if (j4 == 16) {
                this.f۸۱۵۳e = j3;
                return;
            }
            int i3 = G.f۸۱۲۱a;
            if (u.h(j4) == u.h(j3) && u.g(j4) == u.g(j3) && u.e(j4) == u.e(j3)) {
                return;
            }
            this.f۸۱۵۲d = false;
            this.f۸۱۵۳e = u.f۶۹۸۲g;
        }
    }

    public final void g(C c3) {
        if (!(c3 instanceof C۰۵۵۸h)) {
            if (c3 instanceof C۰۵۵۳c) {
                C۰۵۵۳c r5 = (C۰۵۵۳c) c3;
                if (r5.f۸۱۵۲d && this.f۸۱۵۲d) {
                    f(r5.f۸۱۵۳e);
                    return;
                } else {
                    this.f۸۱۵۲d = false;
                    this.f۸۱۵۳e = u.f۶۹۸۲g;
                    return;
                }
            }
            return;
        }
        C۰۵۵۸h r6 = (C۰۵۵۸h) c3;
        AbstractC۰۴۵۹p r3 = r6.f۸۲۰۴b;
        if (this.f۸۱۵۲d && r3 != null) {
            if (r3 instanceof Q) {
                f(((Q) r3).f۶۹۴۲a);
            } else {
                this.f۸۱۵۲d = false;
                this.f۸۱۵۳e = u.f۶۹۸۲g;
            }
        }
        AbstractC۰۴۵۹p r7 = r6.f۸۲۰۹g;
        if (this.f۸۱۵۲d && r7 != null) {
            if (r7 instanceof Q) {
                f(((Q) r7).f۶۹۴۲a);
            } else {
                this.f۸۱۵۲d = false;
                this.f۸۱۵۳e = u.f۶۹۸۲g;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f۸۱۵۹k);
        ArrayList arrayList = this.f۸۱۵۱c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C c3 = (C) arrayList.get(i3);
            sb.append("\t");
            sb.append(c3.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
