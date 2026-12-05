package H;

import E.f2;
import G0.C۰۱۷۲l;
import I.C۰۲۴۴a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: renamed from: H.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۸۱d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۱۸۶f0 f۲۷۴۰a = new C۰۱۸۶f0("provider");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۱۸۶f0 f۲۷۴۱b = new C۰۱۸۶f0("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۱۸۶f0 f۲۷۴۲c = new C۰۱۸۶f0("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C۰۱۸۶f0 f۲۷۴۳d = new C۰۱۸۶f0("providers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C۰۱۸۶f0 f۲۷۴۴e = new C۰۱۸۶f0("reference");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0.u f۲۷۴۵f = new C0.u(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f۲۷۴۶g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final K f۲۷۴۷h = new K();

    public static final int A(int i3) {
        switch (i3) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                return 2;
            default:
                return 3;
        }
    }

    public static final B2.e B(C۰۲۰۷q r3) {
        c2.j jVar = c2.j.f۷۹۱۸h;
        C۰۸۷۹v r4 = C۰۸۷۹v.f۱۱۷۶۲i;
        c2.i iVarH = r3.f۲۸۱۲b.h();
        return AbstractC۰۸۸۳z.a(iVarH.k(new p۰۷۸w2.a0((p۰۷۸w2.X) iVarH.O(r4))).k(jVar));
    }

    public static final long C() {
        return Thread.currentThread().getId();
    }

    public static final void D(J0 j3, C۰۲۱۴u r18) {
        int i3;
        int iC;
        int iO;
        int i4 = j3.f۲۶۵۴s;
        int i5 = j3.f۲۶۵۵t;
        while (i4 < i5) {
            Object objY = j3.y(i4);
            if (objY instanceof InterfaceC۰۱۹۵k) {
                r18.h((InterfaceC۰۱۹۵k) objY, j3.o() - j3.G(j3.f۲۶۳۷b, j3.p(i4)), -1, -1);
            }
            int iG = j3.G(j3.f۲۶۳۷b, j3.p(i4));
            int i6 = i4 + 1;
            int iF = j3.f(j3.f۲۶۳۷b, j3.p(i6));
            int i7 = iG;
            while (i7 < iF) {
                int i8 = i7 - iG;
                Object obj = j3.f۲۶۳۸c[j3.g(i7)];
                boolean z3 = obj instanceof D0;
                X x3 = C۰۱۹۹m.f۲۷۷۱a;
                if (z3) {
                    D0 d3 = (D0) obj;
                    C0 c3 = d3.f۲۵۸۶a;
                    if (c3 instanceof C۰۲۰۱n) {
                        i3 = i5;
                    } else {
                        int iG2 = j3.g(j3.H(i4, i8));
                        Object[] objArr = j3.f۲۶۳۸c;
                        i3 = i5;
                        Object obj2 = objArr[iG2];
                        objArr[iG2] = x3;
                        if (obj != obj2) {
                            y("Slot table is out of sync");
                            throw null;
                        }
                        int iO2 = j3.o() - i8;
                        C۰۱۷۹c r6 = d3.f۲۵۸۷b;
                        if (r6 == null || !r6.a()) {
                            iC = -1;
                            iO = -1;
                        } else {
                            iC = j3.c(r6);
                            iO = j3.o() - j3.f(j3.f۲۶۳۷b, j3.p(j3.q(iC) + iC));
                        }
                        r18.h(c3, iO2, iC, iO);
                    }
                } else {
                    i3 = i5;
                    if (obj instanceof C۰۲۱۵u0) {
                        int iG3 = j3.g(j3.H(i4, i8));
                        Object[] objArr2 = j3.f۲۶۳۸c;
                        Object obj3 = objArr2[iG3];
                        objArr2[iG3] = x3;
                        if (obj != obj3) {
                            y("Slot table is out of sync");
                            throw null;
                        }
                        ((C۰۲۱۵u0) obj).d();
                    } else {
                        continue;
                    }
                }
                i7++;
                i5 = i3;
            }
            i4 = i6;
        }
    }

    public static final J.d E() {
        C۰۱۷۲l r3 = P0.f۲۶۷۶b;
        J.d dVar = (J.d) r3.g();
        if (dVar != null) {
            return dVar;
        }
        J.d dVar2 = new J.d(new C۰۲۰۵p[0]);
        r3.v(dVar2);
        return dVar2;
    }

    public static final H F(p۰۴۱l2.a aVar) {
        C۰۱۷۲l r3 = P0.f۲۶۷۵a;
        return new H(null, aVar);
    }

    public static final int G(int i3, List list) {
        int size = list.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            int iG = p۰۴۵m2.j.g(((Q) list.get(i5)).f۲۶۷۸b, i3);
            if (iG < 0) {
                i4 = i5 + 1;
            } else {
                if (iG <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static final int H(C۰۲۰۷q r3) {
        return r3.f۲۸۱۰P;
    }

    public static final Y I(c2.i iVar) {
        Y y3 = (Y) iVar.O(X.f۲۷۲۲i);
        if (y3 != null) {
            return y3;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    public static final void J() {
        throw new IllegalStateException("Invalid applier".toString());
    }

    public static final void K(C۰۲۰۷q r3, p۰۴۱l2.e eVar) {
        p۰۴۵m2.j.d(eVar, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        p۰۴۵m2.x.d(2, eVar);
        eVar.invoke(r3, 1);
    }

    public static List L(J0 j3, int i3, J0 j4, boolean z3, boolean z4, boolean z5) {
        List list;
        boolean zC;
        int i4;
        int iQ = j3.q(i3);
        int i5 = i3 + iQ;
        int iF = j3.f(j3.f۲۶۳۷b, j3.p(i3));
        int iF2 = j3.f(j3.f۲۶۳۷b, j3.p(i5));
        int i6 = iF2 - iF;
        boolean z6 = i3 >= 0 && (j3.f۲۶۳۷b[(j3.p(i3) * 5) + 1] & 201326592) != 0;
        j4.s(iQ);
        j4.t(i6, j4.f۲۶۵۴s);
        if (j3.f۲۶۴۲g < i5) {
            j3.w(i5);
        }
        if (j3.f۲۶۴۶k < iF2) {
            j3.x(iF2, i5);
        }
        int[] iArr = j4.f۲۶۳۷b;
        int i7 = j4.f۲۶۵۴s;
        int i8 = i7 * 5;
        Z1.m.Z(j3.f۲۶۳۷b, iArr, i8, i3 * 5, i5 * 5);
        Object[] objArr = j4.f۲۶۳۸c;
        int i9 = j4.f۲۶۴۴i;
        Z1.m.a0(j3.f۲۶۳۸c, objArr, i9, iF, iF2);
        int i10 = j4.f۲۶۵۶u;
        iArr[i8 + 2] = i10;
        int i11 = i7 - i3;
        int i12 = i7 + iQ;
        int iF3 = i9 - j4.f(iArr, i7);
        int i13 = j4.f۲۶۴۸m;
        int i14 = j4.f۲۶۴۷l;
        int length = objArr.length;
        boolean z7 = z6;
        int i15 = i13;
        int i16 = i7;
        while (i16 < i12) {
            if (i16 != i7) {
                int i17 = (i16 * 5) + 2;
                iArr[i17] = iArr[i17] + i11;
            }
            int i18 = i12;
            iArr[(i16 * 5) + 4] = J0.h(j4.f(iArr, i16) + iF3, i15 < i16 ? 0 : j4.f۲۶۴۶k, i14, length);
            if (i16 == i15) {
                i15++;
            }
            i16++;
            i7 = i7;
            i12 = i18;
        }
        int i19 = i7;
        int i20 = i12;
        j4.f۲۶۴۸m = i15;
        int iN = n(j3.f۲۶۳۹d, i3, j3.n());
        int iN2 = n(j3.f۲۶۳۹d, i5, j3.n());
        if (iN < iN2) {
            ArrayList arrayList = j3.f۲۶۳۹d;
            ArrayList arrayList2 = new ArrayList(iN2 - iN);
            for (int i21 = iN; i21 < iN2; i21++) {
                C۰۱۷۹c r13 = (C۰۱۷۹c) arrayList.get(i21);
                r13.f۲۷۳۸a += i11;
                arrayList2.add(r13);
            }
            j4.f۲۶۳۹d.addAll(n(j4.f۲۶۳۹d, j4.f۲۶۵۴s, j4.n()), arrayList2);
            arrayList.subList(iN, iN2).clear();
            list = arrayList2;
        } else {
            list = Z1.w.f۶۸۷۷h;
        }
        if (!list.isEmpty()) {
            HashMap map = j3.f۲۶۴۰e;
            HashMap map2 = j4.f۲۶۴۰e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i22 = 0; i22 < size; i22++) {
                }
            }
        }
        int i23 = j4.f۲۶۵۶u;
        j4.I(i10);
        int iZ = j3.z(j3.f۲۶۳۷b, i3);
        if (!z5) {
            i4 = 1;
            zC = false;
        } else if (z3) {
            boolean z8 = iZ >= 0;
            if (z8) {
                j3.J();
                j3.a(iZ - j3.f۲۶۵۴s);
                j3.J();
            }
            j3.a(i3 - j3.f۲۶۵۴s);
            boolean zB = j3.B();
            if (z8) {
                j3.F();
                j3.i();
                j3.F();
                j3.i();
            }
            zC = zB;
            i4 = 1;
        } else {
            zC = j3.C(i3, iQ);
            i4 = 1;
            j3.D(iF, i6, i3 - 1);
        }
        if (!(!zC)) {
            y("Unexpectedly removed anchors");
            throw null;
        }
        j4.f۲۶۵۰o += m(iArr, i19) ? i4 : o(iArr, i19);
        if (z4) {
            j4.f۲۶۵۴s = i20;
            j4.f۲۶۴۴i = i9 + i6;
        }
        if (z7) {
            j4.O(i10);
        }
        return list;
    }

    public static final C۰۱۹۰h0 M(float f3) {
        int i3 = AbstractC۰۱۷۷b.f۲۷۳۷b;
        return new C۰۱۹۰h0(f3);
    }

    public static final C۰۱۹۲i0 N(int i3) {
        int i4 = AbstractC۰۱۷۷b.f۲۷۳۷b;
        return new C۰۱۹۲i0(i3);
    }

    public static final C۰۱۹۸l0 O(Object obj, O0 o3) {
        int i3 = AbstractC۰۱۷۷b.f۲۷۳۷b;
        return new C۰۱۹۸l0(obj, o3);
    }

    public static final Object P(InterfaceC۰۲۰۶p0 r3, AbstractC۰۲۰۹r0 r4) {
        p۰۴۵m2.j.d(r4, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        P.e eVar = (P.e) r3;
        Object objB = eVar.get(r4);
        if (objB == null) {
            objB = r4.b();
        }
        return ((b1) objB).a(eVar);
    }

    public static final C۰۲۰۳o Q(C۰۲۰۷q r9) {
        r9.X(206, f۲۷۴۴e);
        if (r9.f۲۸۰۹O) {
            J0.u(r9.f۲۸۰۲H);
        }
        Object objH = r9.H();
        C۰۲۰۱n r3 = objH instanceof C۰۲۰۱n ? (C۰۲۰۱n) objH : null;
        if (r3 == null) {
            int i3 = r9.f۲۸۱۰P;
            boolean z3 = r9.f۲۸۲۶p;
            boolean z4 = r9.f۲۷۹۷B;
            C۰۲۱۶v r4 = r9.f۲۸۱۷g;
            if (!(r4 instanceof C۰۲۱۶v)) {
                r4 = null;
            }
            r3 = new C۰۲۰۱n(new C۰۲۰۳o(r9, i3, z3, z4, r4 != null ? r4.f۲۸۸۵y : null));
            r9.k0(r3);
        }
        InterfaceC۰۲۰۶p0 r5 = r9.n();
        C۰۲۰۳o r6 = r3.f۲۷۷۷h;
        r6.f۲۷۸۶f.setValue(r5);
        r9.r(false);
        return r6;
    }

    public static final InterfaceC۰۱۸۲d0 R(Object obj, C۰۲۰۷q r3) {
        Object objP = r3.P();
        if (objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = O(obj, X.f۲۷۲۶m);
            r3.j0(objP);
        }
        InterfaceC۰۱۸۲d0 r4 = (InterfaceC۰۱۸۲d0) objP;
        r4.setValue(obj);
        return r4;
    }

    public static final void S(J0 j3, C۰۲۱۴u r10) {
        int iO;
        int[] iArr = j3.f۲۶۳۷b;
        int i3 = j3.f۲۶۵۴s;
        int iF = j3.f(iArr, j3.p(j3.q(i3) + i3));
        for (int iF2 = j3.f(j3.f۲۶۳۷b, j3.p(j3.f۲۶۵۴s)); iF2 < iF; iF2++) {
            Object obj = j3.f۲۶۳۸c[j3.g(iF2)];
            int iC = -1;
            if (obj instanceof InterfaceC۰۱۹۵k) {
                int iO2 = j3.o() - iF2;
                InterfaceC۰۱۹۵k r5 = (InterfaceC۰۱۹۵k) obj;
                p۰۳۱j.B b3 = (p۰۳۱j.B) r10.f۲۸۵۷g;
                if (b3 == null) {
                    int i4 = p۰۳۱j.G.f۸۵۵۴a;
                    b3 = new p۰۳۱j.B();
                    r10.f۲۸۵۷g = b3;
                }
                b3.f۸۵۴۶b[b3.d(r5)] = r5;
                r10.h(r5, iO2, -1, -1);
            }
            if (obj instanceof D0) {
                int iO3 = j3.o() - iF2;
                D0 d3 = (D0) obj;
                C۰۱۷۹c r6 = d3.f۲۵۸۷b;
                if (r6 == null || !r6.a()) {
                    iO = -1;
                } else {
                    iC = j3.c(r6);
                    iO = j3.o() - j3.f(j3.f۲۶۳۷b, j3.p(j3.q(iC) + iC));
                }
                r10.h(d3.f۲۵۸۶a, iO3, iC, iO);
            }
            if (obj instanceof C۰۲۱۵u0) {
                ((C۰۲۱۵u0) obj).d();
            }
        }
        j3.B();
    }

    public static final void T(boolean z3) {
        if (z3) {
            return;
        }
        y("Check failed");
        throw null;
    }

    public static final int U(ArrayList arrayList, int i3, int i4) {
        int size = arrayList.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            int i7 = ((C۰۱۷۹c) arrayList.get(i6)).f۲۷۳۸a;
            if (i7 < 0) {
                i7 += i4;
            }
            int iG = p۰۴۵m2.j.g(i7, i3);
            if (iG < 0) {
                i5 = i6 + 1;
            } else {
                if (iG <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static final void V(C۰۲۰۷q r3, Object obj, p۰۴۱l2.e eVar) {
        if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), obj)) {
            r3.j0(obj);
            r3.c(obj, eVar);
        }
    }

    public static final p۰۴۲m.q0 W(p۰۴۱l2.a aVar) {
        return new p۰۴۲m.q0(new V0(aVar, null));
    }

    public static final void X(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void Y(String str) {
        throw new IllegalStateException(str);
    }

    public static final int Z(int i3) {
        int i4 = 306783378 & i3;
        int i5 = 613566756 & i3;
        return (i3 & (-920350135)) | (i5 >> 1) | i4 | ((i4 << 1) & i5);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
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
    public static final void a(C۰۲۱۱s0 r10, p۰۴۱l2.e eVar, C۰۲۰۷q r12, int i3) {
        b1 b1Var;
        InterfaceC۰۲۰۶p0 eVar2;
        boolean z3;
        InterfaceC۰۲۰۶p0 r3;
        C۰۲۱۵u0 r13;
        InterfaceC۰۲۰۶p0 r4;
        P.e eVar3;
        M.m mVarU;
        InterfaceC۰۲۰۶p0 eVar4;
        r12.b0(-1350970552);
        InterfaceC۰۲۰۶p0 r5 = r12.n();
        r12.X(201, f۲۷۴۱b);
        Object objP = r12.P();
        if (p۰۴۵m2.j.a(objP, C۰۱۹۹m.f۲۷۷۱a)) {
            b1Var = null;
        } else {
            p۰۴۵m2.j.d(objP, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            b1Var = (b1) objP;
        }
        AbstractC۰۲۰۹r0 r6 = r10.f۲۸۴۰a;
        p۰۴۵m2.j.d(r6, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object objC = r6.c(r10, b1Var);
        boolean z4 = !objC.equals(b1Var);
        if (z4) {
            r12.j0(objC);
        }
        if (!r12.f۲۸۰۹O) {
            G0 g3 = r12.f۲۸۰۰F;
            Object objB = g3.b(g3.f۲۶۰۵b, g3.f۲۶۱۰g);
            p۰۴۵m2.j.d(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC۰۲۰۶p0 r7 = (InterfaceC۰۲۰۶p0) objB;
            if ((!r12.F() || z4) && (r10.f۲۸۴۵f || !((P.e) r5).containsKey(r6))) {
                P.e eVar5 = (P.e) r5;
                eVar5.getClass();
                M.m mVarU2 = eVar5.f۴۴۴۵h.u(r6.hashCode(), 0, r6, objC);
                eVar2 = eVar5;
                if (mVarU2 != null) {
                    eVar2 = new P.e((M.n) mVarU2.f۴۴۶۵c, eVar5.f۴۴۴۶i + mVarU2.f۴۴۶۴b);
                }
            } else {
                eVar2 = r7;
            }
            r4 = eVar2;
            if (r12.f۲۸۳۴x || r7 != eVar2) {
                z3 = true;
                r3 = eVar2;
            }
            if (z3 && !r12.f۲۸۰۹O) {
                r12.N(r3);
            }
            boolean z5 = r12.f۲۸۳۲v;
            P p3 = r12.f۲۸۳۳w;
            p3.b(z5 ? 1 : 0);
            r12.f۲۸۳۲v = z3;
            r12.f۲۸۰۴J = r3;
            r12.V(202, 0, f۲۷۴۲c, r3);
            eVar.invoke(r12, Integer.valueOf((i3 >> 3) & 14));
            r12.r(false);
            r12.r(false);
            r12.f۲۸۳۲v = p3.a() != 0;
            r12.f۲۸۰۴J = null;
            r13 = r12.v();
            if (r13 != null) {
                r13.f۲۸۶۳d = new f2(i3, 2, r10, eVar);
            }
        }
        if (r10.f۲۸۴۵f) {
            eVar3 = (P.e) r5;
            eVar3.getClass();
            mVarU = eVar3.f۴۴۴۵h.u(r6.hashCode(), 0, r6, objC);
            eVar4 = eVar3;
            if (mVarU != null) {
                eVar4 = new P.e((M.n) mVarU.f۴۴۶۵c, eVar3.f۴۴۴۶i + mVarU.f۴۴۶۴b);
            }
        } else {
            boolean zContainsKey = ((P.e) r5).containsKey(r6);
            eVar4 = r5;
            if (!zContainsKey) {
                eVar3 = (P.e) r5;
                eVar3.getClass();
                mVarU = eVar3.f۴۴۴۵h.u(r6.hashCode(), 0, r6, objC);
                eVar4 = eVar3;
                if (mVarU != null) {
                    eVar4 = new P.e((M.n) mVarU.f۴۴۶۵c, eVar3.f۴۴۴۶i + mVarU.f۴۴۶۴b);
                }
            }
        }
        r12.f۲۸۰۳I = true;
        r4 = eVar4;
        z3 = false;
        r3 = r4;
        if (z3) {
            r12.N(r3);
        }
        boolean z6 = r12.f۲۸۳۲v;
        P p4 = r12.f۲۸۳۳w;
        p4.b(z6 ? 1 : 0);
        r12.f۲۸۳۲v = z3;
        r12.f۲۸۰۴J = r3;
        r12.V(202, 0, f۲۷۴۲c, r3);
        eVar.invoke(r12, Integer.valueOf((i3 >> 3) & 14));
        r12.r(false);
        r12.r(false);
        r12.f۲۸۳۲v = p4.a() != 0;
        r12.f۲۸۰۴J = null;
        r13 = r12.v();
        if (r13 != null) {
            r13.f۲۸۶۳d = new f2(i3, 2, r10, eVar);
        }
    }

    public static final P.e a0(C۰۲۱۱s0[] r6, InterfaceC۰۲۰۶p0 r7, InterfaceC۰۲۰۶p0 r8) {
        P.d dVar = new P.d(P.e.f۶۱۲۵k);
        for (C۰۲۱۱s0 r3 : r6) {
            AbstractC۰۲۰۹r0 r4 = r3.f۲۸۴۰a;
            p۰۴۵m2.j.d(r4, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            if (r3.f۲۸۴۵f || !((P.e) r7).containsKey(r4)) {
                dVar.put(r4, r4.c(r3, (b1) ((P.e) r8).get(r4)));
            }
        }
        return dVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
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
    public static final void b(C۰۲۱۱s0[] r7, p۰۴۱l2.e eVar, C۰۲۰۷q r9, int i3) {
        InterfaceC۰۲۰۶p0 r3;
        boolean z3;
        C۰۲۱۵u0 r10;
        r9.b0(-1390796515);
        InterfaceC۰۲۰۶p0 r4 = r9.n();
        r9.X(201, f۲۷۴۱b);
        if (r9.f۲۸۰۹O) {
            r3 = r9.i0(r4, a0(r7, r4, P.e.f۶۱۲۵k));
            r9.f۲۸۰۳I = true;
        } else {
            G0 g3 = r9.f۲۸۰۰F;
            Object objG = g3.g(g3.f۲۶۱۰g, 0);
            p۰۴۵m2.j.d(objG, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC۰۲۰۶p0 r5 = (InterfaceC۰۲۰۶p0) objG;
            G0 g4 = r9.f۲۸۰۰F;
            Object objG2 = g4.g(g4.f۲۶۱۰g, 1);
            p۰۴۵m2.j.d(objG2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC۰۲۰۶p0 r6 = (InterfaceC۰۲۰۶p0) objG2;
            P.e eVarA0 = a0(r7, r4, r6);
            if (!r9.F() || r9.f۲۸۳۴x || !r6.equals(eVarA0)) {
                r3 = r9.i0(r4, eVarA0);
                if (r9.f۲۸۳۴x || !p۰۴۵m2.j.a(r3, r5)) {
                    z3 = true;
                }
                if (z3 && !r9.f۲۸۰۹O) {
                    r9.N(r3);
                }
                boolean z4 = r9.f۲۸۳۲v;
                P p3 = r9.f۲۸۳۳w;
                p3.b(z4 ? 1 : 0);
                r9.f۲۸۳۲v = z3;
                r9.f۲۸۰۴J = r3;
                r9.V(202, 0, f۲۷۴۲c, r3);
                eVar.invoke(r9, Integer.valueOf((i3 >> 3) & 14));
                r9.r(false);
                r9.r(false);
                r9.f۲۸۳۲v = p3.a() != 0;
                r9.f۲۸۰۴J = null;
                r10 = r9.v();
                if (r10 != null) {
                    r10.f۲۸۶۳d = new f2(i3, 1, r7, eVar);
                }
            }
            r9.f۲۸۲۱k = r9.f۲۸۰۰F.l() + r9.f۲۸۲۱k;
            r3 = r5;
        }
        z3 = false;
        if (z3) {
            r9.N(r3);
        }
        boolean z5 = r9.f۲۸۳۲v;
        P p4 = r9.f۲۸۳۳w;
        p4.b(z5 ? 1 : 0);
        r9.f۲۸۳۲v = z3;
        r9.f۲۸۰۴J = r3;
        r9.V(202, 0, f۲۷۴۲c, r3);
        eVar.invoke(r9, Integer.valueOf((i3 >> 3) & 14));
        r9.r(false);
        r9.r(false);
        r9.f۲۸۳۲v = p4.a() != 0;
        r9.f۲۸۰۴J = null;
        r10 = r9.v();
        if (r10 != null) {
            r10.f۲۸۶۳d = new f2(i3, 1, r7, eVar);
        }
    }

    public static final void c(Object obj, Object obj2, p۰۴۱l2.c cVar, C۰۲۰۷q r3) {
        boolean zG = r3.g(obj) | r3.g(obj2);
        Object objP = r3.P();
        if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new I(cVar);
            r3.j0(objP);
        }
    }

    public static final void d(Object obj, p۰۴۱l2.c cVar, C۰۲۰۷q r3) {
        boolean zG = r3.g(obj);
        Object objP = r3.P();
        if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new I(cVar);
            r3.j0(objP);
        }
    }

    public static final void e(C۰۲۰۷q r3, Object obj, p۰۴۱l2.e eVar) {
        c2.i iVarH = r3.f۲۸۱۲b.h();
        boolean zG = r3.g(obj);
        Object objP = r3.P();
        if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new V(iVarH, eVar);
            r3.j0(objP);
        }
    }

    public static final void f(Object obj, Object obj2, p۰۴۱l2.e eVar, C۰۲۰۷q r4) {
        c2.i iVarH = r4.f۲۸۱۲b.h();
        boolean zG = r4.g(obj) | r4.g(obj2);
        Object objP = r4.P();
        if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new V(iVarH, eVar);
            r4.j0(objP);
        }
    }

    public static final void g(p۰۴۱l2.a aVar, C۰۲۰۷q r12) {
        C۰۲۴۴a r13 = r12.f۲۸۰۶L.f۳۳۵۶b;
        r13.getClass();
        I.z zVar = I.z.f۳۳۹۵c;
        I.H h3 = r13.f۳۳۵۴j;
        h3.J0(zVar);
        p۰۰۰a.a.i0(h3, 0, aVar);
        int i3 = h3.f۳۳۵۲p;
        int i4 = zVar.f۳۳۴۴a;
        int iC0 = I.H.C0(h3, i4);
        int i5 = zVar.f۳۳۴۵b;
        if (i3 == iC0 && h3.f۳۳۵۳q == I.H.C0(h3, i5)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            if (((1 << i7) & h3.f۳۳۵۲p) != 0) {
                if (i6 > 0) {
                    sb.append(", ");
                }
                sb.append(zVar.b(i7));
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
                sbM.append(zVar.c(i9));
                i8++;
            }
        }
        String string2 = sbM.toString();
        p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(zVar);
        sb2.append(". Not all arguments were provided. Missing ");
        A.k.r(sb2, i6, " int arguments (", string, ") and ");
        A.k.u(sb2, i8, " object arguments (", string2, ").");
        throw null;
    }

    public static final boolean h(int[] iArr, int i3) {
        return (iArr[(i3 * 5) + 1] & 67108864) != 0;
    }

    public static final int i(int[] iArr, int i3) {
        return iArr[(i3 * 5) + 4];
    }

    public static final int j(int[] iArr, int i3) {
        return iArr[(i3 * 5) + 3];
    }

    public static final boolean k(int[] iArr, int i3) {
        return (iArr[(i3 * 5) + 1] & 268435456) != 0;
    }

    public static final boolean l(int[] iArr, int i3) {
        return (iArr[(i3 * 5) + 1] & 536870912) != 0;
    }

    public static final boolean m(int[] iArr, int i3) {
        return (iArr[(i3 * 5) + 1] & 1073741824) != 0;
    }

    public static final int n(ArrayList arrayList, int i3, int i4) {
        int iU = U(arrayList, i3, i4);
        return iU >= 0 ? iU : -(iU + 1);
    }

    public static final int o(int[] iArr, int i3) {
        return iArr[(i3 * 5) + 1] & 67108863;
    }

    public static final int p(int[] iArr, int i3) {
        return iArr[(i3 * 5) + 2];
    }

    public static final void q(List list, int i3, int i4) {
        int iG = G(i3, list);
        if (iG < 0) {
            iG = -(iG + 1);
        }
        while (iG < list.size() && ((Q) list.get(iG)).f۲۶۷۸b < i4) {
            list.remove(iG);
        }
    }

    public static final int r(int[] iArr, int i3) {
        int i4 = i3 * 5;
        return A(iArr[i4 + 1] >> 28) + iArr[i4 + 4];
    }

    public static final void s(int[] iArr, int i3, int i4) {
        T(i4 >= 0);
        iArr[(i3 * 5) + 3] = i4;
    }

    public static final void t(int[] iArr, int i3, int i4) {
        T(i4 >= 0 && i4 < 67108863);
        int i5 = (i3 * 5) + 1;
        iArr[i5] = i4 | (iArr[i5] & (-67108864));
    }

    public static void u(J0 j3, List list, C۰۲۱۶v r7) {
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                int iC = j3.c((C۰۱۷۹c) list.get(i3));
                int iG = j3.G(j3.f۲۶۳۷b, j3.p(iC));
                Object obj = iG < j3.f(j3.f۲۶۳۷b, j3.p(iC + 1)) ? j3.f۲۶۳۸c[j3.g(iG)] : C۰۱۹۹m.f۲۷۷۱a;
                C۰۲۱۵u0 r3 = obj instanceof C۰۲۱۵u0 ? (C۰۲۱۵u0) obj : null;
                if (r3 != null) {
                    r3.f۲۸۶۱b = r7;
                }
            }
        }
    }

    public static final InterfaceC۰۱۸۲d0 v(InterfaceC۰۹۱۶e r3, Object obj, c2.i iVar, C۰۲۰۷q r6, int i3, int i4) {
        if ((i4 & 2) != 0) {
            iVar = c2.j.f۷۹۱۸h;
        }
        boolean zI = r6.i(iVar) | r6.i(r3);
        Object objP = r6.P();
        Object obj2 = C۰۱۹۹m.f۲۷۷۱a;
        if (zI || objP == obj2) {
            objP = new U0(iVar, r3, null);
            r6.j0(objP);
        }
        p۰۴۱l2.e eVar = (p۰۴۱l2.e) objP;
        Object objP2 = r6.P();
        if (objP2 == obj2) {
            objP2 = O(obj, X.f۲۷۲۶m);
            r6.j0(objP2);
        }
        InterfaceC۰۱۸۲d0 r7 = (InterfaceC۰۱۸۲d0) objP2;
        boolean zI2 = r6.i(eVar);
        Object objP3 = r6.P();
        if (zI2 || objP3 == obj2) {
            objP3 = new R0(eVar, r7, null);
            r6.j0(objP3);
        }
        f(r3, iVar, (p۰۴۱l2.e) objP3, r6);
        return r7;
    }

    public static final InterfaceC۰۱۸۲d0 w(p۰۹۰z2.T t3, C۰۲۰۷q r7, int i3) {
        return v(t3, t3.getValue(), c2.j.f۷۹۱۸h, r7, i3 & 14, 0);
    }

    public static final void x(G0 g3, ArrayList arrayList, int i3) {
        int[] iArr = g3.f۲۶۰۵b;
        if (m(iArr, i3)) {
            arrayList.add(g3.i(i3));
            return;
        }
        int iJ = j(iArr, i3) + i3;
        for (int i4 = i3 + 1; i4 < iJ; i4 += iArr[(i4 * 5) + 3]) {
            x(g3, arrayList, i4);
        }
    }

    public static final void y(String str) {
        throw new C۰۱۹۷l(A.k.g("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void z(String str) {
        throw new C۰۱۹۷l(A.k.g("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }
}
