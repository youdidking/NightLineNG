package F;

import E.C0;
import G0.C۰۱۷۲l;
import H.C۰۱۸۱d;
import H.C۰۱۸۵f;
import H.C۰۱۹۰h0;
import H.C۰۱۹۸l0;
import H.P0;
import p۰۴۲m.InterfaceC۰۶۲۳l;
import p۰۴۲m.l0;
import p۰۴۶n.Z;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: F.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۵۵s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۴۱l2.c f۲۰۳۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۴۱l2.a f۲۰۳۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC۰۶۲۳l f۲۰۳۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p۰۴۱l2.c f۲۰۳۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f۲۰۴۰e = new A();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p۰۸۷z.s f۲۰۴۱f = new p۰۸۷z.s(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۰۴۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H.H f۲۰۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۱۹۰h0 f۲۰۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۱۹۰h0 f۲۰۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۰۴۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۰۴۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C۰۱۵۳p f۲۰۴۸m;

    public C۰۱۵۵s(Object obj, C0 c3, A.h hVar, l0 l0Var, p۰۴۱l2.c cVar) {
        this.f۲۰۳۶a = c3;
        this.f۲۰۳۷b = hVar;
        this.f۲۰۳۸c = l0Var;
        this.f۲۰۳۹d = cVar;
        H.X x3 = H.X.f۲۷۲۶m;
        this.f۲۰۴۲g = C۰۱۸۱d.O(obj, x3);
        this.f۲۰۴۳h = C۰۱۸۱d.F(new C۰۱۴۷j(this, 3));
        C۰۱۸۱d.F(new C۰۱۴۷j(this, 2));
        this.f۲۰۴۴i = C۰۱۸۱d.M(Float.NaN);
        C۰۱۷۲l r3 = P0.f۲۶۷۵a;
        new C۰۱۸۵f(0);
        new H.F();
        this.f۲۰۴۵j = C۰۱۸۱d.M(0.0f);
        this.f۲۰۴۶k = C۰۱۸۱d.O(null, x3);
        this.f۲۰۴۷l = C۰۱۸۱d.O(new B(Z1.x.f۶۸۷۸h), x3);
        this.f۲۰۴۸m = new C۰۱۵۳p(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object obj, Z z3, C۰۱۴۱d r9, c2.d dVar) throws Throwable {
        C۰۱۵۰m r3;
        C۰۱۵۵s r7;
        Object objA;
        Object objA2;
        if (dVar instanceof C۰۱۵۰m) {
            r3 = (C۰۱۵۰m) dVar;
            int i3 = r3.f۲۰۲۲k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۲۰۲۲k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۱۵۰m(this, dVar);
            }
        } else {
            r3 = new C۰۱۵۰m(this, dVar);
        }
        Object obj2 = r3.f۲۰۲۰i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۲۰۲۲k;
        if (i4 == 0) {
            Y0.d.T(obj2);
            if (d().f۱۹۰۳a.containsKey(obj)) {
                try {
                    A a3 = this.f۲۰۴۰e;
                    C۰۱۵۲o r4 = new C۰۱۵۲o(this, obj, r9, null);
                    r3.f۲۰۱۹h = this;
                    r3.f۲۰۲۲k = 1;
                    try {
                        a3.getClass();
                        if (AbstractC۰۸۸۳z.e(new z(z3, a3, r4, null), r3) == aVar) {
                            return aVar;
                        }
                        r7 = this;
                        r7.i(null);
                        B bD = r7.d();
                        C۰۱۹۰h0 r10 = r7.f۲۰۴۴i;
                        objA2 = bD.a(r10.h());
                        if (objA2 != null) {
                            r7.h(objA2);
                        }
                    } catch (Throwable th) {
                        th = th;
                        r7 = this;
                        r7.i(null);
                        B bD2 = r7.d();
                        C۰۱۹۰h0 r11 = r7.f۲۰۴۴i;
                        objA = bD2.a(r11.h());
                        if (objA != null) {
                            r7.h(objA);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                h(obj);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r7 = r3.f۲۰۱۹h;
            try {
                Y0.d.T(obj2);
                r7.i(null);
                B bD3 = r7.d();
                C۰۱۹۰h0 r12 = r7.f۲۰۴۴i;
                objA2 = bD3.a(r12.h());
                if (objA2 != null && Math.abs(r12.h() - r7.d().d(objA2)) <= 0.5f && ((Boolean) r7.f۲۰۳۹d.i(objA2)).booleanValue()) {
                    r7.h(objA2);
                }
            } catch (Throwable th3) {
                th = th3;
                r7.i(null);
                B bD4 = r7.d();
                C۰۱۹۰h0 r13 = r7.f۲۰۴۴i;
                objA = bD4.a(r13.h());
                if (objA != null && Math.abs(r13.h() - r7.d().d(objA)) <= 0.5f && ((Boolean) r7.f۲۰۳۹d.i(objA)).booleanValue()) {
                    r7.h(objA);
                }
                throw th;
            }
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Z z3, C۰۱۵۴q r8, c2.d dVar) throws Throwable {
        C۰۱۴۶i r3;
        C۰۱۵۵s r7;
        Object objA;
        Object objA2;
        if (dVar instanceof C۰۱۴۶i) {
            r3 = (C۰۱۴۶i) dVar;
            int i3 = r3.f۲۰۰۹k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۲۰۰۹k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۱۴۶i(this, dVar);
            }
        } else {
            r3 = new C۰۱۴۶i(this, dVar);
        }
        Object obj = r3.f۲۰۰۷i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۲۰۰۹k;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r7 = r3.f۲۰۰۶h;
            try {
                Y0.d.T(obj);
                B bD = r7.d();
                C۰۱۹۰h0 r9 = r7.f۲۰۴۴i;
                objA2 = bD.a(r9.h());
                if (objA2 != null && Math.abs(r9.h() - r7.d().d(objA2)) <= 0.5f && ((Boolean) r7.f۲۰۳۹d.i(objA2)).booleanValue()) {
                    r7.h(objA2);
                }
                return Y1.n.f۶۷۷۲a;
            } catch (Throwable th) {
                th = th;
                B bD2 = r7.d();
                C۰۱۹۰h0 r4 = r7.f۲۰۴۴i;
                objA = bD2.a(r4.h());
                if (objA != null && Math.abs(r4.h() - r7.d().d(objA)) <= 0.5f && ((Boolean) r7.f۲۰۳۹d.i(objA)).booleanValue()) {
                    r7.h(objA);
                }
                throw th;
            }
        }
        Y0.d.T(obj);
        try {
            A a3 = this.f۲۰۴۰e;
            C۰۱۴۹l r5 = new C۰۱۴۹l(r8, this, null);
            r3.f۲۰۰۶h = this;
            r3.f۲۰۰۹k = 1;
            try {
                a3.getClass();
                if (AbstractC۰۸۸۳z.e(new z(z3, a3, r5, null), r3) == aVar) {
                    return aVar;
                }
                r7 = this;
                B bD3 = r7.d();
                C۰۱۹۰h0 r10 = r7.f۲۰۴۴i;
                objA2 = bD3.a(r10.h());
                if (objA2 != null) {
                    r7.h(objA2);
                }
                return Y1.n.f۶۷۷۲a;
            } catch (Throwable th2) {
                th = th2;
                r7 = this;
                B bD4 = r7.d();
                C۰۱۹۰h0 r6 = r7.f۲۰۴۴i;
                objA = bD4.a(r6.h());
                if (objA != null) {
                    r7.h(objA);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Object c(float f3, float f4, Object obj) {
        boolean z3;
        Object objB;
        B bD = d();
        float fD = bD.d(obj);
        float fFloatValue = ((Number) this.f۲۰۳۷b.invoke()).floatValue();
        if (fD == f3 || Float.isNaN(fD)) {
            return obj;
        }
        p۰۴۱l2.c cVar = this.f۲۰۳۶a;
        if (fD < f3) {
            z3 = true;
            if (f4 < fFloatValue) {
                objB = bD.b(f3, true);
                p۰۴۵m2.j.c(objB);
                if (f3 < Math.abs(Math.abs(((Number) cVar.i(Float.valueOf(Math.abs(bD.d(objB) - fD)))).floatValue()) + fD)) {
                    return obj;
                }
                return objB;
            }
            Object objB2 = bD.b(f3, z3);
            p۰۴۵m2.j.c(objB2);
            return objB2;
        }
        float f5 = -fFloatValue;
        z3 = false;
        if (f4 > f5) {
            objB = bD.b(f3, false);
            p۰۴۵m2.j.c(objB);
            float fAbs = Math.abs(fD - Math.abs(((Number) cVar.i(Float.valueOf(Math.abs(fD - bD.d(objB))))).floatValue()));
            if (f3 < 0.0f) {
                if (Math.abs(f3) < fAbs) {
                    return obj;
                }
            } else if (f3 > fAbs) {
                return obj;
            }
            return objB;
        }
        Object objB3 = bD.b(f3, z3);
        p۰۴۵m2.j.c(objB3);
        return objB3;
    }

    public final B d() {
        return (B) this.f۲۰۴۷l.getValue();
    }

    public final float e() {
        return this.f۲۰۴۴i.h();
    }

    public final float f(float f3) {
        float fE = (Float.isNaN(e()) ? 0.0f : e()) + f3;
        float fC = d().c();
        Float fO0 = Z1.n.o0(d().f۱۹۰۳a.values());
        return X.k.r(fE, fC, fO0 != null ? fO0.floatValue() : Float.NaN);
    }

    public final float g() {
        if (!Float.isNaN(e())) {
            return e();
        }
        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
    }

    public final void h(Object obj) {
        this.f۲۰۴۲g.setValue(obj);
    }

    public final void i(Object obj) {
        this.f۲۰۴۶k.setValue(obj);
    }
}
