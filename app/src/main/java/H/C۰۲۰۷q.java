package H;

import I.C۰۲۴۴a;
import I.C۰۲۴۵b;
import I.C۰۲۴۶c;
import I.C۰۲۴۸e;
import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: H.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۰۷q {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f۲۷۹۶A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f۲۷۹۷B;
    public final C۰۲۰۵p C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final X0 f۲۷۹۸D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f۲۷۹۹E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public G0 f۲۸۰۰F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public H0 f۲۸۰۱G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public J0 f۲۸۰۲H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f۲۸۰۳I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public InterfaceC۰۲۰۶p0 f۲۸۰۴J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C۰۲۴۴a f۲۸۰۵K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C۰۲۴۵b f۲۸۰۶L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C۰۱۷۹c f۲۸۰۷M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C۰۲۴۶c f۲۸۰۸N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f۲۸۰۹O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f۲۸۱۰P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC۰۱۸۳e f۲۸۱۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC۰۲۱۰s f۲۸۱۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H0 f۲۸۱۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f۲۸۱۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۲۴۴a f۲۸۱۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۲۴۴a f۲۸۱۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۲۱۶v f۲۸۱۷g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C۰۲۰۴o0 f۲۸۱۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۲۸۲۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۸۲۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۲۸۲۲l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f۲۸۲۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p۰۳۱j.o f۲۸۲۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۲۸۲۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۲۸۲۷q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public B.X f۲۸۳۱u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۲۸۳۲v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۲۸۳۴x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f۲۸۳۶z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X0 f۲۸۱۸h = new X0(0, false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final P f۲۸۲۳m = new P();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f۲۸۲۸r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final P f۲۸۲۹s = new P();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC۰۲۰۶p0 f۲۸۳۰t = P.e.f۶۱۲۵k;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final P f۲۸۳۳w = new P();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f۲۸۳۵y = -1;

    public C۰۲۰۷q(p۰۶۲s0.t0 t0Var, AbstractC۰۲۱۰s r3, H0 h1, p۰۳۱j.A a3, C۰۲۴۴a r6, C۰۲۴۴a r7, C۰۲۱۶v r8) {
        this.f۲۸۱۱a = t0Var;
        this.f۲۸۱۲b = r3;
        this.f۲۸۱۳c = h1;
        this.f۲۸۱۴d = a3;
        this.f۲۸۱۵e = r6;
        this.f۲۸۱۶f = r7;
        this.f۲۸۱۷g = r8;
        this.f۲۷۹۷B = r3.e() || r3.c();
        this.C = new C۰۲۰۵p(0, this);
        this.f۲۷۹۸D = new X0(0, false);
        G0 g0G = h1.g();
        g0G.c();
        this.f۲۸۰۰F = g0G;
        H0 h3 = new H0();
        if (r3.e()) {
            h3.c();
        }
        if (r3.c()) {
            h3.f۲۶۳۰q = new p۰۳۱j.q();
        }
        this.f۲۸۰۱G = h3;
        J0 j0I = h3.i();
        j0I.e(true);
        this.f۲۸۰۲H = j0I;
        this.f۲۸۰۶L = new C۰۲۴۵b(this, r6);
        G0 g0G2 = this.f۲۸۰۱G.g();
        try {
            C۰۱۷۹c r4 = g0G2.a(0);
            g0G2.c();
            this.f۲۸۰۷M = r4;
            this.f۲۸۰۸N = new C۰۲۴۶c();
        } catch (Throwable th) {
            g0G2.c();
            throw th;
        }
    }

    public static final int R(C۰۲۰۷q r11, int i3, boolean z3, int i4) {
        G0 g3 = r11.f۲۸۰۰F;
        int[] iArr = g3.f۲۶۰۵b;
        int i5 = i3 * 5;
        if ((iArr[i5 + 1] & 134217728) != 0) {
            int i6 = iArr[i5];
            Object objJ = g3.j(iArr, i3);
            if (i6 == 206 && p۰۴۵m2.j.a(objJ, C۰۱۸۱d.f۲۷۴۴e)) {
                Object objG = g3.g(i3, 0);
                C۰۲۰۱n r13 = objG instanceof C۰۲۰۱n ? (C۰۲۰۱n) objG : null;
                if (r13 != null) {
                    for (C۰۲۰۷q r14 : r13.f۲۷۷۷h.f۲۷۸۵e) {
                        C۰۲۴۵b r3 = r14.f۲۸۰۶L;
                        H0 h1 = r14.f۲۸۱۳c;
                        if (h1.f۲۶۲۲i > 0 && C۰۱۸۱d.h(h1.f۲۶۲۱h, 0)) {
                            C۰۲۴۴a r4 = new C۰۲۴۴a();
                            r14.f۲۸۰۵K = r4;
                            G0 g0G = h1.g();
                            try {
                                r14.f۲۸۰۰F = g0G;
                                C۰۲۴۴a r5 = r3.f۳۳۵۶b;
                                try {
                                    r3.f۳۳۵۶b = r4;
                                    r14.Q(0);
                                    r3.f();
                                    if (r3.f۳۳۵۷c) {
                                        C۰۲۴۴a r6 = r3.f۳۳۵۶b;
                                        r6.getClass();
                                        r6.f۳۳۵۴j.I0(I.A.f۳۳۳۸c);
                                        if (r3.f۳۳۵۷c) {
                                            r3.h(false);
                                            r3.h(false);
                                            C۰۲۴۴a r7 = r3.f۳۳۵۶b;
                                            r7.getClass();
                                            r7.f۳۳۵۴j.I0(I.m.f۳۳۷۸c);
                                            r3.f۳۳۵۷c = false;
                                        }
                                    }
                                    r3.f۳۳۵۶b = r5;
                                    g0G.c();
                                } catch (Throwable th) {
                                    r3.f۳۳۵۶b = r5;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                g0G.c();
                                throw th2;
                            }
                        }
                        r11.f۲۸۱۲b.m(r14.f۲۸۱۷g);
                    }
                }
            } else if (C۰۱۸۱d.m(iArr, i3)) {
                return 1;
            }
        } else {
            if (C۰۱۸۱d.h(iArr, i3)) {
                int i7 = iArr[i5 + 3] + i3;
                int iR = 0;
                for (int i8 = i3 + 1; i8 < i7; i8 += iArr[(i8 * 5) + 3]) {
                    boolean zM = C۰۱۸۱d.m(iArr, i8);
                    C۰۲۴۵b r8 = r11.f۲۸۰۶L;
                    if (zM) {
                        r8.g();
                        Object objI = g3.i(i8);
                        r8.g();
                        r8.f۳۳۶۲h.f۲۷۲۸h.add(objI);
                    }
                    iR += R(r11, i8, zM || z3, zM ? 0 : i4 + iR);
                    if (zM) {
                        r8.g();
                        r8.e();
                    }
                }
                if (C۰۱۸۱d.m(iArr, i3)) {
                    return 1;
                }
                return iR;
            }
            if (C۰۱۸۱d.m(iArr, i3)) {
                return 1;
            }
        }
        return C۰۱۸۱d.o(iArr, i3);
    }

    public static final void b(C۰۲۰۷q r7, InterfaceC۰۲۰۶p0 r8, Object obj) {
        r7.V(126665345, 0, null, null);
        r7.H();
        r7.k0(obj);
        int i3 = r7.f۲۸۱۰P;
        try {
            r7.f۲۸۱۰P = 126665345;
            if (r7.f۲۸۰۹O) {
                J0.u(r7.f۲۸۰۲H);
            }
            boolean z3 = (r7.f۲۸۰۹O || p۰۴۵m2.j.a(r7.f۲۸۰۰F.e(), r8)) ? false : true;
            if (z3) {
                r7.N(r8);
            }
            r7.V(202, 0, C۰۱۸۱d.f۲۷۴۲c, r8);
            r7.f۲۸۰۴J = null;
            boolean z4 = r7.f۲۸۳۲v;
            r7.f۲۸۳۲v = z3;
            C۰۱۸۱d.K(r7, new P.a(316014703, new A2.y(5, obj), true));
            r7.f۲۸۳۲v = z4;
        } finally {
            r7.r(false);
            r7.f۲۸۰۴J = null;
            r7.f۲۸۱۰P = i3;
            r7.r(false);
        }
    }

    public final InterfaceC۰۱۸۳e A() {
        return this.f۲۸۱۱a;
    }

    public final InterfaceC۰۲۰۶p0 B() {
        return n();
    }

    public final C۰۲۱۵u0 C() {
        if (this.f۲۸۳۶z == 0) {
            X0 x3 = this.f۲۷۹۸D;
            if (!x3.f۲۷۲۸h.isEmpty()) {
                ArrayList arrayList = x3.f۲۷۲۸h;
                return (C۰۲۱۵u0) arrayList.get(arrayList.size() - 1);
            }
        }
        return null;
    }

    public final boolean D() {
        C۰۲۱۵u0 r3;
        return (F() && !this.f۲۸۳۲v && ((r3 = C()) == null || (r3.f۲۸۶۰a & 4) == 0)) ? false : true;
    }

    public final boolean E() {
        return this.f۲۸۰۹O;
    }

    public final boolean F() {
        C۰۲۱۵u0 r3;
        return (this.f۲۸۰۹O || this.f۲۸۳۴x || this.f۲۸۳۲v || (r3 = C()) == null || (r3.f۲۸۶۰a & 8) != 0) ? false : true;
    }

    public final void G(ArrayList arrayList) {
        C۰۲۴۴a r3 = this.f۲۸۱۶f;
        C۰۲۴۵b r4 = this.f۲۸۰۶L;
        C۰۲۴۴a r5 = r4.f۳۳۵۶b;
        try {
            r4.f۳۳۵۶b = r3;
            r3.getClass();
            r3.f۳۳۵۴j.I0(I.y.f۳۳۹۴c);
            if (arrayList.size() > 0) {
                Y1.g gVar = (Y1.g) arrayList.get(0);
                AbstractC۰۱۷۸b0 r6 = (AbstractC۰۱۷۸b0) gVar.f۶۷۶۱h;
                r6.getClass();
                r6.getClass();
                throw null;
            }
            C۰۲۴۴a r7 = r4.f۳۳۵۶b;
            r7.getClass();
            r7.f۳۳۵۴j.I0(I.n.f۳۳۷۹c);
            r4.f۳۳۶۰f = 0;
            r4.f۳۳۵۶b = r5;
        } catch (Throwable th) {
            r4.f۳۳۵۶b = r5;
            throw th;
        }
    }

    public final Object H() {
        boolean z3 = this.f۲۸۰۹O;
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (z3) {
            n0();
            return x3;
        }
        Object objH = this.f۲۸۰۰F.h();
        return (!this.f۲۸۳۴x || (objH instanceof C۰۲۰۱n)) ? objH : x3;
    }

    public final int I(int i3) {
        int iP = C۰۱۸۱d.p(this.f۲۸۰۰F.f۲۶۰۵b, i3) + 1;
        int i4 = 0;
        while (iP < i3) {
            if (!C۰۱۸۱d.l(this.f۲۸۰۰F.f۲۶۰۵b, iP)) {
                i4++;
            }
            iP += C۰۱۸۱d.j(this.f۲۸۰۰F.f۲۶۰۵b, iP);
        }
        return i4;
    }

    public final boolean J(B.X x3) {
        C۰۲۴۴a r3 = this.f۲۸۱۵e;
        if (!r3.f۳۳۵۴j.F0()) {
            C۰۱۸۱d.y("Expected applyChanges() to have been called");
            throw null;
        }
        if (((p۰۳۱j.y) x3.f۲۳۱h).f۸۶۵۲e <= 0 && !(!this.f۲۸۲۸r.isEmpty())) {
            return false;
        }
        p(x3, null);
        return r3.f۳۳۵۴j.G0();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:18:0x0038, B:21:0x0040, B:23:0x0048, B:25:0x004e, B:26:0x0052, B:27:0x0053, B:29:0x0059, B:22:0x0044), top: B:34:0x0005, inners: #1 }] */
    public final Object K(C۰۲۱۶v r9, C۰۲۱۶v r10, Integer num, List list, p۰۴۱l2.a aVar) {
        Object objInvoke;
        boolean z3 = this.f۲۷۹۹E;
        int i3 = this.f۲۸۲۰j;
        try {
            this.f۲۷۹۹E = true;
            this.f۲۸۲۰j = 0;
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                Y1.g gVar = (Y1.g) list.get(i4);
                C۰۲۱۵u0 r7 = (C۰۲۱۵u0) gVar.f۶۷۶۱h;
                Object obj = gVar.f۶۷۶۲i;
                if (obj != null) {
                    f0(r7, obj);
                } else {
                    f0(r7, null);
                }
            }
            if (r9 == null) {
                objInvoke = aVar.invoke();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (r10 == null || r10.equals(r9) || iIntValue < 0) {
                    objInvoke = aVar.invoke();
                } else {
                    r9.f۲۸۸۳w = r10;
                    r9.f۲۸۸۴x = iIntValue;
                    try {
                        objInvoke = aVar.invoke();
                        r9.f۲۸۸۳w = null;
                        r9.f۲۸۸۴x = 0;
                    } catch (Throwable th) {
                        r9.f۲۸۸۳w = null;
                        r9.f۲۸۸۴x = 0;
                        throw th;
                    }
                }
                if (objInvoke == null) {
                    objInvoke = aVar.invoke();
                }
            }
            this.f۲۷۹۹E = z3;
            this.f۲۸۲۰j = i3;
            return objInvoke;
        } catch (Throwable th2) {
            this.f۲۷۹۹E = z3;
            this.f۲۸۲۰j = i3;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:70:0x0165
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void L() {
        /*
            Method dump skipped, instruction units count: 781
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H.C۰۲۰۷q.L():void");
    }

    public final void M() {
        Q(this.f۲۸۰۰F.f۲۶۱۰g);
        C۰۲۴۵b r3 = this.f۲۸۰۶L;
        r3.h(false);
        C۰۲۰۷q r4 = r3.f۳۳۵۵a;
        G0 g3 = r4.f۲۸۰۰F;
        if (g3.f۲۶۰۶c > 0) {
            int i3 = g3.f۲۶۱۲i;
            P p3 = r3.f۳۳۵۸d;
            int i4 = p3.f۲۶۷۴b;
            if ((i4 > 0 ? p3.f۲۶۷۳a[i4 - 1] : -2) != i3) {
                if (!r3.f۳۳۵۷c && r3.f۳۳۵۹e) {
                    r3.h(false);
                    C۰۲۴۴a r6 = r3.f۳۳۵۶b;
                    r6.getClass();
                    r6.f۳۳۵۴j.I0(I.p.f۳۳۸۱c);
                    r3.f۳۳۵۷c = true;
                }
                if (i3 > 0) {
                    C۰۱۷۹c r5 = g3.a(i3);
                    p3.b(i3);
                    r3.h(false);
                    C۰۲۴۴a r7 = r3.f۳۳۵۶b;
                    r7.getClass();
                    I.o oVar = I.o.f۳۳۸۰c;
                    I.H h3 = r7.f۳۳۵۴j;
                    h3.J0(oVar);
                    p۰۰۰a.a.i0(h3, 0, r5);
                    int i5 = h3.f۳۳۵۲p;
                    int i6 = oVar.f۳۳۴۴a;
                    int iC0 = I.H.C0(h3, i6);
                    int i7 = oVar.f۳۳۴۵b;
                    if (i5 != iC0 || h3.f۳۳۵۳q != I.H.C0(h3, i7)) {
                        StringBuilder sb = new StringBuilder();
                        int i8 = 0;
                        for (int i9 = 0; i9 < i6; i9++) {
                            if (((1 << i9) & h3.f۳۳۵۲p) != 0) {
                                if (i8 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(oVar.b(i9));
                                i8++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
                        int i10 = 0;
                        for (int i11 = 0; i11 < i7; i11++) {
                            if (((1 << i11) & h3.f۳۳۵۳q) != 0) {
                                if (i8 > 0) {
                                    sbM.append(", ");
                                }
                                sbM.append(oVar.c(i11));
                                i10++;
                            }
                        }
                        String string2 = sbM.toString();
                        p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                        sb2.append(oVar);
                        sb2.append(". Not all arguments were provided. Missing ");
                        A.k.r(sb2, i8, " int arguments (", string, ") and ");
                        A.k.u(sb2, i10, " object arguments (", string2, ").");
                        throw null;
                    }
                    r3.f۳۳۵۷c = true;
                }
            }
        }
        C۰۲۴۴a r8 = r3.f۳۳۵۶b;
        r8.getClass();
        r8.f۳۳۵۴j.I0(I.w.f۳۳۹۲c);
        int i12 = r3.f۳۳۶۰f;
        G0 g4 = r4.f۲۸۰۰F;
        r3.f۳۳۶۰f = C۰۱۸۱d.j(g4.f۲۶۰۵b, g4.f۲۶۱۰g) + i12;
    }

    public final void N(InterfaceC۰۲۰۶p0 r3) {
        B.X x3 = this.f۲۸۳۱u;
        if (x3 == null) {
            x3 = new B.X(10);
            this.f۲۸۳۱u = x3;
        }
        ((SparseArray) x3.f۲۳۱h).put(this.f۲۸۰۰F.f۲۶۱۰g, r3);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public final void O(int i3, int i4, int i5) {
        G0 g3 = this.f۲۸۰۰F;
        if (i3 == i4) {
            i5 = i3;
        } else if (i3 != i5 && i4 != i5) {
            if (C۰۱۸۱d.p(g3.f۲۶۰۵b, i3) == i4) {
                i5 = i4;
            } else {
                int[] iArr = g3.f۲۶۰۵b;
                if (C۰۱۸۱d.p(iArr, i4) == i3) {
                    i5 = i3;
                } else {
                    int i6 = iArr[(i3 * 5) + 2];
                    if (i6 == iArr[(i4 * 5) + 2]) {
                        i5 = i6;
                    } else {
                        int iP = i3;
                        int i7 = 0;
                        while (iP > 0 && iP != i5) {
                            iP = C۰۱۸۱d.p(iArr, iP);
                            i7++;
                        }
                        int iP2 = i4;
                        int i8 = 0;
                        while (iP2 > 0 && iP2 != i5) {
                            iP2 = C۰۱۸۱d.p(iArr, iP2);
                            i8++;
                        }
                        int i9 = i7 - i8;
                        int i10 = i3;
                        for (int i11 = 0; i11 < i9; i11++) {
                            i10 = iArr[(i10 * 5) + 2];
                        }
                        int i12 = i8 - i7;
                        int i13 = i4;
                        for (int i14 = 0; i14 < i12; i14++) {
                            i13 = iArr[(i13 * 5) + 2];
                        }
                        i5 = i10;
                        for (int i15 = i13; i5 != i15; i15 = iArr[(i15 * 5) + 2]) {
                            i5 = iArr[(i5 * 5) + 2];
                        }
                    }
                }
            }
        }
        while (i3 > 0 && i3 != i5) {
            if (C۰۱۸۱d.m(g3.f۲۶۰۵b, i3)) {
                this.f۲۸۰۶L.e();
            }
            i3 = C۰۱۸۱d.p(g3.f۲۶۰۵b, i3);
        }
        q(i4, i5);
    }

    public final Object P() {
        boolean z3 = this.f۲۸۰۹O;
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (z3) {
            n0();
            return x3;
        }
        Object objH = this.f۲۸۰۰F.h();
        if (!this.f۲۸۳۴x || (objH instanceof C۰۲۰۱n)) {
            return objH instanceof D0 ? ((D0) objH).f۲۵۸۶a : objH;
        }
        return x3;
    }

    public final void Q(int i3) {
        R(this, i3, false, 0);
        this.f۲۸۰۶L.g();
    }

    public final void S() {
        int iRotateLeft;
        int iOrdinal;
        int i3;
        int iHashCode;
        if (this.f۲۸۲۸r.isEmpty()) {
            this.f۲۸۲۱k = this.f۲۸۰۰F.l() + this.f۲۸۲۱k;
            return;
        }
        G0 g3 = this.f۲۸۰۰F;
        int iF = g3.f();
        int i4 = g3.f۲۶۱۰g;
        int i5 = g3.f۲۶۱۱h;
        int[] iArr = g3.f۲۶۰۵b;
        Object objJ = i4 < i5 ? g3.j(iArr, i4) : null;
        Object objE = g3.e();
        int i6 = this.f۲۸۲۲l;
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (objJ == null) {
            iRotateLeft = Integer.rotateLeft((objE == null || iF != 207 || objE.equals(x3)) ? Integer.rotateLeft(this.f۲۸۱۰P, 3) ^ iF : objE.hashCode() ^ Integer.rotateLeft(this.f۲۸۱۰P, 3), 3) ^ i6;
        } else {
            iRotateLeft = Integer.rotateLeft((objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateLeft(this.f۲۸۱۰P, 3), 3);
        }
        this.f۲۸۱۰P = iRotateLeft;
        Y(null, C۰۱۸۱d.m(iArr, g3.f۲۶۱۰g));
        L();
        g3.d();
        if (objJ == null) {
            if (objE == null || iF != 207 || objE.equals(x3)) {
                iHashCode = Integer.rotateRight(this.f۲۸۱۰P ^ i6, 3) ^ Integer.hashCode(iF);
            } else {
                iOrdinal = objE.hashCode();
                i3 = this.f۲۸۱۰P ^ i6;
            }
            this.f۲۸۱۰P = Integer.rotateRight(iHashCode, 3);
        }
        iOrdinal = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
        i3 = this.f۲۸۱۰P;
        iHashCode = Integer.hashCode(iOrdinal) ^ Integer.rotateRight(i3, 3);
        this.f۲۸۱۰P = Integer.rotateRight(iHashCode, 3);
    }

    public final void T() {
        G0 g3 = this.f۲۸۰۰F;
        int i3 = g3.f۲۶۱۲i;
        this.f۲۸۲۱k = i3 >= 0 ? C۰۱۸۱d.o(g3.f۲۶۰۵b, i3) : 0;
        this.f۲۸۰۰F.m();
    }

    public final void U() {
        if (this.f۲۸۲۱k != 0) {
            C۰۱۸۱d.y("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C۰۲۱۵u0 r3 = C();
        if (r3 != null) {
            r3.f۲۸۶۰a |= 16;
        }
        if (this.f۲۸۲۸r.isEmpty()) {
            T();
        } else {
            L();
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01fe A[LOOP:1: B:107:0x01b9->B:122:0x01fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:240:0x0272 A[EDGE_INSN: B:240:0x0272->B:151:0x0272 BREAK  A[LOOP:1: B:107:0x01b9->B:122:0x01fe], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x010d  */
    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    public final void V(int i3, int i4, Object obj, Object obj2) {
        C۰۲۰۴o0 r11;
        Object objRemove;
        int i5;
        int i6;
        int i7;
        G0 g3;
        ArrayList arrayList;
        int i8;
        int[] iArr;
        int iO;
        C۰۲۰۷q r3 = this;
        Object obj3 = obj;
        n0();
        int i9 = r3.f۲۸۲۲l;
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        r3.f۲۸۱۰P = obj3 == null ? i9 ^ Integer.rotateLeft((obj2 == null || i3 != 207 || obj2.equals(x3)) ? Integer.rotateLeft(r3.f۲۸۱۰P, 3) ^ i3 : obj2.hashCode() ^ Integer.rotateLeft(r3.f۲۸۱۰P, 3), 3) : Integer.rotateLeft((obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(r3.f۲۸۱۰P, 3), 3);
        if (obj3 == null) {
            r3.f۲۸۲۲l++;
        }
        boolean z3 = i4 != 0;
        if (r3.f۲۸۰۹O) {
            r3.f۲۸۰۰F.f۲۶۱۴k++;
            J0 j3 = r3.f۲۸۰۲H;
            int i10 = j3.f۲۶۵۴s;
            if (z3) {
                j3.K(i3, x3, x3, true);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = x3;
                }
                j3.K(i3, obj3, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = x3;
                }
                j3.K(i3, obj3, x3, false);
            }
            C۰۲۰۴o0 r4 = r3.f۲۸۱۹i;
            if (r4 != null) {
                int i11 = (-2) - i10;
                T t3 = new T(-1, i3, i11, -1);
                r4.f۲۷۹۲e.i(i11, new M(-1, r3.f۲۸۲۰j - r4.f۲۷۸۹b, 0));
                r4.f۲۷۹۱d.add(t3);
            }
            r3.y(z3, null);
            return;
        }
        boolean z4 = i4 == 1 && r3.f۲۸۳۴x;
        if (r3.f۲۸۱۹i == null) {
            int iF = r3.f۲۸۰۰F.f();
            if (z4 || iF != i3) {
                g3 = r3.f۲۸۰۰F;
                g3.getClass();
                arrayList = new ArrayList();
                if (g3.f۲۶۱۴k <= 0) {
                    i8 = g3.f۲۶۱۰g;
                    while (i8 < g3.f۲۶۱۱h) {
                        int i12 = i8 * 5;
                        iArr = g3.f۲۶۰۵b;
                        int i13 = iArr[i12];
                        Object objJ = g3.j(iArr, i8);
                        if (C۰۱۸۱d.m(iArr, i8)) {
                            iO = 1;
                        } else {
                            iO = C۰۱۸۱d.o(iArr, i8);
                        }
                        arrayList.add(new T(objJ, i13, i8, iO));
                        i8 += iArr[i12 + 3];
                    }
                }
                r3.f۲۸۱۹i = new C۰۲۰۴o0(arrayList, r3.f۲۸۲۰j);
            } else {
                G0 g4 = r3.f۲۸۰۰F;
                int i14 = g4.f۲۶۱۰g;
                if (p۰۴۵m2.j.a(obj3, i14 < g4.f۲۶۱۱h ? g4.j(g4.f۲۶۰۵b, i14) : null)) {
                    r3.Y(obj2, z3);
                } else {
                    g3 = r3.f۲۸۰۰F;
                    g3.getClass();
                    arrayList = new ArrayList();
                    if (g3.f۲۶۱۴k <= 0) {
                        i8 = g3.f۲۶۱۰g;
                        while (i8 < g3.f۲۶۱۱h) {
                            int i15 = i8 * 5;
                            iArr = g3.f۲۶۰۵b;
                            int i16 = iArr[i15];
                            Object objJ2 = g3.j(iArr, i8);
                            if (C۰۱۸۱d.m(iArr, i8)) {
                                iO = 1;
                            } else {
                                iO = C۰۱۸۱d.o(iArr, i8);
                            }
                            arrayList.add(new T(objJ2, i16, i8, iO));
                            i8 += iArr[i15 + 3];
                        }
                    }
                    r3.f۲۸۱۹i = new C۰۲۰۴o0(arrayList, r3.f۲۸۲۰j);
                }
            }
        }
        C۰۲۰۴o0 r5 = r3.f۲۸۱۹i;
        if (r5 == null) {
            r11 = null;
        } else {
            Object s3 = obj3 != null ? new S(Integer.valueOf(i3), obj3) : Integer.valueOf(i3);
            p۰۳۱j.y yVar = ((C۰۱۸۰c0) r5.f۲۷۹۳f.getValue()).f۲۷۳۹a;
            Object objE = yVar.e(s3);
            if (objE != null) {
                if (!(objE instanceof List) || ((objE instanceof p۰۴۹n2.a) && !(objE instanceof p۰۴۹n2.c))) {
                    yVar.g(s3);
                    objRemove = objE;
                } else {
                    List listB = p۰۴۵m2.x.b(objE);
                    objRemove = listB.remove(0);
                    if (listB.isEmpty()) {
                        yVar.g(s3);
                    }
                }
                p۰۴۵m2.j.d(objRemove, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
            } else {
                objRemove = null;
            }
            T t4 = (T) objRemove;
            ArrayList arrayList2 = r5.f۲۷۹۱d;
            p۰۳۱j.q qVar = r5.f۲۷۹۲e;
            int i17 = r5.f۲۷۸۹b;
            if (z4 || t4 == null) {
                r3.f۲۸۰۰F.f۲۶۱۴k++;
                r3.f۲۸۰۹O = true;
                r3.f۲۸۰۴J = null;
                if (r3.f۲۸۰۲H.f۲۶۵۷v) {
                    J0 j0I = r3.f۲۸۰۱G.i();
                    r3.f۲۸۰۲H = j0I;
                    j0I.F();
                    r3.f۲۸۰۳I = false;
                    r3.f۲۸۰۴J = null;
                }
                r3.f۲۸۰۲H.d();
                J0 j4 = r3.f۲۸۰۲H;
                int i18 = j4.f۲۶۵۴s;
                if (z3) {
                    j4.K(i3, x3, x3, true);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = x3;
                    }
                    j4.K(i3, obj3, obj2, false);
                } else {
                    if (obj3 == null) {
                        obj3 = x3;
                    }
                    j4.K(i3, obj3, x3, false);
                }
                r3.f۲۸۰۷M = r3.f۲۸۰۲H.b(i18);
                int i19 = (-2) - i18;
                T t5 = new T(-1, i3, i19, -1);
                qVar.i(i19, new M(-1, r3.f۲۸۲۰j - i17, 0));
                arrayList2.add(t5);
                r11 = new C۰۲۰۴o0(new ArrayList(), z3 ? 0 : r3.f۲۸۲۰j);
            } else {
                arrayList2.add(t4);
                int i20 = t4.f۲۶۹۴c;
                M m3 = (M) qVar.f(i20);
                r3.f۲۸۲۰j = (m3 != null ? m3.f۲۶۶۳b : -1) + i17;
                M m4 = (M) qVar.f(i20);
                int i21 = m4 != null ? m4.f۲۶۶۲a : -1;
                int i22 = r5.f۲۷۹۰c;
                int i23 = i21 - i22;
                char c3 = 7;
                int i24 = 8;
                if (i21 <= i22) {
                    i5 = i23;
                    if (i22 > i21) {
                        Object[] objArr = qVar.f۸۶۰۸c;
                        long[] jArr = qVar.f۸۶۰۶a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i25 = 0;
                            while (true) {
                                long j5 = jArr[i25];
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i26 = 8 - ((~(i25 - length)) >>> 31);
                                    int i27 = 0;
                                    while (i27 < i26) {
                                        if ((j5 & 255) < 128) {
                                            M m5 = (M) objArr[(i25 << 3) + i27];
                                            int i28 = m5.f۲۶۶۲a;
                                            if (i28 == i21) {
                                                m5.f۲۶۶۲a = i22;
                                            } else if (i21 + 1 <= i28 && i28 < i22) {
                                                m5.f۲۶۶۲a = i28 - 1;
                                            }
                                            i7 = 8;
                                        } else {
                                            i7 = i24;
                                        }
                                        j5 >>= i7;
                                        i27++;
                                        i24 = i7;
                                    }
                                    i6 = i24;
                                    if (i26 != i6) {
                                        break;
                                    }
                                } else {
                                    i6 = i24;
                                }
                                if (i25 == length) {
                                    break;
                                }
                                i25++;
                                i24 = i6;
                            }
                        }
                    }
                } else {
                    Object[] objArr2 = qVar.f۸۶۰۸c;
                    long[] jArr2 = qVar.f۸۶۰۶a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i29 = 0;
                        while (true) {
                            long j6 = jArr2[i29];
                            i5 = i23;
                            if ((((~j6) << c3) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i30 = 8 - ((~(i29 - length2)) >>> 31);
                                for (int i31 = 0; i31 < i30; i31++) {
                                    if ((j6 & 255) < 128) {
                                        M m6 = (M) objArr2[(i29 << 3) + i31];
                                        int i32 = m6.f۲۶۶۲a;
                                        if (i32 == i21) {
                                            m6.f۲۶۶۲a = i22;
                                        } else if (i22 <= i32 && i32 < i21) {
                                            m6.f۲۶۶۲a = i32 + 1;
                                        }
                                    }
                                    j6 >>= 8;
                                }
                                if (i30 != 8) {
                                    break;
                                }
                                if (i29 != length2) {
                                    break;
                                }
                                i29++;
                                i23 = i5;
                                c3 = 7;
                            } else if (i29 != length2) {
                                break;
                                break;
                            } else {
                                i29++;
                                i23 = i5;
                                c3 = 7;
                            }
                        }
                    } else {
                        i5 = i23;
                    }
                }
                C۰۲۴۵b r6 = r3.f۲۸۰۶L;
                int i33 = r6.f۳۳۶۰f;
                C۰۲۰۷q r7 = r6.f۳۳۵۵a;
                r6.f۳۳۶۰f = (i20 - r7.f۲۸۰۰F.f۲۶۱۰g) + i33;
                r3.f۲۸۰۰F.k(i20);
                if (i5 > 0) {
                    r6.h(false);
                    G0 g5 = r7.f۲۸۰۰F;
                    if (g5.f۲۶۰۶c > 0) {
                        int i34 = g5.f۲۶۱۲i;
                        P p3 = r6.f۳۳۵۸d;
                        int i35 = p3.f۲۶۷۴b;
                        if ((i35 > 0 ? p3.f۲۶۷۳a[i35 - 1] : -2) != i34) {
                            if (!r6.f۳۳۵۷c && r6.f۳۳۵۹e) {
                                r6.h(false);
                                C۰۲۴۴a r14 = r6.f۳۳۵۶b;
                                r14.getClass();
                                r14.f۳۳۵۴j.I0(I.p.f۳۳۸۱c);
                                r6.f۳۳۵۷c = true;
                            }
                            if (i34 > 0) {
                                C۰۱۷۹c r8 = g5.a(i34);
                                p3.b(i34);
                                r6.h(false);
                                C۰۲۴۴a r13 = r6.f۳۳۵۶b;
                                r13.getClass();
                                I.o oVar = I.o.f۳۳۸۰c;
                                I.H h3 = r13.f۳۳۵۴j;
                                h3.J0(oVar);
                                p۰۰۰a.a.i0(h3, 0, r8);
                                int i36 = h3.f۳۳۵۲p;
                                int i37 = oVar.f۳۳۴۴a;
                                int iC0 = I.H.C0(h3, i37);
                                int i38 = oVar.f۳۳۴۵b;
                                if (i36 != iC0 || h3.f۳۳۵۳q != I.H.C0(h3, i38)) {
                                    int i39 = 1;
                                    StringBuilder sb = new StringBuilder();
                                    int i40 = 0;
                                    int i41 = 0;
                                    while (i40 < i37) {
                                        if (((i39 << i40) & h3.f۳۳۵۲p) != 0) {
                                            if (i41 > 0) {
                                                sb.append(", ");
                                            }
                                            sb.append(oVar.b(i40));
                                            i41++;
                                        }
                                        i40++;
                                        i39 = 1;
                                    }
                                    String string = sb.toString();
                                    StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
                                    int i42 = 0;
                                    int i43 = 0;
                                    while (i42 < i38) {
                                        int i44 = i38;
                                        if (((1 << i42) & h3.f۳۳۵۳q) != 0) {
                                            if (i41 > 0) {
                                                sbM.append(", ");
                                            }
                                            sbM.append(oVar.c(i42));
                                            i43++;
                                        }
                                        i42++;
                                        i38 = i44;
                                    }
                                    String string2 = sbM.toString();
                                    p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                                    sb2.append(oVar);
                                    sb2.append(". Not all arguments were provided. Missing ");
                                    A.k.r(sb2, i41, " int arguments (", string, ") and ");
                                    A.k.u(sb2, i43, " object arguments (", string2, ").");
                                    throw null;
                                }
                                r6.f۳۳۵۷c = true;
                            }
                        }
                    }
                    C۰۲۴۴a r9 = r6.f۳۳۵۶b;
                    r9.getClass();
                    I.t tVar = I.t.f۳۳۸۹c;
                    I.H h4 = r9.f۳۳۵۴j;
                    h4.J0(tVar);
                    p۰۰۰a.a.h0(h4, 0, i5);
                    int i45 = h4.f۳۳۵۲p;
                    int i46 = tVar.f۳۳۴۴a;
                    int iC1 = I.H.C0(h4, i46);
                    int i47 = tVar.f۳۳۴۵b;
                    if (i45 != iC1 || h4.f۳۳۵۳q != I.H.C0(h4, i47)) {
                        StringBuilder sb3 = new StringBuilder();
                        int i48 = 0;
                        for (int i49 = 0; i49 < i46; i49++) {
                            if (((1 << i49) & h4.f۳۳۵۲p) != 0) {
                                if (i48 > 0) {
                                    sb3.append(", ");
                                }
                                sb3.append(tVar.b(i49));
                                i48++;
                            }
                        }
                        String string3 = sb3.toString();
                        StringBuilder sbM2 = A.k.m(string3, "StringBuilder().apply(builderAction).toString()");
                        int i50 = 0;
                        int i51 = 0;
                        while (i50 < i47) {
                            int i52 = i47;
                            if (((1 << i50) & h4.f۳۳۵۳q) != 0) {
                                if (i48 > 0) {
                                    sbM2.append(", ");
                                }
                                sbM2.append(tVar.c(i50));
                                i51++;
                            }
                            i50++;
                            i47 = i52;
                        }
                        String string4 = sbM2.toString();
                        p۰۴۵m2.j.e(string4, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb4 = new StringBuilder("Error while pushing ");
                        sb4.append(tVar);
                        sb4.append(". Not all arguments were provided. Missing ");
                        A.k.r(sb4, i48, " int arguments (", string3, ") and ");
                        A.k.u(sb4, i51, " object arguments (", string4, ").");
                        throw null;
                    }
                }
                r3 = this;
                r3.Y(obj2, z3);
                r11 = null;
            }
        }
        r3.y(z3, r11);
    }

    public final void W() {
        V(-127, 0, null, null);
    }

    public final void X(int i3, C۰۱۸۶f0 r4) {
        V(i3, 0, r4, null);
    }

    public final void Y(Object obj, boolean z3) {
        if (z3) {
            G0 g3 = this.f۲۸۰۰F;
            if (g3.f۲۶۱۴k <= 0) {
                if (C۰۱۸۱d.m(g3.f۲۶۰۵b, g3.f۲۶۱۰g)) {
                    g3.n();
                    return;
                } else {
                    C۰۱۸۱d.X("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.f۲۸۰۰F.e() != obj) {
            C۰۲۴۵b r14 = this.f۲۸۰۶L;
            r14.getClass();
            r14.h(false);
            C۰۲۴۴a r15 = r14.f۳۳۵۶b;
            r15.getClass();
            I.C c3 = I.C.f۳۳۴۰c;
            I.H h3 = r15.f۳۳۵۴j;
            h3.J0(c3);
            p۰۰۰a.a.i0(h3, 0, obj);
            int i3 = h3.f۳۳۵۲p;
            int i4 = c3.f۳۳۴۴a;
            int iC0 = I.H.C0(h3, i4);
            int i5 = c3.f۳۳۴۵b;
            if (i3 != iC0 || h3.f۳۳۵۳q != I.H.C0(h3, i5)) {
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                for (int i7 = 0; i7 < i4; i7++) {
                    if (((1 << i7) & h3.f۳۳۵۲p) != 0) {
                        if (i6 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c3.b(i7));
                        i6++;
                    }
                }
                String string = sb.toString();
                StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
                int i8 = 0;
                for (int i9 = 0; i9 < i5; i9++) {
                    if (((1 << i9) & h3.f۳۳۵۳q) != 0) {
                        if (i6 > 0) {
                            sbM.append(", ");
                        }
                        sbM.append(c3.c(i9));
                        i8++;
                    }
                }
                String string2 = sbM.toString();
                p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(c3);
                sb2.append(". Not all arguments were provided. Missing ");
                A.k.r(sb2, i6, " int arguments (", string, ") and ");
                A.k.u(sb2, i8, " object arguments (", string2, ").");
                throw null;
            }
        }
        this.f۲۸۰۰F.n();
    }

    public final void Z(int i3) {
        int i4;
        int i5;
        if (this.f۲۸۱۹i != null) {
            V(i3, 0, null, null);
            return;
        }
        n0();
        this.f۲۸۱۰P = this.f۲۸۲۲l ^ Integer.rotateLeft(Integer.rotateLeft(this.f۲۸۱۰P, 3) ^ i3, 3);
        this.f۲۸۲۲l++;
        G0 g3 = this.f۲۸۰۰F;
        boolean z3 = this.f۲۸۰۹O;
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (z3) {
            g3.f۲۶۱۴k++;
            this.f۲۸۰۲H.K(i3, x3, x3, false);
            y(false, null);
            return;
        }
        if (g3.f() != i3 || ((i5 = g3.f۲۶۱۰g) < g3.f۲۶۱۱h && C۰۱۸۱d.l(g3.f۲۶۰۵b, i5))) {
            if (g3.f۲۶۱۴k <= 0 && (i4 = g3.f۲۶۱۰g) != g3.f۲۶۱۱h) {
                int i6 = this.f۲۸۲۰j;
                M();
                this.f۲۸۰۶L.i(i6, g3.l());
                C۰۱۸۱d.q(this.f۲۸۲۸r, i4, g3.f۲۶۱۰g);
            }
            g3.f۲۶۱۴k++;
            this.f۲۸۰۹O = true;
            this.f۲۸۰۴J = null;
            if (this.f۲۸۰۲H.f۲۶۵۷v) {
                J0 j0I = this.f۲۸۰۱G.i();
                this.f۲۸۰۲H = j0I;
                j0I.F();
                this.f۲۸۰۳I = false;
                this.f۲۸۰۴J = null;
            }
            J0 j3 = this.f۲۸۰۲H;
            j3.d();
            int i7 = j3.f۲۶۵۴s;
            j3.K(i3, x3, x3, false);
            this.f۲۸۰۷M = j3.b(i7);
        } else {
            g3.n();
        }
        y(false, null);
    }

    public final void a() {
        j();
        this.f۲۸۱۸h.f۲۷۲۸h.clear();
        this.f۲۸۲۳m.f۲۶۷۴b = 0;
        this.f۲۸۲۹s.f۲۶۷۴b = 0;
        this.f۲۸۳۳w.f۲۶۷۴b = 0;
        this.f۲۸۳۱u = null;
        C۰۲۴۶c r3 = this.f۲۸۰۸N;
        r3.f۳۳۶۸k.D0();
        r3.f۳۳۶۷j.D0();
        this.f۲۸۱۰P = 0;
        this.f۲۸۳۶z = 0;
        this.f۲۸۲۷q = false;
        this.f۲۸۰۹O = false;
        this.f۲۸۳۴x = false;
        this.f۲۷۹۹E = false;
        this.f۲۸۳۵y = -1;
        G0 g3 = this.f۲۸۰۰F;
        if (!g3.f۲۶۰۹f) {
            g3.c();
        }
        if (this.f۲۸۰۲H.f۲۶۵۷v) {
            return;
        }
        z();
    }

    public final void a0(int i3) {
        V(i3, 0, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0078  */
    public final C۰۲۰۷q b0(int i3) {
        C۰۲۱۵u0 r3;
        int i4;
        Z(i3);
        boolean z3 = this.f۲۸۰۹O;
        X0 x3 = this.f۲۷۹۸D;
        C۰۲۱۶v r4 = this.f۲۸۱۷g;
        if (z3) {
            p۰۴۵m2.j.d(r4, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C۰۲۱۵u0 r6 = new C۰۲۱۵u0(r4);
            x3.f۲۷۲۸h.add(r6);
            k0(r6);
            r6.f۲۸۶۴e = this.f۲۷۹۶A;
            r6.f۲۸۶۰a &= -17;
        } else {
            ArrayList arrayList = this.f۲۸۲۸r;
            int iG = C۰۱۸۱d.G(this.f۲۸۰۰F.f۲۶۱۲i, arrayList);
            Q q3 = iG >= 0 ? (Q) arrayList.remove(iG) : null;
            Object objH = this.f۲۸۰۰F.h();
            if (p۰۴۵m2.j.a(objH, C۰۱۹۹m.f۲۷۷۱a)) {
                p۰۴۵m2.j.d(r4, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
                r3 = new C۰۲۱۵u0(r4);
                k0(r3);
            } else {
                p۰۴۵m2.j.d(objH, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                r3 = (C۰۲۱۵u0) objH;
            }
            if (q3 == null) {
                int i5 = r3.f۲۸۶۰a;
                boolean z4 = (i5 & 64) != 0;
                if (z4) {
                    r3.f۲۸۶۰a = i5 & (-65);
                }
                if (z4) {
                    i4 = r3.f۲۸۶۰a | 8;
                } else {
                    i4 = r3.f۲۸۶۰a & (-9);
                }
            } else {
                i4 = r3.f۲۸۶۰a | 8;
            }
            r3.f۲۸۶۰a = i4;
            x3.f۲۷۲۸h.add(r3);
            r3.f۲۸۶۴e = this.f۲۷۹۶A;
            r3.f۲۸۶۰a &= -17;
        }
        return this;
    }

    public final void c(Object obj, p۰۴۱l2.e eVar) {
        int i3 = 0;
        if (this.f۲۸۰۹O) {
            C۰۲۴۶c r3 = this.f۲۸۰۸N;
            r3.getClass();
            I.D d3 = I.D.f۳۳۴۱c;
            I.H h3 = r3.f۳۳۶۷j;
            h3.J0(d3);
            p۰۰۰a.a.i0(h3, 0, obj);
            p۰۴۵m2.j.d(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            p۰۴۵m2.x.d(2, eVar);
            p۰۰۰a.a.i0(h3, 1, eVar);
            int i4 = h3.f۳۳۵۲p;
            int i5 = d3.f۳۳۴۴a;
            int iC0 = I.H.C0(h3, i5);
            int i6 = d3.f۳۳۴۵b;
            if (i4 == iC0 && h3.f۳۳۵۳q == I.H.C0(h3, i6)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i7 = 0;
            while (i7 < i5) {
                int i8 = i5;
                if (((1 << i7) & h3.f۳۳۵۲p) != 0) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(d3.b(i7));
                    i3++;
                }
                i7++;
                i5 = i8;
            }
            String string = sb.toString();
            StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
            int i9 = 0;
            int i10 = 0;
            while (i10 < i6) {
                int i11 = i6;
                if (((1 << i10) & h3.f۳۳۵۳q) != 0) {
                    if (i3 > 0) {
                        sbM.append(", ");
                    }
                    sbM.append(d3.c(i10));
                    i9++;
                }
                i10++;
                i6 = i11;
            }
            String string2 = sbM.toString();
            p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(d3);
            sb2.append(". Not all arguments were provided. Missing ");
            A.k.r(sb2, i3, " int arguments (", string, ") and ");
            A.k.u(sb2, i9, " object arguments (", string2, ").");
            throw null;
        }
        C۰۲۴۵b r4 = this.f۲۸۰۶L;
        r4.f();
        C۰۲۴۴a r5 = r4.f۳۳۵۶b;
        r5.getClass();
        I.D d4 = I.D.f۳۳۴۱c;
        I.H h4 = r5.f۳۳۵۴j;
        h4.J0(d4);
        int i12 = 0;
        p۰۰۰a.a.i0(h4, 0, obj);
        p۰۴۵m2.j.d(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        p۰۴۵m2.x.d(2, eVar);
        p۰۰۰a.a.i0(h4, 1, eVar);
        int i13 = h4.f۳۳۵۲p;
        int i14 = d4.f۳۳۴۴a;
        int iC1 = I.H.C0(h4, i14);
        int i15 = d4.f۳۳۴۵b;
        if (i13 == iC1 && h4.f۳۳۵۳q == I.H.C0(h4, i15)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        for (int i16 = 0; i16 < i14; i16++) {
            if (((1 << i16) & h4.f۳۳۵۲p) != 0) {
                if (i12 > 0) {
                    sb3.append(", ");
                }
                sb3.append(d4.b(i16));
                i12++;
            }
        }
        String string3 = sb3.toString();
        StringBuilder sbM2 = A.k.m(string3, "StringBuilder().apply(builderAction).toString()");
        int i17 = 0;
        int i18 = 0;
        while (i17 < i15) {
            int i19 = i15;
            if (((1 << i17) & h4.f۳۳۵۳q) != 0) {
                if (i12 > 0) {
                    sbM2.append(", ");
                }
                sbM2.append(d4.c(i17));
                i18++;
            }
            i17++;
            i15 = i19;
        }
        String string4 = sbM2.toString();
        p۰۴۵m2.j.e(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(d4);
        sb4.append(". Not all arguments were provided. Missing ");
        A.k.r(sb4, i12, " int arguments (", string3, ") and ");
        A.k.u(sb4, i18, " object arguments (", string4, ").");
        throw null;
    }

    public final void c0(Object obj) {
        if (!this.f۲۸۰۹O && this.f۲۸۰۰F.f() == 207 && !p۰۴۵m2.j.a(this.f۲۸۰۰F.e(), obj) && this.f۲۸۳۵y < 0) {
            this.f۲۸۳۵y = this.f۲۸۰۰F.f۲۶۱۰g;
            this.f۲۸۳۴x = true;
        }
        V(207, 0, null, obj);
    }

    public final boolean d(float f3) {
        Object objH = H();
        if ((objH instanceof Float) && f3 == ((Number) objH).floatValue()) {
            return false;
        }
        k0(Float.valueOf(f3));
        return true;
    }

    public final void d0() {
        V(125, 2, null, null);
        this.f۲۸۲۷q = true;
    }

    public final boolean e(int i3) {
        Object objH = H();
        if ((objH instanceof Integer) && i3 == ((Number) objH).intValue()) {
            return false;
        }
        k0(Integer.valueOf(i3));
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e0() {
        this.f۲۸۲۲l = 0;
        H0 h1 = this.f۲۸۱۳c;
        this.f۲۸۰۰F = h1.g();
        V(100, 0, null, null);
        AbstractC۰۲۱۰s r3 = this.f۲۸۱۲b;
        r3.n();
        this.f۲۸۳۰t = r3.f();
        this.f۲۸۳۳w.b(this.f۲۸۳۲v ? 1 : 0);
        this.f۲۸۳۲v = g(this.f۲۸۳۰t);
        this.f۲۸۰۴J = null;
        if (!this.f۲۸۲۶p) {
            this.f۲۸۲۶p = r3.d();
        }
        if (!this.f۲۷۹۷B) {
            this.f۲۷۹۷B = r3.e();
        }
        Set set = (Set) C۰۱۸۱d.P(this.f۲۸۳۰t, S.b.f۶۳۹۴a);
        if (set != null) {
            set.add(h1);
            r3.k(set);
        }
        V(r3.g(), 0, null, null);
    }

    public final boolean f(long j3) {
        Object objH = H();
        if ((objH instanceof Long) && j3 == ((Number) objH).longValue()) {
            return false;
        }
        k0(Long.valueOf(j3));
        return true;
    }

    public final boolean f0(C۰۲۱۵u0 r7, Object obj) {
        C۰۱۷۹c r3 = r7.f۲۸۶۲c;
        if (r3 == null) {
            return false;
        }
        int iB = this.f۲۸۰۰F.f۲۶۰۴a.b(r3);
        if (!this.f۲۷۹۹E || iB < this.f۲۸۰۰F.f۲۶۱۰g) {
            return false;
        }
        ArrayList arrayList = this.f۲۸۲۸r;
        int iG = C۰۱۸۱d.G(iB, arrayList);
        if (iG < 0) {
            int i3 = -(iG + 1);
            if (!(obj instanceof H)) {
                obj = null;
            }
            arrayList.add(i3, new Q(r7, iB, obj));
        } else {
            Q q3 = (Q) arrayList.get(iG);
            if (obj instanceof H) {
                Object obj2 = q3.f۲۶۷۹c;
                if (obj2 == null) {
                    q3.f۲۶۷۹c = obj;
                } else if (obj2 instanceof p۰۳۱j.B) {
                    ((p۰۳۱j.B) obj2).a(obj);
                } else {
                    int i4 = p۰۳۱j.G.f۸۵۵۴a;
                    p۰۳۱j.B b3 = new p۰۳۱j.B(2);
                    b3.f۸۵۴۶b[b3.d(obj2)] = obj2;
                    b3.f۸۵۴۶b[b3.d(obj)] = obj;
                    q3.f۲۶۷۹c = b3;
                }
            } else {
                q3.f۲۶۷۹c = null;
            }
        }
        return true;
    }

    public final boolean g(Object obj) {
        if (p۰۴۵m2.j.a(H(), obj)) {
            return false;
        }
        k0(obj);
        return true;
    }

    public final void g0(int i3, int i4) {
        if (l0(i3) != i4) {
            if (i3 < 0) {
                p۰۳۱j.o oVar = this.f۲۸۲۵o;
                if (oVar == null) {
                    oVar = new p۰۳۱j.o();
                    this.f۲۸۲۵o = oVar;
                }
                oVar.g(i3, i4);
                return;
            }
            int[] iArr = this.f۲۸۲۴n;
            if (iArr == null) {
                int i5 = this.f۲۸۰۰F.f۲۶۰۶c;
                int[] iArr2 = new int[i5];
                Arrays.fill(iArr2, 0, i5, -1);
                this.f۲۸۲۴n = iArr2;
                iArr = iArr2;
            }
            iArr[i3] = i4;
        }
    }

    public final boolean h(boolean z3) {
        Object objH = H();
        if ((objH instanceof Boolean) && z3 == ((Boolean) objH).booleanValue()) {
            return false;
        }
        k0(Boolean.valueOf(z3));
        return true;
    }

    public final void h0(int i3, int i4) {
        int iL0 = l0(i3);
        if (iL0 != i4) {
            int i5 = i4 - iL0;
            X0 x3 = this.f۲۸۱۸h;
            int size = x3.f۲۷۲۸h.size() - 1;
            while (i3 != -1) {
                int iL1 = l0(i3) + i5;
                g0(i3, iL1);
                for (int i6 = size; -1 < i6; i6--) {
                    C۰۲۰۴o0 r5 = (C۰۲۰۴o0) x3.f۲۷۲۸h.get(i6);
                    if (r5 != null && r5.a(i3, iL1)) {
                        size = i6 - 1;
                        break;
                    }
                }
                if (i3 < 0) {
                    i3 = this.f۲۸۰۰F.f۲۶۱۲i;
                } else if (C۰۱۸۱d.m(this.f۲۸۰۰F.f۲۶۰۵b, i3)) {
                    return;
                } else {
                    i3 = C۰۱۸۱d.p(this.f۲۸۰۰F.f۲۶۰۵b, i3);
                }
            }
        }
    }

    public final boolean i(Object obj) {
        if (H() == obj) {
            return false;
        }
        k0(obj);
        return true;
    }

    public final P.e i0(InterfaceC۰۲۰۶p0 r3, P.e eVar) {
        P.e eVar2 = (P.e) r3;
        eVar2.getClass();
        P.d dVar = new P.d(eVar2);
        dVar.putAll(eVar);
        P.e eVarA = dVar.a();
        X(204, C۰۱۸۱d.f۲۷۴۳d);
        H();
        k0(eVarA);
        H();
        k0(eVar);
        r(false);
        return eVarA;
    }

    public final void j() {
        this.f۲۸۱۹i = null;
        this.f۲۸۲۰j = 0;
        this.f۲۸۲۱k = 0;
        this.f۲۸۱۰P = 0;
        this.f۲۸۲۷q = false;
        C۰۲۴۵b r3 = this.f۲۸۰۶L;
        r3.f۳۳۵۷c = false;
        r3.f۳۳۵۸d.f۲۶۷۴b = 0;
        r3.f۳۳۶۰f = 0;
        this.f۲۷۹۸D.f۲۷۲۸h.clear();
        this.f۲۸۲۴n = null;
        this.f۲۸۲۵o = null;
    }

    public final void j0(Object obj) {
        int i3;
        G0 g3;
        int i4;
        J0 j3;
        if (obj instanceof C0) {
            C۰۱۷۹c r3 = null;
            if (this.f۲۸۰۹O) {
                C۰۲۴۴a r4 = this.f۲۸۰۶L.f۳۳۵۶b;
                r4.getClass();
                I.v vVar = I.v.f۳۳۹۱c;
                I.H h3 = r4.f۳۳۵۴j;
                h3.J0(vVar);
                p۰۰۰a.a.i0(h3, 0, (C0) obj);
                int i5 = h3.f۳۳۵۲p;
                int i6 = vVar.f۳۳۴۴a;
                int iC0 = I.H.C0(h3, i6);
                int i7 = vVar.f۳۳۴۵b;
                if (i5 != iC0 || h3.f۳۳۵۳q != I.H.C0(h3, i7)) {
                    StringBuilder sb = new StringBuilder();
                    int i8 = 0;
                    for (int i9 = 0; i9 < i6; i9++) {
                        if (((1 << i9) & h3.f۳۳۵۲p) != 0) {
                            if (i8 > 0) {
                                sb.append(", ");
                            }
                            sb.append(vVar.b(i9));
                            i8++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
                    int i10 = 0;
                    for (int i11 = 0; i11 < i7; i11++) {
                        if (((1 << i11) & h3.f۳۳۵۳q) != 0) {
                            if (i8 > 0) {
                                sbM.append(", ");
                            }
                            sbM.append(vVar.c(i11));
                            i10++;
                        }
                    }
                    String string2 = sbM.toString();
                    p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(vVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    A.k.r(sb2, i8, " int arguments (", string, ") and ");
                    A.k.u(sb2, i10, " object arguments (", string2, ").");
                    throw null;
                }
            }
            this.f۲۸۱۴d.add(obj);
            C0 c3 = (C0) obj;
            if (this.f۲۸۰۹O) {
                J0 j4 = this.f۲۸۰۲H;
                int i12 = j4.f۲۶۵۴s;
                if (i12 > j4.f۲۶۵۶u + 1) {
                    int i13 = i12 - 1;
                    int iZ = j4.z(j4.f۲۶۳۷b, i13);
                    while (true) {
                        i4 = i13;
                        i13 = iZ;
                        j3 = this.f۲۸۰۲H;
                        if (i13 == j3.f۲۶۵۶u || i13 < 0) {
                            break;
                        } else {
                            iZ = j3.z(j3.f۲۶۳۷b, i13);
                        }
                    }
                    r3 = j3.b(i4);
                }
            } else {
                G0 g4 = this.f۲۸۰۰F;
                int i14 = g4.f۲۶۱۰g;
                if (i14 > g4.f۲۶۱۲i + 1) {
                    int i15 = i14 - 1;
                    int iP = C۰۱۸۱d.p(g4.f۲۶۰۵b, i15);
                    while (true) {
                        i3 = i15;
                        i15 = iP;
                        g3 = this.f۲۸۰۰F;
                        if (i15 == g3.f۲۶۱۲i || i15 < 0) {
                            break;
                        } else {
                            iP = C۰۱۸۱d.p(g3.f۲۶۰۵b, i15);
                        }
                    }
                    r3 = g3.a(i3);
                }
            }
            D0 d3 = new D0();
            d3.f۲۵۸۶a = c3;
            d3.f۲۵۸۷b = r3;
            obj = d3;
        }
        k0(obj);
    }

    public final int k(int i3, int i4, int i5, int i6) {
        int iOrdinal;
        Object objB;
        if (i3 == i5) {
            return i6;
        }
        G0 g3 = this.f۲۸۰۰F;
        boolean zL = C۰۱۸۱d.l(g3.f۲۶۰۵b, i3);
        int[] iArr = g3.f۲۶۰۵b;
        if (zL) {
            Object objJ = g3.j(iArr, i3);
            if (objJ != null) {
                iOrdinal = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
            } else {
                iOrdinal = 0;
            }
        } else {
            int iHashCode = iArr[i3 * 5];
            if (iHashCode == 207 && (objB = g3.b(iArr, i3)) != null && !objB.equals(C۰۱۹۹m.f۲۷۷۱a)) {
                iHashCode = objB.hashCode();
            }
            iOrdinal = iHashCode;
        }
        if (iOrdinal == 126665345) {
            return iOrdinal;
        }
        int iP = C۰۱۸۱d.p(this.f۲۸۰۰F.f۲۶۰۵b, i3);
        if (iP != i5) {
            i6 = k(iP, I(iP), i5, i6);
        }
        if (C۰۱۸۱d.l(this.f۲۸۰۰F.f۲۶۰۵b, i3)) {
            i4 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i6, 3) ^ iOrdinal, 3) ^ i4;
    }

    public final void k0(Object obj) {
        if (this.f۲۸۰۹O) {
            this.f۲۸۰۲H.M(obj);
            return;
        }
        G0 g3 = this.f۲۸۰۰F;
        boolean z3 = g3.f۲۶۱۷n;
        C۰۲۴۵b r6 = this.f۲۸۰۶L;
        int i3 = 0;
        if (!z3) {
            C۰۱۷۹c r3 = g3.a(g3.f۲۶۱۲i);
            C۰۲۴۴a r4 = r6.f۳۳۵۶b;
            r4.getClass();
            C۰۲۴۸e r5 = C۰۲۴۸e.f۳۳۷۰c;
            I.H h3 = r4.f۳۳۵۴j;
            h3.J0(r5);
            p۰۰۰a.a.i0(h3, 0, r3);
            p۰۰۰a.a.i0(h3, 1, obj);
            int i4 = h3.f۳۳۵۲p;
            int i5 = r5.f۳۳۴۴a;
            int iC0 = I.H.C0(h3, i5);
            int i6 = r5.f۳۳۴۵b;
            if (i4 == iC0 && h3.f۳۳۵۳q == I.H.C0(h3, i6)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                if (((1 << i8) & h3.f۳۳۵۲p) != 0) {
                    if (i7 > 0) {
                        sb.append(", ");
                    }
                    sb.append(r5.b(i8));
                    i7++;
                }
            }
            String string = sb.toString();
            StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
            int i9 = 0;
            int i10 = 0;
            while (i9 < i6) {
                int i11 = i6;
                if (((1 << i9) & h3.f۳۳۵۳q) != 0) {
                    if (i7 > 0) {
                        sbM.append(", ");
                    }
                    sbM.append(r5.c(i9));
                    i10++;
                }
                i9++;
                i6 = i11;
            }
            String string2 = sbM.toString();
            p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(r5);
            sb2.append(". Not all arguments were provided. Missing ");
            A.k.r(sb2, i7, " int arguments (", string, ") and ");
            A.k.u(sb2, i10, " object arguments (", string2, ").");
            throw null;
        }
        int iR = (g3.f۲۶۱۵l - C۰۱۸۱d.r(g3.f۲۶۰۵b, g3.f۲۶۱۲i)) - 1;
        if (r6.f۳۳۵۵a.f۲۸۰۰F.f۲۶۱۲i - r6.f۳۳۶۰f < 0) {
            G0 g4 = this.f۲۸۰۰F;
            C۰۱۷۹c r7 = g4.a(g4.f۲۶۱۲i);
            C۰۲۴۴a r8 = r6.f۳۳۵۶b;
            I.q qVar = I.q.f۳۳۸۴f;
            I.H h4 = r8.f۳۳۵۴j;
            h4.J0(qVar);
            p۰۰۰a.a.i0(h4, 0, obj);
            p۰۰۰a.a.i0(h4, 1, r7);
            p۰۰۰a.a.h0(h4, 0, iR);
            if (h4.f۳۳۵۲p == I.H.C0(h4, 1) && h4.f۳۳۵۳q == I.H.C0(h4, 2)) {
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            int i12 = 0;
            for (int i13 = 1; i12 < i13; i13 = 1) {
                if (((i13 << i12) & h4.f۳۳۵۲p) != 0) {
                    if (i3 > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(qVar.b(i12));
                    i3++;
                }
                i12++;
            }
            String string3 = sb3.toString();
            StringBuilder sbM2 = A.k.m(string3, "StringBuilder().apply(builderAction).toString()");
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 2; i15 < i16; i16 = 2) {
                if (((1 << i15) & h4.f۳۳۵۳q) != 0) {
                    if (i3 > 0) {
                        sbM2.append(", ");
                    }
                    sbM2.append(qVar.c(i15));
                    i14++;
                }
                i15++;
            }
            String string4 = sbM2.toString();
            p۰۴۵m2.j.e(string4, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(qVar);
            sb4.append(". Not all arguments were provided. Missing ");
            A.k.r(sb4, i3, " int arguments (", string3, ") and ");
            A.k.u(sb4, i14, " object arguments (", string4, ").");
            throw null;
        }
        r6.h(true);
        C۰۲۴۴a r9 = r6.f۳۳۵۶b;
        I.q qVar2 = I.q.f۳۳۸۵g;
        I.H h5 = r9.f۳۳۵۴j;
        h5.J0(qVar2);
        p۰۰۰a.a.i0(h5, 0, obj);
        p۰۰۰a.a.h0(h5, 0, iR);
        if (h5.f۳۳۵۲p == I.H.C0(h5, 1) && h5.f۳۳۵۳q == I.H.C0(h5, 1)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 1; i17 < i19; i19 = 1) {
            if ((h5.f۳۳۵۲p & (i19 << i17)) != 0) {
                if (i18 > 0) {
                    sb5.append(", ");
                }
                sb5.append(qVar2.b(i17));
                i18++;
            }
            i17++;
        }
        String string5 = sb5.toString();
        StringBuilder sbM3 = A.k.m(string5, "StringBuilder().apply(builderAction).toString()");
        int i20 = 0;
        int i21 = 0;
        for (int i22 = 1; i21 < i22; i22 = 1) {
            if (((i22 << i21) & h5.f۳۳۵۳q) != 0) {
                if (i18 > 0) {
                    sbM3.append(", ");
                }
                sbM3.append(qVar2.c(i21));
                i20++;
            }
            i21++;
        }
        String string6 = sbM3.toString();
        p۰۴۵m2.j.e(string6, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(qVar2);
        sb6.append(". Not all arguments were provided. Missing ");
        A.k.r(sb6, i18, " int arguments (", string5, ") and ");
        A.k.u(sb6, i20, " object arguments (", string6, ").");
        throw null;
    }

    public final Object l(AbstractC۰۲۰۹r0 r3) {
        return C۰۱۸۱d.P(n(), r3);
    }

    public final int l0(int i3) {
        int i4;
        if (i3 >= 0) {
            int[] iArr = this.f۲۸۲۴n;
            return (iArr == null || (i4 = iArr[i3]) < 0) ? C۰۱۸۱d.o(this.f۲۸۰۰F.f۲۶۰۵b, i3) : i4;
        }
        p۰۳۱j.o oVar = this.f۲۸۲۵o;
        if (oVar == null || oVar.c(i3) < 0) {
            return 0;
        }
        return oVar.d(i3);
    }

    public final void m(p۰۴۱l2.a aVar) {
        if (!this.f۲۸۲۷q) {
            C۰۱۸۱d.y("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f۲۸۲۷q = false;
        if (!this.f۲۸۰۹O) {
            C۰۱۸۱d.y("createNode() can only be called when inserting");
            throw null;
        }
        P p3 = this.f۲۸۲۳m;
        int i3 = p3.f۲۶۷۳a[p3.f۲۶۷۴b - 1];
        J0 j3 = this.f۲۸۰۲H;
        C۰۱۷۹c r4 = j3.b(j3.f۲۶۵۶u);
        this.f۲۸۲۱k++;
        C۰۲۴۶c r6 = this.f۲۸۰۸N;
        I.q qVar = I.q.f۳۳۸۲d;
        I.H h3 = r6.f۳۳۶۷j;
        h3.J0(qVar);
        p۰۰۰a.a.i0(h3, 0, aVar);
        p۰۰۰a.a.h0(h3, 0, i3);
        p۰۰۰a.a.i0(h3, 1, r4);
        if (!(h3.f۳۳۵۲p == I.H.C0(h3, 1) && h3.f۳۳۵۳q == I.H.C0(h3, 2))) {
            StringBuilder sb = new StringBuilder();
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 1; i4 < i6; i6 = 1) {
                if ((h3.f۳۳۵۲p & (i6 << i4)) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(qVar.b(i4));
                    i5++;
                }
                i4++;
            }
            String string = sb.toString();
            StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 2; i7 < i9; i9 = 2) {
                if (((1 << i7) & h3.f۳۳۵۳q) != 0) {
                    if (i5 > 0) {
                        sbM.append(", ");
                    }
                    sbM.append(qVar.c(i7));
                    i8++;
                }
                i7++;
            }
            String string2 = sbM.toString();
            p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(qVar);
            sb2.append(". Not all arguments were provided. Missing ");
            A.k.r(sb2, i5, " int arguments (", string, ") and ");
            A.k.u(sb2, i8, " object arguments (", string2, ").");
            throw null;
        }
        I.q qVar2 = I.q.f۳۳۸۳e;
        I.H h4 = r6.f۳۳۶۸k;
        h4.J0(qVar2);
        p۰۰۰a.a.h0(h4, 0, i3);
        p۰۰۰a.a.i0(h4, 0, r4);
        if (h4.f۳۳۵۲p == I.H.C0(h4, 1) && h4.f۳۳۵۳q == I.H.C0(h4, 1)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 1; i10 < i12; i12 = 1) {
            if ((h4.f۳۳۵۲p & (i12 << i10)) != 0) {
                if (i11 > 0) {
                    sb3.append(", ");
                }
                sb3.append(qVar2.b(i10));
                i11++;
            }
            i10++;
        }
        String string3 = sb3.toString();
        StringBuilder sbM2 = A.k.m(string3, "StringBuilder().apply(builderAction).toString()");
        int i13 = 0;
        for (int i14 = 0; i14 < 1; i14++) {
            if (((1 << i14) & h4.f۳۳۵۳q) != 0) {
                if (i11 > 0) {
                    sbM2.append(", ");
                }
                sbM2.append(qVar2.c(i14));
                i13++;
            }
        }
        String string4 = sbM2.toString();
        p۰۴۵m2.j.e(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(qVar2);
        sb4.append(". Not all arguments were provided. Missing ");
        A.k.r(sb4, i11, " int arguments (", string3, ") and ");
        A.k.u(sb4, i13, " object arguments (", string4, ").");
        throw null;
    }

    public final void m0() {
        if (!this.f۲۸۲۷q) {
            C۰۱۸۱d.y("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f۲۸۲۷q = false;
        if (!(!this.f۲۸۰۹O)) {
            C۰۱۸۱d.y("useNode() called while inserting");
            throw null;
        }
        G0 g3 = this.f۲۸۰۰F;
        Object objI = g3.i(g3.f۲۶۱۲i);
        C۰۲۴۵b r3 = this.f۲۸۰۶L;
        r3.g();
        r3.f۳۳۶۲h.f۲۷۲۸h.add(objI);
        if (this.f۲۸۳۴x && (objI instanceof InterfaceC۰۱۹۵k)) {
            r3.f();
            C۰۲۴۴a r4 = r3.f۳۳۵۶b;
            r4.getClass();
            if (objI instanceof InterfaceC۰۱۹۵k) {
                r4.f۳۳۵۴j.I0(I.F.f۳۳۴۳c);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[DONT_INVERT, LOOP:1: B:28:0x0097->B:40:0x00c9, LOOP_START, PHI: r0
  0x0097: PHI (r0v4 int) = (r0v2 int), (r0v5 int) binds: [B:27:0x0095, B:40:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2 A[EDGE_INSN: B:41:0x00d2->B:24:0x0085 BREAK  A[LOOP:1: B:28:0x0097->B:40:0x00c9]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2 A[SYNTHETIC] */
    public final InterfaceC۰۲۰۶p0 n() {
        InterfaceC۰۲۰۶p0 r3;
        int[] iArr;
        Object objB;
        InterfaceC۰۲۰۶p0 r4;
        Object obj;
        InterfaceC۰۲۰۶p0 r5 = this.f۲۸۰۴J;
        if (r5 != null) {
            return r5;
        }
        int iP = this.f۲۸۰۰F.f۲۶۱۲i;
        boolean z3 = this.f۲۸۰۹O;
        C۰۱۸۶f0 r6 = C۰۱۸۱d.f۲۷۴۲c;
        if (!z3 || !this.f۲۸۰۳I) {
            if (this.f۲۸۰۰F.f۲۶۰۶c > 0) {
                r3 = this.f۲۸۳۰t;
                break;
            }
            while (true) {
                if (iP > 0) {
                    r3 = this.f۲۸۳۰t;
                    break;
                }
                G0 g3 = this.f۲۸۰۰F;
                iArr = g3.f۲۶۰۵b;
                if (iArr[iP * 5] != 202 && p۰۴۵m2.j.a(g3.j(iArr, iP), r6)) {
                    B.X x3 = this.f۲۸۳۱u;
                    if (x3 != null && (r4 = (InterfaceC۰۲۰۶p0) ((SparseArray) x3.f۲۳۱h).get(iP)) != null) {
                        r3 = r4;
                        break;
                    }
                    G0 g4 = this.f۲۸۰۰F;
                    objB = g4.b(g4.f۲۶۰۵b, iP);
                    p۰۴۵m2.j.d(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    r3 = (InterfaceC۰۲۰۶p0) objB;
                    break;
                }
                iP = C۰۱۸۱d.p(this.f۲۸۰۰F.f۲۶۰۵b, iP);
            }
        } else {
            int iZ = this.f۲۸۰۲H.f۲۶۵۶u;
            while (true) {
                if (iZ <= 0) {
                    if (this.f۲۸۰۰F.f۲۶۰۶c > 0) {
                        r3 = this.f۲۸۳۰t;
                        break;
                    }
                    while (true) {
                        if (iP > 0) {
                            r3 = this.f۲۸۳۰t;
                            break;
                        }
                        G0 g5 = this.f۲۸۰۰F;
                        iArr = g5.f۲۶۰۵b;
                        if (iArr[iP * 5] != 202) {
                        }
                        iP = C۰۱۸۱d.p(this.f۲۸۰۰F.f۲۶۰۵b, iP);
                    }
                } else {
                    J0 j3 = this.f۲۸۰۲H;
                    if (j3.f۲۶۳۷b[j3.p(iZ) * 5] == 202) {
                        J0 j4 = this.f۲۸۰۲H;
                        int iP2 = j4.p(iZ);
                        if (C۰۱۸۱d.l(j4.f۲۶۳۷b, iP2)) {
                            Object[] objArr = j4.f۲۶۳۸c;
                            int[] iArr2 = j4.f۲۶۳۷b;
                            int i3 = iP2 * 5;
                            obj = objArr[C۰۱۸۱d.A(iArr2[i3 + 1] >> 30) + iArr2[i3 + 4]];
                        } else {
                            obj = null;
                        }
                        if (p۰۴۵m2.j.a(obj, r6)) {
                            J0 j5 = this.f۲۸۰۲H;
                            int iP3 = j5.p(iZ);
                            if (C۰۱۸۱d.k(j5.f۲۶۳۷b, iP3)) {
                                Object[] objArr2 = j5.f۲۶۳۸c;
                                int[] iArr3 = j5.f۲۶۳۷b;
                                objB = objArr2[C۰۱۸۱d.A(iArr3[(iP3 * 5) + 1] >> 29) + j5.f(iArr3, iP3)];
                            } else {
                                objB = C۰۱۹۹m.f۲۷۷۱a;
                            }
                        }
                    }
                    J0 j6 = this.f۲۸۰۲H;
                    iZ = j6.z(j6.f۲۶۳۷b, iZ);
                }
                p۰۴۵m2.j.d(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                r3 = (InterfaceC۰۲۰۶p0) objB;
                break;
            }
        }
        this.f۲۸۰۴J = r3;
        return r3;
    }

    public final void n0() {
        if (!this.f۲۸۲۷q) {
            return;
        }
        C۰۱۸۱d.y("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final void o(boolean z3) {
        if (!(this.f۲۸۲۱k == 0)) {
            C۰۱۸۱d.y("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        }
        if (this.f۲۸۰۹O) {
            return;
        }
        if (!z3) {
            T();
            return;
        }
        G0 g3 = this.f۲۸۰۰F;
        int i3 = g3.f۲۶۱۰g;
        int i4 = g3.f۲۶۱۱h;
        C۰۲۴۵b r3 = this.f۲۸۰۶L;
        r3.getClass();
        r3.h(false);
        C۰۲۴۴a r4 = r3.f۳۳۵۶b;
        r4.getClass();
        r4.f۳۳۵۴j.I0(I.i.f۳۳۷۴c);
        C۰۱۸۱d.q(this.f۲۸۲۸r, i3, i4);
        this.f۲۸۰۰F.m();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0095 A[Catch: all -> 0x0082, LOOP:0: B:9:0x0030->B:29:0x0095, LOOP_END, TryCatch #1 {all -> 0x0082, blocks: (B:5:0x0010, B:9:0x0030, B:11:0x0043, B:13:0x004f, B:15:0x0059, B:17:0x0070, B:20:0x0079, B:25:0x0089, B:29:0x0095, B:30:0x009b, B:54:0x00fe, B:59:0x0119, B:60:0x012b, B:31:0x00a6, B:34:0x00b1, B:37:0x00b8, B:52:0x00f3, B:57:0x0111, B:58:0x0118), top: B:66:0x0010, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x009b A[EDGE_INSN: B:69:0x009b->B:30:0x009b BREAK  A[LOOP:0: B:9:0x0030->B:29:0x0095], SYNTHETIC] */
    public final void p(B.X x3, P.a aVar) {
        boolean z3;
        int i3;
        if (!(!this.f۲۷۹۹E)) {
            C۰۱۸۱d.y("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.f۲۷۹۶A = R.n.k().d();
            this.f۲۸۳۱u = null;
            p۰۳۱j.y yVar = (p۰۳۱j.y) x3.f۲۳۱h;
            Object[] objArr = yVar.f۸۶۴۹b;
            Object[] objArr2 = yVar.f۸۶۵۰c;
            long[] jArr = yVar.f۸۶۴۸a;
            int length = jArr.length - 2;
            ArrayList arrayList = this.f۲۸۲۸r;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j3 = jArr[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                int i8 = (i4 << 3) + i7;
                                Object obj = objArr[i8];
                                Object obj2 = objArr2[i8];
                                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                C۰۱۷۹c r10 = ((C۰۲۱۵u0) obj).f۲۸۶۲c;
                                if (r10 != null) {
                                    int i9 = r10.f۲۷۳۸a;
                                    C۰۲۱۵u0 r8 = (C۰۲۱۵u0) obj;
                                    if (obj2 == X.f۲۷۲۵l) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new Q(r8, i9, obj2));
                                }
                                i3 = 8;
                            } else {
                                i3 = i5;
                            }
                            j3 >>= i3;
                            i7++;
                            i5 = i3;
                        }
                        if (i6 != i5) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            Z1.s.X(arrayList, C۰۱۸۱d.f۲۷۴۵f);
            this.f۲۸۲۰j = 0;
            this.f۲۷۹۹E = true;
            try {
                e0();
                Object objH = H();
                if (objH != aVar && aVar != null) {
                    k0(aVar);
                }
                C۰۲۰۵p r3 = this.C;
                J.d dVarE = C۰۱۸۱d.E();
                try {
                    dVarE.b(r3);
                    C۰۱۸۶f0 r4 = C۰۱۸۱d.f۲۷۴۰a;
                    if (aVar == null) {
                        if (!this.f۲۸۳۲v || objH == null || objH.equals(C۰۱۹۹m.f۲۷۷۱a)) {
                            S();
                        } else {
                            X(200, r4);
                            p۰۴۵m2.x.d(2, objH);
                            C۰۱۸۱d.K(this, (p۰۴۱l2.e) objH);
                            z3 = false;
                        }
                        dVarE.o(dVarE.f۴۰۱۵j - 1);
                        x();
                        this.f۲۷۹۹E = false;
                        arrayList.clear();
                        C۰۱۸۱d.T(this.f۲۸۰۲H.f۲۶۵۷v);
                        z();
                        Trace.endSection();
                    }
                    X(200, r4);
                    C۰۱۸۱d.K(this, aVar);
                    z3 = false;
                    r(z3);
                    dVarE.o(dVarE.f۴۰۱۵j - 1);
                    x();
                    this.f۲۷۹۹E = false;
                    arrayList.clear();
                    C۰۱۸۱d.T(this.f۲۸۰۲H.f۲۶۵۷v);
                    z();
                    Trace.endSection();
                } catch (Throwable th) {
                    dVarE.o(dVarE.f۴۰۱۵j - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.f۲۷۹۹E = false;
                arrayList.clear();
                a();
                C۰۱۸۱d.T(this.f۲۸۰۲H.f۲۶۵۷v);
                z();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void q(int i3, int i4) {
        if (i3 <= 0 || i3 == i4) {
            return;
        }
        q(C۰۱۸۱d.p(this.f۲۸۰۰F.f۲۶۰۵b, i3), i4);
        if (C۰۱۸۱d.m(this.f۲۸۰۰F.f۲۶۰۵b, i3)) {
            Object objI = this.f۲۸۰۰F.i(i3);
            C۰۲۴۵b r3 = this.f۲۸۰۶L;
            r3.g();
            r3.f۳۳۶۲h.f۲۷۲۸h.add(objI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x039d  */
    /* JADX WARN: Code duplicated, block: B:239:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:241:0x05c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:242:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:247:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:249:0x05ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:291:0x0708  */
    /* JADX WARN: Code duplicated, block: B:437:0x05d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x05fb A[SYNTHETIC] */
    public final void r(boolean z3) {
        int iOrdinal;
        int iRotateRight;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        P p3;
        ArrayList arrayList;
        C۰۲۴۵b r4;
        C۰۲۰۷q r3;
        int i3;
        String str;
        C۰۲۰۷q r14;
        I.r rVar;
        I.H h3;
        int i4;
        int i5;
        int iC0;
        int i6;
        StringBuilder sb;
        int i7;
        int i8;
        StringBuilder sbM;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        P p4;
        T t3;
        LinkedHashSet linkedHashSet;
        C۰۲۰۴o0 r24;
        ArrayList arrayList2;
        C۰۲۴۵b r34;
        List list;
        ArrayList arrayList3;
        int i14;
        Object[] objArr;
        long[] jArr;
        Object[] objArr2;
        long[] jArr2;
        int i15;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        int i16;
        Object obj;
        Object obj2;
        C۰۲۰۷q r5 = this;
        P p5 = r5.f۲۸۲۳m;
        int i17 = p5.f۲۶۷۳a[p5.f۲۶۷۴b - 2] - 1;
        boolean z4 = r5.f۲۸۰۹O;
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (z4) {
            J0 j3 = r5.f۲۸۰۲H;
            int i18 = j3.f۲۶۵۶u;
            iHashCode2 = j3.f۲۶۳۷b[j3.p(i18) * 5];
            J0 j4 = r5.f۲۸۰۲H;
            int iP = j4.p(i18);
            if (C۰۱۸۱d.l(j4.f۲۶۳۷b, iP)) {
                Object[] objArr5 = j4.f۲۶۳۸c;
                int[] iArr = j4.f۲۶۳۷b;
                int i19 = iP * 5;
                obj = objArr5[C۰۱۸۱d.A(iArr[i19 + 1] >> 30) + iArr[i19 + 4]];
            } else {
                obj = null;
            }
            J0 j5 = r5.f۲۸۰۲H;
            int iP2 = j5.p(i18);
            if (C۰۱۸۱d.k(j5.f۲۶۳۷b, iP2)) {
                Object[] objArr6 = j5.f۲۶۳۸c;
                int[] iArr2 = j5.f۲۶۳۷b;
                obj2 = objArr6[C۰۱۸۱d.A(iArr2[(iP2 * 5) + 1] >> 29) + j5.f(iArr2, iP2)];
            } else {
                obj2 = x3;
            }
            if (obj == null) {
                if (obj2 != null && iHashCode2 == 207 && !obj2.equals(x3)) {
                    iHashCode2 = obj2.hashCode();
                }
                iRotateRight = Integer.rotateRight(i17 ^ r5.f۲۸۱۰P, 3);
                iHashCode = Integer.hashCode(iHashCode2);
                iHashCode3 = iRotateRight ^ iHashCode;
            } else {
                iOrdinal = obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode();
                iHashCode3 = Integer.hashCode(iOrdinal) ^ Integer.rotateRight(r5.f۲۸۱۰P, 3);
            }
        } else {
            G0 g3 = r5.f۲۸۰۰F;
            int i20 = g3.f۲۶۱۲i;
            int[] iArr3 = g3.f۲۶۰۵b;
            int i21 = iArr3[i20 * 5];
            Object objJ = g3.j(iArr3, i20);
            G0 g4 = r5.f۲۸۰۰F;
            Object objB = g4.b(g4.f۲۶۰۵b, i20);
            if (objJ == null) {
                if (objB == null || i21 != 207 || objB.equals(x3)) {
                    iRotateRight = Integer.rotateRight(i17 ^ r5.f۲۸۱۰P, 3);
                    iHashCode = Integer.hashCode(i21);
                } else {
                    iHashCode2 = objB.hashCode();
                    iRotateRight = Integer.rotateRight(i17 ^ r5.f۲۸۱۰P, 3);
                    iHashCode = Integer.hashCode(iHashCode2);
                }
                iHashCode3 = iRotateRight ^ iHashCode;
            } else {
                iOrdinal = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
                iHashCode3 = Integer.hashCode(iOrdinal) ^ Integer.rotateRight(r5.f۲۸۱۰P, 3);
            }
        }
        r5.f۲۸۱۰P = Integer.rotateRight(iHashCode3, 3);
        int i22 = r5.f۲۸۲۱k;
        C۰۲۰۴o0 r6 = r5.f۲۸۱۹i;
        ArrayList arrayList4 = r5.f۲۸۲۸r;
        C۰۲۴۵b r10 = r5.f۲۸۰۶L;
        if (r6 != null) {
            List list2 = r6.f۲۷۸۸a;
            if (list2.size() > 0) {
                ArrayList arrayList5 = r6.f۲۷۹۱d;
                HashSet hashSet = new HashSet(arrayList5.size());
                int size = arrayList5.size();
                for (int i23 = 0; i23 < size; i23++) {
                    hashSet.add(arrayList5.get(i23));
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList5.size();
                int size3 = list2.size();
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (i26 < size3) {
                    T t4 = (T) list2.get(i26);
                    boolean zContains = hashSet.contains(t4);
                    hashSet = hashSet;
                    p۰۳۱j.q qVar = r6.f۲۷۹۲e;
                    size3 = size3;
                    int i27 = r6.f۲۷۸۹b;
                    if (zContains) {
                        p4 = p5;
                        if (!linkedHashSet2.contains(t4)) {
                            if (i25 < size2) {
                                T t5 = (T) arrayList5.get(i25);
                                if (t5 != t4) {
                                    M m3 = (M) qVar.f(t5.f۲۶۹۴c);
                                    int i28 = m3 != null ? m3.f۲۶۶۳b : -1;
                                    linkedHashSet2.add(t5);
                                    if (i28 != i24) {
                                        linkedHashSet = linkedHashSet2;
                                        M m4 = (M) qVar.f(t5.f۲۶۹۴c);
                                        int i29 = m4 != null ? m4.f۲۶۶۴c : t5.f۲۶۹۵d;
                                        r24 = r6;
                                        int i30 = i28 + i27;
                                        int i31 = i27 + i24;
                                        if (i29 > 0) {
                                            arrayList3 = arrayList5;
                                            int i32 = r10.f۳۳۶۶l;
                                            if (i32 > 0) {
                                                i14 = size2;
                                                arrayList2 = arrayList4;
                                                if (r10.f۳۳۶۴j == i30 - i32 && r10.f۳۳۶۵k == i31 - i32) {
                                                    r10.f۳۳۶۶l = i32 + i29;
                                                }
                                            } else {
                                                arrayList2 = arrayList4;
                                                i14 = size2;
                                            }
                                            r10.g();
                                            r10.f۳۳۶۴j = i30;
                                            r10.f۳۳۶۵k = i31;
                                            r10.f۳۳۶۶l = i29;
                                        } else {
                                            arrayList2 = arrayList4;
                                            arrayList3 = arrayList5;
                                            i14 = size2;
                                            r10.getClass();
                                        }
                                        char c3 = 7;
                                        if (i28 <= i24) {
                                            t3 = t5;
                                            r34 = r10;
                                            list = list2;
                                            if (i24 > i28) {
                                                Object[] objArr7 = qVar.f۸۶۰۸c;
                                                long[] jArr5 = qVar.f۸۶۰۶a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i33 = 0;
                                                    while (true) {
                                                        long j6 = jArr5[i33];
                                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i34 = 8 - ((~(i33 - length)) >>> 31);
                                                            int i35 = 0;
                                                            while (i35 < i34) {
                                                                if ((j6 & 255) < 128) {
                                                                    M m5 = (M) objArr7[(i33 << 3) + i35];
                                                                    objArr2 = objArr7;
                                                                    int i36 = m5.f۲۶۶۳b;
                                                                    jArr2 = jArr5;
                                                                    if (i28 <= i36 && i36 < i28 + i29) {
                                                                        i15 = (i36 - i28) + i24;
                                                                    } else if (i28 + 1 <= i36 && i36 < i24) {
                                                                        i15 = i36 - i29;
                                                                    }
                                                                    m5.f۲۶۶۳b = i15;
                                                                } else {
                                                                    objArr2 = objArr7;
                                                                    jArr2 = jArr5;
                                                                }
                                                                j6 >>= 8;
                                                                i35++;
                                                                objArr7 = objArr2;
                                                                jArr5 = jArr2;
                                                            }
                                                            objArr = objArr7;
                                                            jArr = jArr5;
                                                            if (i34 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr7;
                                                            jArr = jArr5;
                                                        }
                                                        if (i33 == length) {
                                                            break;
                                                        }
                                                        i33++;
                                                        objArr7 = objArr;
                                                        jArr5 = jArr;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr8 = qVar.f۸۶۰۸c;
                                            long[] jArr6 = qVar.f۸۶۰۶a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                r34 = r10;
                                                list = list2;
                                                int i37 = 0;
                                                while (true) {
                                                    long j7 = jArr6[i37];
                                                    t3 = t5;
                                                    if ((((~j7) << c3) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i38 = 8 - ((~(i37 - length2)) >>> 31);
                                                        int i39 = 0;
                                                        while (i39 < i38) {
                                                            if ((j7 & 255) < 128) {
                                                                M m6 = (M) objArr8[(i37 << 3) + i39];
                                                                objArr4 = objArr8;
                                                                int i40 = m6.f۲۶۶۳b;
                                                                jArr4 = jArr6;
                                                                if (i28 <= i40 && i40 < i28 + i29) {
                                                                    i16 = (i40 - i28) + i24;
                                                                } else if (i24 <= i40 && i40 < i28) {
                                                                    i16 = i40 + i29;
                                                                }
                                                                m6.f۲۶۶۳b = i16;
                                                            } else {
                                                                objArr4 = objArr8;
                                                                jArr4 = jArr6;
                                                            }
                                                            j7 >>= 8;
                                                            i39++;
                                                            objArr8 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr8;
                                                        jArr3 = jArr6;
                                                        if (i38 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr8;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i37 == length2) {
                                                        break;
                                                    }
                                                    i37++;
                                                    t5 = t3;
                                                    objArr8 = objArr3;
                                                    jArr6 = jArr3;
                                                    c3 = 7;
                                                }
                                            } else {
                                                t3 = t5;
                                                r34 = r10;
                                                list = list2;
                                            }
                                        }
                                    } else {
                                        t3 = t5;
                                        linkedHashSet = linkedHashSet2;
                                        r24 = r6;
                                        arrayList2 = arrayList4;
                                        r34 = r10;
                                        list = list2;
                                        arrayList3 = arrayList5;
                                        i14 = size2;
                                    }
                                } else {
                                    t3 = t5;
                                    linkedHashSet = linkedHashSet2;
                                    r24 = r6;
                                    arrayList2 = arrayList4;
                                    r34 = r10;
                                    list = list2;
                                    arrayList3 = arrayList5;
                                    i14 = size2;
                                    i26++;
                                }
                                i25++;
                                T t6 = t3;
                                M m7 = (M) qVar.f(t6.f۲۶۹۴c);
                                i24 += m7 != null ? m7.f۲۶۶۴c : t6.f۲۶۹۵d;
                                r5 = this;
                                p5 = p4;
                                linkedHashSet2 = linkedHashSet;
                                r6 = r24;
                                arrayList5 = arrayList3;
                                size2 = i14;
                                arrayList4 = arrayList2;
                                r10 = r34;
                                list2 = list;
                            } else {
                                r5 = this;
                                p5 = p4;
                            }
                        }
                    } else {
                        p4 = p5;
                        M m8 = (M) qVar.f(t4.f۲۶۹۴c);
                        r10.i((m8 != null ? m8.f۲۶۶۳b : -1) + i27, t4.f۲۶۹۵d);
                        int i41 = t4.f۲۶۹۴c;
                        r6.a(i41, 0);
                        r10.f۳۳۶۰f = (i41 - r10.f۳۳۵۵a.f۲۸۰۰F.f۲۶۱۰g) + r10.f۳۳۶۰f;
                        r5.f۲۸۰۰F.k(i41);
                        M();
                        r5.f۲۸۰۰F.l();
                        C۰۱۸۱d.q(arrayList4, i41, C۰۱۸۱d.j(r5.f۲۸۰۰F.f۲۶۰۵b, i41) + i41);
                    }
                    i26++;
                    p5 = p4;
                }
                p3 = p5;
                arrayList = arrayList4;
                C۰۲۴۵b r35 = r10;
                r35.g();
                if (list2.size() > 0) {
                    r5 = this;
                    G0 g5 = r5.f۲۸۰۰F;
                    r4 = r35;
                    r4.f۳۳۶۰f = (g5.f۲۶۱۱h - r4.f۳۳۵۵a.f۲۸۰۰F.f۲۶۱۰g) + r4.f۳۳۶۰f;
                    g5.m();
                } else {
                    r5 = this;
                    r4 = r35;
                }
            } else {
                p3 = p5;
                arrayList = arrayList4;
                r4 = r10;
            }
        } else {
            p3 = p5;
            arrayList = arrayList4;
            r4 = r10;
        }
        int i42 = r5.f۲۸۲۰j;
        while (true) {
            G0 g6 = r5.f۲۸۰۰F;
            if (g6.f۲۶۱۴k > 0 || (i13 = g6.f۲۶۱۰g) == g6.f۲۶۱۱h) {
                break;
            }
            int i43 = i22;
            C۰۲۰۷q r7 = r5;
            M();
            r4.i(i42, r7.f۲۸۰۰F.l());
            ArrayList arrayList6 = arrayList;
            C۰۱۸۱d.q(arrayList6, i13, r7.f۲۸۰۰F.f۲۶۱۰g);
            r5 = r7;
            i22 = i43;
            arrayList = arrayList6;
        }
        boolean z5 = r5.f۲۸۰۹O;
        String str2 = " object arguments (";
        if (z5) {
            if (z3) {
                C۰۲۴۶c r8 = r5.f۲۸۰۸N;
                I.H h4 = r8.f۳۳۶۸k;
                if (!h4.G0()) {
                    C۰۱۸۱d.y("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw null;
                }
                if (h4.F0()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                I.G[] gArr = h4.f۳۳۴۶j;
                int i44 = h4.f۳۳۴۷k - 1;
                h4.f۳۳۴۷k = i44;
                I.G g7 = gArr[i44];
                p۰۴۵m2.j.c(g7);
                h4.f۳۳۴۶j[h4.f۳۳۴۷k] = null;
                I.H h5 = r8.f۳۳۶۷j;
                h5.J0(g7);
                int i45 = h4.f۳۳۵۱o;
                int i46 = h5.f۳۳۵۱o;
                int i47 = 0;
                while (true) {
                    i11 = g7.f۳۳۴۵b;
                    if (i47 >= i11) {
                        break;
                    }
                    i46--;
                    i45--;
                    Object[] objArr9 = h5.f۳۳۵۰n;
                    String str3 = str2;
                    Object[] objArr10 = h4.f۳۳۵۰n;
                    objArr9[i46] = objArr10[i45];
                    objArr10[i45] = null;
                    i47++;
                    str2 = str3;
                }
                str = str2;
                int i48 = h4.f۳۳۴۹m;
                int i49 = h5.f۳۳۴۹m;
                int i50 = 0;
                while (true) {
                    i12 = g7.f۳۳۴۴a;
                    if (i50 >= i12) {
                        break;
                    }
                    i49--;
                    i48--;
                    int[] iArr4 = h5.f۳۳۴۸l;
                    I.H h6 = h5;
                    int[] iArr5 = h4.f۳۳۴۸l;
                    iArr4[i49] = iArr5[i48];
                    iArr5[i48] = 0;
                    i50++;
                    h5 = h6;
                }
                h4.f۳۳۵۱o -= i11;
                h4.f۳۳۴۹m -= i12;
                i22 = 1;
            } else {
                str = " object arguments (";
            }
            G0 g8 = r5.f۲۸۰۰F;
            int i51 = g8.f۲۶۱۴k;
            if (i51 <= 0) {
                C۰۱۸۱d.X("Unbalanced begin/end empty");
                throw null;
            }
            g8.f۲۶۱۴k = i51 - 1;
            J0 j8 = r5.f۲۸۰۲H;
            int i52 = j8.f۲۶۵۶u;
            j8.i();
            if (r5.f۲۸۰۰F.f۲۶۱۴k > 0) {
                r14 = r5;
            } else {
                int i53 = (-2) - i52;
                r5.f۲۸۰۲H.j();
                r5.f۲۸۰۲H.e(true);
                C۰۱۷۹c r9 = r5.f۲۸۰۷M;
                if (r5.f۲۸۰۸N.f۳۳۶۷j.F0()) {
                    H0 h1 = r5.f۲۸۰۱G;
                    r4.f();
                    r4.h(false);
                    G0 g9 = r4.f۳۳۵۵a.f۲۸۰۰F;
                    if (g9.f۲۶۰۶c > 0) {
                        int i54 = g9.f۲۶۱۲i;
                        P p6 = r4.f۳۳۵۸d;
                        int i55 = p6.f۲۶۷۴b;
                        if ((i55 > 0 ? p6.f۲۶۷۳a[i55 - 1] : -2) != i54) {
                            if (!r4.f۳۳۵۷c && r4.f۳۳۵۹e) {
                                r4.h(false);
                                C۰۲۴۴a r11 = r4.f۳۳۵۶b;
                                r11.getClass();
                                r11.f۳۳۵۴j.I0(I.p.f۳۳۸۱c);
                                r4.f۳۳۵۷c = true;
                            }
                            if (i54 > 0) {
                                C۰۱۷۹c r12 = g9.a(i54);
                                p6.b(i54);
                                r4.h(false);
                                C۰۲۴۴a r13 = r4.f۳۳۵۶b;
                                r13.getClass();
                                I.o oVar = I.o.f۳۳۸۰c;
                                I.H h7 = r13.f۳۳۵۴j;
                                h7.J0(oVar);
                                p۰۰۰a.a.i0(h7, 0, r12);
                                int i56 = h7.f۳۳۵۲p;
                                int i57 = oVar.f۳۳۴۴a;
                                int iC1 = I.H.C0(h7, i57);
                                int i58 = oVar.f۳۳۴۵b;
                                if (i56 != iC1 || h7.f۳۳۵۳q != I.H.C0(h7, i58)) {
                                    int i59 = 1;
                                    StringBuilder sb2 = new StringBuilder();
                                    int i60 = 0;
                                    int i61 = 0;
                                    while (i60 < i57) {
                                        if ((h7.f۳۳۵۲p & (i59 << i60)) != 0) {
                                            if (i61 > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(oVar.b(i60));
                                            i61++;
                                        }
                                        i60++;
                                        i59 = 1;
                                    }
                                    String string = sb2.toString();
                                    StringBuilder sbM2 = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
                                    int i62 = 0;
                                    for (int i63 = 0; i63 < i58; i63++) {
                                        if (((1 << i63) & h7.f۳۳۵۳q) != 0) {
                                            if (i61 > 0) {
                                                sbM2.append(", ");
                                            }
                                            sbM2.append(oVar.c(i63));
                                            i62++;
                                        }
                                    }
                                    String string2 = sbM2.toString();
                                    p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                    sb3.append(oVar);
                                    sb3.append(". Not all arguments were provided. Missing ");
                                    A.k.r(sb3, i61, " int arguments (", string, ") and ");
                                    A.k.u(sb3, i62, str, string2, ").");
                                    throw null;
                                }
                                r4.f۳۳۵۷c = true;
                            }
                        }
                        String str4 = str;
                        r4.g();
                        C۰۲۴۴a r15 = r4.f۳۳۵۶b;
                        r15.getClass();
                        rVar = I.r.f۳۳۸۷c;
                        h3 = r15.f۳۳۵۴j;
                        h3.J0(rVar);
                        p۰۰۰a.a.i0(h3, 0, r9);
                        p۰۰۰a.a.i0(h3, 1, h1);
                        i4 = h3.f۳۳۵۲p;
                        i5 = rVar.f۳۳۴۴a;
                        iC0 = I.H.C0(h3, i5);
                        i6 = rVar.f۳۳۴۵b;
                        if (i4 == iC0 || h3.f۳۳۵۳q != I.H.C0(h3, i6)) {
                            sb = new StringBuilder();
                            i7 = 0;
                            i8 = 0;
                            while (i7 < i5) {
                                int i64 = i5;
                                if (((1 << i7) & h3.f۳۳۵۲p) == 0) {
                                    if (i8 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(rVar.b(i7));
                                    i8++;
                                }
                                i7++;
                                i5 = i64;
                            }
                            String string3 = sb.toString();
                            sbM = A.k.m(string3, "StringBuilder().apply(builderAction).toString()");
                            i9 = 0;
                            i10 = 0;
                            while (i10 < i6) {
                                int i65 = i6;
                                if (((1 << i10) & h3.f۳۳۵۳q) == 0) {
                                    if (i8 > 0) {
                                        sbM.append(", ");
                                    }
                                    sbM.append(rVar.c(i10));
                                    i9++;
                                }
                                i10++;
                                i6 = i65;
                            }
                            String string4 = sbM.toString();
                            p۰۴۵m2.j.e(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(rVar);
                            sb4.append(". Not all arguments were provided. Missing ");
                            A.k.r(sb4, i8, " int arguments (", string3, ") and ");
                            A.k.u(sb4, i9, str4, string4, ").");
                            throw null;
                        }
                        r14 = r5;
                    } else {
                        i22 = i22;
                    }
                    String str5 = str;
                    r4.g();
                    C۰۲۴۴a r16 = r4.f۳۳۵۶b;
                    r16.getClass();
                    rVar = I.r.f۳۳۸۷c;
                    h3 = r16.f۳۳۵۴j;
                    h3.J0(rVar);
                    p۰۰۰a.a.i0(h3, 0, r9);
                    p۰۰۰a.a.i0(h3, 1, h1);
                    i4 = h3.f۳۳۵۲p;
                    i5 = rVar.f۳۳۴۴a;
                    iC0 = I.H.C0(h3, i5);
                    i6 = rVar.f۳۳۴۵b;
                    if (i4 == iC0) {
                    }
                    sb = new StringBuilder();
                    i7 = 0;
                    i8 = 0;
                    while (i7 < i5) {
                        int i66 = i5;
                        if (((1 << i7) & h3.f۳۳۵۲p) == 0) {
                            if (i8 > 0) {
                                sb.append(", ");
                            }
                            sb.append(rVar.b(i7));
                            i8++;
                        }
                        i7++;
                        i5 = i66;
                    }
                    String string5 = sb.toString();
                    sbM = A.k.m(string5, "StringBuilder().apply(builderAction).toString()");
                    i9 = 0;
                    i10 = 0;
                    while (i10 < i6) {
                        int i67 = i6;
                        if (((1 << i10) & h3.f۳۳۵۳q) == 0) {
                            if (i8 > 0) {
                                sbM.append(", ");
                            }
                            sbM.append(rVar.c(i10));
                            i9++;
                        }
                        i10++;
                        i6 = i67;
                    }
                    String string6 = sbM.toString();
                    p۰۴۵m2.j.e(string6, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(rVar);
                    sb5.append(". Not all arguments were provided. Missing ");
                    A.k.r(sb5, i8, " int arguments (", string5, ") and ");
                    A.k.u(sb5, i9, str5, string6, ").");
                    throw null;
                }
                i22 = i22;
                i53 = i53;
                String str6 = str;
                H0 h8 = r5.f۲۸۰۱G;
                C۰۲۴۶c r17 = r5.f۲۸۰۸N;
                r4.f();
                r4.h(false);
                G0 g10 = r4.f۳۳۵۵a.f۲۸۰۰F;
                if (g10.f۲۶۰۶c > 0) {
                    int i68 = g10.f۲۶۱۲i;
                    P p7 = r4.f۳۳۵۸d;
                    int i69 = p7.f۲۶۷۴b;
                    if ((i69 > 0 ? p7.f۲۶۷۳a[i69 - 1] : -2) != i68) {
                        if (!r4.f۳۳۵۷c && r4.f۳۳۵۹e) {
                            r4.h(false);
                            C۰۲۴۴a r18 = r4.f۳۳۵۶b;
                            r18.getClass();
                            r18.f۳۳۵۴j.I0(I.p.f۳۳۸۱c);
                            r4.f۳۳۵۷c = true;
                        }
                        if (i68 > 0) {
                            C۰۱۷۹c r19 = g10.a(i68);
                            p7.b(i68);
                            r4.h(false);
                            C۰۲۴۴a r20 = r4.f۳۳۵۶b;
                            r20.getClass();
                            I.o oVar2 = I.o.f۳۳۸۰c;
                            I.H h9 = r20.f۳۳۵۴j;
                            h9.J0(oVar2);
                            p۰۰۰a.a.i0(h9, 0, r19);
                            int i70 = h9.f۳۳۵۲p;
                            int i71 = oVar2.f۳۳۴۴a;
                            int iC2 = I.H.C0(h9, i71);
                            int i72 = oVar2.f۳۳۴۵b;
                            if (i70 != iC2 || h9.f۳۳۵۳q != I.H.C0(h9, i72)) {
                                int i73 = 1;
                                StringBuilder sb6 = new StringBuilder();
                                int i74 = 0;
                                int i75 = 0;
                                while (i74 < i71) {
                                    if (((i73 << i74) & h9.f۳۳۵۲p) != 0) {
                                        if (i75 > 0) {
                                            sb6.append(", ");
                                        }
                                        sb6.append(oVar2.b(i74));
                                        i75++;
                                    }
                                    i74++;
                                    i73 = 1;
                                }
                                String string7 = sb6.toString();
                                StringBuilder sbM3 = A.k.m(string7, "StringBuilder().apply(builderAction).toString()");
                                int i76 = 0;
                                int i77 = 0;
                                while (i76 < i72) {
                                    int i78 = i72;
                                    if (((1 << i76) & h9.f۳۳۵۳q) != 0) {
                                        if (i75 > 0) {
                                            sbM3.append(", ");
                                        }
                                        sbM3.append(oVar2.c(i76));
                                        i77++;
                                    }
                                    i76++;
                                    i72 = i78;
                                }
                                String string8 = sbM3.toString();
                                p۰۴۵m2.j.e(string8, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb7 = new StringBuilder("Error while pushing ");
                                sb7.append(oVar2);
                                sb7.append(". Not all arguments were provided. Missing ");
                                A.k.r(sb7, i75, " int arguments (", string7, ") and ");
                                A.k.u(sb7, i77, str6, string8, ").");
                                throw null;
                            }
                            r4.f۳۳۵۷c = true;
                        }
                    }
                } else {
                    r17 = r17;
                }
                r4.g();
                C۰۲۴۴a r21 = r4.f۳۳۵۶b;
                r21.getClass();
                I.s sVar = I.s.f۳۳۸۸c;
                I.H h10 = r21.f۳۳۵۴j;
                h10.J0(sVar);
                p۰۰۰a.a.i0(h10, 0, r9);
                p۰۰۰a.a.i0(h10, 1, h8);
                p۰۰۰a.a.i0(h10, 2, r17);
                int i79 = h10.f۳۳۵۲p;
                int i80 = sVar.f۳۳۴۴a;
                int iC3 = I.H.C0(h10, i80);
                int i81 = sVar.f۳۳۴۵b;
                if (i79 != iC3 || h10.f۳۳۵۳q != I.H.C0(h10, i81)) {
                    StringBuilder sb8 = new StringBuilder();
                    int i82 = 0;
                    int i83 = 0;
                    while (i82 < i80) {
                        int i84 = i80;
                        if (((1 << i82) & h10.f۳۳۵۲p) != 0) {
                            if (i83 > 0) {
                                sb8.append(", ");
                            }
                            sb8.append(sVar.b(i82));
                            i83++;
                        }
                        i82++;
                        i80 = i84;
                    }
                    String string9 = sb8.toString();
                    StringBuilder sbM4 = A.k.m(string9, "StringBuilder().apply(builderAction).toString()");
                    int i85 = 0;
                    int i86 = 0;
                    while (i85 < i81) {
                        int i87 = i81;
                        if (((1 << i85) & h10.f۳۳۵۳q) != 0) {
                            if (i83 > 0) {
                                sbM4.append(", ");
                            }
                            sbM4.append(sVar.c(i85));
                            i86++;
                        }
                        i85++;
                        i81 = i87;
                    }
                    String string10 = sbM4.toString();
                    p۰۴۵m2.j.e(string10, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb9 = new StringBuilder("Error while pushing ");
                    sb9.append(sVar);
                    sb9.append(". Not all arguments were provided. Missing ");
                    A.k.r(sb9, i83, " int arguments (", string9, ") and ");
                    A.k.u(sb9, i86, str6, string10, ").");
                    throw null;
                }
                r14 = this;
                r14.f۲۸۰۸N = new C۰۲۴۶c();
                r14.f۲۸۰۹O = false;
                if (r14.f۲۸۱۳c.f۲۶۲۲i == 0) {
                    i22 = i22;
                } else {
                    int i88 = i53;
                    r14.g0(i88, 0);
                    i22 = i22;
                    r14.h0(i88, i22);
                }
            }
            i3 = i22;
            r3 = r14;
        } else {
            z5 = z5;
            if (z3) {
                r4.e();
            }
            G0 g11 = this.f۲۸۰۰F;
            int i89 = g11.f۲۶۱۶m - g11.f۲۶۱۵l;
            if (i89 <= 0) {
                i22 = i22;
            } else if (i89 > 0) {
                r4.h(false);
                G0 g12 = r4.f۳۳۵۵a.f۲۸۰۰F;
                if (g12.f۲۶۰۶c > 0) {
                    int i90 = g12.f۲۶۱۲i;
                    P p8 = r4.f۳۳۵۸d;
                    int i91 = p8.f۲۶۷۴b;
                    if ((i91 > 0 ? p8.f۲۶۷۳a[i91 - 1] : -2) != i90) {
                        if (!r4.f۳۳۵۷c && r4.f۳۳۵۹e) {
                            r4.h(false);
                            C۰۲۴۴a r22 = r4.f۳۳۵۶b;
                            r22.getClass();
                            r22.f۳۳۵۴j.I0(I.p.f۳۳۸۱c);
                            r4.f۳۳۵۷c = true;
                        }
                        if (i90 > 0) {
                            C۰۱۷۹c r23 = g12.a(i90);
                            p8.b(i90);
                            r4.h(false);
                            C۰۲۴۴a r25 = r4.f۳۳۵۶b;
                            r25.getClass();
                            I.o oVar3 = I.o.f۳۳۸۰c;
                            I.H h11 = r25.f۳۳۵۴j;
                            h11.J0(oVar3);
                            p۰۰۰a.a.i0(h11, 0, r23);
                            int i92 = h11.f۳۳۵۲p;
                            int i93 = oVar3.f۳۳۴۴a;
                            int iC4 = I.H.C0(h11, i93);
                            int i94 = oVar3.f۳۳۴۵b;
                            if (i92 != iC4 || h11.f۳۳۵۳q != I.H.C0(h11, i94)) {
                                int i95 = 1;
                                StringBuilder sb10 = new StringBuilder();
                                int i96 = 0;
                                int i97 = 0;
                                while (i96 < i93) {
                                    if (((i95 << i96) & h11.f۳۳۵۲p) != 0) {
                                        if (i97 > 0) {
                                            sb10.append(", ");
                                        }
                                        sb10.append(oVar3.b(i96));
                                        i97++;
                                    }
                                    i96++;
                                    i95 = 1;
                                }
                                String string11 = sb10.toString();
                                StringBuilder sbM5 = A.k.m(string11, "StringBuilder().apply(builderAction).toString()");
                                int i98 = 0;
                                int i99 = 0;
                                while (i98 < i94) {
                                    int i100 = i94;
                                    if (((1 << i98) & h11.f۳۳۵۳q) != 0) {
                                        if (i97 > 0) {
                                            sbM5.append(", ");
                                        }
                                        sbM5.append(oVar3.c(i98));
                                        i99++;
                                    }
                                    i98++;
                                    i94 = i100;
                                }
                                String string12 = sbM5.toString();
                                p۰۴۵m2.j.e(string12, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb11 = new StringBuilder("Error while pushing ");
                                sb11.append(oVar3);
                                sb11.append(". Not all arguments were provided. Missing ");
                                A.k.r(sb11, i97, " int arguments (", string11, ") and ");
                                A.k.u(sb11, i99, " object arguments (", string12, ").");
                                throw null;
                            }
                            r4.f۳۳۵۷c = true;
                        }
                    }
                } else {
                    i22 = i22;
                }
                C۰۲۴۴a r26 = r4.f۳۳۵۶b;
                r26.getClass();
                I.B b3 = I.B.f۳۳۳۹c;
                I.H h12 = r26.f۳۳۵۴j;
                h12.J0(b3);
                p۰۰۰a.a.h0(h12, 0, i89);
                int i101 = h12.f۳۳۵۲p;
                int i102 = b3.f۳۳۴۴a;
                int iC5 = I.H.C0(h12, i102);
                int i103 = b3.f۳۳۴۵b;
                if (i101 != iC5 || h12.f۳۳۵۳q != I.H.C0(h12, i103)) {
                    StringBuilder sb12 = new StringBuilder();
                    int i104 = 0;
                    for (int i105 = 0; i105 < i102; i105++) {
                        if (((1 << i105) & h12.f۳۳۵۲p) != 0) {
                            if (i104 > 0) {
                                sb12.append(", ");
                            }
                            sb12.append(b3.b(i105));
                            i104++;
                        }
                    }
                    String string13 = sb12.toString();
                    StringBuilder sbM6 = A.k.m(string13, "StringBuilder().apply(builderAction).toString()");
                    int i106 = 0;
                    int i107 = 0;
                    while (i106 < i103) {
                        int i108 = i103;
                        if (((1 << i106) & h12.f۳۳۵۳q) != 0) {
                            if (i104 > 0) {
                                sbM6.append(", ");
                            }
                            sbM6.append(b3.c(i106));
                            i107++;
                        }
                        i106++;
                        i103 = i108;
                    }
                    String string14 = sbM6.toString();
                    p۰۴۵m2.j.e(string14, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb13 = new StringBuilder("Error while pushing ");
                    sb13.append(b3);
                    sb13.append(". Not all arguments were provided. Missing ");
                    A.k.r(sb13, i104, " int arguments (", string13, ") and ");
                    A.k.u(sb13, i107, " object arguments (", string14, ").");
                    throw null;
                }
            } else {
                i22 = i22;
                r4.getClass();
            }
            int i109 = r4.f۳۳۵۵a.f۲۸۰۰F.f۲۶۱۲i;
            P p9 = r4.f۳۳۵۸d;
            int i110 = p9.f۲۶۷۴b;
            if ((i110 > 0 ? p9.f۲۶۷۳a[i110 - 1] : -1) > i109) {
                C۰۱۸۱d.y("Missed recording an endGroup");
                throw null;
            }
            if ((i110 > 0 ? p9.f۲۶۷۳a[i110 - 1] : -1) == i109) {
                r4.h(false);
                p9.a();
                C۰۲۴۴a r27 = r4.f۳۳۵۶b;
                r27.getClass();
                r27.f۳۳۵۴j.I0(I.m.f۳۳۷۸c);
            }
            r3 = this;
            int i111 = r3.f۲۸۰۰F.f۲۶۱۲i;
            i3 = i22;
            if (i3 != r3.l0(i111)) {
                r3.h0(i111, i3);
            }
            if (z3) {
                i3 = 1;
            }
            r3.f۲۸۰۰F.d();
            r4.g();
        }
        ArrayList arrayList7 = r3.f۲۸۱۸h.f۲۷۲۸h;
        C۰۲۰۴o0 r28 = (C۰۲۰۴o0) arrayList7.remove(arrayList7.size() - 1);
        if (r28 != null && !z5) {
            r28.f۲۷۹۰c++;
        }
        r3.f۲۸۱۹i = r28;
        r3.f۲۸۲۰j = p3.a() + i3;
        r3.f۲۸۲۲l = p3.a();
        r3.f۲۸۲۱k = p3.a() + i3;
    }

    public final void s() {
        r(false);
        C۰۲۱۵u0 r3 = C();
        if (r3 != null) {
            int i3 = r3.f۲۸۶۰a;
            if ((i3 & 1) != 0) {
                r3.f۲۸۶۰a = i3 | 2;
            }
        }
    }

    public final void t() {
        r(true);
    }

    public final void u() {
        r(false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[LOOP:0: B:19:0x0042->B:31:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[EDGE_INSN: B:32:0x0089->B:33:0x008a BREAK  A[LOOP:0: B:19:0x0042->B:31:0x0085]] */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0089 A[SYNTHETIC] */
    public final C۰۲۱۵u0 v() {
        C۰۲۱۵u0 r3;
        C۰۲۱۵u0 r4;
        C۰۱۷۹c r5;
        C۰۲۱۳t0 r6;
        X0 x3 = this.f۲۷۹۸D;
        if (!x3.f۲۷۲۸h.isEmpty()) {
            ArrayList arrayList = x3.f۲۷۲۸h;
            r3 = (C۰۲۱۵u0) arrayList.remove(arrayList.size() - 1);
        } else {
            r3 = null;
        }
        if (r3 != null) {
            r3.f۲۸۶۰a &= -9;
        }
        if (r3 != null) {
            int i3 = this.f۲۷۹۶A;
            p۰۳۱j.v vVar = r3.f۲۸۶۵f;
            if (vVar == null || (r3.f۲۸۶۰a & 16) != 0) {
                r6 = null;
                break;
            }
            Object[] objArr = vVar.f۸۶۳۵b;
            int[] iArr = vVar.f۸۶۳۶c;
            long[] jArr = vVar.f۸۶۳۴a;
            int length = jArr.length - 2;
            if (length < 0) {
                r6 = null;
                break;
            }
            int i4 = 0;
            loop0: while (true) {
                long j3 = jArr[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j3 & 255) < 128) {
                            int i7 = (i4 << 3) + i6;
                            Object obj = objArr[i7];
                            if (iArr[i7] != i3) {
                                r6 = new C۰۲۱۳t0(i3, 0, r3, vVar);
                                break loop0;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i5 == 8) {
                        if (i4 == length) {
                            i4++;
                        }
                    }
                    r6 = null;
                    break;
                }
                if (i4 == length) {
                    r6 = null;
                    break;
                }
                i4++;
            }
            if (r6 != null) {
                C۰۲۴۴a r7 = this.f۲۸۰۶L.f۳۳۵۶b;
                r7.getClass();
                I.l lVar = I.l.f۳۳۷۷c;
                I.H h3 = r7.f۳۳۵۴j;
                h3.J0(lVar);
                p۰۰۰a.a.i0(h3, 0, r6);
                p۰۰۰a.a.i0(h3, 1, this.f۲۸۱۷g);
                int i8 = h3.f۳۳۵۲p;
                int i9 = lVar.f۳۳۴۴a;
                int iC0 = I.H.C0(h3, i9);
                int i10 = lVar.f۳۳۴۵b;
                if (i8 != iC0 || h3.f۳۳۵۳q != I.H.C0(h3, i10)) {
                    StringBuilder sb = new StringBuilder();
                    int i11 = 0;
                    for (int i12 = 0; i12 < i9; i12++) {
                        if ((h3.f۳۳۵۲p & (1 << i12)) != 0) {
                            if (i11 > 0) {
                                sb.append(", ");
                            }
                            sb.append(lVar.b(i12));
                            i11++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
                    int i13 = 0;
                    for (int i14 = 0; i14 < i10; i14++) {
                        if ((h3.f۳۳۵۳q & (1 << i14)) != 0) {
                            if (i11 > 0) {
                                sbM.append(", ");
                            }
                            sbM.append(lVar.c(i14));
                            i13++;
                        }
                    }
                    String string2 = sbM.toString();
                    p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(lVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    A.k.r(sb2, i11, " int arguments (", string, ") and ");
                    A.k.u(sb2, i13, " object arguments (", string2, ").");
                    throw null;
                }
            }
        }
        if (r3 != null) {
            int i15 = r3.f۲۸۶۰a;
            if ((i15 & 16) == 0 && ((i15 & 1) != 0 || this.f۲۸۲۶p)) {
                if (r3.f۲۸۶۲c == null) {
                    if (this.f۲۸۰۹O) {
                        J0 j4 = this.f۲۸۰۲H;
                        r5 = j4.b(j4.f۲۶۵۶u);
                    } else {
                        G0 g3 = this.f۲۸۰۰F;
                        r5 = g3.a(g3.f۲۶۱۲i);
                    }
                    r3.f۲۸۶۲c = r5;
                }
                r3.f۲۸۶۰a &= -5;
                r4 = r3;
            } else {
                r4 = null;
            }
        } else {
            r4 = null;
        }
        r(false);
        return r4;
    }

    public final void w() {
        if (this.f۲۸۳۴x && this.f۲۸۰۰F.f۲۶۱۲i == this.f۲۸۳۵y) {
            this.f۲۸۳۵y = -1;
            this.f۲۸۳۴x = false;
        }
        r(false);
    }

    public final void x() {
        r(false);
        this.f۲۸۱۲b.b();
        r(false);
        C۰۲۴۵b r3 = this.f۲۸۰۶L;
        if (r3.f۳۳۵۷c) {
            r3.h(false);
            r3.h(false);
            C۰۲۴۴a r4 = r3.f۳۳۵۶b;
            r4.getClass();
            r4.f۳۳۵۴j.I0(I.m.f۳۳۷۸c);
            r3.f۳۳۵۷c = false;
        }
        r3.f();
        if (!(r3.f۳۳۵۸d.f۲۶۷۴b == 0)) {
            C۰۱۸۱d.y("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f۲۸۱۸h.f۲۷۲۸h.isEmpty()) {
            C۰۱۸۱d.y("Start/end imbalance");
            throw null;
        }
        j();
        this.f۲۸۰۰F.c();
        this.f۲۸۳۲v = this.f۲۸۳۳w.a() != 0;
    }

    public final void y(boolean z3, C۰۲۰۴o0 r4) {
        this.f۲۸۱۸h.f۲۷۲۸h.add(this.f۲۸۱۹i);
        this.f۲۸۱۹i = r4;
        int i3 = this.f۲۸۲۱k;
        P p3 = this.f۲۸۲۳m;
        p3.b(i3);
        p3.b(this.f۲۸۲۲l);
        p3.b(this.f۲۸۲۰j);
        if (z3) {
            this.f۲۸۲۰j = 0;
        }
        this.f۲۸۲۱k = 0;
        this.f۲۸۲۲l = 0;
    }

    public final void z() {
        H0 h1 = new H0();
        if (this.f۲۷۹۷B) {
            h1.c();
        }
        if (this.f۲۸۱۲b.c()) {
            h1.f۲۶۳۰q = new p۰۳۱j.q();
        }
        this.f۲۸۰۱G = h1;
        J0 j0I = h1.i();
        j0I.e(true);
        this.f۲۸۰۲H = j0I;
    }
}
