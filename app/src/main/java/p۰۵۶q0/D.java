package p۰۵۶q0;

import A.k;
import E.C۰۱۰۳o;
import H.AbstractC۰۲۱۰s;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۶v;
import H.InterfaceC۰۱۹۵k;
import H.X;
import J.d;
import P.a;
import R.C۰۴۳۳b;
import R.g;
import R.n;
import R.s;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p۰۳۱j.B;
import p۰۳۱j.y;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۶۲s0.E;
import p۰۶۲s0.J;
import p۰۶۲s0.N;
import p۰۶۲s0.t0;
import p۰۶۵t0.r1;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC۰۱۹۵k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E f۱۰۰۱۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AbstractC۰۲۱۰s f۱۰۰۱۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b0 f۱۰۰۲۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۱۰۰۲۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۱۰۰۲۲l;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f۱۰۰۳۱u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f۱۰۰۳۲v;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f۱۰۰۲۳m = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f۱۰۰۲۴n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C۰۷۳۹y f۱۰۰۲۵o = new C۰۷۳۹y(this);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C۰۷۳۷w f۱۰۰۲۶p = new C۰۷۳۷w(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashMap f۱۰۰۲۷q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a0 f۱۰۰۲۸r = new a0();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f۱۰۰۲۹s = new LinkedHashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f۱۰۰۳۰t = new d(new Object[16]);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f۱۰۰۳۳w = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public D(E e3, b0 b0Var) {
        this.f۱۰۰۱۸h = e3;
        this.f۱۰۰۲۰j = b0Var;
    }

    public static C۰۲۱۶v i(C۰۲۱۶v r3, E e3, boolean z3, AbstractC۰۲۱۰s r4, a aVar) {
        if (r3 == null || r3.f۲۸۶۷A) {
            ViewGroup.LayoutParams layoutParams = r1.f۱۱۳۲۸a;
            r3 = new C۰۲۱۶v(r4, new t0(e3));
        }
        if (z3) {
            C۰۲۰۷q r5 = r3.f۲۸۸۶z;
            r5.f۲۸۳۵y = 100;
            r5.f۲۸۳۴x = true;
            r3.l(aVar);
            if (r5.f۲۷۹۹E || r5.f۲۸۳۵y != 100) {
                C۰۱۸۱d.X("Cannot disable reuse from root if it was caused by other groups");
                throw null;
            }
            r5.f۲۸۳۵y = -1;
            r5.f۲۸۳۴x = false;
        } else {
            r3.l(aVar);
        }
        return r3;
    }

    @Override // H.InterfaceC۰۱۹۵k
    public final void a() {
        f(true);
    }

    @Override // H.InterfaceC۰۱۹۵k
    public final void b() {
        f(false);
    }

    @Override // H.InterfaceC۰۱۹۵k
    public final void c() {
        E e3 = this.f۱۰۰۱۸h;
        e3.f۱۰۴۹۰r = true;
        HashMap map = this.f۱۰۰۲۳m;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            C۰۲۱۶v r3 = ((C۰۷۳۶v) it.next()).f۱۰۱۰۱c;
            if (r3 != null) {
                r3.a();
            }
        }
        e3.N();
        e3.f۱۰۴۹۰r = false;
        map.clear();
        this.f۱۰۰۲۴n.clear();
        this.f۱۰۰۳۲v = 0;
        this.f۱۰۰۳۱u = 0;
        this.f۱۰۰۲۷q.clear();
        e();
    }

    public final void d(int i3) {
        boolean z3;
        boolean z4 = false;
        this.f۱۰۰۳۱u = 0;
        int size = (this.f۱۰۰۱۸h.p().size() - this.f۱۰۰۳۲v) - 1;
        if (i3 <= size) {
            this.f۱۰۰۲۸r.clear();
            if (i3 <= size) {
                int i4 = i3;
                while (true) {
                    Object obj = this.f۱۰۰۲۳m.get((E) this.f۱۰۰۱۸h.p().get(i4));
                    j.c(obj);
                    this.f۱۰۰۲۸r.f۱۰۰۶۶h.add(((C۰۷۳۶v) obj).f۱۰۰۹۹a);
                    if (i4 == size) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            this.f۱۰۰۲۰j.l(this.f۱۰۰۲۸r);
            g gVarC = s.c();
            c cVarF = gVarC != null ? gVarC.f() : null;
            g gVarD = s.d(gVarC);
            z3 = false;
            while (size >= i3) {
                try {
                    E e3 = (E) this.f۱۰۰۱۸h.p().get(size);
                    Object obj2 = this.f۱۰۰۲۳m.get(e3);
                    j.c(obj2);
                    C۰۷۳۶v r8 = (C۰۷۳۶v) obj2;
                    Object obj3 = r8.f۱۰۰۹۹a;
                    if (this.f۱۰۰۲۸r.f۱۰۰۶۶h.contains(obj3)) {
                        this.f۱۰۰۳۱u++;
                        if (((Boolean) r8.f۱۰۱۰۴f.getValue()).booleanValue()) {
                            N n3 = e3.f۱۰۴۷۰D;
                            n3.f۱۰۵۸۳r.f۱۰۵۵۳r = 3;
                            J j3 = n3.f۱۰۵۸۴s;
                            if (j3 != null) {
                                j3.f۱۰۵۲۳p = 3;
                            }
                            r8.f۱۰۱۰۴f.setValue(Boolean.FALSE);
                            z3 = true;
                        }
                    } else {
                        E e4 = this.f۱۰۰۱۸h;
                        e4.f۱۰۴۹۰r = true;
                        this.f۱۰۰۲۳m.remove(e3);
                        C۰۲۱۶v r7 = r8.f۱۰۱۰۱c;
                        if (r7 != null) {
                            r7.a();
                        }
                        this.f۱۰۰۱۸h.O(size, 1);
                        e4.f۱۰۴۹۰r = false;
                    }
                    this.f۱۰۰۲۴n.remove(obj3);
                    size--;
                } catch (Throwable th) {
                    s.f(gVarC, gVarD, cVarF);
                    throw th;
                }
            }
            s.f(gVarC, gVarD, cVarF);
        } else {
            z3 = false;
        }
        if (z3) {
            synchronized (n.f۶۳۲۰b) {
                B b3 = ((C۰۴۳۳b) n.f۶۳۲۷i.get()).f۶۲۸۳h;
                if (b3 != null && b3.h()) {
                    z4 = true;
                }
            }
            if (z4) {
                n.a();
            }
        }
        e();
    }

    public final void e() {
        int size = this.f۱۰۰۱۸h.p().size();
        HashMap map = this.f۱۰۰۲۳m;
        if (map.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.f۱۰۰۳۱u) - this.f۱۰۰۳۲v < 0) {
            StringBuilder sbL = k.l(size, "Incorrect state. Total children ", ". Reusable children ");
            sbL.append(this.f۱۰۰۳۱u);
            sbL.append(". Precomposed children ");
            sbL.append(this.f۱۰۰۳۲v);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        HashMap map2 = this.f۱۰۰۲۷q;
        if (map2.size() == this.f۱۰۰۳۲v) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f۱۰۰۳۲v + ". Map size " + map2.size()).toString());
    }

    public final void f(boolean z3) {
        this.f۱۰۰۳۲v = 0;
        this.f۱۰۰۲۷q.clear();
        E e3 = this.f۱۰۰۱۸h;
        int size = e3.p().size();
        if (this.f۱۰۰۳۱u != size) {
            this.f۱۰۰۳۱u = size;
            g gVarC = s.c();
            c cVarF = gVarC != null ? gVarC.f() : null;
            g gVarD = s.d(gVarC);
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    E e4 = (E) e3.p().get(i3);
                    C۰۷۳۶v r7 = (C۰۷۳۶v) this.f۱۰۰۲۳m.get(e4);
                    if (r7 != null && ((Boolean) r7.f۱۰۱۰۴f.getValue()).booleanValue()) {
                        N n3 = e4.f۱۰۴۷۰D;
                        n3.f۱۰۵۸۳r.f۱۰۵۵۳r = 3;
                        J j3 = n3.f۱۰۵۸۴s;
                        if (j3 != null) {
                            j3.f۱۰۵۲۳p = 3;
                        }
                        if (z3) {
                            C۰۲۱۶v r6 = r7.f۱۰۱۰۱c;
                            if (r6 != null) {
                                r6.m();
                            }
                            r7.f۱۰۱۰۴f = C۰۱۸۱d.O(Boolean.FALSE, X.f۲۷۲۶m);
                        } else {
                            r7.f۱۰۱۰۴f.setValue(Boolean.FALSE);
                        }
                        r7.f۱۰۰۹۹a = V.f۱۰۰۵۷a;
                    }
                } catch (Throwable th) {
                    s.f(gVarC, gVarD, cVarF);
                    throw th;
                }
            }
            s.f(gVarC, gVarD, cVarF);
            this.f۱۰۰۲۴n.clear();
        }
        e();
    }

    public final W g(Object obj, e eVar) {
        E e3 = this.f۱۰۰۱۸h;
        if (!e3.D()) {
            return new B();
        }
        e();
        if (!this.f۱۰۰۲۴n.containsKey(obj)) {
            this.f۱۰۰۲۹s.remove(obj);
            HashMap map = this.f۱۰۰۲۷q;
            Object objJ = map.get(obj);
            if (objJ == null) {
                objJ = j(obj);
                if (objJ != null) {
                    int iIndexOf = e3.p().indexOf(objJ);
                    int size = e3.p().size();
                    e3.f۱۰۴۹۰r = true;
                    e3.H(iIndexOf, size, 1);
                    e3.f۱۰۴۹۰r = false;
                    this.f۱۰۰۳۲v++;
                } else {
                    int size2 = e3.p().size();
                    E e4 = new E(2, 0, true);
                    e3.f۱۰۴۹۰r = true;
                    e3.x(size2, e4);
                    e3.f۱۰۴۹۰r = false;
                    this.f۱۰۰۳۲v++;
                    objJ = e4;
                }
                map.put(obj, objJ);
            }
            h((E) objJ, obj, eVar);
        }
        return new C(this, obj);
    }

    public final void h(E e3, Object obj, e eVar) {
        boolean z3;
        HashMap map = this.f۱۰۰۲۳m;
        Object obj2 = map.get(e3);
        Object obj3 = obj2;
        if (obj2 == null) {
            a aVar = AbstractC۰۷۲۵j.f۱۰۰۸۳a;
            C۰۷۳۶v r3 = new C۰۷۳۶v();
            r3.f۱۰۰۹۹a = obj;
            r3.f۱۰۱۰۰b = aVar;
            r3.f۱۰۱۰۱c = null;
            r3.f۱۰۱۰۴f = C۰۱۸۱d.O(Boolean.TRUE, X.f۲۷۲۶m);
            map.put(e3, r3);
            obj3 = r3;
        }
        C۰۷۳۶v r4 = (C۰۷۳۶v) obj3;
        C۰۲۱۶v r13 = r4.f۱۰۱۰۱c;
        if (r13 != null) {
            synchronized (r13.f۲۸۷۱k) {
                z3 = ((y) r13.f۲۸۸۱u.f۲۳۱h).f۸۶۵۲e > 0;
            }
        } else {
            z3 = true;
        }
        if (r4.f۱۰۱۰۰b != eVar || z3 || r4.f۱۰۱۰۲d) {
            r4.f۱۰۱۰۰b = eVar;
            g gVarC = s.c();
            c cVarF = gVarC != null ? gVarC.f() : null;
            g gVarD = s.d(gVarC);
            try {
                E e4 = this.f۱۰۰۱۸h;
                e4.f۱۰۴۹۰r = true;
                e eVar2 = r4.f۱۰۱۰۰b;
                C۰۲۱۶v r6 = r4.f۱۰۱۰۱c;
                AbstractC۰۲۱۰s r7 = this.f۱۰۰۱۹i;
                if (r7 == null) {
                    throw new IllegalStateException("parent composition reference not set".toString());
                }
                r4.f۱۰۱۰۱c = i(r6, e3, r4.f۱۰۱۰۳e, r7, new a(-1750409193, new C۰۱۰۳o(r4, 8, eVar2), true));
                r4.f۱۰۱۰۳e = false;
                e4.f۱۰۴۹۰r = false;
                s.f(gVarC, gVarD, cVarF);
                r4.f۱۰۱۰۲d = false;
            } catch (Throwable th) {
                s.f(gVarC, gVarD, cVarF);
                throw th;
            }
        }
    }

    public final E j(Object obj) {
        HashMap map;
        int i3;
        if (this.f۱۰۰۳۱u == 0) {
            return null;
        }
        E e3 = this.f۱۰۰۱۸h;
        int size = e3.p().size() - this.f۱۰۰۳۲v;
        int i4 = size - this.f۱۰۰۳۱u;
        int i5 = size - 1;
        int i6 = i5;
        while (true) {
            map = this.f۱۰۰۲۳m;
            if (i6 < i4) {
                i3 = -1;
                break;
            }
            Object obj2 = map.get((E) e3.p().get(i6));
            j.c(obj2);
            if (j.a(((C۰۷۳۶v) obj2).f۱۰۰۹۹a, obj)) {
                i3 = i6;
                break;
            }
            i6--;
        }
        if (i3 == -1) {
            while (true) {
                if (i5 < i4) {
                    i6 = i5;
                    break;
                }
                Object obj3 = map.get((E) e3.p().get(i5));
                j.c(obj3);
                C۰۷۳۶v r5 = (C۰۷۳۶v) obj3;
                Object obj4 = r5.f۱۰۰۹۹a;
                if (obj4 == V.f۱۰۰۵۷a || this.f۱۰۰۲۰j.f(obj, obj4)) {
                    r5.f۱۰۰۹۹a = obj;
                    i6 = i5;
                    i3 = i6;
                    break;
                }
                i5--;
            }
        }
        if (i3 == -1) {
            return null;
        }
        if (i6 != i4) {
            e3.f۱۰۴۹۰r = true;
            e3.H(i6, i4, 1);
            e3.f۱۰۴۹۰r = false;
        }
        this.f۱۰۰۳۱u--;
        E e4 = (E) e3.p().get(i4);
        Object obj5 = map.get(e4);
        j.c(obj5);
        C۰۷۳۶v r12 = (C۰۷۳۶v) obj5;
        r12.f۱۰۱۰۴f = C۰۱۸۱d.O(Boolean.TRUE, X.f۲۷۲۶m);
        r12.f۱۰۱۰۳e = true;
        r12.f۱۰۱۰۲d = true;
        return e4;
    }
}
