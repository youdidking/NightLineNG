package Y;

import B.T;
import B.e0;
import H.C۰۲۱۴u;
import p۰۳۱j.y;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.E;
import p۰۶۲s0.InterfaceC۰۷۷۷l;
import p۰۶۲s0.b0;
import p۰۶۲s0.d0;
import p۰۶۲s0.h0;
import p۰۶۲s0.p0;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class s extends T.p implements InterfaceC۰۷۷۷l, d0, p۰۵۹r0.e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f۶۷۵۱u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۶۷۵۲v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public r f۶۷۵۳w;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x009a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0030 -> B:6:0x0014). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0033 -> B:6:0x0014). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final boolean K0(Y.s r11) {
        /*
            T.p r11 = r11.f۶۴۷۰h
            boolean r0 = r11.f۶۴۸۲t
            r1 = 0
            if (r0 == 0) goto La3
            J.d r0 = new J.d
            r2 = 16
            T.p[] r3 = new T.p[r2]
            r0.<init>(r3)
            T.p r3 = r11.f۶۴۷۵m
            if (r3 != 0) goto L18
        L14:
            p۰۶۲s0.AbstractC۰۷۷۲g.b(r0, r11)
            goto L1b
        L18:
            r0.b(r3)
        L1b:
            boolean r11 = r0.m()
            r3 = 0
            if (r11 == 0) goto La2
            int r11 = r0.f۴۰۱۵j
            r4 = 1
            int r11 = r11 - r4
            java.lang.Object r11 = r0.o(r11)
            T.p r11 = (T.p) r11
            int r5 = r11.f۶۴۷۳k
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L14
            r5 = r11
        L33:
            if (r5 == 0) goto L14
            int r6 = r5.f۶۴۷۲j
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L9f
            r7 = r1
            r6 = r5
        L3d:
            if (r6 == 0) goto L9f
            boolean r8 = r6 instanceof Y.s
            if (r8 == 0) goto L64
            Y.s r6 = (Y.s) r6
            Y.r r8 = r6.f۶۷۵۳w
            if (r8 == 0) goto L9a
            Y.r r11 = r6.J0()
            int r11 = r11.ordinal()
            if (r11 == 0) goto L62
            if (r11 == r4) goto L62
            r0 = 2
            if (r11 == r0) goto L62
            r0 = 3
            if (r11 != r0) goto L5c
            goto L63
        L5c:
            B1.c r11 = new B1.c
            r11.<init>()
            throw r11
        L62:
            r3 = r4
        L63:
            return r3
        L64:
            int r8 = r6.f۶۴۷۲j
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L9a
            boolean r8 = r6 instanceof p۰۶۲s0.AbstractC۰۷۷۹n
            if (r8 == 0) goto L9a
            r8 = r6
            s0.n r8 = (p۰۶۲s0.AbstractC۰۷۷۹n) r8
            T.p r8 = r8.f۱۰۷۱۲v
            r9 = r3
        L74:
            if (r8 == 0) goto L97
            int r10 = r8.f۶۴۷۲j
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L94
            int r9 = r9 + 1
            if (r9 != r4) goto L82
            r6 = r8
            goto L94
        L82:
            if (r7 != 0) goto L8b
            J.d r7 = new J.d
            T.p[] r10 = new T.p[r2]
            r7.<init>(r10)
        L8b:
            if (r6 == 0) goto L91
            r7.b(r6)
            r6 = r1
        L91:
            r7.b(r8)
        L94:
            T.p r8 = r8.f۶۴۷۵m
            goto L74
        L97:
            if (r9 != r4) goto L9a
            goto L3d
        L9a:
            T.p r6 = p۰۶۲s0.AbstractC۰۷۷۲g.f(r7)
            goto L3d
        L9f:
            T.p r5 = r5.f۶۴۷۵m
            goto L33
        La2:
            return r3
        La3:
            java.lang.String r11 = "visitSubtreeIf called on an unattached node"
            Y0.d.R(r11)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.s.K0(Y.s):boolean");
    }

    public static final boolean L0(s sVar) {
        C۰۲۱۴u r3;
        T.p pVar = sVar.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        T.p pVar2 = pVar.f۶۴۷۴l;
        E eT = AbstractC۰۷۷۲g.t(sVar);
        while (eT != null) {
            if ((((T.p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 1024) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 1024) != 0) {
                        T.p pVarF = pVar2;
                        J.d dVar = null;
                        while (pVarF != null) {
                            if (pVarF instanceof s) {
                                s sVar2 = (s) pVarF;
                                if (sVar2.f۶۷۵۳w != null) {
                                    int iOrdinal = sVar2.J0().ordinal();
                                    if (iOrdinal == 0) {
                                        return false;
                                    }
                                    if (iOrdinal == 1) {
                                        return true;
                                    }
                                    if (iOrdinal == 2 || iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new B1.c();
                                }
                            } else if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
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
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    @Override // T.p
    public final void B0() {
        int iOrdinal = J0().ordinal();
        if (iOrdinal == 0) {
            ((androidx.compose.ui.focus.b) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getFocusOwner()).a(8, true, false);
            d.q(this);
        } else if (iOrdinal == 1) {
            T tF = d.F(this);
            try {
                if (tF.f۲۱۵b) {
                    T.a(tF);
                }
                tF.f۲۱۵b = true;
                N0(r.f۶۷۴۹j);
                T.b(tF);
            } catch (Throwable th) {
                T.b(tF);
                throw th;
            }
        } else if (iOrdinal == 2) {
            ((androidx.compose.ui.focus.b) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getFocusOwner()).a(8, true, false);
            d.q(this);
        }
        this.f۶۷۵۳w = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [T.p] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final k I0() {
        C۰۲۱۴u r4;
        k kVar = new k();
        kVar.f۶۷۳۰a = true;
        o oVar = o.f۶۷۴۳b;
        kVar.f۶۷۳۱b = oVar;
        kVar.f۶۷۳۲c = oVar;
        kVar.f۶۷۳۳d = oVar;
        kVar.f۶۷۳۴e = oVar;
        kVar.f۶۷۳۵f = oVar;
        kVar.f۶۷۳۶g = oVar;
        kVar.f۶۷۳۷h = oVar;
        kVar.f۶۷۳۸i = oVar;
        kVar.f۶۷۳۹j = h.f۶۷۲۳k;
        kVar.f۶۷۴۰k = h.f۶۷۲۴l;
        T.p pVar = this.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        E eT = AbstractC۰۷۷۲g.t(this);
        T.p pVar2 = pVar;
        loop0: while (eT != null) {
            if ((((T.p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 3072) != 0) {
                while (pVar2 != null) {
                    int i3 = pVar2.f۶۴۷۲j;
                    if ((i3 & 3072) != 0) {
                        if (pVar2 != pVar && (i3 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i3 & 2048) != 0) {
                            ?? F3 = pVar2;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof m) {
                                    ((m) F3).p0(kVar);
                                } else if ((F3.f۶۴۷۲j & 2048) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                    T.p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                    int i4 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f۶۴۷۲j & 2048) != 0) {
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
            pVar2 = (eT == null || (r4 = eT.C) == null) ? null : (p0) r4.f۲۸۵۵e;
        }
        return kVar;
    }

    public final r J0() {
        r rVar;
        E e3;
        h0 h0Var;
        g focusOwner;
        b0 b0Var = this.f۶۴۷۰h.f۶۴۷۷o;
        T t3 = (b0Var == null || (e3 = b0Var.f۱۰۶۵۴s) == null || (h0Var = e3.f۱۰۴۸۸p) == null || (focusOwner = ((C۰۸۴۵t) h0Var).getFocusOwner()) == null) ? null : ((androidx.compose.ui.focus.b) focusOwner).f۷۲۱۱h;
        if (t3 != null && (rVar = (r) ((y) t3.f۲۱۶c).e(this)) != null) {
            return rVar;
        }
        r rVar2 = this.f۶۷۵۳w;
        return rVar2 == null ? r.f۶۷۴۹j : rVar2;
    }

    public final void M0() {
        r rVar = this.f۶۷۵۳w;
        if (rVar == null) {
            if (!(!(rVar != null))) {
                throw new IllegalStateException("Re-initializing focus target node.".toString());
            }
            T tF = d.F(this);
            try {
                if (tF.f۲۱۵b) {
                    T.a(tF);
                }
                tF.f۲۱۵b = true;
                N0((L0(this) && K0(this)) ? r.f۶۷۴۸i : r.f۶۷۴۹j);
                T.b(tF);
            } catch (Throwable th) {
                T.b(tF);
                throw th;
            }
        }
        int iOrdinal = J0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            p۰۴۵m2.u uVar = new p۰۴۵m2.u();
            AbstractC۰۷۷۲g.q(this, new e0(uVar, 5, this));
            Object obj = uVar.f۹۳۱۲h;
            if (obj == null) {
                p۰۴۵m2.j.j("focusProperties");
                throw null;
            }
            if (((j) obj).a()) {
                return;
            }
            ((androidx.compose.ui.focus.b) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getFocusOwner()).a(8, true, true);
        }
    }

    public final void N0(r rVar) {
        ((y) d.F(this).f۲۱۶c).j(this, rVar);
    }

    @Override // p۰۶۲s0.d0
    public final void q0() {
        r rVarJ0 = J0();
        M0();
        if (rVarJ0 != J0()) {
            d.A(this);
        }
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }
}
