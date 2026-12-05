package X;

import B.C۰۰۰۴a;
import B.C۰۰۲۶x;
import E.C۰۰۹۵l0;
import E.C۰۱۰۳o;
import E.C۰۱۱۱q1;
import E.C۰۱۳۶z0;
import E.K;
import G0.C۰۱۷۲l;
import H.AbstractC۰۲۰۹r0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.C۰۲۲۴z;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import H.P0;
import H.X;
import H.Y0;
import R.r;
import R.v;
import T.n;
import T.q;
import Z1.m;
import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.room.u;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p۰۰۱a0.B;
import p۰۰۱a0.O;
import p۰۰۱a0.Q;
import p۰۰۳b.D;
import p۰۳۱j.E;
import p۰۳۱j.y;
import p۰۳۸l.C۰۵۹۹d;
import p۰۳۸l.C۰۶۰۲g;
import p۰۳۸l.C۰۶۰۶k;
import p۰۳۸l.C۰۶۰۷l;
import p۰۳۸l.M;
import p۰۴۲m.a0;
import p۰۴۲m.g0;
import p۰۴۲m.k0;
import p۰۴۳m0.w;
import p۰۴۶n.n0;
import p۰۴۶n.s0;
import p۰۵۰o.l;
import p۰۵۰o.p;
import p۰۵۴p.C۰۶۸۹m;
import p۰۵۶q0.H;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۵۸r.InterfaceC۰۷۴۸h;
import p۰۵۸r.InterfaceC۰۷۵۰j;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۴t.C۰۸۰۵h;
import p۰۶۴t.F;
import p۰۶۴t.G;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.S;
import p۰۸۷z.s;
import s1.C۰۷۹۲b;
import s1.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final AbstractC۰۸۷۸u A(u uVar) {
        Map<String, Object> backingFieldMap = uVar.getBackingFieldMap();
        Object s3 = backingFieldMap.get("QueryDispatcher");
        if (s3 == null) {
            s3 = new S(uVar.getQueryExecutor());
            backingFieldMap.put("QueryDispatcher", s3);
        }
        return (AbstractC۰۸۷۸u) s3;
    }

    public static final AbstractC۰۸۷۸u C(u uVar) {
        Map<String, Object> backingFieldMap = uVar.getBackingFieldMap();
        Object s3 = backingFieldMap.get("TransactionDispatcher");
        if (s3 == null) {
            s3 = new S(uVar.getTransactionExecutor());
            backingFieldMap.put("TransactionDispatcher", s3);
        }
        return (AbstractC۰۸۷۸u) s3;
    }

    public static final boolean D(long j3) {
        return (j3 & 9223372034707292159L) != 9205357640488583168L;
    }

    public static final boolean E(long j3) {
        return (j3 & 9223372034707292159L) == 9205357640488583168L;
    }

    public static List F(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        p۰۴۵m2.j.e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static final s0 J(C۰۲۰۷q r7) {
        Object[] objArr = new Object[0];
        s sVar = s0.f۹۴۹۸i;
        boolean zE = r7.e(0);
        Object objP = r7.P();
        if (zE || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new n0(0);
            r7.j0(objP);
        }
        return (s0) p۰۳۶k0.c.x0(objArr, sVar, (p۰۴۱l2.a) objP, r7, 0, 4);
    }

    public static final long M(float f3, long j3) {
        return k.b(Math.max(0.0f, Z.a.b(j3) - f3), Math.max(0.0f, Z.a.c(j3) - f3));
    }

    public static void N(int i3, Object[] objArr) {
        p۰۴۵m2.j.f(objArr, "array");
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
    }

    public static final double O(long j3) {
        return ((j3 >>> 11) * ((double) 2048)) + (j3 & 2047);
    }

    public static q P(q qVar, s0 s0Var) {
        return T.a.b(qVar, new androidx.compose.foundation.e(s0Var, false, null, true));
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0297  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:138:0x02be  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:151:0x0313  */
    /* JADX WARN: Code duplicated, block: B:153:0x031a  */
    /* JADX WARN: Code duplicated, block: B:154:0x031e  */
    /* JADX WARN: Code duplicated, block: B:159:0x033f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0354  */
    /* JADX WARN: Code duplicated, block: B:164:0x036c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0376  */
    /* JADX WARN: Code duplicated, block: B:173:0x03b0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.lang.Object, l2.c] */
    /* JADX WARN: Type inference failed for: r27v0, types: [H.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [R.r] */
    public static final void a(g0 g0Var, q qVar, p۰۴۱l2.c cVar, T.d dVar, p۰۴۱l2.c cVar2, P.a aVar, C۰۲۰۷q r27, int i3) {
        y yVar;
        r rVar;
        Object obj;
        ?? r14;
        Boolean bool;
        boolean zBooleanValue;
        q qVarP;
        Object objP;
        C۰۶۰۲g r3;
        int i4;
        InterfaceC۰۲۰۶p0 r4;
        q qVarD;
        C۰۷۸۰o r5;
        C۰۷۷۴i r6;
        int size;
        ?? r7;
        ?? r18;
        p۰۴۱l2.e eVar;
        a0 a0VarA;
        boolean zG;
        Object objP2;
        M m3;
        int i5;
        r27.b0(-114689412);
        int i6 = (i3 & 6) == 0 ? (r27.g(g0Var) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i6 |= r27.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= r27.i(cVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= r27.g(dVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= r27.i(cVar2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i6 |= r27.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i6) == 74898 && r27.F()) {
            r27.U();
        } else {
            int i7 = i6 & 14;
            boolean z3 = i7 == 4;
            Object objP3 = r27.P();
            Object obj2 = C۰۱۹۹m.f۲۷۷۱a;
            if (z3 || objP3 == obj2) {
                objP3 = new C۰۶۰۷l(g0Var, dVar);
                r27.j0(objP3);
            }
            C۰۶۰۷l r8 = (C۰۶۰۷l) objP3;
            boolean z4 = i7 == 4;
            Object objP4 = r27.P();
            Object obj3 = objP4;
            if (z4 || objP4 == obj2) {
                Object[] objArr = {g0Var.c()};
                r rVar2 = new r();
                rVar2.addAll(m.m0(objArr));
                r27.j0(rVar2);
                obj3 = rVar2;
            }
            r rVar3 = (r) obj3;
            boolean z5 = i7 == 4;
            Object objP5 = r27.P();
            if (z5 || objP5 == obj2) {
                long[] jArr = E.f۸۵۵۲a;
                objP5 = new y();
                r27.j0(objP5);
            }
            y yVar2 = (y) objP5;
            if (!rVar3.contains(g0Var.c())) {
                rVar3.clear();
                rVar3.add(g0Var.c());
            }
            Object objC = g0Var.c();
            C۰۱۹۸l0 r9 = g0Var.f۹۱۱۵d;
            if (p۰۴۵m2.j.a(objC, r9.getValue())) {
                if (rVar3.size() != 1 || !p۰۴۵m2.j.a(rVar3.get(0), g0Var.c())) {
                    rVar3.clear();
                    rVar3.add(g0Var.c());
                }
                if (yVar2.f۸۶۵۲e != 1 || yVar2.b(g0Var.c())) {
                    yVar2.a();
                }
                r8.f۸۷۹۹b = dVar;
            }
            if (!p۰۴۵m2.j.a(g0Var.c(), r9.getValue()) && !rVar3.contains(r9.getValue())) {
                ListIterator listIterator = rVar3.listIterator();
                int i8 = 0;
                while (true) {
                    v vVar = (v) listIterator;
                    if (!vVar.hasNext()) {
                        i5 = -1;
                        i8 = -1;
                        break;
                    }
                    Object objI = cVar2.i(vVar.next());
                    ListIterator listIterator2 = listIterator;
                    if (p۰۴۵m2.j.a(objI, cVar2.i(r9.getValue()))) {
                        i5 = -1;
                        break;
                    } else {
                        i8++;
                        listIterator = listIterator2;
                    }
                }
                if (i8 == i5) {
                    rVar3.add(r9.getValue());
                } else {
                    rVar3.set(i8, r9.getValue());
                }
            }
            if (yVar2.b(r9.getValue()) && yVar2.b(g0Var.c())) {
                r27.Z(915535767);
                r27.r(false);
                yVar = yVar2;
                rVar = rVar3;
                obj = obj2;
                r14 = 0;
            } else {
                boolean z6 = false;
                r27.Z(912931457);
                yVar2.a();
                int i9 = 0;
                for (int size2 = rVar3.size(); i9 < size2; size2 = size2) {
                    Object obj4 = rVar3.get(i9);
                    y yVar3 = yVar2;
                    r rVar4 = rVar3;
                    yVar3.j(obj4, P.b.c(885640742, new C۰۵۹۹d(g0Var, obj4, cVar, r8, rVar4, aVar), r27));
                    i9++;
                    yVar2 = yVar3;
                    obj2 = obj2;
                    z6 = z6;
                    rVar3 = rVar4;
                }
                yVar = yVar2;
                rVar = rVar3;
                obj = obj2;
                boolean z7 = z6;
                r27.r(z7);
                r14 = z7;
            }
            boolean zG2 = r27.g(g0Var.f()) | r27.g(r8);
            Object objP6 = r27.P();
            if (zG2 || objP6 == obj) {
                objP6 = (p۰۳۸l.u) cVar.i(r8);
                r27.j0(objP6);
            }
            p۰۳۸l.u uVar = (p۰۳۸l.u) objP6;
            r8.getClass();
            boolean zG3 = r27.g(r8);
            Object objP7 = r27.P();
            if (zG3 || objP7 == obj) {
                objP7 = C۰۱۸۱d.O(Boolean.FALSE, X.f۲۷۲۶m);
                r27.j0(objP7);
            }
            InterfaceC۰۱۸۲d0 r10 = (InterfaceC۰۱۸۲d0) objP7;
            InterfaceC۰۱۸۲d0 r11 = C۰۱۸۱d.R(uVar.f۸۸۲۹d, r27);
            g0 g0Var2 = r8.f۸۷۹۸a;
            if (p۰۴۵m2.j.a(g0Var2.c(), g0Var2.f۹۱۱۵d.getValue())) {
                bool = Boolean.FALSE;
            } else {
                if (r11.getValue() != null) {
                    bool = Boolean.TRUE;
                }
                zBooleanValue = ((Boolean) r10.getValue()).booleanValue();
                qVarP = n.f۶۴۶۹b;
                if (zBooleanValue) {
                    r27.Z(249037309);
                    a0VarA = k0.a(r8.f۸۷۹۸a, p۰۴۲m.n0.f۹۱۵۹h, null, r27, 0, 2);
                    zG = r27.g(a0VarA);
                    objP2 = r27.P();
                    if (zG || objP2 == obj) {
                        m3 = (M) r11.getValue();
                        if (m3 != null || m3.f۸۷۶۴a) {
                            qVarP = p(qVarP);
                        }
                        objP2 = qVarP.j(new C۰۶۰۶k(r8, a0VarA, r11));
                        r27.j0(objP2);
                    }
                    qVarP = (q) objP2;
                } else {
                    r27.Z(249353726);
                }
                r27.r(r14);
                q qVarJ = qVar.j(qVarP);
                objP = r27.P();
                if (objP == obj) {
                    objP = new C۰۶۰۲g(r8);
                    r27.j0(objP);
                }
                r3 = (C۰۶۰۲g) objP;
                i4 = r27.f۲۸۱۰P;
                r4 = r27.n();
                qVarD = T.a.d(r27, qVarJ);
                InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                r5 = C۰۷۷۵j.f۱۰۶۹۵b;
                if (r27.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r27.d0();
                if (r27.f۲۸۰۹O) {
                    r27.m(r5);
                } else {
                    r27.m0();
                }
                C۰۱۸۱d.V(r27, r3, C۰۷۷۵j.f۱۰۶۹۸e);
                C۰۱۸۱d.V(r27, r4, C۰۷۷۵j.f۱۰۶۹۷d);
                r6 = C۰۷۷۵j.f۱۰۶۹۹f;
                if (r27.f۲۸۰۹O || !p۰۴۵m2.j.a(r27.P(), Integer.valueOf(i4))) {
                    A.k.p(i4, r27, i4, r6);
                }
                C۰۱۸۱d.V(r27, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                r27.Z(-1491001814);
                size = rVar.size();
                r18 = rVar;
                for (r7 = r14; r7 < size; r7++) {
                    ?? r12 = r18;
                    Object obj5 = r12.get(r7);
                    r27.V(1908315325, r14, cVar2.i(obj5), null);
                    eVar = (p۰۴۱l2.e) yVar.e(obj5);
                    if (eVar == null) {
                        r27.Z(-971711888);
                    } else {
                        r27.Z(1908317105);
                        eVar.invoke(r27, Integer.valueOf((int) r14));
                    }
                    r27.r(r14);
                    r27.r(r14);
                    r18 = r12;
                }
                r27.r(r14);
                r27.r(true);
            }
            r10.setValue(bool);
            zBooleanValue = ((Boolean) r10.getValue()).booleanValue();
            qVarP = n.f۶۴۶۹b;
            if (zBooleanValue) {
                r27.Z(249037309);
                a0VarA = k0.a(r8.f۸۷۹۸a, p۰۴۲m.n0.f۹۱۵۹h, null, r27, 0, 2);
                zG = r27.g(a0VarA);
                objP2 = r27.P();
                if (zG) {
                    m3 = (M) r11.getValue();
                    if (m3 != null) {
                        qVarP = p(qVarP);
                    } else {
                        qVarP = p(qVarP);
                    }
                    objP2 = qVarP.j(new C۰۶۰۶k(r8, a0VarA, r11));
                    r27.j0(objP2);
                } else {
                    m3 = (M) r11.getValue();
                    if (m3 != null) {
                        qVarP = p(qVarP);
                    } else {
                        qVarP = p(qVarP);
                    }
                    objP2 = qVarP.j(new C۰۶۰۶k(r8, a0VarA, r11));
                    r27.j0(objP2);
                }
                qVarP = (q) objP2;
            } else {
                r27.Z(249353726);
            }
            r27.r(r14);
            q qVarJ2 = qVar.j(qVarP);
            objP = r27.P();
            if (objP == obj) {
                objP = new C۰۶۰۲g(r8);
                r27.j0(objP);
            }
            r3 = (C۰۶۰۲g) objP;
            i4 = r27.f۲۸۱۰P;
            r4 = r27.n();
            qVarD = T.a.d(r27, qVarJ2);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            r5 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (r27.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e) {
                C۰۱۸۱d.J();
                throw null;
            }
            r27.d0();
            if (r27.f۲۸۰۹O) {
                r27.m(r5);
            } else {
                r27.m0();
            }
            C۰۱۸۱d.V(r27, r3, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r27, r4, C۰۷۷۵j.f۱۰۶۹۷d);
            r6 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r27.f۲۸۰۹O) {
                A.k.p(i4, r27, i4, r6);
            } else {
                A.k.p(i4, r27, i4, r6);
            }
            C۰۱۸۱d.V(r27, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            r27.Z(-1491001814);
            size = rVar.size();
            r18 = rVar;
            while (r7 < size) {
                ?? r13 = r18;
                Object obj6 = r13.get(r7);
                r27.V(1908315325, r14, cVar2.i(obj6), null);
                eVar = (p۰۴۱l2.e) yVar.e(obj6);
                if (eVar == null) {
                    r27.Z(-971711888);
                } else {
                    r27.Z(1908317105);
                    eVar.invoke(r27, Integer.valueOf((int) r14));
                }
                r27.r(r14);
                r27.r(r14);
                r18 = r13;
            }
            r27.r(r14);
            r27.r(true);
        }
        C۰۲۱۵u0 r15 = r27.v();
        if (r15 != null) {
            r15.f۲۸۶۳d = new C۰۱۱۱q1(g0Var, qVar, (p۰۴۱l2.c) cVar, dVar, cVar2, aVar, i3);
        }
    }

    public static final void b(p۰۵۰o.n nVar, p۰۴۱l2.a aVar, q qVar, C۰۰۲۶x r16, C۰۲۰۷q r17, int i3) {
        int i4;
        q qVar2;
        r17.b0(645832757);
        if ((i3 & 6) == 0) {
            i4 = (r17.g(nVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r17.i(aVar) ? 32 : 16;
        }
        int i5 = i4 | 384;
        if ((i3 & 3072) == 0) {
            i5 |= r17.i(r16) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && r17.F()) {
            r17.U();
            qVar2 = qVar;
        } else {
            n nVar2 = n.f۶۴۶۹b;
            p۰۵۰o.m mVar = (p۰۵۰o.m) nVar.f۹۵۹۴a.getValue();
            if (!(mVar instanceof l)) {
                C۰۲۱۵u0 r7 = r17.v();
                if (r7 != null) {
                    r7.f۲۸۶۳d = new p۰۵۰o.a(nVar, aVar, nVar2, r16, i3, 0);
                    return;
                }
                return;
            }
            boolean zG = r17.g(mVar);
            Object objP = r17.P();
            if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new p۰۵۰o.g(p۰۵۳o2.a.q0(((l) mVar).f۹۵۹۳a));
                r17.j0(objP);
            }
            p.c((p۰۵۰o.g) objP, aVar, nVar2, r16, r17, i5 & 8176);
            qVar2 = nVar2;
        }
        C۰۲۱۵u0 r8 = r17.v();
        if (r8 != null) {
            r8.f۲۸۶۳d = new p۰۵۰o.a(nVar, aVar, qVar2, r16, i3, 1);
        }
    }

    public static final void c(p۰۵۰o.n nVar, p۰۴۱l2.a aVar, C۰۰۲۶x r18, q qVar, boolean z3, P.a aVar2, C۰۲۰۷q r22, int i3) {
        int i4;
        q qVar2;
        r22.b0(-84584070);
        if ((i3 & 6) == 0) {
            i4 = (r22.g(nVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r22.i(aVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r22.i(r18) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        if ((i3 & 24576) == 0) {
            i5 |= r22.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= r22.i(aVar2) ? 131072 : 65536;
        }
        if ((74899 & i5) == 74898 && r22.F()) {
            r22.U();
            qVar2 = qVar;
        } else {
            n nVar2 = n.f۶۴۶۹b;
            q qVarA = z3 ? w.a(nVar2, p۰۵۰o.f.f۹۵۶۹a, new p۰۵۰o.d(nVar, null)) : nVar2;
            H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, true);
            int i6 = r22.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r5 = r22.n();
            q qVarD = T.a.d(r22, qVarA);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r15 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r22.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r22.d0();
            if (r22.f۲۸۰۹O) {
                r22.m(r15);
            } else {
                r22.m0();
            }
            C۰۱۸۱d.V(r22, hE, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r22, r5, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r22.f۲۸۰۹O || !p۰۴۵m2.j.a(r22.P(), Integer.valueOf(i6))) {
                A.k.p(i6, r22, i6, r3);
            }
            C۰۱۸۱d.V(r22, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            aVar2.invoke(r22, Integer.valueOf((i5 >> 15) & 14));
            b(nVar, aVar, null, r18, r22, (i5 & 126) | ((i5 << 3) & 7168));
            r22.r(true);
            qVar2 = nVar2;
        }
        C۰۲۱۵u0 r9 = r22.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new K(nVar, aVar, r18, qVar2, z3, aVar2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:211:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:213:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:224:0x03e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [r.h] */
    /* JADX WARN: Type inference failed for: r11v6 */
    public static final void d(q qVar, p۰۶۱s.v vVar, p۰۵۸r.M m3, boolean z3, C۰۶۸۹m r43, boolean z4, int i3, T.c cVar, InterfaceC۰۷۵۰j r47, T.h hVar, InterfaceC۰۷۴۸h r49, p۰۴۱l2.c cVar2, C۰۲۰۷q r51, int i4, int i5) {
        int i6;
        T.h hVar2;
        boolean z5;
        int i7;
        X x3;
        p۰۶۱s.e eVar;
        N0.k kVar;
        int i8;
        boolean z6;
        p۰۴۳m0.g gVar;
        boolean zG;
        Object objP;
        ?? r11;
        int i9;
        C۰۲۰۷q r10 = r51;
        r10.b0(620764179);
        if ((i4 & 6) == 0) {
            i6 = (r10.g(qVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= r10.g(vVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= r10.g(m3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= r10.h(z3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= r10.h(true) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= r10.g(r43) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= r10.h(z4) ? 1048576 : 524288;
        }
        int i10 = i6 | 12582912;
        if ((i4 & 100663296) == 0) {
            i10 |= r10.g(cVar) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i10 |= r10.g(r47) ? 536870912 : 268435456;
        }
        int i11 = i5 | 54;
        if ((i5 & 384) == 0) {
            i11 |= r10.i(cVar2) ? 256 : 128;
        }
        int i12 = i11;
        if ((i10 & 306783379) == 306783378 && (i12 & 147) == 146 && r51.F()) {
            r51.U();
            i9 = i3;
            hVar2 = hVar;
            r11 = r49;
        } else {
            int i13 = (i10 >> 3) & 14;
            int i14 = i13 | ((i12 >> 3) & 112);
            InterfaceC۰۱۸۲d0 r7 = C۰۱۸۱d.R(cVar2, r51);
            boolean z7 = (((i14 & 14) ^ 6) > 4 && r10.g(vVar)) || (i14 & 6) == 4;
            Object objP2 = r51.P();
            X x4 = C۰۱۹۹m.f۲۷۷۱a;
            if (z7 || objP2 == x4) {
                p۰۶۱s.c cVar3 = new p۰۶۱s.c();
                cVar3.f۱۰۳۲۴a = C۰۱۸۱d.N(Integer.MAX_VALUE);
                cVar3.f۱۰۳۲۵b = C۰۱۸۱d.N(Integer.MAX_VALUE);
                X x5 = X.f۲۷۲۴k;
                B.H h3 = new B.H(r7, 6);
                C۰۱۷۲l r8 = P0.f۲۶۷۵a;
                objP2 = new B2.k(0, 2, Y0.class, new H.H(x5, new C۰۱۳۶z0(new H.H(x5, h3), vVar, cVar3, 5)), "value", "getValue()Ljava/lang/Object;");
                r10.j0(objP2);
            }
            p۰۶۳s2.c cVar4 = (p۰۶۳s2.c) objP2;
            int i15 = i13 | ((i10 >> 9) & 112);
            boolean z8 = ((((i15 & 112) ^ 48) > 32 && r10.h(true)) || (i15 & 48) == 32) | ((((i15 & 14) ^ 6) > 4 && r10.g(vVar)) || (i15 & 6) == 4);
            Object objP3 = r51.P();
            if (z8 || objP3 == x4) {
                objP3 = new p۰۶۱s.d(vVar);
                r10.j0(objP3);
            }
            p۰۶۱s.d dVar = (p۰۶۱s.d) objP3;
            Object objP4 = r51.P();
            if (objP4 == x4) {
                C۰۲۲۴z r4 = new C۰۲۲۴z(C۰۱۸۱d.B(r51));
                r10.j0(r4);
                objP4 = r4;
            }
            InterfaceC۰۸۸۲y r3 = ((C۰۲۲۴z) objP4).f۲۹۰۹h;
            B b3 = (B) r10.l(AbstractC۰۸۲۷j0.f۱۱۲۵۸e);
            boolean z9 = !((Boolean) r10.l(AbstractC۰۸۲۷j0.f۱۱۲۷۳t)).booleanValue();
            int i16 = i10 & 7168;
            int i17 = i10 >> 6;
            int i18 = i12 << 21;
            int i19 = (i10 & 65520) | (i17 & 458752) | (i17 & 3670016) | (i18 & 29360128) | (i18 & 234881024) | (i10 & 1879048192);
            int i20 = i10;
            hVar2 = null;
            boolean zG2 = ((((i19 & 112) ^ 48) > 32 && r10.g(vVar)) || (i19 & 48) == 32) | ((((i19 & 896) ^ 384) > 256 && r10.g(m3)) || (i19 & 384) == 256) | ((((i19 & 7168) ^ 3072) > 2048 && r10.h(z3)) || (i19 & 3072) == 2048) | ((((57344 & i19) ^ 24576) > 16384 && r10.h(true)) || (i19 & 24576) == 16384) | ((((i19 & 3670016) ^ 1572864) > 1048576 && r10.g(cVar)) || (i19 & 1572864) == 1048576) | (((i19 & 29360128) ^ 12582912) > 8388608 && r10.g(null)) | (((i19 & 234881024) ^ 100663296) > 67108864 && r10.g(null)) | ((((i19 & 1879048192) ^ 805306368) > 536870912 && r10.g(r47)) || (i19 & 805306368) == 536870912) | r10.g(b3) | r10.h(z9);
            Object objP5 = r51.P();
            if (zG2 || objP5 == x4) {
                z5 = true;
                i7 = 0;
                p۰۶۱s.l lVar = new p۰۶۱s.l(vVar, m3, z3, cVar4, r47, null, z9, 0, (B2.e) r3, b3, cVar, null);
                r10 = r51;
                r10.j0(lVar);
                objP5 = lVar;
            } else {
                i7 = 0;
                z5 = true;
            }
            p۰۴۱l2.e eVar2 = (p۰۴۱l2.e) objP5;
            p۰۵۴p.X x6 = p۰۵۴p.X.f۹۷۹۵h;
            q qVarA = androidx.compose.foundation.lazy.layout.c.a(qVar.j(vVar.f۱۰۴۴۷k).j(vVar.f۱۰۴۴۸l), cVar4, dVar, x6, z4, z3);
            int i21 = i13 | ((i20 >> 18) & 112);
            int i22 = i7;
            boolean z10 = ((((i21 & 112) ^ 48) <= 32 || !r10.e(i22)) ? false : z5) | (((((i21 & 14) ^ 6) <= 4 || !r10.g(vVar)) && (i21 & 6) != 4) ? false : z5);
            Object objP6 = r51.P();
            if (z10) {
                x3 = x4;
            } else {
                x3 = x4;
                if (objP6 == x3) {
                }
                eVar = (p۰۶۱s.e) objP6;
                kVar = (N0.k) r10.l(AbstractC۰۸۲۷j0.f۱۱۲۶۵l);
                i8 = 512 | i16 | (i20 & 3670016);
                if (z4) {
                    z6 = false;
                    r10.Z(-1890632411);
                    boolean zG3 = r10.g(eVar);
                    gVar = vVar.f۱۰۴۵۰n;
                    zG = (((((i8 & 7168) ^ 3072) > 2048 || !r10.h(z3)) && (i8 & 3072) != 2048) ? false : z5) | zG3 | r10.g(gVar) | r10.g(kVar) | r10.g(x6);
                    objP = r51.P();
                    if (zG || objP == x3) {
                        p۰۶۴t.l lVar2 = new p۰۶۴t.l(eVar, gVar, z3, kVar, x6);
                        r10.j0(lVar2);
                        objP = lVar2;
                    }
                    qVarA = qVarA.j((p۰۶۴t.l) objP);
                } else {
                    r10.Z(-1890658823);
                    z6 = false;
                }
                r10.r(z6);
                k.e(cVar4, k.N(qVarA.j(vVar.f۱۰۴۴۹m.f۷۱۴۳i), vVar, x6, z4, z3, r43, vVar.f۱۰۴۴۲f, r51), vVar.f۱۰۴۵۱o, eVar2, r51, 0);
                r11 = hVar2;
                i9 = 0;
            }
            objP6 = new p۰۶۱s.e(vVar, i22);
            r10.j0(objP6);
            eVar = (p۰۶۱s.e) objP6;
            kVar = (N0.k) r10.l(AbstractC۰۸۲۷j0.f۱۱۲۶۵l);
            i8 = 512 | i16 | (i20 & 3670016);
            if (z4) {
                r10.Z(-1890658823);
                z6 = false;
            } else {
                z6 = false;
                r10.Z(-1890632411);
                boolean zG4 = r10.g(eVar);
                gVar = vVar.f۱۰۴۵۰n;
                zG = (((((i8 & 7168) ^ 3072) > 2048 || !r10.h(z3)) && (i8 & 3072) != 2048) ? false : z5) | zG4 | r10.g(gVar) | r10.g(kVar) | r10.g(x6);
                objP = r51.P();
                if (zG) {
                    p۰۶۴t.l lVar3 = new p۰۶۴t.l(eVar, gVar, z3, kVar, x6);
                    r10.j0(lVar3);
                    objP = lVar3;
                } else {
                    p۰۶۴t.l lVar4 = new p۰۶۴t.l(eVar, gVar, z3, kVar, x6);
                    r10.j0(lVar4);
                    objP = lVar4;
                }
                qVarA = qVarA.j((p۰۶۴t.l) objP);
            }
            r10.r(z6);
            k.e(cVar4, k.N(qVarA.j(vVar.f۱۰۴۴۹m.f۷۱۴۳i), vVar, x6, z4, z3, r43, vVar.f۱۰۴۴۲f, r51), vVar.f۱۰۴۵۱o, eVar2, r51, 0);
            r11 = hVar2;
            i9 = 0;
        }
        C۰۲۱۵u0 r14 = r51.v();
        if (r14 != null) {
            r14.f۲۸۶۳d = new p۰۶۱s.j(qVar, vVar, m3, z3, r43, z4, i9, cVar, r47, hVar2, r11, cVar2, i4, i5);
        }
    }

    public static final void e(P.a aVar, C۰۲۰۷q r11, int i3) {
        int i4;
        int i5 = 3;
        r11.b0(674185128);
        int i6 = 6;
        if ((i3 & 6) == 0) {
            i4 = (r11.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r11.F()) {
            r11.U();
        } else {
            AbstractC۰۲۰۹r0 r3 = Q.l.f۶۱۶۵a;
            Q.j jVar = (Q.j) r11.l(r3);
            Object[] objArr = {jVar};
            F f3 = F.f۱۰۹۱۵i;
            p۰۶۴t.E e3 = new p۰۶۴t.E(jVar, 1);
            s sVar = Q.n.f۶۱۶۶a;
            s sVar2 = new s(f3, 12, e3);
            boolean zI = r11.i(jVar);
            Object objP = r11.P();
            if (zI || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new p۰۶۲s0.M(i5, jVar);
                r11.j0(objP);
            }
            Object obj = (G) p۰۳۶k0.c.x0(objArr, sVar2, (p۰۴۱l2.a) objP, r11, 0, 4);
            C۰۱۸۱d.a(r3.a(obj), P.b.c(1863926504, new C۰۱۰۳o(obj, 11, aVar), r11), r11, 56);
        }
        C۰۲۱۵u0 r12 = r11.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new C۰۰۹۵l0(i3, i6, aVar);
        }
    }

    public static final void f(EnumC۰۵۰۱n r10, InterfaceC۰۵۰۶t r11, p۰۴۱l2.a aVar, C۰۲۰۷q r13, int i3) {
        int i4;
        r13.b0(-709389590);
        if ((i3 & 6) == 0) {
            i4 = (r13.g(r10) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r13.i(aVar) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r13.F()) {
            r13.U();
        } else {
            r13.W();
            if ((i3 & 1) == 0 || r13.D()) {
                r11 = (InterfaceC۰۵۰۶t) r13.l(p۰۵۲o1.b.f۹۶۱۰a);
            } else {
                r13.U();
            }
            int i5 = i4 & (-113);
            r13.s();
            if (r10 == EnumC۰۵۰۱n.ON_DESTROY) {
                throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
            }
            InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.R(aVar, r13);
            r13.a0(380955345);
            boolean zG = ((i5 & 14) == 4) | r13.g(r3) | r13.i(r11);
            Object objP = r13.P();
            if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new B2.q(r11, r10, r3, 11);
                r13.j0(objP);
            }
            r13.r(false);
            C۰۱۸۱d.d(r11, (p۰۴۱l2.c) objP, r13);
        }
        InterfaceC۰۵۰۶t r6 = r11;
        C۰۲۱۵u0 r12 = r13.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new C۰۰۰۴a(r10, r6, aVar, i3, 6);
        }
    }

    public static final long g(float f3, float f4) {
        return (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
    }

    public static final long h(float f3, float f4) {
        return (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
    }

    public static final int i(int i3, J.d dVar) {
        int i4 = dVar.f۴۰۱۵j - 1;
        int i5 = 0;
        while (i5 < i4) {
            int i6 = ((i4 - i5) / 2) + i5;
            Object[] objArr = dVar.f۴۰۱۳h;
            int i7 = ((C۰۸۰۵h) objArr[i6]).f۱۰۹۵۱a;
            if (i7 != i3) {
                if (i7 < i3) {
                    i5 = i6 + 1;
                    if (i3 < ((C۰۸۰۵h) objArr[i5]).f۱۰۹۵۱a) {
                    }
                } else {
                    i4 = i6 - 1;
                }
            }
            return i6;
        }
        return i5;
    }

    public static void j(D d3, InterfaceC۰۵۰۶t r3, p۰۴۱l2.c cVar) {
        p۰۴۵m2.j.f(d3, "<this>");
        p۰۰۳b.E e3 = new p۰۰۳b.E(cVar, true);
        if (r3 != null) {
            d3.a(r3, e3);
        } else {
            d3.b(e3);
        }
    }

    public static void k(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        p۰۴۵m2.j.f(th, "<this>");
        p۰۴۵m2.j.f(th2, "exception");
        if (th != th2) {
            Integer num = p۰۲۶h2.a.f۸۴۸۱a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = p۰۲۳g2.a.f۸۴۶۶a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static q l(q qVar, float f3, long j3) {
        return qVar.j(new BorderModifierNodeElement(f3, new Q(j3), p۰۰۱a0.K.f۶۸۹۷a));
    }

    public static p۰۰۲a2.b m(p۰۰۲a2.b bVar) {
        bVar.k();
        bVar.f۶۹۹۷j = true;
        return bVar.f۶۹۹۶i > 0 ? bVar : p۰۰۲a2.b.f۶۹۹۴k;
    }

    public static void n(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final q o(q qVar, O o3) {
        return androidx.compose.ui.graphics.a.b(qVar, 0.0f, 0.0f, 0.0f, 0.0f, o3, true, 124927);
    }

    public static final q p(q qVar) {
        return androidx.compose.ui.graphics.a.b(qVar, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 126975);
    }

    public static final void q(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                k(th, th2);
            }
        }
    }

    public static final InterfaceC۰۱۸۲d0 r(p۰۵۵q.k kVar, C۰۲۰۷q r5, int i3) {
        Object objP = r5.P();
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (objP == x3) {
            objP = C۰۱۸۱d.O(Boolean.FALSE, X.f۲۷۲۶m);
            r5.j0(objP);
        }
        InterfaceC۰۱۸۲d0 r3 = (InterfaceC۰۱۸۲d0) objP;
        boolean z3 = (((i3 & 14) ^ 6) > 4 && r5.g(kVar)) || (i3 & 6) == 4;
        Object objP2 = r5.P();
        if (z3 || objP2 == x3) {
            objP2 = new p۰۵۵q.g(kVar, r3, null);
            r5.j0(objP2);
        }
        C۰۱۸۱d.e(r5, kVar, (p۰۴۱l2.e) objP2);
        return r3;
    }

    public static void s(x xVar, String str, P.a aVar) {
        s1.G g3 = xVar.f۱۰۸۶۵g;
        g3.getClass();
        p۰۶۶t1.h hVar = new p۰۶۶t1.h((p۰۶۶t1.i) g3.b(Y0.d.F(p۰۶۶t1.i.class)), aVar);
        hVar.j(str);
        hVar.f۱۱۴۶۰r = null;
        hVar.f۱۱۴۶۱s = null;
        hVar.f۱۱۴۶۲t = null;
        hVar.f۱۱۴۶۳u = null;
        xVar.f۱۰۸۶۷i.add(hVar);
    }

    public static p۰۰۲a2.b u() {
        return new p۰۰۲a2.b(10);
    }

    public static androidx.lifecycle.O v(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            p۰۴۵m2.j.e(objNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return (androidx.lifecycle.O) objNewInstance;
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        }
    }

    public static final boolean w(int i3, int i4) {
        return i3 == i4;
    }

    public static final int x(int i3, Object obj, p۰۶۱s.i iVar) {
        int iC;
        return (obj == null || iVar.c() == 0 || (i3 < iVar.c() && obj.equals(iVar.d(i3))) || (iC = iVar.f۱۰۳۴۱d.c(obj)) == -1) ? i3 : iC;
    }

    public static s1.u y(s1.w wVar) {
        Object next;
        p۰۴۵m2.j.f(wVar, "<this>");
        Iterator it = p۰۶۷t2.h.n(wVar.k(wVar.f۱۰۸۵۶r, true), C۰۷۹۲b.f۱۰۷۷۶o).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return (s1.u) next;
    }

    public static final long z(long j3) {
        if (j3 != 9205357640488583168L) {
            return g(Float.intBitsToFloat((int) (j3 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j3 & 4294967295L)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public void B(Context context, Object obj) {
        p۰۴۵m2.j.f(context, "context");
    }

    public abstract void G(Throwable th);

    public abstract void H(H2.e eVar);

    public abstract Object I(Intent intent, int i3);

    public abstract void L(boolean z3);

    public abstract Intent t(Context context, Object obj);

    public void K(boolean z3) {
    }
}
