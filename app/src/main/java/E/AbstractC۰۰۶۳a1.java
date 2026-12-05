package E;

import H.C۰۱۸۱d;
import H.C۰۱۹۲i0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import java.util.WeakHashMap;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.AbstractC۰۶۱۹h;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۵۸r.C۰۷۴۴d;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.AbstractC۰۸۲۷j0;

/* JADX INFO: renamed from: E.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۶۳a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f۱۲۵۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f۱۲۵۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f۱۲۵۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f۱۲۵۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f۱۲۵۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f۱۲۵۵f;

    static {
        float f3 = G.h.f۲۲۲۸a;
        f۱۲۵۰a = G.h.f۲۲۳۰c;
        f۱۲۵۱b = 8;
        f۱۲۵۲c = 4;
        float f4 = G.h.f۲۲۲۹b;
        float f5 = G.h.f۲۲۳۱d;
        float f6 = 2;
        f۱۲۵۳d = (f4 - f5) / f6;
        f۱۲۵۴e = (G.h.f۲۲۲۸a - f5) / f6;
        f۱۲۵۵f = 12;
    }

    public static final void a(T.q qVar, long j3, long j4, float f3, p۰۵۸r.Z z3, P.a aVar, C۰۲۰۷q r31, int i3) {
        T.q qVar2;
        int i4;
        long j5;
        float f4;
        p۰۵۸r.Z i5;
        T.q qVar3;
        long j6;
        float f5;
        p۰۵۸r.Z z4;
        r31.b0(1596802123);
        int i6 = i3 | 6;
        if ((i3 & 48) == 0) {
            i6 |= r31.f(j3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= 128;
        }
        int i7 = i6 | 3072;
        if ((i3 & 24576) == 0) {
            i7 = i6 | 11264;
        }
        if ((196608 & i3) == 0) {
            i7 |= r31.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i7) == 74898 && r31.F()) {
            r31.U();
            qVar3 = qVar;
            j6 = j4;
            f5 = f3;
            z4 = z3;
        } else {
            r31.W();
            if ((i3 & 1) == 0 || r31.D()) {
                T.n nVar = T.n.f۶۴۶۹b;
                long jA = AbstractC۰۱۱۷t.a((r) r31.l(AbstractC۰۱۱۷t.f۱۷۱۰a), j3);
                float f6 = P0.f۱۰۶۱a;
                WeakHashMap weakHashMap = p۰۵۸r.a0.f۱۰۱۹۱v;
                qVar2 = nVar;
                i4 = i7 & (-58241);
                j5 = jA;
                f4 = f6;
                i5 = new p۰۵۸r.I(C۰۷۴۴d.e(r31).f۱۰۱۹۸g, 32 | AbstractC۰۷۴۵e.f۱۰۲۲۹g);
            } else {
                r31.U();
                i4 = i7 & (-58241);
                qVar2 = qVar;
                j5 = j4;
                f4 = f3;
                i5 = z3;
            }
            r31.s();
            int i8 = (i4 & 14) | 12582912;
            int i9 = i4 << 3;
            b2.a(qVar2, null, j3, j5, f4, 0.0f, null, P.b.c(105663120, new C۰۱۰۳o(i5, 2, aVar), r31), r31, i8 | (i9 & 896) | (i9 & 57344), 98);
            qVar3 = qVar2;
            j6 = j5;
            f5 = f4;
            z4 = i5;
        }
        C۰۲۱۵u0 r10 = r31.v();
        if (r10 != null) {
            r10.f۲۸۶۳d = new R0(qVar3, j3, j6, f5, z4, aVar, i3);
        }
    }

    public static final void b(p۰۵۸r.U u3, boolean z3, p۰۴۱l2.a aVar, P.a aVar2, T.q qVar, boolean z4, p۰۴۱l2.e eVar, boolean z5, Q0 q3, p۰۵۵q.l lVar, C۰۲۰۷q r34, int i3) {
        int i4;
        T.q qVar2;
        boolean z6;
        boolean z7;
        p۰۵۵q.l lVar2;
        p۰۵۵q.l lVar3;
        boolean z8;
        P.a aVarC;
        boolean z9;
        T.q qVar3;
        boolean z10;
        p۰۵۵q.l lVar4;
        r34.b0(-663510974);
        if ((i3 & 6) == 0) {
            i4 = (r34.g(u3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r34.h(z3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r34.i(aVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r34.i(aVar2) ? 2048 : 1024;
        }
        int i5 = i4 | 221184;
        if ((1572864 & i3) == 0) {
            i5 |= r34.i(eVar) ? 1048576 : 524288;
        }
        int i6 = i5 | 12582912;
        if ((100663296 & i3) == 0) {
            i6 |= r34.g(q3) ? 67108864 : 33554432;
        }
        int i7 = i6 | 805306368;
        if ((i7 & 306783379) == 306783378 && r34.F()) {
            r34.U();
            qVar3 = qVar;
            z9 = z4;
            z10 = z5;
            lVar4 = lVar;
        } else {
            r34.W();
            if ((i3 & 1) == 0 || r34.D()) {
                qVar2 = T.n.f۶۴۶۹b;
                z6 = true;
                z7 = true;
                lVar2 = null;
            } else {
                r34.U();
                qVar2 = qVar;
                z6 = z4;
                z7 = z5;
                lVar2 = lVar;
            }
            r34.s();
            r34.Z(-103235253);
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (lVar2 == null) {
                Object objP = r34.P();
                if (objP == obj) {
                    objP = new p۰۵۵q.l();
                    r34.j0(objP);
                }
                lVar3 = (p۰۵۵q.l) objP;
            } else {
                lVar3 = lVar2;
            }
            r34.r(false);
            p۰۵۵q.l lVar5 = lVar3;
            boolean z11 = z6;
            P.a aVarC2 = P.b.c(-1419576100, new U0(q3, z3, z11, eVar, z7, aVar2), r34);
            r34.Z(-103209106);
            if (eVar == null) {
                z8 = z11;
                aVarC = null;
            } else {
                z8 = z11;
                aVarC = P.b.c(1644987592, new V0(q3, z3, z8, eVar), r34);
            }
            r34.r(false);
            Object objP2 = r34.P();
            if (objP2 == obj) {
                objP2 = C۰۱۸۱d.N(0);
                r34.j0(objP2);
            }
            C۰۱۹۲i0 r6 = (C۰۱۹۲i0) objP2;
            T.q qVarA = u3.a(androidx.compose.foundation.layout.c.b(androidx.compose.foundation.selection.a.a(qVar2, z3, lVar5, z8, new p۰۸۸z0.g(4), aVar), 0.0f, f۱۲۵۰a, 1), true);
            Object objP3 = r34.P();
            if (objP3 == obj) {
                objP3 = new C0(1, r6);
                r34.j0(objP3);
            }
            T.q qVarE = androidx.compose.ui.layout.a.e(qVarA, (p۰۴۱l2.c) objP3);
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۵l, true);
            int i8 = r34.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r7 = r34.n();
            T.q qVarD = T.a.d(r34, qVarE);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            p۰۴۱l2.a aVar3 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r34.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r34.d0();
            if (r34.f۲۸۰۹O) {
                r34.m(aVar3);
            } else {
                r34.m0();
            }
            C۰۱۸۱d.V(r34, hE, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r34, r7, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r34.f۲۸۰۹O || !p۰۴۵m2.j.a(r34.P(), Integer.valueOf(i8))) {
                A.k.p(i8, r34, i8, r3);
            }
            C۰۱۸۱d.V(r34, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            H.Y0 y0A = AbstractC۰۶۱۹h.a(z3 ? 1.0f : 0.0f, AbstractC۰۶۱۶e.i(100, 0, null, 6), null, r34, 48, 28);
            N0.b bVar = (N0.b) r34.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f);
            long jG = X.d.g((r6.h() - bVar.l(G.h.f۲۲۲۹b)) / 2, bVar.O(f۱۲۵۵f));
            boolean zG = r34.g(lVar5) | r34.f(jG);
            Object objP4 = r34.P();
            if (zG || objP4 == obj) {
                objP4 = new F.D(lVar5, jG);
                r34.j0(objP4);
            }
            P.a aVarC3 = P.b.c(691730997, new A2.y(4, (F.D) objP4), r34);
            P.a aVarC4 = P.b.c(-474426875, new C۰۱۰۳o(y0A, 3, q3), r34);
            boolean zG2 = r34.g(y0A);
            Object objP5 = r34.P();
            if (zG2 || objP5 == obj) {
                objP5 = new B.H(y0A, 3);
                r34.j0(objP5);
            }
            z9 = z8;
            c(aVarC3, aVarC4, aVarC2, aVarC, z7, (p۰۴۱l2.a) objP5, r34, ((i7 >> 9) & 57344) | 438);
            r34.r(true);
            qVar3 = qVar2;
            z10 = z7;
            lVar4 = lVar2;
        }
        C۰۲۱۵u0 r12 = r34.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new T0(u3, z3, aVar, aVar2, qVar3, z9, eVar, z10, q3, lVar4, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:118:0x020e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0225  */
    /* JADX WARN: Code duplicated, block: B:123:0x0229  */
    /* JADX WARN: Code duplicated, block: B:129:0x0252  */
    /* JADX WARN: Code duplicated, block: B:82:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x0156  */
    /* JADX WARN: Code duplicated, block: B:90:0x0171  */
    /* JADX WARN: Code duplicated, block: B:93:0x018e  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a4  */
    public static final void c(P.a aVar, P.a aVar2, P.a aVar3, P.a aVar4, boolean z3, p۰۴۱l2.a aVar5, C۰۲۰۷q r28, int i3) {
        int i4;
        int i5;
        C۰۷۷۴i r10;
        T.i iVar;
        p۰۵۶q0.H hE;
        int i6;
        InterfaceC۰۲۰۶p0 r3;
        T.q qVarD;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objP;
        p۰۵۶q0.H hE2;
        int i7;
        InterfaceC۰۲۰۶p0 r11;
        T.q qVarD2;
        r28.b0(-1427075886);
        if ((i3 & 6) == 0) {
            i4 = (r28.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r28.i(aVar2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r28.i(aVar3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r28.i(aVar4) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r28.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r28.i(aVar5) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && r28.F()) {
            r28.U();
        } else {
            int i8 = 458752 & i4;
            int i9 = 57344 & i4;
            boolean z8 = (i8 == 131072) | ((i4 & 7168) == 2048) | (i9 == 16384);
            Object objP2 = r28.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (z8 || objP2 == obj) {
                objP2 = new X0(aVar5, aVar4, z3);
                r28.j0(objP2);
            }
            p۰۵۶q0.H h3 = (p۰۵۶q0.H) objP2;
            T.n nVar = T.n.f۶۴۶۹b;
            int i10 = r28.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r14 = r28.n();
            T.q qVarD3 = T.a.d(r28, nVar);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r5 = C۰۷۷۵j.f۱۰۶۹۵b;
            boolean z9 = r28.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
            if (!z9) {
                C۰۱۸۱d.J();
                throw null;
            }
            r28.d0();
            if (r28.f۲۸۰۹O) {
                r28.m(r5);
            } else {
                r28.m0();
            }
            C۰۷۷۴i r12 = C۰۷۷۵j.f۱۰۶۹۸e;
            C۰۱۸۱d.V(r28, h3, r12);
            C۰۷۷۴i r13 = C۰۷۷۵j.f۱۰۶۹۷d;
            C۰۱۸۱d.V(r28, r14, r13);
            C۰۷۷۴i r15 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r28.f۲۸۰۹O) {
                i5 = i9;
            } else {
                i5 = i9;
                if (!p۰۴۵m2.j.a(r28.P(), Integer.valueOf(i10))) {
                }
                r10 = C۰۷۷۵j.f۱۰۶۹۶c;
                C۰۱۸۱d.V(r28, qVarD3, r10);
                aVar.invoke(r28, Integer.valueOf(i4 & 14));
                aVar2.invoke(r28, Integer.valueOf((i4 >> 3) & 14));
                T.q qVarC = androidx.compose.ui.layout.a.c(nVar, "icon");
                iVar = T.b.f۶۴۴۱h;
                hE = AbstractC۰۷۵۶p.e(iVar, false);
                i6 = r28.f۲۸۱۰P;
                r3 = r28.n();
                qVarD = T.a.d(r28, qVarC);
                if (z9) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r28.d0();
                if (r28.f۲۸۰۹O) {
                    r28.m(r5);
                } else {
                    r28.m0();
                }
                C۰۱۸۱d.V(r28, hE, r12);
                C۰۱۸۱d.V(r28, r3, r13);
                if (r28.f۲۸۰۹O || !p۰۴۵m2.j.a(r28.P(), Integer.valueOf(i6))) {
                    A.k.p(i6, r28, i6, r15);
                }
                C۰۱۸۱d.V(r28, qVarD, r10);
                aVar3.invoke(r28, Integer.valueOf((i4 >> 6) & 14));
                r28.r(true);
                r28.Z(1087198243);
                if (aVar4 != null) {
                    T.q qVarC2 = androidx.compose.ui.layout.a.c(nVar, "label");
                    if (i5 == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (i8 == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z5 | z6;
                    objP = r28.P();
                    if (z7 || objP == obj) {
                        objP = new W0(z3, aVar5, 0);
                        r28.j0(objP);
                    }
                    T.q qVarI = androidx.compose.foundation.layout.a.i(androidx.compose.ui.graphics.a.a(qVarC2, (p۰۴۱l2.c) objP), f۱۲۵۱b / 2, 0.0f, 2);
                    hE2 = AbstractC۰۷۵۶p.e(iVar, false);
                    i7 = r28.f۲۸۱۰P;
                    r11 = r28.n();
                    qVarD2 = T.a.d(r28, qVarI);
                    if (z9) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r28.d0();
                    if (r28.f۲۸۰۹O) {
                        r28.m(r5);
                    } else {
                        r28.m0();
                    }
                    C۰۱۸۱d.V(r28, hE2, r12);
                    C۰۱۸۱d.V(r28, r11, r13);
                    if (r28.f۲۸۰۹O || !p۰۴۵m2.j.a(r28.P(), Integer.valueOf(i7))) {
                        A.k.p(i7, r28, i7, r15);
                    }
                    C۰۱۸۱d.V(r28, qVarD2, r10);
                    aVar4.invoke(r28, Integer.valueOf((i4 >> 9) & 14));
                    z4 = true;
                    r28.r(true);
                } else {
                    z4 = true;
                }
                r28.r(false);
                r28.r(z4);
            }
            A.k.p(i10, r28, i10, r15);
            r10 = C۰۷۷۵j.f۱۰۶۹۶c;
            C۰۱۸۱d.V(r28, qVarD3, r10);
            aVar.invoke(r28, Integer.valueOf(i4 & 14));
            aVar2.invoke(r28, Integer.valueOf((i4 >> 3) & 14));
            T.q qVarC3 = androidx.compose.ui.layout.a.c(nVar, "icon");
            iVar = T.b.f۶۴۴۱h;
            hE = AbstractC۰۷۵۶p.e(iVar, false);
            i6 = r28.f۲۸۱۰P;
            r3 = r28.n();
            qVarD = T.a.d(r28, qVarC3);
            if (z9) {
                C۰۱۸۱d.J();
                throw null;
            }
            r28.d0();
            if (r28.f۲۸۰۹O) {
                r28.m(r5);
            } else {
                r28.m0();
            }
            C۰۱۸۱d.V(r28, hE, r12);
            C۰۱۸۱d.V(r28, r3, r13);
            if (r28.f۲۸۰۹O) {
                A.k.p(i6, r28, i6, r15);
            } else {
                A.k.p(i6, r28, i6, r15);
            }
            C۰۱۸۱d.V(r28, qVarD, r10);
            aVar3.invoke(r28, Integer.valueOf((i4 >> 6) & 14));
            r28.r(true);
            r28.Z(1087198243);
            if (aVar4 != null) {
                T.q qVarC4 = androidx.compose.ui.layout.a.c(nVar, "label");
                if (i5 == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (i8 == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z5 | z6;
                objP = r28.P();
                if (z7) {
                    objP = new W0(z3, aVar5, 0);
                    r28.j0(objP);
                } else {
                    objP = new W0(z3, aVar5, 0);
                    r28.j0(objP);
                }
                T.q qVarI2 = androidx.compose.foundation.layout.a.i(androidx.compose.ui.graphics.a.a(qVarC4, (p۰۴۱l2.c) objP), f۱۲۵۱b / 2, 0.0f, 2);
                hE2 = AbstractC۰۷۵۶p.e(iVar, false);
                i7 = r28.f۲۸۱۰P;
                r11 = r28.n();
                qVarD2 = T.a.d(r28, qVarI2);
                if (z9) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r28.d0();
                if (r28.f۲۸۰۹O) {
                    r28.m(r5);
                } else {
                    r28.m0();
                }
                C۰۱۸۱d.V(r28, hE2, r12);
                C۰۱۸۱d.V(r28, r11, r13);
                if (r28.f۲۸۰۹O) {
                    A.k.p(i7, r28, i7, r15);
                } else {
                    A.k.p(i7, r28, i7, r15);
                }
                C۰۱۸۱d.V(r28, qVarD2, r10);
                aVar4.invoke(r28, Integer.valueOf((i4 >> 9) & 14));
                z4 = true;
                r28.r(true);
            } else {
                z4 = true;
            }
            r28.r(false);
            r28.r(z4);
        }
        C۰۲۱۵u0 r8 = r28.v();
        if (r8 != null) {
            r8.f۲۸۶۳d = new K(aVar, aVar2, aVar3, aVar4, z3, aVar5, i3);
        }
    }
}
