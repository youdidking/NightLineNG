package N1;

import B0.J;
import E.AbstractC۰۱۱۷t;
import E.h2;
import E.i2;
import E.j2;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import H.X;
import H.Z0;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p۰۰۱a0.K;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۶۰u;
import p۰۵۸r.S;
import p۰۵۸r.T;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۴۶۳۰a = Z1.o.S(new Y1.g("PROPRIETARY", Integer.valueOf(R.string.alan_family_proprietary)), new Y1.g("COALESCE", Integer.valueOf(R.string.alan_family_coalesce)), new Y1.g("DIRECT", Integer.valueOf(R.string.alan_family_direct)));

    public static final void a(final String str, boolean z3, final p۰۴۱l2.c cVar, C۰۲۰۷q r23, int i3) {
        final int i4;
        K1.f fVar;
        K1.f fVar2;
        p۰۴۵m2.j.f(str, "value");
        p۰۴۵m2.j.f(cVar, "onValueChange");
        r23.b0(-1232901503);
        int i5 = (i3 & 6) == 0 ? (r23.g(str) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i5 |= r23.h(z3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= r23.i(cVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && r23.F()) {
            r23.U();
        } else {
            String strL = p۰۶۸u.k.l(R.string.alan_mode_default, r23);
            String strL2 = p۰۶۸u.k.l(R.string.alan_mode_off, r23);
            String strL3 = p۰۶۸u.k.l(R.string.alan_mode_fragment, r23);
            String strL4 = p۰۶۸u.k.l(R.string.alan_mode_bridge, r23);
            List listS = z3 ? Z1.o.S(strL, strL2, strL3, strL4) : Z1.o.S(strL2, strL3, strL4);
            final int i6 = !z3 ? 1 : 0;
            if (z3 && p۰۷۱u2.g.H(str)) {
                i4 = 0;
            } else if (p۰۷۱u2.n.u(p۰۷۱u2.g.d0(str).toString(), "fragment:", true)) {
                i4 = 2;
            } else {
                i4 = p۰۷۱u2.n.u(p۰۷۱u2.g.d0(str).toString(), "bridge:", true) ? 3 : 1;
            }
            int i7 = i4 - i6;
            r23.Z(129952928);
            int i8 = i5 & 896;
            boolean zE = ((i5 & 14) == 4) | r23.e(i6) | r23.e(i4) | (i8 == 256);
            Object objP = r23.P();
            X x3 = C۰۱۹۹m.f۲۷۷۱a;
            if (zE || objP == x3) {
                objP = new p۰۴۱l2.c() { // from class: N1.a
                    @Override // p۰۴۱l2.c
                    public final Object i(Object obj) {
                        String strConcat;
                        String str2;
                        String str3;
                        K1.f fVar3;
                        K1.f fVar4;
                        int iIntValue = ((Integer) obj).intValue() + i6;
                        if (iIntValue != i4) {
                            if (iIntValue != 0) {
                                String str4 = str;
                                if (iIntValue == 2) {
                                    K1.d dVarB = K1.e.b(str4);
                                    K1.b bVar = dVarB instanceof K1.b ? (K1.b) dVarB : null;
                                    if (bVar == null || (fVar3 = bVar.f۴۲۶۷a) == null || (str2 = fVar3.f۴۲۷۰a) == null) {
                                        str2 = "VEC-11";
                                    }
                                    str3 = "fragment:";
                                } else if (iIntValue != 3) {
                                    strConcat = "off";
                                } else {
                                    K1.d dVarB2 = K1.e.b(str4);
                                    K1.a aVar = dVarB2 instanceof K1.a ? (K1.a) dVarB2 : null;
                                    if (aVar == null || (fVar4 = aVar.f۴۲۶۵a) == null || (str2 = fVar4.f۴۲۷۰a) == null) {
                                        str2 = "VEC-27";
                                    }
                                    str3 = "bridge:";
                                }
                                strConcat = str3.concat(str2);
                            } else {
                                strConcat = "";
                            }
                            cVar.i(strConcat);
                        }
                        return Y1.n.f۶۷۷۲a;
                    }
                };
                r23.j0(objP);
            }
            r23.r(false);
            int i9 = i4;
            p۰۰۰a.a.C(listS, i7, (p۰۴۱l2.c) objP, null, r23, 0);
            String str2 = null;
            if (i9 == 2) {
                r23.Z(129976523);
                List list = K1.o.f۴۳۴۶c;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (p۰۴۵m2.j.a(((K1.f) obj).f۴۲۷۲c, "FRAGMENT")) {
                        arrayList.add(obj);
                    }
                }
                K1.d dVarB = K1.e.b(str);
                K1.b bVar = dVarB instanceof K1.b ? (K1.b) dVarB : null;
                if (bVar != null && (fVar = bVar.f۴۲۶۷a) != null) {
                    str2 = fVar.f۴۲۷۰a;
                }
                r23.Z(129983332);
                boolean z4 = i8 == 256;
                Object objP2 = r23.P();
                if (z4 || objP2 == x3) {
                    objP2 = new J1.s(1, cVar);
                    r23.j0(objP2);
                }
                r23.r(false);
                b(arrayList, str2, (p۰۴۱l2.c) objP2, r23, 0);
            } else if (i9 != 3) {
                r23.Z(-264780054);
            } else {
                r23.Z(-265397202);
                K1.d dVarB2 = K1.e.b(str);
                K1.a aVar = dVarB2 instanceof K1.a ? (K1.a) dVarB2 : null;
                if (aVar != null && (fVar2 = aVar.f۴۲۶۵a) != null) {
                    str2 = fVar2.f۴۲۷۰a;
                }
                for (Y1.g gVar : f۴۶۳۰a) {
                    r23.Z(-265232220);
                    String str3 = (String) gVar.f۶۷۶۱h;
                    int iIntValue = ((Number) gVar.f۶۷۶۲i).intValue();
                    List list2 = K1.o.f۴۳۴۶c;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (p۰۴۵m2.j.a(((K1.f) obj2).f۴۲۷۲c, str3)) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        p۰۰۰a.a.i(A.k.f(T.n.f۶۴۶۹b, 8, r23, iIntValue, r23), r23, 0);
                        r23.Z(130003170);
                        boolean z5 = i8 == 256;
                        Object objP3 = r23.P();
                        if (z5 || objP3 == x3) {
                            objP3 = new J1.s(2, cVar);
                            r23.j0(objP3);
                        }
                        r23.r(false);
                        b(arrayList2, str2, (p۰۴۱l2.c) objP3, r23, 0);
                    }
                    r23.r(false);
                }
            }
            r23.r(false);
        }
        C۰۲۱۵u0 r6 = r23.v();
        if (r6 != null) {
            r6.f۲۸۶۳d = new b(str, z3, cVar, i3, 0);
        }
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v16 int, still in use, count: 2, list:
  (r3v16 int) from 0x026a: SWITCH (r3v16 int)
 case -1767096583: goto B:199:0x040b
 case -1767096582: goto B:195:0x03fe
 case -1767096581: goto B:191:0x03f1
 case -1767096580: goto B:187:0x03e4
 case -1767096579: goto B:183:0x03d7
 case -1767096578: goto B:179:0x03ca
 case -1767096577: goto B:175:0x03bd
 case -1767096576: goto B:171:0x03b0
 case -1767096575: goto B:167:0x03a1
 case -1767096574: goto B:163:0x0392
 default: goto B:84:0x026d A[RegionRef:SW:83]
  (r3v16 int) from 0x0270: SWITCH (r3v16 int)
 case -1767096521: goto B:119:0x02ed
 case -1767096520: goto B:115:0x02de
 case -1767096519: goto B:111:0x02cf
 case -1767096518: goto B:107:0x02c0
 case -1767096517: goto B:103:0x02b1
 case -1767096516: goto B:99:0x02a2
 case -1767096515: goto B:95:0x0293
 case -1767096514: goto B:91:0x0284
 case -1767096513: goto B:87:0x0275
 default: goto B:247:0x0411 A[RegionRef:SW:85]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
    public static final void b(ArrayList arrayList, String str, p۰۴۱l2.c cVar, C۰۲۰۷q r43, int i3) {
        ?? r6;
        long j3;
        String str2 = str;
        p۰۴۱l2.c cVar2 = cVar;
        r43.b0(727630723);
        int i4 = (i3 & 6) == 0 ? (r43.i(arrayList) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= r43.g(str2) ? 32 : 16;
        }
        int i5 = 256;
        if ((i3 & 384) == 0) {
            i4 |= r43.i(cVar2) ? 256 : 128;
        }
        int i6 = i4;
        if ((i6 & 147) == 146 && r43.F()) {
            r43.U();
        } else {
            T.n nVar = T.n.f۶۴۶۹b;
            C۰۷۴۴d r5 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
            T.g gVar = T.b.f۶۴۵۳t;
            C۰۷۶۰u r7 = AbstractC۰۷۵۸s.a(gVar, r43, 0);
            int i7 = r43.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r9 = r43.n();
            T.q qVarD = T.a.d(r43, nVar);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r8 = C۰۷۷۵j.f۱۰۶۹۵b;
            boolean z3 = r43.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
            if (!z3) {
                C۰۱۸۱d.J();
                throw null;
            }
            r43.d0();
            if (r43.f۲۸۰۹O) {
                r43.m(r8);
            } else {
                r43.m0();
            }
            C۰۱۸۱d.V(r43, r7, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r43, r9, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r10 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r43.f۲۸۰۹O || !p۰۴۵m2.j.a(r43.P(), Integer.valueOf(i7))) {
                A.k.p(i7, r43, i7, r10);
            }
            C۰۱۸۱d.V(r43, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            r43.Z(2069799000);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                K1.f fVar = (K1.f) it.next();
                boolean zA = p۰۴۵m2.j.a(fVar.f۴۲۷۰a, str2);
                T.q qVarC = androidx.compose.foundation.layout.c.c(nVar, 1.0f);
                r43.Z(2069804187);
                boolean zI = ((i6 & 896) == i5) | r43.i(fVar);
                Object objP = r43.P();
                if (zI || objP == C۰۱۹۹m.f۲۷۷۱a) {
                    objP = new M1.k(cVar2, 1, fVar);
                    r43.j0(objP);
                }
                r43.r(false);
                int i8 = i6;
                T.q qVarI = androidx.compose.foundation.layout.a.i(androidx.compose.foundation.a.d(qVarC, false, null, (p۰۴۱l2.a) objP, 7), 0.0f, 8, 1);
                T tA = S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, T.b.f۶۴۵۱r, r43, 48);
                int i9 = r43.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r13 = r43.n();
                T.q qVarD2 = T.a.d(r43, qVarI);
                InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                C۰۷۸۰o r15 = C۰۷۷۵j.f۱۰۶۹۵b;
                if (!z3) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r43.d0();
                if (r43.f۲۸۰۹O) {
                    r43.m(r15);
                } else {
                    r43.m0();
                }
                C۰۷۷۴i r11 = C۰۷۷۵j.f۱۰۶۹۸e;
                C۰۱۸۱d.V(r43, tA, r11);
                C۰۷۷۴i r12 = C۰۷۷۵j.f۱۰۶۹۷d;
                C۰۱۸۱d.V(r43, r13, r12);
                C۰۷۷۴i r14 = C۰۷۷۵j.f۱۰۶۹۹f;
                if (r43.f۲۸۰۹O || !p۰۴۵m2.j.a(r43.P(), Integer.valueOf(i9))) {
                    A.k.p(i9, r43, i9, r14);
                }
                C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۶c;
                C۰۱۸۱d.V(r43, qVarD2, r3);
                T.q qVarO = X.d.o(androidx.compose.foundation.layout.c.i(nVar, G1.a.f۲۴۷۲b), p۰۷۵w.e.f۱۱۶۴۳a);
                if (zA) {
                    r43.Z(659296655);
                    j3 = G1.f.a(r43).f۲۴۸۴a;
                    r6 = 0;
                } else {
                    r6 = 0;
                    r43.Z(659297548);
                    j3 = G1.f.a(r43).f۲۴۹۰g;
                }
                r43.r(r6);
                AbstractC۰۷۵۶p.a(androidx.compose.foundation.a.a(qVarO, j3, K.f۶۸۹۷a), r43, r6);
                AbstractC۰۷۴۵e.a(r43, androidx.compose.foundation.layout.c.l(10));
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(X.k.p(1.0f, Float.MAX_VALUE), true);
                C۰۷۶۰u r4 = AbstractC۰۷۵۸s.a(gVar, r43, 0);
                int i10 = r43.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r16 = r43.n();
                T.q qVarD3 = T.a.d(r43, layoutWeightElement);
                if (!z3) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r43.d0();
                if (r43.f۲۸۰۹O) {
                    r43.m(r15);
                } else {
                    r43.m0();
                }
                C۰۱۸۱d.V(r43, r4, r11);
                C۰۱۸۱d.V(r43, r16, r12);
                if (r43.f۲۸۰۹O || !p۰۴۵m2.j.a(r43.P(), Integer.valueOf(i10))) {
                    A.k.p(i10, r43, i10, r14);
                }
                C۰۱۸۱d.V(r43, qVarD3, r3);
                StringBuilder sb = new StringBuilder();
                String str3 = fVar.f۴۲۷۰a;
                sb.append(str3);
                sb.append(" · ");
                sb.append(fVar.f۴۲۷۱b);
                String string = sb.toString();
                Z0 z4 = j2.f۱۵۳۵a;
                J j4 = ((i2) r43.l(z4)).f۱۵۲۳k;
                Z0 z5 = AbstractC۰۱۱۷t.f۱۷۱۰a;
                boolean z6 = z3;
                T.g gVar2 = gVar;
                T.n nVar2 = nVar;
                h2.b(string, null, ((E.r) r43.l(z5)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j4, r43, 0, 0, 65530);
                p۰۴۵m2.j.f(str3, "vectorId");
                int i11 = R.string.vec_00_summary;
                switch (iHashCode) {
                    case -1767096583:
                        str3.equals("VEC-00");
                        break;
                    case -1767096582:
                        if (str3.equals("VEC-01")) {
                            i11 = R.string.vec_01_summary;
                        }
                        break;
                    case -1767096581:
                        if (str3.equals("VEC-02")) {
                            i11 = R.string.vec_02_summary;
                        }
                        break;
                    case -1767096580:
                        if (str3.equals("VEC-03")) {
                            i11 = R.string.vec_03_summary;
                        }
                        break;
                    case -1767096579:
                        if (str3.equals("VEC-04")) {
                            i11 = R.string.vec_04_summary;
                        }
                        break;
                    case -1767096578:
                        if (str3.equals("VEC-05")) {
                            i11 = R.string.vec_05_summary;
                        }
                        break;
                    case -1767096577:
                        if (str3.equals("VEC-06")) {
                            i11 = R.string.vec_06_summary;
                        }
                        break;
                    case -1767096576:
                        if (str3.equals("VEC-07")) {
                            i11 = R.string.vec_07_summary;
                        }
                        break;
                    case -1767096575:
                        if (str3.equals("VEC-08")) {
                            i11 = R.string.vec_08_summary;
                        }
                        break;
                    case -1767096574:
                        if (str3.equals("VEC-09")) {
                            i11 = R.string.vec_09_summary;
                        }
                        break;
                    default:
                        switch (str3) {
                            case "VEC-10":
                                i11 = R.string.vec_10_summary;
                                break;
                            case "VEC-11":
                                i11 = R.string.vec_11_summary;
                                break;
                            case "VEC-12":
                                i11 = R.string.vec_12_summary;
                                break;
                            case "VEC-13":
                                i11 = R.string.vec_13_summary;
                                break;
                            case "VEC-14":
                                i11 = R.string.vec_14_summary;
                                break;
                            case "VEC-15":
                                i11 = R.string.vec_15_summary;
                                break;
                            case "VEC-16":
                                i11 = R.string.vec_16_summary;
                                break;
                            case "VEC-17":
                                i11 = R.string.vec_17_summary;
                                break;
                            case "VEC-18":
                                i11 = R.string.vec_18_summary;
                                break;
                            case "VEC-19":
                                i11 = R.string.vec_19_summary;
                                break;
                            default:
                                switch (iHashCode) {
                                    case -1767096521:
                                        if (str3.equals("VEC-20")) {
                                            i11 = R.string.vec_20_summary;
                                        }
                                        break;
                                    case -1767096520:
                                        if (str3.equals("VEC-21")) {
                                            i11 = R.string.vec_21_summary;
                                        }
                                        break;
                                    case -1767096519:
                                        if (str3.equals("VEC-22")) {
                                            i11 = R.string.vec_22_summary;
                                        }
                                        break;
                                    case -1767096518:
                                        if (str3.equals("VEC-23")) {
                                            i11 = R.string.vec_23_summary;
                                        }
                                        break;
                                    case -1767096517:
                                        if (str3.equals("VEC-24")) {
                                            i11 = R.string.vec_24_summary;
                                        }
                                        break;
                                    case -1767096516:
                                        if (str3.equals("VEC-25")) {
                                            i11 = R.string.vec_25_summary;
                                        }
                                        break;
                                    case -1767096515:
                                        if (str3.equals("VEC-26")) {
                                            i11 = R.string.vec_26_summary;
                                        }
                                        break;
                                    case -1767096514:
                                        if (str3.equals("VEC-27")) {
                                            i11 = R.string.vec_27_summary;
                                        }
                                        break;
                                    case -1767096513:
                                        if (str3.equals("VEC-28")) {
                                            i11 = R.string.vec_28_summary;
                                        }
                                        break;
                                }
                        }
                        break;
                }
                h2.b(p۰۶۸u.k.l(i11, r43), null, ((E.r) r43.l(z5)).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((i2) r43.l(z4)).f۱۵۲۴l, r43, 0, 0, 65530);
                r43.r(true);
                r43.r(true);
                str2 = str;
                cVar2 = cVar;
                i6 = i8;
                z3 = z6;
                gVar = gVar2;
                nVar = nVar2;
                i5 = 256;
            }
            r43.r(false);
            r43.r(true);
        }
        C۰۲۱۵u0 r17 = r43.v();
        if (r17 != null) {
            r17.f۲۸۶۳d = new c(arrayList, str, cVar, i3, 0);
        }
    }
}
