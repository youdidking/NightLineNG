package X;

import E.C۰۰۹۵l0;
import E.P;
import E.f2;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import R.r;
import R.v;
import T.q;
import Y1.m;
import Y1.o;
import android.content.Context;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.EnumC۰۵۰۲o;
import com.youdidking.nightlineng.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p۰۰۵b1.AbstractC۰۵۴۰s;
import p۰۳۸l.H;
import p۰۴۶n.AbstractC۰۶۶۳y;
import p۰۴۶n.C۰۶۵۲m;
import p۰۴۶n.d0;
import p۰۴۶n.e0;
import p۰۴۶n.f0;
import p۰۴۶n.g0;
import p۰۵۴p.C۰۶۸۹m;
import p۰۵۴p.InterfaceC۰۷۰۳t0;
import p۰۵۴p.W;
import p۰۵۴p.X;
import p۰۵۵q.l;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۶۴t.y;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.AbstractC۰۸۵۴x0;
import p۰۶۶t1.n;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.F;
import p۰۷۸w2.o0;
import s1.B;
import s1.C;
import s1.D;
import s1.G;
import s1.u;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f۶۶۷۵a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f۶۶۷۶b;

    public static final p۰۱۸f1.a A(View view) {
        p۰۱۸f1.a aVar = (p۰۱۸f1.a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (aVar != null) {
            return aVar;
        }
        p۰۱۸f1.a aVar2 = new p۰۱۸f1.a();
        view.setTag(R.id.pooling_container_listener_holder_tag, aVar2);
        return aVar2;
    }

    public static String B(String str, String str2) {
        p۰۴۵m2.j.f(str, "tableName");
        p۰۴۵m2.j.f(str2, "triggerType");
        return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
    }

    public static c2.d C(c2.d dVar) {
        c2.d dVarIntercepted;
        p۰۴۵m2.j.f(dVar, "<this>");
        p۰۱۵e2.c cVar = dVar instanceof p۰۱۵e2.c ? (p۰۱۵e2.c) dVar : null;
        return (cVar == null || (dVarIntercepted = cVar.intercepted()) == null) ? dVar : dVarIntercepted;
    }

    public static Y1.d D(p۰۴۱l2.a aVar) {
        Y1.e[] eVarArr = Y1.e.f۶۷۶۰h;
        m mVar = m.f۶۷۷۱a;
        o oVar = new o();
        oVar.f۶۷۷۳h = aVar;
        oVar.f۶۷۷۴i = mVar;
        return oVar;
    }

    public static Y1.k E(p۰۴۱l2.a aVar) {
        p۰۴۵m2.j.f(aVar, "initializer");
        return new Y1.k(aVar);
    }

    public static c2.i F(c2.g gVar, c2.h hVar) {
        p۰۴۵m2.j.f(hVar, "key");
        return p۰۴۵m2.j.a(gVar.getKey(), hVar) ? c2.j.f۷۹۱۸h : gVar;
    }

    public static final ArrayList G(Map map, p۰۴۱l2.c cVar) {
        p۰۴۵m2.j.f(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            H.h(((Map.Entry) it.next()).getValue());
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) cVar.i((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final C H(p۰۴۱l2.c cVar) {
        D d3 = new D();
        cVar.i(d3);
        boolean z3 = d3.f۱۰۷۶۳b;
        B b3 = d3.f۱۰۷۶۲a;
        b3.getClass();
        boolean z4 = d3.f۱۰۷۶۴c;
        b3.getClass();
        int i3 = d3.f۱۰۷۶۵d;
        boolean z5 = d3.f۱۰۷۶۶e;
        b3.getClass();
        b3.getClass();
        b3.getClass();
        b3.getClass();
        return new C(z3, z4, i3, false, z5, b3.f۱۰۷۴۹a, b3.f۱۰۷۵۰b, b3.f۱۰۷۵۱c, b3.f۱۰۷۵۲d);
    }

    public static c2.i I(c2.g gVar, c2.i iVar) {
        p۰۴۵m2.j.f(iVar, "context");
        return iVar == c2.j.f۷۹۱۸h ? gVar : (c2.i) iVar.G(gVar, c2.b.f۷۹۱۲k);
    }

    public static p۰۳۳j1.b J(String str) {
        p۰۳۳j1.a aVar = p۰۳۳j1.a.f۸۶۶۸i;
        D2.c cVar = F.f۱۱۶۷۷b;
        o0 o0VarB = AbstractC۰۸۸۳z.b();
        cVar.getClass();
        return new p۰۳۳j1.b(str, aVar, AbstractC۰۸۸۳z.a(I(cVar, o0VarB)));
    }

    public static final void L(Object[] objArr, int i3, int i4) {
        p۰۴۵m2.j.f(objArr, "<this>");
        while (i3 < i4) {
            objArr[i3] = null;
            i3++;
        }
    }

    public static final q M(q qVar, float f3) {
        return (f3 == 1.0f && f3 == 1.0f) ? qVar : androidx.compose.ui.graphics.a.b(qVar, f3, f3, 0.0f, 0.0f, null, false, 131068);
    }

    public static final q N(q qVar, InterfaceC۰۷۰۳t0 r10, X x3, boolean z3, boolean z4, C۰۶۸۹m r14, l lVar, C۰۲۰۷q r16) {
        g0 g0Var;
        Context context = (Context) r16.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b);
        e0 e0Var = (e0) r16.l(f0.f۹۴۳۱a);
        if (e0Var != null) {
            r16.Z(1586021609);
            boolean zG = r16.g(context) | r16.g(e0Var);
            Object objP = r16.P();
            if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new C۰۶۵۲m(context, e0Var);
                r16.j0(objP);
            }
            r16.r(false);
            g0Var = (C۰۶۵۲m) objP;
        } else {
            r16.Z(1586120933);
            r16.r(false);
            g0Var = d0.f۹۴۲۱j;
        }
        X x4 = X.f۹۷۹۵h;
        q qVarJ = qVar.j(x3 == x4 ? AbstractC۰۶۶۳y.f۹۵۴۱c : AbstractC۰۶۶۳y.f۹۵۴۰b).j(g0Var.c());
        boolean z5 = !z4;
        if (((N0.k) r16.l(AbstractC۰۸۲۷j0.f۱۱۲۶۵l)) == N0.k.f۴۶۰۸i && x3 != x4) {
            z5 = z4;
        }
        return androidx.compose.foundation.gestures.a.b(qVarJ, r10, x3, g0Var, z3, z5, r14, lVar, null);
    }

    public static p۰۶۰r2.b O(p۰۶۰r2.d dVar) {
        p۰۴۵m2.j.f(dVar, "<this>");
        return new p۰۶۰r2.b(dVar.f۱۰۳۰۱h, dVar.f۱۰۳۰۲i, dVar.f۱۰۳۰۳j > 0 ? 2 : -2);
    }

    public static p۰۶۰r2.d P(int i3, int i4) {
        if (i4 > Integer.MIN_VALUE) {
            return new p۰۶۰r2.d(i3, i4 - 1, 1);
        }
        p۰۶۰r2.d dVar = p۰۶۰r2.d.f۱۰۳۰۸k;
        return p۰۶۰r2.d.f۱۰۳۰۸k;
    }

    public static final void a(q qVar, p۰۴۱l2.c cVar, C۰۲۰۷q r4, int i3) {
        int i4;
        r4.b0(-932836462);
        if ((i3 & 6) == 0) {
            i4 = (r4.g(qVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r4.i(cVar) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && r4.F()) {
            r4.U();
        } else {
            AbstractC۰۷۴۵e.a(r4, androidx.compose.ui.draw.a.a(qVar, cVar));
        }
        C۰۲۱۵u0 r5 = r4.v();
        if (r5 != null) {
            r5.f۲۸۶۳d = new f2(i3, 5, qVar, cVar);
        }
    }

    public static final long b(float f3, float f4) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
        int i3 = Z.a.f۶۷۸۹b;
        return jFloatToRawIntBits;
    }

    public static final void c(p۰۶۶t1.o oVar, C۰۲۰۷q r18, int i3) {
        r18.b0(294589392);
        if ((((i3 & 14) == 0 ? (r18.g(oVar) ? 4 : 2) | i3 : i3) & 11) == 2 && r18.F()) {
            r18.U();
        } else {
            Q.h hVarN0 = p۰۵۳o2.a.n0(r18);
            InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.w(oVar.b().f۱۰۸۰۷e, r18, 8);
            List list = (List) r3.getValue();
            r18.a0(467378629);
            boolean zBooleanValue = ((Boolean) r18.l(AbstractC۰۸۵۴x0.f۱۱۴۳۸a)).booleanValue();
            r18.a0(1157296644);
            boolean zG = r18.g(list);
            Object objP = r18.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            Object obj2 = objP;
            if (zG || objP == obj) {
                r rVar = new r();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    s1.h hVar = (s1.h) obj3;
                    if (zBooleanValue || hVar.f۱۰۷۹۲o.f۷۵۱۷c.compareTo(EnumC۰۵۰۲o.f۷۵۰۹k) >= 0) {
                        arrayList.add(obj3);
                    }
                }
                rVar.addAll(arrayList);
                r18.j0(rVar);
                obj2 = rVar;
            }
            boolean z3 = false;
            r18.r(false);
            r rVar2 = (r) obj2;
            r18.r(false);
            f(rVar2, (List) r3.getValue(), r18, 64);
            InterfaceC۰۱۸۲d0 r12 = C۰۱۸۱d.w(oVar.b().f۱۰۸۰۸f, r18, 8);
            r18.a0(-492369756);
            Object objP2 = r18.P();
            if (objP2 == obj) {
                objP2 = new r();
                r18.j0(objP2);
            }
            r18.r(false);
            r rVar3 = (r) objP2;
            r18.a0(875188318);
            ListIterator listIterator = rVar2.listIterator();
            while (true) {
                v vVar = (v) listIterator;
                if (!vVar.hasNext()) {
                    break;
                }
                s1.h hVar2 = (s1.h) vVar.next();
                u uVar = hVar2.f۱۰۷۸۶i;
                p۰۴۵m2.j.d(uVar, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                n nVar = (n) uVar;
                p۰۰۰a.a.g(new B.e0(oVar, 14, hVar2), nVar.f۱۱۴۷۹q, P.b.b(r18, 1129586364, new p۰۶۶t1.j(hVar2, hVarN0, rVar3, oVar, nVar)), r18, 384, 0);
                z3 = false;
            }
            r18.r(z3);
            Set set = (Set) r12.getValue();
            r18.a0(1618982084);
            boolean zG2 = r18.g(r12) | r18.g(oVar) | r18.g(rVar3);
            Object objP3 = r18.P();
            if (zG2 || objP3 == obj) {
                objP3 = new p۰۶۶t1.k(r12, oVar, rVar3, null);
                r18.j0(objP3);
            }
            r18.r(false);
            C۰۱۸۱d.f(set, rVar3, (p۰۴۱l2.e) objP3, r18);
        }
        C۰۲۱۵u0 r4 = r18.v();
        if (r4 == null) {
            return;
        }
        r4.f۲۸۶۳d = new C۰۰۹۵l0(i3, 8, oVar);
    }

    public static final long d(int i3) {
        long j3 = (((long) i3) << 32) | (((long) 0) & 4294967295L);
        int i4 = p۰۳۶k0.a.f۸۷۱۱n;
        return j3;
    }

    public static final void e(p۰۶۳s2.c cVar, q qVar, y yVar, p۰۴۱l2.e eVar, C۰۲۰۷q r12, int i3) {
        int i4;
        r12.b0(2002163445);
        if ((i3 & 6) == 0) {
            i4 = (r12.i(cVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r12.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r12.g(yVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r12.i(eVar) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && r12.F()) {
            r12.U();
        } else {
            d.e(P.b.c(-1488997347, new androidx.compose.foundation.lazy.layout.b(yVar, qVar, eVar, C۰۱۸۱d.R(cVar, r12)), r12), r12, 6);
        }
        C۰۲۱۵u0 r13 = r12.v();
        if (r13 != null) {
            r13.f۲۸۶۳d = new P(cVar, qVar, yVar, eVar, i3, 3);
        }
    }

    public static final void f(r rVar, List list, C۰۲۰۷q r7, int i3) {
        r7.b0(1537894851);
        boolean zBooleanValue = ((Boolean) r7.l(AbstractC۰۸۵۴x0.f۱۱۴۳۸a)).booleanValue();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s1.h hVar = (s1.h) it.next();
            C۰۱۸۱d.d(hVar.f۱۰۷۹۲o, new p۰۶۶t1.m(rVar, hVar, zBooleanValue), r7);
        }
        C۰۲۱۵u0 r8 = r7.v();
        if (r8 == null) {
            return;
        }
        r8.f۲۸۶۳d = new f2(i3, 9, rVar, list);
    }

    public static final Z.d g(long j3, long j4) {
        return new Z.d(Z.c.d(j3), Z.c.e(j3), Z.f.d(j4) + Z.c.d(j3), Z.f.b(j4) + Z.c.e(j3));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0034 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0053
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(p۰۴۳m0.A r8, c2.d r9) {
        /*
            boolean r0 = r9 instanceof p۰۵۰o.c
            if (r0 == 0) goto L13
            r0 = r9
            o.c r0 = (p۰۵۰o.c) r0
            int r1 = r0.f۹۵۶۲j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f۹۵۶۲j = r1
            goto L18
        L13:
            o.c r0 = new o.c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f۹۵۶۱i
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۹۵۶۲j
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            m0.A r8 = r0.f۹۵۶۰h
            Y0.d.T(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            Y0.d.T(r9)
        L34:
            r0.f۹۵۶۰h = r8
            r0.f۹۵۶۲j = r3
            m0.i r9 = p۰۴۳m0.i.f۹۲۳۹i
            java.lang.Object r9 = r8.c(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            m0.h r9 = (p۰۴۳m0.h) r9
            int r2 = r9.f۹۲۳۶b
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.util.List r9 = r9.f۹۲۳۵a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            m0.r r6 = (p۰۴۳m0.r) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.f۹۲۵۸h
            if (r7 != 0) goto L34
            boolean r6 = r6.f۹۲۵۴d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.k.h(m0.A, c2.d):java.lang.Object");
    }

    public static final z i(Context context) {
        p۰۴۵m2.j.f(context, "context");
        z zVar = new z(context);
        G g3 = zVar.f۱۰۸۹۳v;
        g3.a(new p۰۶۶t1.g(g3));
        zVar.f۱۰۸۹۳v.a(new p۰۶۶t1.i());
        zVar.f۱۰۸۹۳v.a(new p۰۶۶t1.o());
        return zVar;
    }

    public static final boolean j(Object[] objArr, int i3, int i4, List list) {
        if (i4 != list.size()) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (!p۰۴۵m2.j.a(objArr[i3 + i5], list.get(i5))) {
                return false;
            }
        }
        return true;
    }

    public static final String k(Object[] objArr, int i3, int i4, Collection collection) {
        StringBuilder sb = new StringBuilder((i4 * 3) + 2);
        sb.append("[");
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i3 + i5];
            if (obj == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[LOOP:0: B:27:0x006b->B:31:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0055 A[EDGE_INSN: B:35:0x0055->B:23:0x0055 BREAK  A[LOOP:0: B:27:0x006b->B:31:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:26:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object l(p۰۴۳m0.A r7, c2.d r8) {
        /*
            boolean r0 = r8 instanceof p۰۵۴p.V
            if (r0 == 0) goto L13
            r0 = r8
            p.V r0 = (p۰۵۴p.V) r0
            int r1 = r0.f۹۷۷۱j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f۹۷۷۱j = r1
            goto L18
        L13:
            p.V r0 = new p.V
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f۹۷۷۰i
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۹۷۷۱j
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            m0.A r7 = r0.f۹۷۶۹h
            Y0.d.T(r8)
            goto L62
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            Y0.d.T(r8)
            m0.C r8 = r7.f۹۲۰۲l
            m0.h r8 = r8.f۹۲۱۳z
            java.util.List r8 = r8.f۹۲۳۵a
            int r2 = r8.size()
            r5 = r4
        L40:
            if (r5 >= r2) goto L51
            java.lang.Object r6 = r8.get(r5)
            m0.r r6 = (p۰۴۳m0.r) r6
            boolean r6 = r6.f۹۲۵۴d
            if (r6 == 0) goto L4e
            r8 = r3
            goto L52
        L4e:
            int r5 = r5 + 1
            goto L40
        L51:
            r8 = r4
        L52:
            r8 = r8 ^ r3
            if (r8 != 0) goto L7b
        L55:
            m0.i r8 = p۰۴۳m0.i.f۹۲۴۰j
            r0.f۹۷۶۹h = r7
            r0.f۹۷۷۱j = r3
            java.lang.Object r8 = r7.c(r8, r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            m0.h r8 = (p۰۴۳m0.h) r8
            java.util.List r8 = r8.f۹۲۳۵a
            int r2 = r8.size()
            r5 = r4
        L6b:
            if (r5 >= r2) goto L7b
            java.lang.Object r6 = r8.get(r5)
            m0.r r6 = (p۰۴۳m0.r) r6
            boolean r6 = r6.f۹۲۵۴d
            if (r6 == 0) goto L78
            goto L55
        L78:
            int r5 = r5 + 1
            goto L6b
        L7b:
            Y1.n r7 = Y1.n.f۶۷۷۲a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.k.l(m0.A, c2.d):java.lang.Object");
    }

    public static final Object m(p۰۴۳m0.C c3, p۰۴۱l2.e eVar, c2.d dVar) {
        Object objI0 = c3.I0(new W(dVar.getContext(), eVar, null), dVar);
        return objI0 == p۰۱۱d2.a.f۸۰۵۰h ? objI0 : Y1.n.f۶۷۷۲a;
    }

    public static void n(int i3, int i4, int i5) {
        if (i3 >= 0 && i4 <= i5) {
            if (i3 > i4) {
                throw new IllegalArgumentException(H.d(i3, "fromIndex: ", " > toIndex: ", i4));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i3 + ", toIndex: " + i4 + ", size: " + i5);
    }

    public static float o(float f3, float f4) {
        return f3 < f4 ? f4 : f3;
    }

    public static float p(float f3, float f4) {
        return f3 > f4 ? f4 : f3;
    }

    public static double q(double d3, double d4, double d5) {
        if (d4 <= d5) {
            if (d3 < d4) {
                return d4;
            }
            return d3 > d5 ? d5 : d3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d5 + " is less than minimum " + d4 + '.');
    }

    public static float r(float f3, float f4, float f5) {
        if (f4 <= f5) {
            if (f3 < f4) {
                return f4;
            }
            return f3 > f5 ? f5 : f3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f5 + " is less than minimum " + f4 + '.');
    }

    public static int s(int i3, int i4, int i5) {
        if (i4 <= i5) {
            if (i3 < i4) {
                return i4;
            }
            return i3 > i5 ? i5 : i3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i5 + " is less than minimum " + i4 + '.');
    }

    public static long t(long j3, long j4, long j5) {
        if (j4 <= j5) {
            if (j3 < j4) {
                return j4;
            }
            return j3 > j5 ? j5 : j3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j5 + " is less than minimum " + j4 + '.');
    }

    public static final InterfaceC۰۱۸۲d0 u(l lVar, C۰۲۰۷q r4) {
        Object objP = r4.P();
        H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (objP == x3) {
            objP = C۰۱۸۱d.O(Boolean.FALSE, H.X.f۲۷۲۶m);
            r4.j0(objP);
        }
        InterfaceC۰۱۸۲d0 r3 = (InterfaceC۰۱۸۲d0) objP;
        Object objP2 = r4.P();
        if (objP2 == x3) {
            objP2 = new p۰۵۵q.q(lVar, r3, null);
            r4.j0(objP2);
        }
        C۰۱۸۱d.e(r4, lVar, (p۰۴۱l2.e) objP2);
        return r3;
    }

    public static int v(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c2.d w(c2.d dVar, Object obj, p۰۴۱l2.e eVar) {
        p۰۴۵m2.j.f(eVar, "<this>");
        p۰۴۵m2.j.f(dVar, "completion");
        if (eVar instanceof p۰۱۵e2.a) {
            return ((p۰۱۵e2.a) eVar).create(obj, dVar);
        }
        c2.i context = dVar.getContext();
        return context == c2.j.f۷۹۱۸h ? new p۰۱۱d2.b(dVar, obj, eVar) : new p۰۱۱d2.c(dVar, context, eVar, obj);
    }

    public static boolean x(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        int i3 = AbstractC۰۵۴۰s.f۷۸۵۳a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = p۰۰۵b1.r.f۷۸۴۹d;
        p۰۰۵b1.r rVar = (p۰۰۵b1.r) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (rVar == null) {
            rVar = new p۰۰۵b1.r();
            rVar.f۷۸۵۰a = null;
            rVar.f۷۸۵۱b = null;
            rVar.f۷۸۵۲c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, rVar);
        }
        WeakReference weakReference2 = rVar.f۷۸۵۲c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        rVar.f۷۸۵۲c = new WeakReference(keyEvent);
        if (rVar.f۷۸۵۱b == null) {
            rVar.f۷۸۵۱b = new SparseArray();
        }
        SparseArray sparseArray = rVar.f۷۸۵۱b;
        if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        H.h(arrayList.get(size));
        throw null;
    }

    public static c2.g y(c2.g gVar, c2.h hVar) {
        p۰۴۵m2.j.f(hVar, "key");
        if (p۰۴۵m2.j.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    public static Set z() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public abstract void K();
}
