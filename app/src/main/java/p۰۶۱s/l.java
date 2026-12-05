package p۰۶۱s;

import B.C۰۰۱۵l;
import D.F;
import H.C۰۱۹۲i0;
import N0.j;
import R.g;
import T.c;
import T.h;
import Z1.n;
import Z1.o;
import Z1.w;
import Z1.x;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p۰۰۱a0.B;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۴۵m2.k;
import p۰۵۴p.X;
import p۰۵۶q0.Z;
import p۰۵۸r.InterfaceC۰۷۴۸h;
import p۰۵۸r.InterfaceC۰۷۵۰j;
import p۰۵۸r.M;
import p۰۶۰r2.d;
import p۰۶۴t.C۰۸۰۶i;
import p۰۶۴t.s;
import p۰۶۴t.t;
import p۰۶۴t.u;
import p۰۶۴t.v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class l extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v f۱۰۳۷۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۳۷۱j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ M f۱۰۳۷۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۳۷۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a f۱۰۳۷۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۷۵۰j f۱۰۳۷۵n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۷۴۸h f۱۰۳۷۶o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۳۷۷p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۳۷۸q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۱۰۳۷۹r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c f۱۰۳۸۰s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ h f۱۰۳۸۱t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(v vVar, M m3, boolean z3, p۰۶۳s2.c cVar, InterfaceC۰۷۵۰j r5, InterfaceC۰۷۴۸h r6, boolean z4, int i3, B2.e eVar, B b3, c cVar2, h hVar) {
        super(2);
        this.f۱۰۳۷۰i = vVar;
        this.f۱۰۳۷۲k = m3;
        this.f۱۰۳۷۳l = z3;
        this.f۱۰۳۷۴m = cVar;
        this.f۱۰۳۷۵n = r5;
        this.f۱۰۳۷۶o = r6;
        this.f۱۰۳۷۷p = z4;
        this.f۱۰۳۷۸q = i3;
        this.f۱۰۳۷۹r = eVar;
        this.f۱۰۳۸۰s = cVar2;
        this.f۱۰۳۸۱t = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:334:0x06d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v47 */
    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        float fA;
        ?? arrayList;
        boolean z3;
        d dVar;
        long j3;
        int i3;
        int i4;
        int iMax;
        int i5;
        int i6;
        o oVar;
        int i7;
        o oVar2;
        float f3;
        List arrayList2;
        int i8;
        int i9;
        ArrayList arrayList3;
        int i10;
        ArrayList arrayList4;
        s sVar;
        ArrayList arrayList5;
        Z z4;
        v vVar;
        n nVar;
        int[] iArr;
        o oVar3;
        ArrayList arrayList6;
        float f4;
        o oVar4;
        Object obj3;
        int i11;
        Object obj4;
        int iMin;
        int i12;
        o oVar5;
        Object obj5;
        int i13;
        s sVar2 = (s) obj;
        long j4 = ((N0.a) obj2).f۴۵۹۱a;
        v vVar2 = this.f۱۰۳۷۰i;
        vVar2.f۱۰۴۵۴r.getValue();
        boolean z5 = vVar2.f۱۰۴۳۸b || sVar2.f۱۰۹۷۷i.H();
        X x3 = X.f۹۷۹۶i;
        X x4 = X.f۹۷۹۵h;
        boolean z6 = this.f۱۰۳۷۱j;
        Y0.d.m(j4, z6 ? x4 : x3);
        M m3 = this.f۱۰۳۷۲k;
        int iL = sVar2.f۱۰۹۷۷i.l(z6 ? m3.c(sVar2.f۱۰۹۷۷i.getLayoutDirection()) : androidx.compose.foundation.layout.a.c(m3, sVar2.f۱۰۹۷۷i.getLayoutDirection()));
        int iL2 = sVar2.f۱۰۹۷۷i.l(z6 ? m3.a(sVar2.f۱۰۹۷۷i.getLayoutDirection()) : androidx.compose.foundation.layout.a.b(m3, sVar2.f۱۰۹۷۷i.getLayoutDirection()));
        int iL3 = sVar2.f۱۰۹۷۷i.l(m3.d());
        float fB = m3.b();
        Z z7 = sVar2.f۱۰۹۷۷i;
        int iL4 = z7.l(fB);
        int i14 = iL3 + iL4;
        int i15 = iL + iL2;
        int i16 = z6 ? i14 : i15;
        boolean z8 = this.f۱۰۳۷۳l;
        if (z6 && !z8) {
            iL2 = iL3;
        } else if (z6 && z8) {
            iL2 = iL4;
        } else if (!z6 && !z8) {
            iL2 = iL;
        }
        int i17 = i16 - iL2;
        long jO0 = p۰۳۶k0.c.o0(-i15, -i14, j4);
        i iVar = (i) this.f۱۰۳۷۴m.invoke();
        c cVar = iVar.f۱۰۳۴۰c;
        int i18 = iL2;
        int iH = N0.a.h(jO0);
        int iG = N0.a.g(jO0);
        cVar.f۱۰۳۲۴a.i(iH);
        cVar.f۱۰۳۲۵b.i(iG);
        InterfaceC۰۷۴۸h r3 = this.f۱۰۳۷۶o;
        InterfaceC۰۷۵۰j r12 = this.f۱۰۳۷۵n;
        if (z6) {
            if (r12 == null) {
                throw new IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
            }
            fA = r12.a();
        } else {
            if (r3 == null) {
                throw new IllegalArgumentException("null horizontalAlignment when isVertical == false".toString());
            }
            fA = r3.a();
        }
        int iL5 = z7.l(fA);
        int iC = iVar.c();
        int iG2 = z6 ? N0.a.g(j4) - i14 : N0.a.h(j4) - i15;
        if (z8 && iG2 <= 0) {
            if (!z6) {
                iL += iG2;
            }
            if (z6) {
                iL3 += iG2;
            }
        }
        k kVar = new k(jO0, iVar, sVar2, iC, iL5, this.f۱۰۳۸۰s, this.f۱۰۳۸۱t, this.f۱۰۳۷۳l, i18, i17, p۰۵۳o2.a.j(iL, iL3), this.f۱۰۳۷۰i);
        g gVarC = R.s.c();
        p۰۴۱l2.c cVarF = gVarC != null ? gVarC.f() : null;
        g gVarD = R.s.d(gVarC);
        try {
            F f5 = vVar2.f۱۰۴۴۰d;
            int iH2 = ((C۰۱۹۲i0) f5.f۷۲۸b).h();
            int iX = X.d.x(iH2, f5.f۷۳۰d, iVar);
            if (iH2 != iX) {
                ((C۰۱۹۲i0) f5.f۷۲۸b).i(iX);
                t tVar = (t) f5.f۷۳۱e;
                if (iH2 != tVar.f۱۰۹۸۱i) {
                    tVar.f۱۰۹۸۱i = iH2;
                    int i19 = (iH2 / 30) * 30;
                    tVar.f۱۰۹۸۰h.setValue(X.k.P(Math.max(i19 - 100, 0), i19 + 130));
                }
            }
            int iH3 = ((C۰۱۹۲i0) f5.f۷۲۹c).h();
            R.s.f(gVarC, gVarD, cVarF);
            p۰۴۳m0.g gVar = vVar2.f۱۰۴۵۰n;
            boolean zM = gVar.f۹۲۳۴a.m();
            w wVar = w.f۶۸۷۷h;
            v vVar3 = vVar2.f۱۰۴۵۳q;
            if (zM || !vVar3.f۱۰۹۸۸h.isEmpty()) {
                arrayList = new ArrayList();
                J.d dVar2 = gVar.f۹۲۳۴a;
                if (!dVar2.m()) {
                    z3 = true;
                    dVar = d.f۱۰۳۰۸k;
                } else {
                    if (dVar2.l()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    Object[] objArr = dVar2.f۴۰۱۳h;
                    int i20 = ((C۰۸۰۶i) objArr[0]).f۱۰۹۵۴a;
                    int i21 = dVar2.f۴۰۱۵j;
                    if (i21 > 0) {
                        int i22 = 0;
                        do {
                            int i23 = ((C۰۸۰۶i) objArr[i22]).f۱۰۹۵۴a;
                            if (i23 < i20) {
                                i20 = i23;
                            }
                            i22++;
                        } while (i22 < i21);
                    }
                    if (i20 < 0) {
                        throw new IllegalArgumentException("negative minIndex".toString());
                    }
                    if (dVar2.l()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    Object[] objArr2 = dVar2.f۴۰۱۳h;
                    int i24 = ((C۰۸۰۶i) objArr2[0]).f۱۰۹۵۵b;
                    int i25 = dVar2.f۴۰۱۵j;
                    if (i25 > 0) {
                        int i26 = 0;
                        do {
                            int i27 = ((C۰۸۰۶i) objArr2[i26]).f۱۰۹۵۵b;
                            if (i27 > i24) {
                                i24 = i27;
                            }
                            i26++;
                        } while (i26 < i25);
                    }
                    int iC2 = iVar.c();
                    z3 = true;
                    dVar = new d(i20, Math.min(i24, iC2 - 1), 1);
                }
                int size = vVar3.f۱۰۹۸۸h.size();
                for (int i28 = 0; i28 < size; i28++) {
                    u uVar = (u) vVar3.get(i28);
                    int iX2 = X.d.x(uVar.f۱۰۹۸۴c.h(), uVar.f۱۰۹۸۲a, iVar);
                    int i29 = dVar.f۱۰۳۰۱h;
                    if ((iX2 > dVar.f۱۰۳۰۲i || i29 > iX2) && iX2 >= 0 && iX2 < iVar.c()) {
                        arrayList.add(Integer.valueOf(iX2));
                    }
                }
                int i30 = dVar.f۱۰۳۰۱h;
                int i31 = dVar.f۱۰۳۰۲i;
                if (i30 <= i31) {
                    while (true) {
                        arrayList.add(Integer.valueOf(i30));
                        if (i30 == i31) {
                            break;
                        }
                        i30++;
                    }
                }
            } else {
                arrayList = wVar;
                z3 = true;
            }
            float fFloatValue = (z7.H() || !z5) ? vVar2.f۱۰۴۴۳g : ((Number) vVar2.f۱۰۴۵۸v.f۹۱۴۴i.getValue()).floatValue();
            if (this.f۱۰۳۷۷p) {
                iVar.f۱۰۳۳۹b.getClass();
            }
            boolean zH = z7.H();
            n nVar2 = vVar2.f۱۰۴۳۹c;
            if (i18 < 0) {
                throw new IllegalArgumentException("invalid beforeContentPadding".toString());
            }
            if (i17 < 0) {
                throw new IllegalArgumentException("invalid afterContentPadding".toString());
            }
            x xVar = x.f۶۸۷۸h;
            androidx.compose.foundation.lazy.layout.a aVar = vVar2.f۱۰۴۴۹m;
            k kVar2 = kVar;
            i iVar2 = kVar2.f۱۰۳۵۶a;
            InterfaceC۰۸۸۲y r8 = this.f۱۰۳۷۹r;
            if (iC <= 0) {
                int iJ = N0.a.j(jO0);
                int i32 = N0.a.i(jO0);
                aVar.b(iJ, i32, new ArrayList(), (C۰۰۱۵l) iVar2.f۱۰۳۴۱d, kVar2, zH, z5, 0, 0);
                if (!zH) {
                    aVar.a();
                    if (!j.a(0L, 0L)) {
                        int iR = p۰۳۶k0.c.R((int) 0, jO0);
                        i32 = p۰۳۶k0.c.Q((int) 0, jO0);
                        iJ = iR;
                    }
                }
                n nVar3 = new n(null, 0, false, 0.0f, z7.v0(p۰۳۶k0.c.R(iJ + i15, j4), p۰۳۶k0.c.Q(i32 + i14, j4), xVar, m.f۱۰۳۸۲j), 0.0f, false, (B2.e) r8, sVar2, kVar2.f۱۰۳۵۸c, wVar, -i18, iG2 + i17, 0, z6 ? x4 : x3, i17, iL5);
                vVar = vVar2;
                nVar = nVar3;
                z4 = z7;
            } else {
                if (iX >= iC) {
                    iX = iC - 1;
                    iH3 = 0;
                }
                int iRound = Math.round(fFloatValue);
                int i33 = iH3 - iRound;
                if (iX == 0 && i33 < 0) {
                    iRound += i33;
                    i33 = 0;
                }
                Z1.l lVar = new Z1.l();
                int i34 = -i18;
                int i35 = iX;
                int i36 = i34 + (iL5 < 0 ? iL5 : 0);
                int i37 = i33 + i36;
                int iMax2 = 0;
                while (true) {
                    j3 = kVar2.f۱۰۳۵۸c;
                    if (i37 >= 0 || i35 <= 0) {
                        break;
                    }
                    int i38 = i35 - 1;
                    o oVarA = kVar2.a(i38, j3);
                    lVar.add(0, oVarA);
                    iMax2 = Math.max(iMax2, oVarA.f۱۰۴۱۸p);
                    i37 += oVarA.f۱۰۴۱۷o;
                    i35 = i38;
                }
                if (i37 < i36) {
                    iRound += i37;
                    i37 = i36;
                }
                int i39 = iRound;
                int i40 = i37 - i36;
                int i41 = iG2 + i17;
                int i42 = iMax2;
                int i43 = i41 < 0 ? 0 : i41;
                int i44 = -i40;
                int i45 = i40;
                int i46 = i35;
                int i47 = 0;
                boolean z9 = false;
                while (i47 < lVar.f۶۸۷۳j) {
                    if (i44 >= i43) {
                        lVar.c(i47);
                        z9 = true;
                    } else {
                        i46++;
                        i44 += ((o) lVar.get(i47)).f۱۰۴۱۷o;
                        i47++;
                    }
                }
                int i48 = i42;
                int i49 = i46;
                boolean z10 = z9;
                while (i49 < iC && (i44 < i43 || i44 <= 0 || lVar.isEmpty())) {
                    int i50 = i43;
                    o oVarA2 = kVar2.a(i49, j3);
                    n nVar4 = nVar2;
                    int i51 = oVarA2.f۱۰۴۱۷o;
                    int i52 = i44 + i51;
                    if (i52 <= i36) {
                        i13 = i52;
                        if (i49 != iC - 1) {
                            i45 -= i51;
                            i35 = i49 + 1;
                            z10 = true;
                        }
                        i49++;
                        i43 = i50;
                        nVar2 = nVar4;
                        i44 = i13;
                    } else {
                        i13 = i52;
                    }
                    int iMax3 = Math.max(i48, oVarA2.f۱۰۴۱۸p);
                    lVar.i(oVarA2);
                    i48 = iMax3;
                    i49++;
                    i43 = i50;
                    nVar2 = nVar4;
                    i44 = i13;
                }
                n nVar5 = nVar2;
                int i53 = iG2;
                if (i44 < i53) {
                    int i54 = i53 - i44;
                    i44 += i54;
                    iMax = i48;
                    i6 = i45 - i54;
                    while (i6 < i18 && i35 > 0) {
                        int i55 = i49;
                        int i56 = i35 - 1;
                        int i57 = i53;
                        o oVarA3 = kVar2.a(i56, j3);
                        lVar.add(0, oVarA3);
                        iMax = Math.max(iMax, oVarA3.f۱۰۴۱۸p);
                        i6 += oVarA3.f۱۰۴۱۷o;
                        i35 = i56;
                        i49 = i55;
                        i53 = i57;
                    }
                    i3 = i53;
                    i4 = i49;
                    i5 = i54 + i39;
                    if (i6 < 0) {
                        i5 += i6;
                        i44 += i6;
                        i6 = 0;
                    }
                } else {
                    i3 = i53;
                    i4 = i49;
                    iMax = i48;
                    i5 = i39;
                    i6 = i45;
                }
                float f6 = (Integer.signum(Math.round(fFloatValue)) != Integer.signum(i5) || Math.abs(Math.round(fFloatValue)) < Math.abs(i5)) ? fFloatValue : i5;
                float f7 = fFloatValue - f6;
                float f8 = (!zH || i5 <= i39 || f7 > 0.0f) ? 0.0f : (i5 - i39) + f7;
                if (i6 < 0) {
                    throw new IllegalArgumentException("negative currentFirstItemScrollOffset".toString());
                }
                int i58 = -i6;
                o oVar6 = (o) lVar.first();
                if (i18 > 0 || iL5 < 0) {
                    int i59 = lVar.f۶۸۷۳j;
                    int i60 = i6;
                    int i61 = 0;
                    while (true) {
                        if (i61 >= i59) {
                            oVar = oVar6;
                            break;
                        }
                        oVar = oVar6;
                        int i62 = ((o) lVar.get(i61)).f۱۰۴۱۷o;
                        if (i60 == 0 || i62 > i60) {
                            break;
                        }
                        int i63 = i59;
                        if (i61 == o.R(lVar)) {
                            break;
                        }
                        i60 -= i62;
                        i61++;
                        oVar6 = (o) lVar.get(i61);
                        i59 = i63;
                    }
                    o oVar7 = oVar;
                    i7 = i60;
                    oVar2 = oVar7;
                } else {
                    oVar2 = oVar6;
                    i7 = i6;
                }
                int i64 = this.f۱۰۳۷۸q;
                int i65 = iMax;
                int iMax4 = Math.max(0, i35 - i64);
                int i66 = i35 - 1;
                if (iMax4 <= i66) {
                    List arrayList7 = null;
                    while (true) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                        }
                        f3 = f8;
                        arrayList2 = arrayList7;
                        arrayList2.add(kVar2.a(i66, j3));
                        if (i66 == iMax4) {
                            break;
                        }
                        i66--;
                        arrayList7 = arrayList2;
                        f8 = f3;
                    }
                } else {
                    f3 = f8;
                    arrayList2 = null;
                }
                int size2 = arrayList.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i67 = size2 - 1;
                        int iIntValue = ((Number) arrayList.get(size2)).intValue();
                        if (iIntValue < iMax4) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(kVar2.a(iIntValue, j3));
                        }
                        if (i67 < 0) {
                            break;
                        }
                        size2 = i67;
                    }
                }
                if (arrayList2 == null) {
                    arrayList2 = wVar;
                }
                int iMax5 = i65;
                int i68 = 0;
                for (int size3 = arrayList2.size(); i68 < size3; size3 = size3) {
                    iMax5 = Math.max(iMax5, ((o) arrayList2.get(i68)).f۱۰۴۱۸p);
                    i68++;
                }
                int i69 = ((o) n.l0(lVar)).f۱۰۴۰۳a + i64;
                int i70 = iC - 1;
                int iMin2 = Math.min(i69, i70);
                int i71 = ((o) n.l0(lVar)).f۱۰۴۰۳a + 1;
                if (i71 <= iMin2) {
                    ArrayList arrayList8 = null;
                    while (true) {
                        if (arrayList8 == null) {
                            arrayList8 = new ArrayList();
                        }
                        i9 = iMax5;
                        arrayList3 = arrayList8;
                        i8 = i58;
                        arrayList3.add(kVar2.a(i71, j3));
                        if (i71 == iMin2) {
                            break;
                        }
                        i71++;
                        i58 = i8;
                        arrayList8 = arrayList3;
                        iMax5 = i9;
                    }
                } else {
                    i8 = i58;
                    i9 = iMax5;
                    arrayList3 = null;
                }
                if (!zH || nVar5 == null) {
                    i10 = i44;
                    arrayList2 = arrayList2;
                    arrayList4 = arrayList3;
                } else {
                    List list = nVar5.f۱۰۳۹۵j;
                    if (!list.isEmpty()) {
                        ArrayList arrayList9 = arrayList3;
                        int size4 = list.size() - 1;
                        while (true) {
                            if (-1 >= size4) {
                                oVar3 = null;
                                break;
                            }
                            if (((o) list.get(size4)).f۱۰۴۰۳a > iMin2 && (size4 == 0 || ((o) list.get(size4 - 1)).f۱۰۴۰۳a <= iMin2)) {
                                oVar3 = (o) list.get(size4);
                                break;
                            }
                            size4--;
                        }
                        o oVar8 = (o) n.l0(list);
                        if (oVar3 != null && (i12 = oVar3.f۱۰۴۰۳a) <= (iMin = Math.min(oVar8.f۱۰۴۰۳a, i70))) {
                            arrayList6 = arrayList9;
                            while (true) {
                                i10 = i44;
                                if (arrayList6 != null) {
                                    int size5 = arrayList6.size();
                                    int i72 = 0;
                                    while (true) {
                                        if (i72 >= size5) {
                                            obj5 = null;
                                            break;
                                        }
                                        obj5 = arrayList6.get(i72);
                                        int i73 = size5;
                                        if (((o) obj5).f۱۰۴۰۳a == i12) {
                                            break;
                                        }
                                        i72++;
                                        size5 = i73;
                                    }
                                    oVar5 = (o) obj5;
                                } else {
                                    oVar5 = null;
                                }
                                if (oVar5 == null) {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                    }
                                    arrayList6.add(kVar2.a(i12, j3));
                                }
                                if (i12 == iMin) {
                                    break;
                                }
                                i12++;
                                arrayList2 = arrayList2;
                                i44 = i10;
                            }
                        } else {
                            i10 = i44;
                            arrayList2 = arrayList2;
                            arrayList6 = arrayList9;
                        }
                        float f9 = ((nVar5.f۱۰۳۹۷l - oVar8.f۱۰۴۱۵m) - oVar8.f۱۰۴۱۶n) - f6;
                        if (f9 > 0.0f) {
                            int i74 = oVar8.f۱۰۴۰۳a + 1;
                            int i75 = 0;
                            while (i74 < iC && i75 < f9) {
                                if (i74 <= iMin2) {
                                    int iB = lVar.b();
                                    int i76 = 0;
                                    while (true) {
                                        if (i76 >= iB) {
                                            obj4 = null;
                                            break;
                                        }
                                        obj4 = lVar.get(i76);
                                        if (((o) obj4).f۱۰۴۰۳a == i74) {
                                            break;
                                        }
                                        i76++;
                                    }
                                    o oVar9 = (o) obj4;
                                    f4 = f9;
                                    oVar4 = oVar9;
                                } else if (arrayList6 != null) {
                                    int size6 = arrayList6.size();
                                    int i77 = 0;
                                    while (true) {
                                        if (i77 >= size6) {
                                            f4 = f9;
                                            obj3 = null;
                                            break;
                                        }
                                        obj3 = arrayList6.get(i77);
                                        f4 = f9;
                                        if (((o) obj3).f۱۰۴۰۳a == i74) {
                                            break;
                                        }
                                        i77++;
                                        f9 = f4;
                                    }
                                    oVar4 = (o) obj3;
                                } else {
                                    f4 = f9;
                                    oVar4 = null;
                                }
                                if (oVar4 != null) {
                                    i74++;
                                    i11 = oVar4.f۱۰۴۱۷o;
                                } else {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                    }
                                    arrayList6.add(kVar2.a(i74, j3));
                                    i74++;
                                    i11 = ((o) n.l0(arrayList6)).f۱۰۴۱۷o;
                                }
                                i75 += i11;
                                f9 = f4;
                            }
                        }
                        arrayList4 = arrayList6;
                    } else {
                        i10 = i44;
                        arrayList2 = arrayList2;
                        arrayList4 = arrayList3;
                    }
                }
                if (arrayList4 != null && ((o) n.l0(arrayList4)).f۱۰۴۰۳a > iMin2) {
                    iMin2 = ((o) n.l0(arrayList4)).f۱۰۴۰۳a;
                }
                int size7 = arrayList.size();
                ArrayList arrayList10 = arrayList4;
                for (int i78 = 0; i78 < size7; i78++) {
                    int iIntValue2 = ((Number) arrayList.get(i78)).intValue();
                    if (iIntValue2 > iMin2) {
                        if (arrayList10 == null) {
                            arrayList10 = new ArrayList();
                        }
                        arrayList10.add(kVar2.a(iIntValue2, j3));
                    }
                }
                List list2 = arrayList10 == null ? wVar : arrayList10;
                int size8 = list2.size();
                int iMax6 = i9;
                for (int i79 = 0; i79 < size8; i79++) {
                    iMax6 = Math.max(iMax6, ((o) list2.get(i79)).f۱۰۴۱۸p);
                }
                boolean z11 = p۰۴۵m2.j.a(oVar2, lVar.first()) && arrayList2.isEmpty() && list2.isEmpty();
                int iR2 = p۰۳۶k0.c.R(z6 ? iMax6 : i10, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x075b: INVOKE (r0v22 'iR2' int) = 
                      (wrap int:?: TERNARY null = ((r10v0 'z6' boolean) != false) ? (r1v21 'iMax6' int) : (r57v1 'i10' int))
                      (r41v0 ?? I:??[long, double])
                     STATIC call: k0.c.R(int, long):int A[DECLARE_VAR, MD:(int, long):int (m)] (LINE:1884) in method: s.l.invoke(java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r41v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2592
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p۰۶۱s.l.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }
