package Y;

import B.T;
import H.C۰۱۹۲i0;
import H.C۰۲۱۴u;
import H.G;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۵۶q0.AbstractC۰۷۲۳h;
import p۰۵۶q0.V;
import p۰۶۱s.v;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.E;
import p۰۶۲s0.b0;
import p۰۶۲s0.p0;
import p۰۶۴t.C۰۸۰۶i;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f۶۷۱۲a = new int[2];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void A(s sVar) {
        C۰۲۱۴u r3;
        T.p pVar = sVar.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        E eT = AbstractC۰۷۷۲g.t(sVar);
        T.p pVar2 = pVar;
        while (eT != null) {
            if ((((T.p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 5120) != 0) {
                while (pVar2 != null) {
                    int i3 = pVar2.f۶۴۷۲j;
                    if ((i3 & 5120) != 0) {
                        if (pVar2 != pVar && (i3 & 1024) != 0) {
                            return;
                        }
                        if ((i3 & 4096) != 0) {
                            ?? F3 = pVar2;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof c) {
                                    c cVar = (c) F3;
                                    cVar.f0(o(cVar));
                                } else if ((F3.f۶۴۷۲j & 4096) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                    T.p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                    int i4 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f۶۴۷۲j & 4096) != 0) {
                                            i4++;
                                            dVar = dVar;
                                            if (i4 == 1) {
                                                F3 = pVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new J.d(new T.p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.b(F3);
                                                    F3 = 0;
                                                }
                                                dVar.b(pVar3);
                                            }
                                        }
                                        pVar3 = pVar3.f۶۴۷۵m;
                                        F3 = F3;
                                        dVar = dVar;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                F3 = AbstractC۰۷۷۲g.f(dVar);
                            }
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
        }
    }

    public static final boolean B(s sVar) {
        Boolean boolC = C(sVar, 7);
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public static final Boolean C(s sVar, int i3) {
        Boolean boolValueOf;
        T tF = F(sVar);
        t tVar = new t(sVar, 1);
        try {
            if (tF.f۲۱۵b) {
                T.a(tF);
            }
            tF.f۲۱۵b = true;
            ((J.d) tF.f۲۱۷d).b(tVar);
            int iC = AbstractC۰۶۲۱j.c(w(sVar, i3));
            if (iC == 0) {
                boolValueOf = Boolean.valueOf(x(sVar));
            } else if (iC == 1) {
                boolValueOf = null;
            } else if (iC == 2) {
                boolValueOf = Boolean.TRUE;
            } else {
                if (iC != 3) {
                    throw new B1.c();
                }
                boolValueOf = null;
            }
            T.b(tF);
            return boolValueOf;
        } catch (Throwable th) {
            T.b(tF);
            throw th;
        }
    }

    public static final boolean D(s sVar, s sVar2) {
        T.p pVarF;
        T.p pVarF2;
        C۰۲۱۴u r3;
        C۰۲۱۴u r4;
        T.p pVar = sVar2.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        T.p pVar2 = pVar.f۶۴۷۴l;
        E eT = AbstractC۰۷۷۲g.t(sVar2);
        loop0: while (true) {
            if (eT == null) {
                pVarF = null;
                break;
            }
            if ((((T.p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 1024) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 1024) != 0) {
                        pVarF = pVar2;
                        J.d dVar = null;
                        while (pVarF != null) {
                            if (pVarF instanceof s) {
                                break loop0;
                            }
                            if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                int i3 = 0;
                                for (T.p pVar3 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar3 != null; pVar3 = pVar3.f۶۴۷۵m) {
                                    if ((pVar3.f۶۴۷۲j & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new J.d(new T.p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar.b(pVarF);
                                                pVarF = null;
                                            }
                                            dVar.b(pVar3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            pVarF = AbstractC۰۷۷۲g.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r4 = eT.C) == null) ? null : (p0) r4.f۲۸۵۵e;
        }
        if (!p۰۴۵m2.j.a(pVarF, sVar)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int iOrdinal = sVar.J0().ordinal();
        r rVar = r.f۶۷۴۸i;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return false;
                }
                if (iOrdinal != 3) {
                    throw new B1.c();
                }
                T.p pVar4 = sVar.f۶۴۷۰h;
                if (!pVar4.f۶۴۸۲t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                T.p pVar5 = pVar4.f۶۴۷۴l;
                E eT2 = AbstractC۰۷۷۲g.t(sVar);
                loop4: while (true) {
                    if (eT2 == null) {
                        pVarF2 = null;
                        break;
                    }
                    if ((((T.p) eT2.C.f۲۸۵۶f).f۶۴۷۳k & 1024) != 0) {
                        while (pVar5 != null) {
                            if ((pVar5.f۶۴۷۲j & 1024) != 0) {
                                pVarF2 = pVar5;
                                J.d dVar2 = null;
                                while (pVarF2 != null) {
                                    if (pVarF2 instanceof s) {
                                        break loop4;
                                    }
                                    if ((pVarF2.f۶۴۷۲j & 1024) != 0 && (pVarF2 instanceof AbstractC۰۷۷۹n)) {
                                        int i4 = 0;
                                        for (T.p pVar6 = ((AbstractC۰۷۷۹n) pVarF2).f۱۰۷۱۲v; pVar6 != null; pVar6 = pVar6.f۶۴۷۵m) {
                                            if ((pVar6.f۶۴۷۲j & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    pVarF2 = pVar6;
                                                } else {
                                                    if (dVar2 == null) {
                                                        dVar2 = new J.d(new T.p[16]);
                                                    }
                                                    if (pVarF2 != null) {
                                                        dVar2.b(pVarF2);
                                                        pVarF2 = null;
                                                    }
                                                    dVar2.b(pVar6);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    pVarF2 = AbstractC۰۷۷۲g.f(dVar2);
                                }
                            }
                            pVar5 = pVar5.f۶۴۷۴l;
                        }
                    }
                    eT2 = eT2.s();
                    pVar5 = (eT2 == null || (r3 = eT2.C) == null) ? null : (p0) r3.f۲۸۵۵e;
                }
                s sVar3 = (s) pVarF2;
                if (sVar3 != null || !((Boolean) ((androidx.compose.ui.focus.b) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(sVar)).getFocusOwner()).f۷۲۰۴a.invoke(null, null)).booleanValue()) {
                    if (sVar3 == null || !D(sVar3, sVar)) {
                        return false;
                    }
                    boolean zD = D(sVar, sVar2);
                    if (sVar.J0() != rVar) {
                        throw new IllegalStateException("Deactivated node is focused".toString());
                    }
                    if (!zD) {
                        return zD;
                    }
                    A(sVar3);
                    return zD;
                }
                p(sVar2);
            } else {
                if (n(sVar) == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child".toString());
                }
                s sVarN = n(sVar);
                if (!(sVarN != null ? e(sVarN, false, true) : true)) {
                    return false;
                }
                p(sVar2);
            }
            return true;
        }
        p(sVar2);
        sVar.N0(rVar);
        return true;
    }

    public static final boolean E(View view, Integer num, Rect rect) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.isFocused()) {
                return true;
            }
            if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof C۰۸۴۵t)) {
                if (rect == null) {
                    View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
                    return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
                }
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                if (viewFindNextFocusFromRect != null) {
                    return viewFindNextFocusFromRect.requestFocus(num.intValue(), rect);
                }
            }
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final T F(s sVar) {
        return ((androidx.compose.ui.focus.b) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(sVar)).getFocusOwner()).f۷۲۱۱h;
    }

    public static final Object G(s sVar, int i3, p۰۴۱l2.c cVar) {
        Object objI;
        T.p pVarF;
        C۰۲۱۴u r3;
        T.p pVar = sVar.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        T.p pVar2 = pVar.f۶۴۷۴l;
        E eT = AbstractC۰۷۷۲g.t(sVar);
        loop0: while (true) {
            objI = null;
            if (eT == null) {
                pVarF = null;
                break;
            }
            if ((((T.p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 1024) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 1024) != 0) {
                        pVarF = pVar2;
                        J.d dVar = null;
                        while (pVarF != null) {
                            if (pVarF instanceof s) {
                                break loop0;
                            }
                            if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                int i4 = 0;
                                for (T.p pVar3 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar3 != null; pVar3 = pVar3.f۶۴۷۵m) {
                                    if ((pVar3.f۶۴۷۲j & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new J.d(new T.p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar.b(pVarF);
                                                pVarF = null;
                                            }
                                            dVar.b(pVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            pVarF = AbstractC۰۷۷۲g.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
        }
        s sVar2 = (s) pVarF;
        if (sVar2 != null) {
            p۰۵۹r0.h hVar = AbstractC۰۷۲۳h.f۱۰۰۸۱a;
            if (p۰۴۵m2.j.a((p۰۶۴t.l) sVar2.a(hVar), (p۰۶۴t.l) sVar.a(hVar))) {
                return null;
            }
        }
        p۰۶۴t.l lVar = (p۰۶۴t.l) sVar.a(AbstractC۰۷۲۳h.f۱۰۰۸۱a);
        if (lVar == null) {
            return null;
        }
        int i5 = 5;
        if (!b.a(i3, 5)) {
            i5 = 6;
            if (!b.a(i3, 6)) {
                i5 = 3;
                if (!b.a(i3, 3)) {
                    i5 = 4;
                    if (!b.a(i3, 4)) {
                        if (b.a(i3, 1)) {
                            i5 = 2;
                        } else {
                            if (!b.a(i3, 2)) {
                                throw new IllegalStateException("Unsupported direction for beyond bounds layout".toString());
                            }
                            i5 = 1;
                        }
                    }
                }
            }
        }
        p۰۶۱s.e eVar = lVar.f۱۰۹۶۰b;
        if (eVar.f۱۰۳۲۸a.g().f۱۰۳۹۸m > 0) {
            v vVar = eVar.f۱۰۳۲۸a;
            if (!vVar.g().f۱۰۳۹۵j.isEmpty()) {
                boolean zM = lVar.m(i5);
                int i6 = eVar.f۱۰۳۲۹b;
                int iMin = zM ? Math.min(vVar.g().f۱۰۳۹۸m - 1, ((p۰۶۱s.o) Z1.n.l0(vVar.g().f۱۰۳۹۵j)).f۱۰۴۰۳a + i6) : Math.max(0, ((C۰۱۹۲i0) vVar.f۱۰۴۴۰d.f۷۲۸b).h() - i6);
                p۰۴۵m2.u uVar = new p۰۴۵m2.u();
                p۰۴۳m0.g gVar = lVar.f۱۰۹۶۱c;
                gVar.getClass();
                C۰۸۰۶i r5 = new C۰۸۰۶i(iMin, iMin);
                J.d dVar2 = gVar.f۹۲۳۴a;
                dVar2.b(r5);
                uVar.f۹۳۱۲h = r5;
                while (objI == null && lVar.l((C۰۸۰۶i) uVar.f۹۳۱۲h, i5)) {
                    C۰۸۰۶i r4 = (C۰۸۰۶i) uVar.f۹۳۱۲h;
                    int i7 = r4.f۱۰۹۵۴a;
                    boolean zM2 = lVar.m(i5);
                    int i8 = r4.f۱۰۹۵۵b;
                    if (zM2) {
                        i8++;
                    } else {
                        i7--;
                    }
                    C۰۸۰۶i r6 = new C۰۸۰۶i(i7, i8);
                    dVar2.b(r6);
                    dVar2.n((C۰۸۰۶i) uVar.f۹۳۱۲h);
                    uVar.f۹۳۱۲h = r6;
                    E e3 = vVar.f۱۰۴۴۶j;
                    if (e3 != null) {
                        e3.k();
                    }
                    objI = cVar.i(new p۰۶۴t.k(lVar, uVar, i5));
                }
                dVar2.n((C۰۸۰۶i) uVar.f۹۳۱۲h);
                E e4 = vVar.f۱۰۴۴۶j;
                if (e4 == null) {
                    return objI;
                }
                e4.k();
                return objI;
            }
        }
        return cVar.i(p۰۶۴t.l.f۱۰۹۵۹g);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e A[LOOP:1: B:13:0x0039->B:43:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 A[LOOP:4: B:44:0x0091->B:56:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x001a A[EDGE_INSN: B:61:0x001a->B:6:0x001a BREAK  A[LOOP:0: B:8:0x0021->B:63:0x0021], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0089 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0036 -> B:6:0x001a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x000f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final boolean H(int r10, B2.q r11, Y.s r12, Z.d r13) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.d.H(int, B2.q, Y.s, Z.d):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ad  */
    public static final boolean I(s sVar, s sVar2, int i3, B2.q qVar) {
        T.p pVar;
        C۰۲۱۴u r3;
        if (sVar.J0() != r.f۶۷۴۸i) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        Object[] objArrCopyOf = new s[16];
        T.p pVar2 = sVar.f۶۴۷۰h;
        if (!pVar2.f۶۴۸۲t) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        J.d dVar = new J.d(new T.p[16]);
        T.p pVar3 = pVar2.f۶۴۷۵m;
        if (pVar3 == null) {
            AbstractC۰۷۷۲g.b(dVar, pVar2);
        } else {
            dVar.b(pVar3);
        }
        int i4 = 0;
        while (dVar.m()) {
            T.p pVarF = (T.p) dVar.o(dVar.f۴۰۱۵j - 1);
            if ((pVarF.f۶۴۷۳k & 1024) == 0) {
                AbstractC۰۷۷۲g.b(dVar, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f۶۴۷۲j & 1024) != 0) {
                        J.d dVar2 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof s) {
                                s sVar3 = (s) pVarF;
                                int i5 = i4 + 1;
                                if (objArrCopyOf.length < i5) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i5, objArrCopyOf.length * 2));
                                    p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i4] = sVar3;
                                i4 = i5;
                            } else if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                int i6 = 0;
                                for (T.p pVar4 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar4 != null; pVar4 = pVar4.f۶۴۷۵m) {
                                    if ((pVar4.f۶۴۷۲j & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            pVarF = pVar4;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new J.d(new T.p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.b(pVarF);
                                                pVarF = null;
                                            }
                                            dVar2.b(pVar4);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            pVarF = AbstractC۰۷۷۲g.f(dVar2);
                        }
                        break;
                    }
                    pVarF = pVarF.f۶۴۷۵m;
                }
            }
        }
        u uVar = u.f۶۷۵۶a;
        p۰۴۵m2.j.f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i4, uVar);
        if (b.a(i3, 1)) {
            int i7 = new p۰۶۰r2.d(0, i4 - 1, 1).f۱۰۳۰۲i;
            if (i7 >= 0) {
                boolean z3 = false;
                int i8 = 0;
                while (true) {
                    if (z3) {
                        s sVar4 = (s) objArrCopyOf[i8];
                        if (t(sVar4) && k(sVar4, qVar)) {
                            return true;
                        }
                    }
                    if (p۰۴۵m2.j.a(objArrCopyOf[i8], sVar2)) {
                        z3 = true;
                    }
                    if (i8 == i7) {
                        break;
                    }
                    i8++;
                }
            }
        } else {
            if (!b.a(i3, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            int i9 = new p۰۶۰r2.d(0, i4 - 1, 1).f۱۰۳۰۲i;
            if (i9 >= 0) {
                boolean z4 = false;
                while (true) {
                    if (z4) {
                        s sVar5 = (s) objArrCopyOf[i9];
                        if (t(sVar5) && a(sVar5, qVar)) {
                            return true;
                        }
                    }
                    if (p۰۴۵m2.j.a(objArrCopyOf[i9], sVar2)) {
                        z4 = true;
                    }
                    if (i9 == 0) {
                        break;
                    }
                    i9--;
                }
            }
        }
        if (!b.a(i3, 1) && sVar.I0().f۶۷۳۰a) {
            T.p pVar5 = sVar.f۶۴۷۰h;
            if (!pVar5.f۶۴۸۲t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            T.p pVar6 = pVar5.f۶۴۷۴l;
            E eT = AbstractC۰۷۷۲g.t(sVar);
            while (eT != null) {
                if ((((T.p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 1024) != 0) {
                    while (pVar6 != null) {
                        if ((pVar6.f۶۴۷۲j & 1024) != 0) {
                            T.p pVarF2 = pVar6;
                            J.d dVar3 = null;
                            while (pVarF2 != null) {
                                if (pVarF2 instanceof s) {
                                    pVar = pVarF2;
                                    if (pVar != null) {
                                        return ((Boolean) qVar.i(sVar)).booleanValue();
                                    }
                                } else {
                                    if ((pVarF2.f۶۴۷۲j & 1024) != 0 && (pVarF2 instanceof AbstractC۰۷۷۹n)) {
                                        int i10 = 0;
                                        for (T.p pVar7 = ((AbstractC۰۷۷۹n) pVarF2).f۱۰۷۱۲v; pVar7 != null; pVar7 = pVar7.f۶۴۷۵m) {
                                            if ((pVar7.f۶۴۷۲j & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    pVarF2 = pVar7;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new J.d(new T.p[16]);
                                                    }
                                                    if (pVarF2 != null) {
                                                        dVar3.b(pVarF2);
                                                        pVarF2 = null;
                                                    }
                                                    dVar3.b(pVar7);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    pVarF2 = AbstractC۰۷۷۲g.f(dVar3);
                                }
                            }
                        }
                        pVar6 = pVar6.f۶۴۷۴l;
                    }
                }
                eT = eT.s();
                pVar6 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
            }
            pVar = null;
            if (pVar != null) {
                return ((Boolean) qVar.i(sVar)).booleanValue();
            }
        }
        return false;
    }

    public static final Integer J(int i3) {
        int i4;
        if (b.a(i3, 5)) {
            i4 = 33;
        } else if (b.a(i3, 6)) {
            i4 = 130;
        } else if (b.a(i3, 3)) {
            i4 = 17;
        } else {
            if (!b.a(i3, 4)) {
                if (b.a(i3, 1)) {
                    return 2;
                }
                return b.a(i3, 2) ? 1 : null;
            }
            i4 = 66;
        }
        return Integer.valueOf(i4);
    }

    public static final b K(int i3) {
        if (i3 == 1) {
            return new b(2);
        }
        if (i3 == 2) {
            return new b(1);
        }
        if (i3 == 17) {
            return new b(3);
        }
        if (i3 == 33) {
            return new b(5);
        }
        if (i3 == 66) {
            return new b(4);
        }
        if (i3 != 130) {
            return null;
        }
        return new b(6);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a4  */
    public static final Boolean L(int i3, B2.q qVar, s sVar, Z.d dVar) {
        boolean zI;
        int iOrdinal = sVar.J0().ordinal();
        if (iOrdinal == 0) {
            zI = i(sVar, i3, qVar);
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new B1.c();
                }
                if (sVar.I0().f۶۷۳۰a) {
                    return (Boolean) qVar.i(sVar);
                }
                return Boolean.valueOf(dVar == null ? i(sVar, i3, qVar) : H(i3, qVar, sVar, dVar));
            }
            zI = i(sVar, i3, qVar);
        } else {
            s sVarN = n(sVar);
            if (sVarN == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            int iOrdinal2 = sVarN.J0().ordinal();
            if (iOrdinal2 == 0) {
                if (dVar == null) {
                    dVar = j(sVarN);
                }
            } else if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3) {
                        throw new B1.c();
                    }
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                if (dVar == null) {
                    dVar = j(sVarN);
                }
            } else {
                Boolean boolL = L(i3, qVar, sVarN, dVar);
                if (!p۰۴۵m2.j.a(boolL, Boolean.FALSE)) {
                    return boolL;
                }
                if (dVar == null) {
                    if (sVarN.J0() != r.f۶۷۴۸i) {
                        throw new IllegalStateException("Searching for active node in inactive hierarchy".toString());
                    }
                    s sVarG = g(sVarN);
                    if (sVarG == null) {
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                    dVar = j(sVarG);
                }
            }
            zI = l(i3, qVar, sVar, dVar);
        }
        return Boolean.valueOf(zI);
    }

    public static final boolean a(s sVar, B2.q qVar) {
        int iOrdinal = sVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int iOrdinal2 = sVarN.J0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new B1.c();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                        }
                    } else if (!a(sVarN, qVar) && !m(sVar, sVarN, 2, qVar) && (!sVarN.I0().f۶۷۳۰a || !((Boolean) qVar.i(sVarN)).booleanValue())) {
                        return false;
                    }
                }
                return m(sVar, sVarN, 2, qVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new B1.c();
                }
                if (!y(sVar, qVar)) {
                    if (!(sVar.I0().f۶۷۳۰a ? ((Boolean) qVar.i(sVar)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return y(sVar, qVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    public static final boolean b(Z.d dVar, Z.d dVar2, Z.d dVar3, int i3) {
        float f3;
        float fMax;
        float f4;
        if (!c(i3, dVar3, dVar) && c(i3, dVar2, dVar)) {
            boolean zA = b.a(i3, 3);
            float f5 = dVar3.f۶۷۹۷b;
            float f6 = dVar3.f۶۷۹۹d;
            float f7 = dVar3.f۶۷۹۶a;
            float f8 = dVar3.f۶۷۹۸c;
            float f9 = dVar.f۶۷۹۹d;
            float f10 = dVar.f۶۷۹۷b;
            float f11 = dVar.f۶۷۹۸c;
            float f12 = dVar.f۶۷۹۶a;
            if (zA) {
                if (f12 >= f8) {
                    if (!b.a(i3, 3) && !b.a(i3, 4)) {
                        if (b.a(i3, 3)) {
                            f3 = f12 - dVar2.f۶۷۹۸c;
                        } else if (b.a(i3, 4)) {
                            f3 = dVar2.f۶۷۹۶a - f11;
                        } else if (b.a(i3, 5)) {
                            f3 = f10 - dVar2.f۶۷۹۹d;
                        } else {
                            if (b.a(i3, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f3 = dVar2.f۶۷۹۷b - f9;
                        }
                        fMax = Math.max(0.0f, f3);
                        if (b.a(i3, 3)) {
                            f4 = f12 - f7;
                        } else if (b.a(i3, 4)) {
                            f4 = f8 - f11;
                        } else if (b.a(i3, 5)) {
                            f4 = f10 - f5;
                        } else {
                            if (b.a(i3, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f4 = f6 - f9;
                        }
                        if (fMax < Math.max(1.0f, f4)) {
                        }
                    }
                }
            } else if (b.a(i3, 4)) {
                if (f11 <= f7) {
                    if (!b.a(i3, 3)) {
                        if (b.a(i3, 3)) {
                            f3 = f12 - dVar2.f۶۷۹۸c;
                        } else if (b.a(i3, 4)) {
                            f3 = dVar2.f۶۷۹۶a - f11;
                        } else if (b.a(i3, 5)) {
                            f3 = f10 - dVar2.f۶۷۹۹d;
                        } else {
                            if (b.a(i3, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f3 = dVar2.f۶۷۹۷b - f9;
                        }
                        fMax = Math.max(0.0f, f3);
                        if (b.a(i3, 3)) {
                            f4 = f12 - f7;
                        } else if (b.a(i3, 4)) {
                            f4 = f8 - f11;
                        } else if (b.a(i3, 5)) {
                            f4 = f10 - f5;
                        } else {
                            if (b.a(i3, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f4 = f6 - f9;
                        }
                        if (fMax < Math.max(1.0f, f4)) {
                        }
                    }
                }
            } else if (b.a(i3, 5)) {
                if (f10 >= f6) {
                    if (!b.a(i3, 3)) {
                        if (b.a(i3, 3)) {
                            f3 = f12 - dVar2.f۶۷۹۸c;
                        } else if (b.a(i3, 4)) {
                            f3 = dVar2.f۶۷۹۶a - f11;
                        } else if (b.a(i3, 5)) {
                            f3 = f10 - dVar2.f۶۷۹۹d;
                        } else {
                            if (b.a(i3, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f3 = dVar2.f۶۷۹۷b - f9;
                        }
                        fMax = Math.max(0.0f, f3);
                        if (b.a(i3, 3)) {
                            f4 = f12 - f7;
                        } else if (b.a(i3, 4)) {
                            f4 = f8 - f11;
                        } else if (b.a(i3, 5)) {
                            f4 = f10 - f5;
                        } else {
                            if (b.a(i3, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f4 = f6 - f9;
                        }
                        if (fMax < Math.max(1.0f, f4)) {
                        }
                    }
                }
            } else {
                if (!b.a(i3, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                if (f9 <= f5) {
                    if (!b.a(i3, 3)) {
                        if (b.a(i3, 3)) {
                            f3 = f12 - dVar2.f۶۷۹۸c;
                        } else if (b.a(i3, 4)) {
                            f3 = dVar2.f۶۷۹۶a - f11;
                        } else if (b.a(i3, 5)) {
                            f3 = f10 - dVar2.f۶۷۹۹d;
                        } else {
                            if (b.a(i3, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f3 = dVar2.f۶۷۹۷b - f9;
                        }
                        fMax = Math.max(0.0f, f3);
                        if (b.a(i3, 3)) {
                            f4 = f12 - f7;
                        } else if (b.a(i3, 4)) {
                            f4 = f8 - f11;
                        } else if (b.a(i3, 5)) {
                            f4 = f10 - f5;
                        } else {
                            if (b.a(i3, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f4 = f6 - f9;
                        }
                        if (fMax < Math.max(1.0f, f4)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean c(int i3, Z.d dVar, Z.d dVar2) {
        if (b.a(i3, 3) ? true : b.a(i3, 4)) {
            if (dVar.f۶۷۹۹d > dVar2.f۶۷۹۷b && dVar.f۶۷۹۷b < dVar2.f۶۷۹۹d) {
                return true;
            }
        } else {
            if (!(b.a(i3, 5) ? true : b.a(i3, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            if (dVar.f۶۷۹۸c > dVar2.f۶۷۹۶a && dVar.f۶۷۹۶a < dVar2.f۶۷۹۸c) {
                return true;
            }
        }
        return false;
    }

    public static final Z.d d(View view) {
        int[] iArr = f۶۷۱۲a;
        view.getLocationInWindow(iArr);
        int i3 = iArr[0];
        return new Z.d(i3, iArr[1], i3 + view.getWidth(), iArr[1] + view.getHeight());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    public static final boolean e(s sVar, boolean z3, boolean z4) {
        int iOrdinal = sVar.J0().ordinal();
        r rVar = r.f۶۷۴۹j;
        if (iOrdinal == 0) {
            sVar.N0(rVar);
            if (z4) {
                A(sVar);
            }
        } else if (iOrdinal == 1) {
            s sVarN = n(sVar);
            if (!(sVarN != null ? e(sVarN, z3, z4) : true)) {
                return false;
            }
            sVar.N0(rVar);
            if (z4) {
                A(sVar);
            }
        } else {
            if (iOrdinal == 2) {
                if (!z3) {
                    return z3;
                }
                sVar.N0(rVar);
                if (!z4) {
                    return z3;
                }
                A(sVar);
                return z3;
            }
            if (iOrdinal != 3) {
                throw new B1.c();
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:54:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0030 -> B:6:0x0015). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void f(p۰۶۲s0.InterfaceC۰۷۷۸m r8, J.d r9) {
        /*
            T.p r8 = (T.p) r8
            T.p r8 = r8.f۶۴۷۰h
            boolean r0 = r8.f۶۴۸۲t
            if (r0 == 0) goto La1
            J.d r0 = new J.d
            r1 = 16
            T.p[] r2 = new T.p[r1]
            r0.<init>(r2)
            T.p r2 = r8.f۶۴۷۵m
            if (r2 != 0) goto L19
        L15:
            p۰۶۲s0.AbstractC۰۷۷۲g.b(r0, r8)
            goto L1c
        L19:
            r0.b(r2)
        L1c:
            boolean r8 = r0.m()
            if (r8 == 0) goto La0
            int r8 = r0.f۴۰۱۵j
            r2 = 1
            int r8 = r8 - r2
            java.lang.Object r8 = r0.o(r8)
            T.p r8 = (T.p) r8
            int r3 = r8.f۶۴۷۳k
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L33
            goto L15
        L33:
            if (r8 == 0) goto L1c
            int r3 = r8.f۶۴۷۲j
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L9d
            r3 = 0
            r4 = r3
        L3d:
            if (r8 == 0) goto L1c
            boolean r5 = r8 instanceof Y.s
            if (r5 == 0) goto L62
            Y.s r8 = (Y.s) r8
            boolean r5 = r8.f۶۴۸۲t
            if (r5 == 0) goto L98
            s0.E r5 = p۰۶۲s0.AbstractC۰۷۷۲g.t(r8)
            boolean r5 = r5.f۱۰۴۷۷K
            if (r5 == 0) goto L52
            goto L98
        L52:
            Y.k r5 = r8.I0()
            boolean r5 = r5.f۶۷۳۰a
            if (r5 == 0) goto L5e
            r9.b(r8)
            goto L98
        L5e:
            f(r8, r9)
            goto L98
        L62:
            int r5 = r8.f۶۴۷۲j
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L98
            boolean r5 = r8 instanceof p۰۶۲s0.AbstractC۰۷۷۹n
            if (r5 == 0) goto L98
            r5 = r8
            s0.n r5 = (p۰۶۲s0.AbstractC۰۷۷۹n) r5
            T.p r5 = r5.f۱۰۷۱۲v
            r6 = 0
        L72:
            if (r5 == 0) goto L95
            int r7 = r5.f۶۴۷۲j
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L92
            int r6 = r6 + 1
            if (r6 != r2) goto L80
            r8 = r5
            goto L92
        L80:
            if (r4 != 0) goto L89
            J.d r4 = new J.d
            T.p[] r7 = new T.p[r1]
            r4.<init>(r7)
        L89:
            if (r8 == 0) goto L8f
            r4.b(r8)
            r8 = r3
        L8f:
            r4.b(r5)
        L92:
            T.p r5 = r5.f۶۴۷۵m
            goto L72
        L95:
            if (r6 != r2) goto L98
            goto L3d
        L98:
            T.p r8 = p۰۶۲s0.AbstractC۰۷۷۲g.f(r4)
            goto L3d
        L9d:
            T.p r8 = r8.f۶۴۷۵m
            goto L33
        La0:
            return
        La1:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "visitChildren called on an unattached node"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.d.f(s0.m, J.d):void");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:60:0x002e A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0048 -> B:17:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final Y.s g(Y.s r8) {
        /*
            Y.r r0 = r8.J0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto Lae
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L1b
            r1 = 2
            if (r0 == r1) goto Lae
            r8 = 3
            if (r0 != r8) goto L15
            return r2
        L15:
            B1.c r8 = new B1.c
            r8.<init>()
            throw r8
        L1b:
            T.p r8 = r8.f۶۴۷۰h
            boolean r0 = r8.f۶۴۸۲t
            if (r0 == 0) goto La2
            J.d r0 = new J.d
            r3 = 16
            T.p[] r4 = new T.p[r3]
            r0.<init>(r4)
            T.p r4 = r8.f۶۴۷۵m
            if (r4 != 0) goto L32
        L2e:
            p۰۶۲s0.AbstractC۰۷۷۲g.b(r0, r8)
            goto L35
        L32:
            r0.b(r4)
        L35:
            boolean r8 = r0.m()
            if (r8 == 0) goto La1
            int r8 = r0.f۴۰۱۵j
            int r8 = r8 - r1
            java.lang.Object r8 = r0.o(r8)
            T.p r8 = (T.p) r8
            int r4 = r8.f۶۴۷۳k
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L4b
            goto L2e
        L4b:
            if (r8 == 0) goto L35
            int r4 = r8.f۶۴۷۲j
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L9e
            r4 = r2
        L54:
            if (r8 == 0) goto L35
            boolean r5 = r8 instanceof Y.s
            if (r5 == 0) goto L63
            Y.s r8 = (Y.s) r8
            Y.s r8 = g(r8)
            if (r8 == 0) goto L99
            return r8
        L63:
            int r5 = r8.f۶۴۷۲j
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L99
            boolean r5 = r8 instanceof p۰۶۲s0.AbstractC۰۷۷۹n
            if (r5 == 0) goto L99
            r5 = r8
            s0.n r5 = (p۰۶۲s0.AbstractC۰۷۷۹n) r5
            T.p r5 = r5.f۱۰۷۱۲v
            r6 = 0
        L73:
            if (r5 == 0) goto L96
            int r7 = r5.f۶۴۷۲j
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L93
            int r6 = r6 + 1
            if (r6 != r1) goto L81
            r8 = r5
            goto L93
        L81:
            if (r4 != 0) goto L8a
            J.d r4 = new J.d
            T.p[] r7 = new T.p[r3]
            r4.<init>(r7)
        L8a:
            if (r8 == 0) goto L90
            r4.b(r8)
            r8 = r2
        L90:
            r4.b(r5)
        L93:
            T.p r5 = r5.f۶۴۷۵m
            goto L73
        L96:
            if (r6 != r1) goto L99
            goto L54
        L99:
            T.p r8 = p۰۶۲s0.AbstractC۰۷۷۲g.f(r4)
            goto L54
        L9e:
            T.p r8 = r8.f۶۴۷۵m
            goto L4b
        La1:
            return r2
        La2:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        Lae:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.d.g(Y.s):Y.s");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    public static final s h(J.d dVar, Z.d dVar2, int i3) {
        float fC;
        Z.d dVarH;
        float fD;
        int i4;
        s sVar;
        Object[] objArr;
        int i5;
        s sVar2;
        Z.d dVarJ;
        if (!b.a(i3, 3)) {
            if (b.a(i3, 4)) {
                fD = -(dVar2.d() + 1);
            } else {
                if (b.a(i3, 5)) {
                    fC = dVar2.c() + 1;
                } else {
                    if (!b.a(i3, 6)) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    fC = -(dVar2.c() + 1);
                }
                dVarH = dVar2.h(0.0f, fC);
            }
            i4 = dVar.f۴۰۱۵j;
            sVar = null;
            if (i4 > 0) {
                objArr = dVar.f۴۰۱۳h;
                i5 = 0;
                do {
                    sVar2 = (s) objArr[i5];
                    if (t(sVar2)) {
                        dVarJ = j(sVar2);
                        if (r(i3, dVarJ, dVar2) && (!r(i3, dVarH, dVar2) || b(dVar2, dVarJ, dVarH, i3) || (!b(dVar2, dVarH, dVarJ, i3) && s(i3, dVar2, dVarJ) < s(i3, dVar2, dVarH)))) {
                            sVar = sVar2;
                            dVarH = dVarJ;
                        }
                    }
                    i5++;
                } while (i5 < i4);
            }
            return sVar;
        }
        fD = dVar2.d() + 1;
        dVarH = dVar2.h(fD, 0.0f);
        i4 = dVar.f۴۰۱۵j;
        sVar = null;
        if (i4 > 0) {
            objArr = dVar.f۴۰۱۳h;
            i5 = 0;
            do {
                sVar2 = (s) objArr[i5];
                if (t(sVar2)) {
                    dVarJ = j(sVar2);
                    if (r(i3, dVarJ, dVar2)) {
                        sVar = sVar2;
                        dVarH = dVarJ;
                    }
                }
                i5++;
            } while (i5 < i4);
        }
        return sVar;
    }

    public static final boolean i(s sVar, int i3, p۰۴۱l2.c cVar) {
        Z.d dVar;
        J.d dVar2 = new J.d(new s[16]);
        f(sVar, dVar2);
        if (dVar2.f۴۰۱۵j <= 1) {
            s sVar2 = (s) (dVar2.l() ? null : dVar2.f۴۰۱۳h[0]);
            if (sVar2 != null) {
                return ((Boolean) cVar.i(sVar2)).booleanValue();
            }
            return false;
        }
        if (b.a(i3, 7)) {
            i3 = 4;
        }
        if (b.a(i3, 4) ? true : b.a(i3, 6)) {
            Z.d dVarJ = j(sVar);
            float f3 = dVarJ.f۶۷۹۷b;
            float f4 = dVarJ.f۶۷۹۶a;
            dVar = new Z.d(f4, f3, f4, f3);
        } else {
            if (!(b.a(i3, 3) ? true : b.a(i3, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            Z.d dVarJ2 = j(sVar);
            float f5 = dVarJ2.f۶۷۹۹d;
            float f6 = dVarJ2.f۶۷۹۸c;
            dVar = new Z.d(f6, f5, f6, f5);
        }
        s sVarH = h(dVar2, dVar, i3);
        if (sVarH != null) {
            return ((Boolean) cVar.i(sVarH)).booleanValue();
        }
        return false;
    }

    public static final Z.d j(s sVar) {
        b0 b0Var = sVar.f۶۴۷۷o;
        return b0Var != null ? V.g(b0Var).Y(b0Var, false) : Z.d.f۶۷۹۵e;
    }

    public static final boolean k(s sVar, B2.q qVar) {
        int iOrdinal = sVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN != null) {
                    return k(sVarN, qVar) || m(sVar, sVarN, 1, qVar);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new B1.c();
                }
                if (sVar.I0().f۶۷۳۰a) {
                    return ((Boolean) qVar.i(sVar)).booleanValue();
                }
            }
        }
        return z(sVar, qVar);
    }

    public static final boolean l(int i3, B2.q qVar, s sVar, Z.d dVar) {
        if (H(i3, qVar, sVar, dVar)) {
            return true;
        }
        Boolean bool = (Boolean) G(sVar, i3, new G(sVar, dVar, i3, qVar, 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(s sVar, s sVar2, int i3, B2.q qVar) {
        if (I(sVar, sVar2, i3, qVar)) {
            return true;
        }
        Boolean bool = (Boolean) G(sVar, i3, new G(sVar, sVar2, i3, qVar, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:57:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0032 -> B:8:0x0017). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final Y.s n(Y.s r8) {
        /*
            T.p r8 = r8.f۶۴۷۰h
            boolean r0 = r8.f۶۴۸۲t
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            if (r0 == 0) goto L9c
            J.d r0 = new J.d
            r2 = 16
            T.p[] r3 = new T.p[r2]
            r0.<init>(r3)
            T.p r3 = r8.f۶۴۷۵m
            if (r3 != 0) goto L1b
        L17:
            p۰۶۲s0.AbstractC۰۷۷۲g.b(r0, r8)
            goto L1e
        L1b:
            r0.b(r3)
        L1e:
            boolean r8 = r0.m()
            if (r8 == 0) goto L9b
            int r8 = r0.f۴۰۱۵j
            r3 = 1
            int r8 = r8 - r3
            java.lang.Object r8 = r0.o(r8)
            T.p r8 = (T.p) r8
            int r4 = r8.f۶۴۷۳k
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L35
            goto L17
        L35:
            if (r8 == 0) goto L1e
            int r4 = r8.f۶۴۷۲j
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L98
            r4 = r1
        L3e:
            if (r8 == 0) goto L1e
            boolean r5 = r8 instanceof Y.s
            if (r5 == 0) goto L5d
            Y.s r8 = (Y.s) r8
            T.p r5 = r8.f۶۴۷۰h
            boolean r5 = r5.f۶۴۸۲t
            if (r5 == 0) goto L93
            Y.r r5 = r8.J0()
            int r5 = r5.ordinal()
            if (r5 == 0) goto L5c
            if (r5 == r3) goto L5c
            r6 = 2
            if (r5 == r6) goto L5c
            goto L93
        L5c:
            return r8
        L5d:
            int r5 = r8.f۶۴۷۲j
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L93
            boolean r5 = r8 instanceof p۰۶۲s0.AbstractC۰۷۷۹n
            if (r5 == 0) goto L93
            r5 = r8
            s0.n r5 = (p۰۶۲s0.AbstractC۰۷۷۹n) r5
            T.p r5 = r5.f۱۰۷۱۲v
            r6 = 0
        L6d:
            if (r5 == 0) goto L90
            int r7 = r5.f۶۴۷۲j
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L8d
            int r6 = r6 + 1
            if (r6 != r3) goto L7b
            r8 = r5
            goto L8d
        L7b:
            if (r4 != 0) goto L84
            J.d r4 = new J.d
            T.p[] r7 = new T.p[r2]
            r4.<init>(r7)
        L84:
            if (r8 == 0) goto L8a
            r4.b(r8)
            r8 = r1
        L8a:
            r4.b(r5)
        L8d:
            T.p r5 = r5.f۶۴۷۵m
            goto L6d
        L90:
            if (r6 != r3) goto L93
            goto L3e
        L93:
            T.p r8 = p۰۶۲s0.AbstractC۰۷۷۲g.f(r4)
            goto L3e
        L98:
            T.p r8 = r8.f۶۴۷۵m
            goto L35
        L9b:
            return r1
        L9c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.d.n(Y.s):Y.s");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:98:0x006e A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0088 -> B:37:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final Y.r o(Y.c r10) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.d.o(Y.c):Y.r");
    }

    public static final void p(s sVar) {
        AbstractC۰۷۷۲g.q(sVar, new t(sVar, 0));
        int iOrdinal = sVar.J0().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            sVar.N0(r.f۶۷۴۷h);
        }
    }

    public static final void q(s sVar) {
        e eVar = ((androidx.compose.ui.focus.b) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(sVar)).getFocusOwner()).f۷۲۱۰g;
        eVar.b(eVar.f۶۷۱۵c, sVar);
    }

    public static final boolean r(int i3, Z.d dVar, Z.d dVar2) {
        boolean zA = b.a(i3, 3);
        float f3 = dVar.f۶۷۹۶a;
        float f4 = dVar.f۶۷۹۸c;
        if (zA) {
            float f5 = dVar2.f۶۷۹۸c;
            float f6 = dVar2.f۶۷۹۶a;
            if ((f5 <= f4 && f6 < f4) || f6 <= f3) {
                return false;
            }
        } else if (b.a(i3, 4)) {
            float f7 = dVar2.f۶۷۹۶a;
            float f8 = dVar2.f۶۷۹۸c;
            if ((f7 >= f3 && f8 > f3) || f8 >= f4) {
                return false;
            }
        } else {
            boolean zA2 = b.a(i3, 5);
            float f9 = dVar.f۶۷۹۷b;
            float f10 = dVar.f۶۷۹۹d;
            if (zA2) {
                float f11 = dVar2.f۶۷۹۹d;
                float f12 = dVar2.f۶۷۹۷b;
                if ((f11 <= f10 && f12 < f10) || f12 <= f9) {
                    return false;
                }
            } else {
                if (!b.a(i3, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f13 = dVar2.f۶۷۹۷b;
                float f14 = dVar2.f۶۷۹۹d;
                if ((f13 >= f9 && f14 > f9) || f14 >= f10) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    public static final long s(int i3, Z.d dVar, Z.d dVar2) {
        float f3;
        float f4;
        float f5;
        boolean zA;
        float fD;
        float fD2;
        boolean zA2 = b.a(i3, 3);
        float f6 = dVar2.f۶۷۹۷b;
        float f7 = dVar2.f۶۷۹۶a;
        if (!zA2) {
            if (b.a(i3, 4)) {
                f3 = f7 - dVar.f۶۷۹۸c;
            } else if (b.a(i3, 5)) {
                f4 = dVar.f۶۷۹۷b;
                f5 = dVar2.f۶۷۹۹d;
            } else {
                if (!b.a(i3, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                f3 = f6 - dVar.f۶۷۹۹d;
            }
            long jAbs = (long) Math.abs(Math.max(0.0f, f3));
            if (b.a(i3, 3)) {
                zA = true;
            } else {
                zA = b.a(i3, 4);
            }
            if (zA) {
                float f8 = 2;
                fD = (dVar.c() / f8) + dVar.f۶۷۹۷b;
                fD2 = (dVar2.c() / f8) + f6;
            } else {
                if (b.a(i3, 5) ? true : b.a(i3, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f9 = 2;
                fD = (dVar.d() / f9) + dVar.f۶۷۹۶a;
                fD2 = (dVar2.d() / f9) + f7;
            }
            long jAbs2 = (long) Math.abs(fD - fD2);
            return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
        }
        f4 = dVar.f۶۷۹۶a;
        f5 = dVar2.f۶۷۹۸c;
        f3 = f4 - f5;
        long jAbs3 = (long) Math.abs(Math.max(0.0f, f3));
        if (b.a(i3, 3)) {
            zA = true;
        } else {
            zA = b.a(i3, 4);
        }
        if (zA) {
            float f10 = 2;
            fD = (dVar.c() / f10) + dVar.f۶۷۹۷b;
            fD2 = (dVar2.c() / f10) + f6;
        } else {
            if (b.a(i3, 5) ? true : b.a(i3, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            float f11 = 2;
            fD = (dVar.d() / f11) + dVar.f۶۷۹۶a;
            fD2 = (dVar2.d() / f11) + f7;
        }
        long jAbs4 = (long) Math.abs(fD - fD2);
        return (jAbs4 * jAbs4) + (((long) 13) * jAbs3 * jAbs3);
    }

    public static final boolean t(s sVar) {
        E e3;
        b0 b0Var;
        E e4;
        b0 b0Var2 = sVar.f۶۴۷۷o;
        return (b0Var2 == null || (e3 = b0Var2.f۱۰۶۵۴s) == null || !e3.E() || (b0Var = sVar.f۶۴۷۷o) == null || (e4 = b0Var.f۱۰۶۵۴s) == null || !e4.D()) ? false : true;
    }

    public static final int u(s sVar, int i3) {
        int iOrdinal = sVar.J0().ordinal();
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return 2;
            }
            if (iOrdinal == 3) {
                return 1;
            }
            throw new B1.c();
        }
        s sVarN = n(sVar);
        if (sVarN == null) {
            throw new IllegalArgumentException("ActiveParent with no focused child".toString());
        }
        int iU = u(sVarN, i3);
        if (iU == 1) {
            iU = 0;
        }
        if (iU != 0) {
            return iU;
        }
        if (sVar.f۶۷۵۱u) {
            return 1;
        }
        sVar.f۶۷۵۱u = true;
        try {
            sVar.I0().f۶۷۴۰k.getClass();
            o oVar = o.f۶۷۴۳b;
            return 1;
        } finally {
            sVar.f۶۷۵۱u = false;
        }
    }

    public static final void v(s sVar) {
        if (sVar.f۶۷۵۲v) {
            return;
        }
        sVar.f۶۷۵۲v = true;
        try {
            sVar.I0().f۶۷۳۹j.getClass();
            o oVar = o.f۶۷۴۳b;
        } finally {
            sVar.f۶۷۵۲v = false;
        }
    }

    public static final int w(s sVar, int i3) {
        T.p pVar;
        C۰۲۱۴u r3;
        int iOrdinal = sVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN != null) {
                    return u(sVarN, i3);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new B1.c();
                }
                T.p pVar2 = sVar.f۶۴۷۰h;
                if (!pVar2.f۶۴۸۲t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                T.p pVar3 = pVar2.f۶۴۷۴l;
                E eT = AbstractC۰۷۷۲g.t(sVar);
                loop0: while (true) {
                    pVar = null;
                    if (eT == null) {
                        break;
                    }
                    if ((((T.p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 1024) != 0) {
                        while (pVar3 != null) {
                            if ((pVar3.f۶۴۷۲j & 1024) != 0) {
                                T.p pVarF = pVar3;
                                J.d dVar = null;
                                while (pVarF != null) {
                                    if (pVarF instanceof s) {
                                        pVar = pVarF;
                                        break loop0;
                                    }
                                    if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                        int i4 = 0;
                                        for (T.p pVar4 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar4 != null; pVar4 = pVar4.f۶۴۷۵m) {
                                            if ((pVar4.f۶۴۷۲j & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    pVarF = pVar4;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new J.d(new T.p[16]);
                                                    }
                                                    if (pVarF != null) {
                                                        dVar.b(pVarF);
                                                        pVarF = null;
                                                    }
                                                    dVar.b(pVar4);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    pVarF = AbstractC۰۷۷۲g.f(dVar);
                                }
                            }
                            pVar3 = pVar3.f۶۴۷۴l;
                        }
                    }
                    eT = eT.s();
                    pVar3 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
                }
                s sVar2 = (s) pVar;
                if (sVar2 == null) {
                    return 1;
                }
                int iOrdinal2 = sVar2.J0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        return w(sVar2, i3);
                    }
                    if (iOrdinal2 == 2) {
                        return 2;
                    }
                    if (iOrdinal2 != 3) {
                        throw new B1.c();
                    }
                    int iW = w(sVar2, i3);
                    int i5 = iW != 1 ? iW : 0;
                    if (i5 != 0) {
                        return i5;
                    }
                }
                v(sVar2);
                return 1;
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    public static final boolean x(s sVar) {
        T.p pVarF;
        C۰۲۱۴u r3;
        int iOrdinal = sVar.J0().ordinal();
        boolean zD = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN != null ? e(sVarN, false, true) : true) {
                    p(sVar);
                } else {
                    zD = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new B1.c();
                }
                T.p pVar = sVar.f۶۴۷۰h;
                if (!pVar.f۶۴۸۲t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                T.p pVar2 = pVar.f۶۴۷۴l;
                E eT = AbstractC۰۷۷۲g.t(sVar);
                loop0: while (true) {
                    if (eT == null) {
                        pVarF = null;
                        break;
                    }
                    if ((((T.p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 1024) != 0) {
                        while (pVar2 != null) {
                            if ((pVar2.f۶۴۷۲j & 1024) != 0) {
                                pVarF = pVar2;
                                J.d dVar = null;
                                while (pVarF != null) {
                                    if (pVarF instanceof s) {
                                        break loop0;
                                    }
                                    if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                        int i3 = 0;
                                        for (T.p pVar3 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar3 != null; pVar3 = pVar3.f۶۴۷۵m) {
                                            if ((pVar3.f۶۴۷۲j & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    pVarF = pVar3;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new J.d(new T.p[16]);
                                                    }
                                                    if (pVarF != null) {
                                                        dVar.b(pVarF);
                                                        pVarF = null;
                                                    }
                                                    dVar.b(pVar3);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    pVarF = AbstractC۰۷۷۲g.f(dVar);
                                }
                            }
                            pVar2 = pVar2.f۶۴۷۴l;
                        }
                    }
                    eT = eT.s();
                    pVar2 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
                }
                s sVar2 = (s) pVarF;
                if (sVar2 != null) {
                    r rVarJ0 = sVar2.J0();
                    zD = D(sVar2, sVar);
                    if (zD && rVarJ0 != sVar2.J0()) {
                        A(sVar2);
                    }
                } else if (((Boolean) ((androidx.compose.ui.focus.b) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(sVar)).getFocusOwner()).f۷۲۰۴a.invoke(null, null)).booleanValue()) {
                    p(sVar);
                } else {
                    zD = false;
                }
            }
        }
        if (zD) {
            A(sVar);
        }
        return zD;
    }

    public static final boolean y(s sVar, B2.q qVar) {
        Object[] objArrCopyOf = new s[16];
        T.p pVar = sVar.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        J.d dVar = new J.d(new T.p[16]);
        T.p pVar2 = pVar.f۶۴۷۵m;
        if (pVar2 == null) {
            AbstractC۰۷۷۲g.b(dVar, pVar);
        } else {
            dVar.b(pVar2);
        }
        int i3 = 0;
        while (dVar.m()) {
            T.p pVarF = (T.p) dVar.o(dVar.f۴۰۱۵j - 1);
            if ((pVarF.f۶۴۷۳k & 1024) == 0) {
                AbstractC۰۷۷۲g.b(dVar, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f۶۴۷۲j & 1024) != 0) {
                        J.d dVar2 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof s) {
                                s sVar2 = (s) pVarF;
                                int i4 = i3 + 1;
                                if (objArrCopyOf.length < i4) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i4, objArrCopyOf.length * 2));
                                    p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i3] = sVar2;
                                i3 = i4;
                            } else if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                int i5 = 0;
                                for (T.p pVar3 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar3 != null; pVar3 = pVar3.f۶۴۷۵m) {
                                    if ((pVar3.f۶۴۷۲j & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new J.d(new T.p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.b(pVarF);
                                                pVarF = null;
                                            }
                                            dVar2.b(pVar3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            pVarF = AbstractC۰۷۷۲g.f(dVar2);
                        }
                        break;
                    }
                    pVarF = pVarF.f۶۴۷۵m;
                }
            }
        }
        u uVar = u.f۶۷۵۶a;
        p۰۴۵m2.j.f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i3, uVar);
        if (i3 > 0) {
            int i6 = i3 - 1;
            do {
                s sVar3 = (s) objArrCopyOf[i6];
                if (t(sVar3) && a(sVar3, qVar)) {
                    return true;
                }
                i6--;
            } while (i6 >= 0);
        }
        return false;
    }

    public static final boolean z(s sVar, B2.q qVar) {
        Object[] objArrCopyOf = new s[16];
        T.p pVar = sVar.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        J.d dVar = new J.d(new T.p[16]);
        T.p pVar2 = pVar.f۶۴۷۵m;
        if (pVar2 == null) {
            AbstractC۰۷۷۲g.b(dVar, pVar);
        } else {
            dVar.b(pVar2);
        }
        int i3 = 0;
        while (dVar.m()) {
            T.p pVarF = (T.p) dVar.o(dVar.f۴۰۱۵j - 1);
            if ((pVarF.f۶۴۷۳k & 1024) == 0) {
                AbstractC۰۷۷۲g.b(dVar, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f۶۴۷۲j & 1024) != 0) {
                        J.d dVar2 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof s) {
                                s sVar2 = (s) pVarF;
                                int i4 = i3 + 1;
                                if (objArrCopyOf.length < i4) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i4, objArrCopyOf.length * 2));
                                    p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i3] = sVar2;
                                i3 = i4;
                            } else if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                int i5 = 0;
                                for (T.p pVar3 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar3 != null; pVar3 = pVar3.f۶۴۷۵m) {
                                    if ((pVar3.f۶۴۷۲j & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new J.d(new T.p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.b(pVarF);
                                                pVarF = null;
                                            }
                                            dVar2.b(pVar3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            pVarF = AbstractC۰۷۷۲g.f(dVar2);
                        }
                        break;
                    }
                    pVarF = pVarF.f۶۴۷۵m;
                }
            }
        }
        u uVar = u.f۶۷۵۶a;
        p۰۴۵m2.j.f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i3, uVar);
        if (i3 <= 0) {
            return false;
        }
        int i6 = 0;
        do {
            s sVar3 = (s) objArrCopyOf[i6];
            if (t(sVar3) && k(sVar3, qVar)) {
                return true;
            }
            i6++;
        } while (i6 < i3);
        return false;
    }
}
