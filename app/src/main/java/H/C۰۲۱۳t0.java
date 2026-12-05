package H;

import B0.C۰۰۳۴f;
import E.C۰۰۶۵b0;
import H0.C۰۲۲۶a;
import io.nekohasekai.libbox.Libbox;
import java.util.List;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۷۹x.C۰۸۸۸e;

/* JADX INFO: renamed from: H.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۱۳t0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۸۴۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۲۸۴۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۲۸۴۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۲۸۵۰l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۲۱۳t0(int i3, int i4, Object obj, Object obj2) {
        super(1);
        this.f۲۸۴۷i = i4;
        this.f۲۸۴۹k = obj;
        this.f۲۸۴۸j = i3;
        this.f۲۸۵۰l = obj2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:116:0x0287 A[PHI: r1
  0x0287: PHI (r1v108 java.util.List) = 
  (r1v99 java.util.List)
  (r1v101 java.util.List)
  (r1v103 java.util.List)
  (r1v105 java.util.List)
  (r1v107 java.util.List)
  (r1v110 java.util.List)
 binds: [B:130:0x02b6, B:127:0x02ad, B:124:0x02a4, B:121:0x029b, B:118:0x0292, B:115:0x0285] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0053 A[PHI: r10
  0x0053: PHI (r10v7 H0.A) = (r10v4 H0.A), (r10v8 H0.A) binds: [B:24:0x009f, B:12:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:270:0x0556  */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        r rVar;
        int i3;
        int i4;
        r rVar2;
        int i5;
        int i6;
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        B0.G g3;
        B0.G g4;
        p۰۷۹x.n0 n0Var;
        p۰۷۹x.n0 n0Var2;
        List listA;
        B0.G g5;
        B0.G g6;
        p۰۷۹x.n0 n0Var3;
        p۰۷۹x.n0 n0Var4;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        C۰۲۲۶a r3;
        p۰۸۷z.s sVar;
        int i7 = 28;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj2 = this.f۲۸۵۰l;
        Object obj3 = this.f۲۸۴۹k;
        int i8 = 0;
        int i9 = this.f۲۸۴۸j;
        int i10 = 1;
        switch (this.f۲۸۴۷i) {
            case 0:
                r rVar3 = (r) obj;
                C۰۲۱۵u0 r4 = (C۰۲۱۵u0) obj3;
                if (r4.f۲۸۶۴e == i9) {
                    p۰۳۱j.v vVar = (p۰۳۱j.v) obj2;
                    if (p۰۴۵m2.j.a(vVar, r4.f۲۸۶۵f) && (rVar3 instanceof C۰۲۱۶v)) {
                        long[] jArr = vVar.f۸۶۳۴a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i11 = 0;
                            while (true) {
                                long j3 = jArr[i11];
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i12 = 8;
                                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                                    int i14 = i8;
                                    while (i14 < i13) {
                                        if ((j3 & 255) < 128) {
                                            int i15 = (i11 << 3) + i14;
                                            Object obj4 = vVar.f۸۶۳۵b[i15];
                                            boolean z3 = vVar.f۸۶۳۶c[i15] != i9;
                                            if (z3) {
                                                C۰۲۱۶v r5 = (C۰۲۱۶v) rVar3;
                                                rVar2 = rVar3;
                                                r5.f۲۸۷۴n.o(obj4, r4);
                                                if (obj4 instanceof H) {
                                                    H h3 = (H) obj4;
                                                    i5 = i9;
                                                    if (!((p۰۳۱j.y) r5.f۲۸۷۴n.f۲۳۱h).b(h3)) {
                                                        r5.f۲۸۷۷q.p(h3);
                                                    }
                                                    p۰۳۱j.y yVar = r4.f۲۸۶۶g;
                                                    if (yVar != null) {
                                                        yVar.g(obj4);
                                                    }
                                                }
                                                if (z3) {
                                                    vVar.e(i15);
                                                }
                                                i6 = 8;
                                            } else {
                                                rVar2 = rVar3;
                                            }
                                            i5 = i9;
                                            if (z3) {
                                                vVar.e(i15);
                                            }
                                            i6 = 8;
                                        } else {
                                            rVar2 = rVar3;
                                            i5 = i9;
                                            i6 = i12;
                                        }
                                        j3 >>= i6;
                                        i14++;
                                        i12 = i6;
                                        i10 = 1;
                                        rVar3 = rVar2;
                                        i9 = i5;
                                    }
                                    rVar = rVar3;
                                    i3 = i9;
                                    i4 = i10;
                                    if (i13 != i12) {
                                        break;
                                    }
                                } else {
                                    rVar = rVar3;
                                    i3 = i9;
                                    i4 = i10;
                                }
                                if (i11 != length) {
                                    i11 += i4;
                                    i10 = i4;
                                    rVar3 = rVar;
                                    i9 = i3;
                                    i8 = 0;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
                p۰۴۶n.t0 t0Var = (p۰۴۶n.t0) obj3;
                int iS = X.k.s(t0Var.f۹۵۰۹u.f(), 0, i9);
                int i16 = t0Var.f۹۵۱۰v ? iS - i9 : -iS;
                boolean z4 = t0Var.f۹۵۱۱w;
                int i17 = z4 ? 0 : i16;
                if (!z4) {
                    i16 = 0;
                }
                C۰۰۶۵b0 r6 = new C۰۰۶۵b0((p۰۵۶q0.P) obj2, i17, i16, i10);
                o3.f۱۰۰۴۳a = true;
                r6.i(o3);
                o3.f۱۰۰۴۳a = false;
                break;
            default:
                B.U u3 = (B.U) obj;
                H0.A a3 = null;
                p۰۷۹x.b0 b0Var = (p۰۷۹x.b0) obj3;
                switch (AbstractC۰۶۲۱j.c(i9)) {
                    case 0:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (!B0.I.b(u3.f۲۲۳f)) {
                                boolean zF = u3.f();
                                long j4 = u3.f۲۲۳f;
                                int iE = zF ? B0.I.e(j4) : B0.I.d(j4);
                                u3.p(iE, iE);
                            } else {
                                u3.i();
                            }
                        }
                        break;
                    case 1:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (!B0.I.b(u3.f۲۲۳f)) {
                                boolean zF2 = u3.f();
                                long j5 = u3.f۲۲۳f;
                                int iD = zF2 ? B0.I.d(j5) : B0.I.e(j5);
                                u3.p(iD, iD);
                            } else {
                                u3.l();
                            }
                        }
                        break;
                    case 2:
                        B.i0 i0Var = u3.f۲۲۲e;
                        i0Var.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (!u3.f()) {
                                i0Var.f۳۱۳a = null;
                                if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (numE = u3.e()) != null) {
                                    int iIntValue = numE.intValue();
                                    u3.p(iIntValue, iIntValue);
                                }
                            } else {
                                i0Var.f۳۱۳a = null;
                                if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (numD = u3.d()) != null) {
                                    int iIntValue2 = numD.intValue();
                                    u3.p(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        break;
                    case 3:
                        B.i0 i0Var2 = u3.f۲۲۲e;
                        i0Var2.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (!u3.f()) {
                                i0Var2.f۳۱۳a = null;
                                if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (numD2 = u3.d()) != null) {
                                    int iIntValue3 = numD2.intValue();
                                    u3.p(iIntValue3, iIntValue3);
                                }
                            } else {
                                i0Var2.f۳۱۳a = null;
                                if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (numE2 = u3.e()) != null) {
                                    int iIntValue4 = numE2.intValue();
                                    u3.p(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        break;
                    case 4:
                        u3.j();
                        break;
                    case 5:
                        u3.k();
                        break;
                    case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                        u3.n();
                        break;
                    case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                        u3.m();
                        break;
                    case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (!u3.f()) {
                                u3.m();
                            } else {
                                u3.n();
                            }
                        }
                        break;
                    case 9:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (!u3.f()) {
                                u3.n();
                            } else {
                                u3.m();
                            }
                        }
                        break;
                    case 10:
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (g3 = u3.f۲۲۰c) != null) {
                            int iG = u3.g(g3, -1);
                            u3.p(iG, iG);
                        }
                        break;
                    case 11:
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (g4 = u3.f۲۲۰c) != null) {
                            int iG2 = u3.g(g4, 1);
                            u3.p(iG2, iG2);
                        }
                        break;
                    case 12:
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (n0Var = u3.f۲۲۶i) != null) {
                            int iH = u3.h(n0Var, -1);
                            u3.p(iH, iH);
                        }
                        break;
                    case 13:
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (n0Var2 = u3.f۲۲۶i) != null) {
                            int iH2 = u3.h(n0Var2, 1);
                            u3.p(iH2, iH2);
                        }
                        break;
                    case 14:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            u3.p(0, 0);
                        }
                        break;
                    case 15:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        C۰۰۳۴f r7 = u3.f۲۲۴g;
                        if (r7.f۴۶۳a.length() > 0) {
                            int length2 = r7.f۴۶۳a.length();
                            u3.p(length2, length2);
                        }
                        break;
                    case 16:
                        b0Var.f۱۱۹۰۱b.d(false);
                        break;
                    case 17:
                        b0Var.f۱۱۹۰۱b.n();
                        break;
                    case 18:
                        b0Var.f۱۱۹۰۱b.f();
                        break;
                    case 19:
                        listA = u3.a(C۰۸۸۸e.f۱۱۹۳۳n);
                        if (listA != null) {
                            b0Var.a(listA);
                        }
                        break;
                    case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                        listA = u3.a(C۰۸۸۸e.f۱۱۹۳۴o);
                        if (listA != null) {
                            b0Var.a(listA);
                        }
                        break;
                    case 21:
                        listA = u3.a(C۰۸۸۸e.f۱۱۹۳۵p);
                        if (listA != null) {
                            b0Var.a(listA);
                        }
                        break;
                    case 22:
                        listA = u3.a(C۰۸۸۸e.f۱۱۹۳۶q);
                        if (listA != null) {
                            b0Var.a(listA);
                        }
                        break;
                    case 23:
                        listA = u3.a(C۰۸۸۸e.f۱۱۹۳۷r);
                        if (listA != null) {
                            b0Var.a(listA);
                        }
                        break;
                    case 24:
                        listA = u3.a(C۰۸۸۸e.f۱۱۹۳۸s);
                        if (listA != null) {
                            b0Var.a(listA);
                        }
                        break;
                    case 25:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        C۰۰۳۴f r8 = u3.f۲۲۴g;
                        if (r8.f۴۶۳a.length() > 0) {
                            u3.p(0, r8.f۴۶۳a.length());
                        }
                        break;
                    case 26:
                        u3.i();
                        u3.o();
                        break;
                    case 27:
                        u3.l();
                        u3.o();
                        break;
                    case 28:
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (g5 = u3.f۲۲۰c) != null) {
                            int iG3 = u3.g(g5, -1);
                            u3.p(iG3, iG3);
                        }
                        u3.o();
                        break;
                    case 29:
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (g6 = u3.f۲۲۰c) != null) {
                            int iG4 = u3.g(g6, 1);
                            u3.p(iG4, iG4);
                        }
                        u3.o();
                        break;
                    case 30:
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (n0Var3 = u3.f۲۲۶i) != null) {
                            int iH3 = u3.h(n0Var3, -1);
                            u3.p(iH3, iH3);
                        }
                        u3.o();
                        break;
                    case 31:
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (n0Var4 = u3.f۲۲۶i) != null) {
                            int iH4 = u3.h(n0Var4, 1);
                            u3.p(iH4, iH4);
                        }
                        u3.o();
                        break;
                    case 32:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            u3.p(0, 0);
                        }
                        u3.o();
                        break;
                    case 33:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        C۰۰۳۴f r9 = u3.f۲۲۴g;
                        if (r9.f۴۶۳a.length() > 0) {
                            int length3 = r9.f۴۶۳a.length();
                            u3.p(length3, length3);
                        }
                        u3.o();
                        break;
                    case 34:
                        B.i0 i0Var3 = u3.f۲۲۲e;
                        i0Var3.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (u3.f()) {
                                i0Var3.f۳۱۳a = null;
                                if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (numE3 = u3.e()) != null) {
                                    int iIntValue5 = numE3.intValue();
                                    u3.p(iIntValue5, iIntValue5);
                                }
                            } else {
                                i0Var3.f۳۱۳a = null;
                                if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (numD3 = u3.d()) != null) {
                                    int iIntValue6 = numD3.intValue();
                                    u3.p(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        u3.o();
                        break;
                    case 35:
                        B.i0 i0Var4 = u3.f۲۲۲e;
                        i0Var4.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (u3.f()) {
                                i0Var4.f۳۱۳a = null;
                                if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (numD4 = u3.d()) != null) {
                                    int iIntValue7 = numD4.intValue();
                                    u3.p(iIntValue7, iIntValue7);
                                }
                            } else {
                                i0Var4.f۳۱۳a = null;
                                if (u3.f۲۲۴g.f۴۶۳a.length() > 0 && (numE4 = u3.e()) != null) {
                                    int iIntValue8 = numE4.intValue();
                                    u3.p(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        u3.o();
                        break;
                    case 36:
                        u3.j();
                        u3.o();
                        break;
                    case 37:
                        u3.k();
                        u3.o();
                        break;
                    case 38:
                        u3.n();
                        u3.o();
                        break;
                    case 39:
                        u3.m();
                        u3.o();
                        break;
                    case 40:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (u3.f()) {
                                u3.n();
                            } else {
                                u3.m();
                            }
                        }
                        u3.o();
                        break;
                    case 41:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            if (u3.f()) {
                                u3.m();
                            } else {
                                u3.n();
                            }
                        }
                        u3.o();
                        break;
                    case 42:
                        u3.f۲۲۲e.f۳۱۳a = null;
                        if (u3.f۲۲۴g.f۴۶۳a.length() > 0) {
                            long j6 = u3.f۲۲۳f;
                            int i18 = B0.I.f۴۳۷c;
                            int i19 = (int) (j6 & 4294967295L);
                            u3.p(i19, i19);
                        }
                        break;
                    case 43:
                        if (!b0Var.f۱۱۹۰۴e) {
                            r3 = new C۰۲۲۶a("\n", 1);
                            b0Var.a(X.d.F(r3));
                        } else {
                            b0Var.f۱۱۹۰۰a.f۱۱۸۳۶u.i(new H0.l(b0Var.f۱۱۹۱۱l));
                        }
                        break;
                    case 44:
                        if (!b0Var.f۱۱۹۰۴e) {
                            r3 = new C۰۲۲۶a("\t", 1);
                            b0Var.a(X.d.F(r3));
                        } else {
                            ((p۰۴۵m2.q) obj2).f۹۳۰۸h = false;
                        }
                        break;
                    case 45:
                        p۰۷۹x.o0 o0Var = b0Var.f۱۱۹۰۷h;
                        if (o0Var != null) {
                            o0Var.a(H0.A.a(u3.f۲۲۵h, u3.f۲۲۴g, u3.f۲۲۳f, 4));
                        }
                        p۰۷۹x.o0 o0Var2 = b0Var.f۱۱۹۰۷h;
                        if (o0Var2 != null) {
                            p۰۸۷z.s sVar2 = o0Var2.f۱۲۰۵۵b;
                            if (sVar2 != null && (sVar = (p۰۸۷z.s) sVar2.f۱۲۳۰۵i) != null) {
                                o0Var2.f۱۲۰۵۵b = sVar;
                                o0Var2.f۱۲۰۵۷d -= ((H0.A) sVar2.f۱۲۳۰۶j).f۲۹۱۹a.f۴۶۳a.length();
                                o0Var2.f۱۲۰۵۶c = new p۰۸۷z.s(o0Var2.f۱۲۰۵۶c, i7, (H0.A) sVar2.f۱۲۳۰۶j);
                                a3 = (H0.A) sVar.f۱۲۳۰۶j;
                            }
                            if (a3 != null) {
                                b0Var.f۱۱۹۱۰k.i(a3);
                            }
                        }
                        break;
                    case 46:
                        p۰۷۹x.o0 o0Var3 = b0Var.f۱۱۹۰۷h;
                        if (o0Var3 != null) {
                            p۰۸۷z.s sVar3 = o0Var3.f۱۲۰۵۶c;
                            if (sVar3 != null) {
                                o0Var3.f۱۲۰۵۶c = (p۰۸۷z.s) sVar3.f۱۲۳۰۵i;
                                H0.A a4 = (H0.A) sVar3.f۱۲۳۰۶j;
                                o0Var3.f۱۲۰۵۵b = new p۰۸۷z.s(o0Var3.f۱۲۰۵۵b, i7, a4);
                                o0Var3.f۱۲۰۵۷d = a4.f۲۹۱۹a.f۴۶۳a.length() + o0Var3.f۱۲۰۵۷d;
                                a3 = (H0.A) sVar3.f۱۲۳۰۶j;
                            }
                            if (a3 != null) {
                                b0Var.f۱۱۹۱۰k.i(a3);
                            }
                        }
                        break;
                }
                break;
        }
        return nVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۱۳t0(int i3, p۰۷۹x.b0 b0Var, p۰۴۵m2.q qVar) {
        super(1);
        this.f۲۸۴۷i = 2;
        this.f۲۸۴۸j = i3;
        this.f۲۸۴۹k = b0Var;
        this.f۲۸۵۰l = qVar;
    }
}
