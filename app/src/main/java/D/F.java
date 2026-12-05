package D;

import B.X;
import G0.C۰۱۷۲l;
import H.C۰۱۹۲i0;
import java.util.ArrayList;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.AbstractC۰۶۳۵y;
import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.l0;
import p۰۴۲m.q0;
import p۰۶۲s0.C۰۷۸۳s;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f۷۲۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f۷۲۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۷۲۹c = AbstractC۰۶۱۶e.a(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f۷۳۰d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f۷۳۱e;

    public F(p۰۴۱l2.a aVar, boolean z3) {
        this.f۷۲۷a = z3;
        this.f۷۲۸b = aVar;
    }

    public void a(p۰۰۷c0.d dVar, float f3, long j3) {
        float fFloatValue = ((Number) ((C۰۶۱۵d) this.f۷۲۹c).d()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = p۰۰۱a0.u.b(fFloatValue, j3);
            if (!this.f۷۲۷a) {
                dVar.r0(jB, f3, (120 & 4) != 0 ? dVar.y() : 0L, 1.0f, (120 & 16) != 0 ? p۰۰۷c0.g.f۷۸۸۶a : null, null, 3);
                return;
            }
            float fD = Z.f.d(dVar.f());
            float fB = Z.f.b(dVar.f());
            C۰۱۷۲l r14 = dVar.a0();
            long jN = r14.n();
            r14.h().f();
            ((C۰۱۷۲l) ((X) r14.f۲۴۴۱b).f۲۳۱h).h().s(0.0f, 0.0f, fD, fB, 1);
            dVar.r0(jB, f3, (120 & 4) != 0 ? dVar.y() : 0L, 1.0f, (120 & 16) != 0 ? p۰۰۷c0.g.f۷۸۸۶a : null, null, 3);
            r14.h().b();
            r14.A(jN);
        }
    }

    public int b() {
        return ((C۰۱۹۲i0) this.f۷۲۸b).h();
    }

    public int c() {
        return ((C۰۱۹۲i0) this.f۷۲۹c).h();
    }

    public void d(p۰۵۵q.j jVar, InterfaceC۰۸۸۲y r10) {
        Object obj;
        float f3;
        boolean z3 = jVar instanceof p۰۵۵q.h;
        ArrayList arrayList = (ArrayList) this.f۷۳۰d;
        if (z3) {
            arrayList.add(jVar);
        } else {
            if (jVar instanceof p۰۵۵q.i) {
                obj = ((p۰۵۵q.i) jVar).f۱۰۰۰۶a;
            } else {
                if (!(jVar instanceof p۰۵۵q.d)) {
                    if (jVar instanceof p۰۵۵q.e) {
                        obj = ((p۰۵۵q.e) jVar).f۹۹۹۹a;
                    } else if (!(jVar instanceof p۰۵۵q.b)) {
                        if (jVar instanceof p۰۵۵q.c) {
                            obj = ((p۰۵۵q.c) jVar).f۹۹۹۸a;
                        } else if (!(jVar instanceof p۰۵۵q.a)) {
                            return;
                        } else {
                            obj = ((p۰۵۵q.a) jVar).f۹۹۹۷a;
                        }
                    }
                }
                arrayList.add(jVar);
            }
            arrayList.remove(obj);
        }
        p۰۵۵q.j jVar2 = (p۰۵۵q.j) Z1.n.m0(arrayList);
        if (p۰۴۵m2.j.a((p۰۵۵q.j) this.f۷۳۱e, jVar2)) {
            return;
        }
        if (jVar2 != null) {
            C۰۰۶۰h r6 = (C۰۰۶۰h) ((p۰۴۱l2.a) this.f۷۲۸b).invoke();
            if (z3) {
                f3 = r6.f۷۶۵c;
            } else if (jVar instanceof p۰۵۵q.d) {
                f3 = r6.f۷۶۴b;
            } else {
                f3 = jVar instanceof p۰۵۵q.b ? r6.f۷۶۳a : 0.0f;
            }
            l0 l0Var = w.f۸۱۱a;
            boolean z4 = jVar2 instanceof p۰۵۵q.h;
            l0 l0Var2 = w.f۸۱۱a;
            if (!z4 && ((jVar2 instanceof p۰۵۵q.d) || (jVar2 instanceof p۰۵۵q.b))) {
                l0Var2 = new l0(45, AbstractC۰۶۳۵y.f۹۱۹۷c, 2);
            }
            AbstractC۰۸۸۳z.r(r10, null, 0, new D(this, f3, l0Var2, null), 3);
        } else {
            p۰۵۵q.j jVar3 = (p۰۵۵q.j) this.f۷۳۱e;
            l0 l0Var3 = w.f۸۱۱a;
            boolean z5 = jVar3 instanceof p۰۵۵q.h;
            l0 l0Var4 = w.f۸۱۱a;
            if (!z5 && !(jVar3 instanceof p۰۵۵q.d) && (jVar3 instanceof p۰۵۵q.b)) {
                l0Var4 = new l0(150, AbstractC۰۶۳۵y.f۹۱۹۷c, 2);
            }
            AbstractC۰۸۸۳z.r(r10, null, 0, new E(this, l0Var4, null), 3);
        }
        this.f۷۳۱e = jVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int e(p۰۸۷z.s sVar, p۰۴۳m0.v vVar, boolean z3) {
        int i3;
        byte b3;
        C۰۱۷۲l r9;
        int i4;
        C۰۷۸۳s r3 = (C۰۷۸۳s) this.f۷۳۱e;
        if (this.f۷۲۷a) {
            return 0;
        }
        try {
            this.f۷۲۷a = true;
            p۰۸۷z.s sVarM = ((q0) this.f۷۳۰d).m(sVar, vVar);
            p۰۳۱j.l lVar = (p۰۳۱j.l) sVarM.f۱۲۳۰۵i;
            int iC = lVar.c();
            while (true) {
                if (i3 >= iC) {
                    b3 = true;
                    break;
                }
                p۰۴۳m0.r rVar = (p۰۴۳m0.r) lVar.d(i3);
                i3 = (rVar.f۹۲۵۴d || rVar.f۹۲۵۸h) ? 0 : i3 + 1;
                b3 = false;
                break;
            }
            int iC2 = lVar.c();
            int i5 = 0;
            while (true) {
                r9 = (C۰۱۷۲l) this.f۷۲۹c;
                if (i5 >= iC2) {
                    break;
                }
                p۰۴۳m0.r rVar2 = (p۰۴۳m0.r) lVar.d(i5);
                if (b3 != false || p۰۴۳m0.p.a(rVar2)) {
                    ((p۰۶۲s0.E) this.f۷۲۸b).w(rVar2.f۹۲۵۳c, (C۰۷۸۳s) this.f۷۳۱e, p۰۴۳m0.p.e(rVar2.f۹۲۵۹i, 1), true);
                    if (!r3.isEmpty()) {
                        r9.a(rVar2.f۹۲۵۱a, r3, p۰۴۳m0.p.a(rVar2));
                        r3.clear();
                    }
                }
                i5++;
            }
            ((p۰۴۳m0.g) r9.f۲۴۴۲c).d();
            boolean zD = r9.d(sVarM, z3);
            int iC3 = lVar.c();
            for (int i6 = 0; i6 < iC3; i6++) {
                p۰۴۳m0.r rVar3 = (p۰۴۳m0.r) lVar.d(i6);
                if ((!Z.c.b(p۰۴۳m0.p.h(rVar3, true), 0L)) && rVar3.b()) {
                    i4 = 2;
                    return (zD ? 1 : 0) | i4;
                }
            }
            i4 = 0;
            return (zD ? 1 : 0) | i4;
        } finally {
            this.f۷۲۷a = false;
        }
    }

    public void f() {
        if (this.f۷۲۷a) {
            return;
        }
        p۰۳۱j.l lVar = (p۰۳۱j.l) ((q0) this.f۷۳۰d).f۹۱۷۰h;
        int i3 = lVar.f۸۵۸۹k;
        Object[] objArr = lVar.f۸۵۸۸j;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            objArr[i5] = null;
        }
        lVar.f۸۵۸۹k = 0;
        lVar.f۸۵۸۶h = false;
        C۰۱۷۲l r3 = (C۰۱۷۲l) this.f۷۲۹c;
        J.d dVar = ((p۰۴۳m0.g) r3.f۲۴۴۲c).f۹۲۳۴a;
        int i6 = dVar.f۴۰۱۵j;
        if (i6 > 0) {
            Object[] objArr2 = dVar.f۴۰۱۳h;
            do {
                ((p۰۴۳m0.f) objArr2[i4]).f();
                i4++;
            } while (i4 < i6);
        }
        ((p۰۴۳m0.g) r3.f۲۴۴۲c).f۹۲۳۴a.h();
    }

    public void g(int i3, int i4) {
        if (i3 < 0.0f) {
            throw new IllegalArgumentException(("Index should be non-negative (" + i3 + ')').toString());
        }
        ((C۰۱۹۲i0) this.f۷۲۸b).i(i3);
        p۰۶۴t.t tVar = (p۰۶۴t.t) this.f۷۳۱e;
        if (i3 != tVar.f۱۰۹۸۱i) {
            tVar.f۱۰۹۸۱i = i3;
            int i5 = (i3 / 30) * 30;
            tVar.f۱۰۹۸۰h.setValue(X.k.P(Math.max(i5 - 100, 0), i5 + 130));
        }
        ((C۰۱۹۲i0) this.f۷۲۹c).i(i4);
    }
}
