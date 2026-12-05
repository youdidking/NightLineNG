package H2;

import B.X;
import B2.q;
import E.C0;
import G0.C۰۱۷۲l;
import S2.i;
import T2.f;
import X.k;
import Y1.n;
import Z1.C;
import android.graphics.Typeface;
import androidx.datastore.preferences.protobuf.u0;
import androidx.datastore.preferences.protobuf.w0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p۰۲۲g1.C۰۵۶۳c;
import p۰۲۲g1.C۰۵۷۰j;
import p۰۲۲g1.C۰۵۷۳m;
import p۰۲۲g1.M;
import p۰۲۲g1.P;
import p۰۲۲g1.U;
import p۰۲۲g1.Z;
import p۰۳۸l.AbstractC۰۵۹۷b;
import p۰۳۸l.I;
import p۰۳۸l.J;
import p۰۴۰l1.s;
import p۰۴۰l1.t;
import p۰۴۲m.A;
import p۰۴۲m.InterfaceC۰۶۲۹s;
import p۰۴۲m.p0;
import p۰۴۲m.q0;
import p۰۴۲m.r;
import p۰۴۵m2.j;
import p۰۷۸w2.C۰۸۷۲n;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class e implements p0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۳۳۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۳۳۳۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۳۳۳۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f۳۳۳۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f۳۳۳۷l;

    public e(X x3) {
        this.f۳۳۳۳h = 7;
        this.f۳۳۳۵j = x3;
        x3.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(c2.d dVar) throws Throwable {
        C۰۵۷۰j r3;
        e eVar;
        if (dVar instanceof C۰۵۷۰j) {
            r3 = (C۰۵۷۰j) dVar;
            int i3 = r3.f۸۴۱۱k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۸۴۱۱k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۵۷۰j(this, dVar);
            }
        } else {
            r3 = new C۰۵۷۰j(this, dVar);
        }
        Object objE = r3.f۸۴۰۹i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۸۴۱۱k;
        if (i4 == 0) {
            Y0.d.T(objE);
            List list = (List) this.f۳۳۳۶k;
            P p3 = (P) this.f۳۳۳۷l;
            if (list == null || list.isEmpty()) {
                r3.f۸۴۰۸h = this;
                r3.f۸۴۱۱k = 1;
                objE = P.e(p3, false, r3);
                if (objE == aVar) {
                    return aVar;
                }
            } else {
                Z zF = p3.f();
                C۰۵۷۳m r4 = new C۰۵۷۳m(p3, this, null);
                r3.f۸۴۰۸h = this;
                r3.f۸۴۱۱k = 2;
                objE = zF.b(r4, r3);
                if (objE == aVar) {
                    return aVar;
                }
            }
            eVar = this;
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = r3.f۸۴۰۸h;
            Y0.d.T(objE);
        }
        ((P) eVar.f۳۳۳۷l).f۸۳۵۲n.u((C۰۵۶۳c) objE);
        return n.f۶۷۷۲a;
    }

    public r c(long j3, r rVar, r rVar2) {
        if (((r) this.f۳۳۳۶k) == null) {
            this.f۳۳۳۶k = rVar.c();
        }
        r rVar3 = (r) this.f۳۳۳۶k;
        if (rVar3 == null) {
            j.j("velocityVector");
            throw null;
        }
        int iB = rVar3.b();
        for (int i3 = 0; i3 < iB; i3++) {
            r rVar4 = (r) this.f۳۳۳۶k;
            if (rVar4 == null) {
                j.j("velocityVector");
                throw null;
            }
            rVar.getClass();
            long j4 = j3 / 1000000;
            I iA = ((J) ((X) this.f۳۳۳۵j).f۲۳۱h).a(rVar2.a(i3));
            long j5 = iA.f۸۷۶۰c;
            rVar4.e((((Math.signum(iA.f۸۷۵۸a) * AbstractC۰۵۹۷b.a(j5 > 0 ? j4 / j5 : 1.0f).f۸۷۷۴b) * iA.f۸۷۵۹b) / j5) * 1000.0f, i3);
        }
        r rVar5 = (r) this.f۳۳۳۶k;
        if (rVar5 != null) {
            return rVar5;
        }
        j.j("velocityVector");
        throw null;
    }

    public Object d(String str) {
        S2.d cVar;
        U2.b bVar = new U2.b(str);
        X x3 = (X) this.f۳۳۳۷l;
        f fVar = new f(bVar, x3);
        J2.a aVar = new J2.a(fVar, (W2.a) this.f۳۳۳۵j, x3);
        K2.c cVar2 = (K2.c) this.f۳۳۳۶k;
        cVar2.getClass();
        fVar.d();
        if (fVar.c(10)) {
            cVar = null;
        } else {
            C۰۱۷۲l r3 = aVar.f۴۲۵۲g;
            r3.b();
            if (fVar.c(10)) {
                cVar = new S2.c(i.f۶۴۳۲r, false, Collections.emptyList(), ((I2.b) ((ArrayList) r3.c()).get(0)).f۴۰۰۴a, a.BLOCK);
            } else {
                fVar.d();
                S2.d dVarA = aVar.a(null);
                r3.b();
                if (!((ArrayList) r3.f۲۴۴۱b).isEmpty()) {
                    r3.c();
                    dVarA.getClass();
                }
                fVar.d();
                aVar.f۴۲۴۸c.clear();
                aVar.f۴۲۴۹d.clear();
                cVar = dVarA;
            }
        }
        if (!fVar.c(10)) {
            throw new J2.b("expected a single document in the stream", cVar != null ? cVar.f۶۴۰۳b : null, "but found another document", fVar.d().f۴۵۷۰a, null);
        }
        fVar.d();
        if (cVar == null || i.f۶۴۲۷m.equals(cVar.f۶۴۰۲a)) {
            return ((K2.d) cVar2.f۴۳۵۱b.get(i.f۶۴۲۷m)).b(cVar);
        }
        HashSet hashSet = cVar2.f۴۳۵۴e;
        HashMap map = cVar2.f۴۳۵۳d;
        try {
            try {
                Object objA = cVar2.a(cVar);
                cVar2.b();
                map.clear();
                hashSet.clear();
                return objA;
            } catch (RuntimeException e3) {
                if (!cVar2.f۴۳۶۰k || (e3 instanceof L2.b)) {
                    throw e3;
                }
                throw new L2.b(e3);
            }
        } catch (Throwable th) {
            map.clear();
            hashSet.clear();
            throw th;
        }
    }

    @Override // p۰۴۲m.o0
    public r e(long j3, r rVar, r rVar2, r rVar3) {
        if (((r) this.f۳۳۳۶k) == null) {
            this.f۳۳۳۶k = rVar3.c();
        }
        r rVar4 = (r) this.f۳۳۳۶k;
        if (rVar4 == null) {
            j.j("velocityVector");
            throw null;
        }
        int iB = rVar4.b();
        for (int i3 = 0; i3 < iB; i3++) {
            r rVar5 = (r) this.f۳۳۳۶k;
            if (rVar5 == null) {
                j.j("velocityVector");
                throw null;
            }
            rVar5.e(((InterfaceC۰۶۲۹s) this.f۳۳۳۵j).get(i3).c(j3, rVar.a(i3), rVar2.a(i3), rVar3.a(i3)), i3);
        }
        r rVar6 = (r) this.f۳۳۳۶k;
        if (rVar6 != null) {
            return rVar6;
        }
        j.j("velocityVector");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object f(c2.d dVar) throws Throwable {
        U u3;
        e eVar;
        E2.a aVar;
        E2.a aVar2;
        Throwable th;
        e eVar2;
        if (dVar instanceof U) {
            u3 = (U) dVar;
            int i3 = u3.f۸۳۶۷l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                u3.f۸۳۶۷l = i3 - Integer.MIN_VALUE;
            } else {
                u3 = new U(this, dVar);
            }
        } else {
            u3 = new U(this, dVar);
        }
        Object obj = u3.f۸۳۶۵j;
        p۰۱۱d2.a aVar3 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = u3.f۸۳۶۷l;
        n nVar = n.f۶۷۷۲a;
        try {
            if (i4 == 0) {
                Y0.d.T(obj);
                if (((C۰۸۷۲n) this.f۳۳۳۴i).S()) {
                    return nVar;
                }
                u3.f۸۳۶۳h = this;
                E2.d dVar2 = (E2.d) this.f۳۳۳۵j;
                u3.f۸۳۶۴i = dVar2;
                u3.f۸۳۶۷l = 1;
                if (dVar2.c(u3, null) == aVar3) {
                    return aVar3;
                }
                eVar = this;
                aVar = dVar2;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = u3.f۸۳۶۴i;
                    eVar2 = u3.f۸۳۶۳h;
                    try {
                        Y0.d.T(obj);
                        aVar2 = aVar2;
                        ((C۰۸۷۲n) eVar2.f۳۳۳۴i).U(nVar);
                        ((E2.d) aVar2).e(null);
                        return nVar;
                    } catch (Throwable th2) {
                        th = th2;
                        ((E2.d) aVar2).e(null);
                        throw th;
                    }
                }
                E2.a aVar4 = u3.f۸۳۶۴i;
                eVar = u3.f۸۳۶۳h;
                Y0.d.T(obj);
                aVar = aVar4;
            }
            if (((C۰۸۷۲n) eVar.f۳۳۳۴i).S()) {
                ((E2.d) aVar).e(null);
                return nVar;
            }
            u3.f۸۳۶۳h = eVar;
            u3.f۸۳۶۴i = aVar;
            u3.f۸۳۶۷l = 2;
            if (eVar.b(u3) == aVar3) {
                return aVar3;
            }
            aVar2 = aVar;
            eVar2 = eVar;
            ((C۰۸۷۲n) eVar2.f۳۳۳۴i).U(nVar);
            ((E2.d) aVar2).e(null);
            return nVar;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            ((E2.d) aVar2).e(null);
            throw th;
        }
    }

    @Override // p۰۴۲m.o0
    public r g(long j3, r rVar, r rVar2, r rVar3) {
        if (((r) this.f۳۳۳۴i) == null) {
            this.f۳۳۳۴i = rVar.c();
        }
        r rVar4 = (r) this.f۳۳۳۴i;
        if (rVar4 == null) {
            j.j("valueVector");
            throw null;
        }
        int iB = rVar4.b();
        for (int i3 = 0; i3 < iB; i3++) {
            r rVar5 = (r) this.f۳۳۳۴i;
            if (rVar5 == null) {
                j.j("valueVector");
                throw null;
            }
            rVar5.e(((InterfaceC۰۶۲۹s) this.f۳۳۳۵j).get(i3).b(j3, rVar.a(i3), rVar2.a(i3), rVar3.a(i3)), i3);
        }
        r rVar6 = (r) this.f۳۳۳۴i;
        if (rVar6 != null) {
            return rVar6;
        }
        j.j("valueVector");
        throw null;
    }

    @Override // p۰۴۲m.o0
    public long i(r rVar, r rVar2, r rVar3) {
        Iterator it = k.P(0, rVar.b()).iterator();
        long jMax = 0;
        while (((p۰۶۰r2.c) it).f۱۰۳۰۶j) {
            int iA = ((C) it).a();
            jMax = Math.max(jMax, ((InterfaceC۰۶۲۹s) this.f۳۳۳۵j).get(iA).d(rVar.a(iA), rVar2.a(iA), rVar3.a(iA)));
        }
        return jMax;
    }

    @Override // p۰۴۲m.o0
    public r j(r rVar, r rVar2, r rVar3) {
        if (((r) this.f۳۳۳۷l) == null) {
            this.f۳۳۳۷l = rVar3.c();
        }
        r rVar4 = (r) this.f۳۳۳۷l;
        if (rVar4 == null) {
            j.j("endVelocityVector");
            throw null;
        }
        int iB = rVar4.b();
        for (int i3 = 0; i3 < iB; i3++) {
            r rVar5 = (r) this.f۳۳۳۷l;
            if (rVar5 == null) {
                j.j("endVelocityVector");
                throw null;
            }
            rVar5.e(((InterfaceC۰۶۲۹s) this.f۳۳۳۵j).get(i3).e(rVar.a(i3), rVar2.a(i3), rVar3.a(i3)), i3);
        }
        r rVar6 = (r) this.f۳۳۳۷l;
        if (rVar6 != null) {
            return rVar6;
        }
        j.j("endVelocityVector");
        throw null;
    }

    public String toString() {
        switch (this.f۳۳۳۳h) {
            case 0:
                return (String) this.f۳۳۳۴i;
            default:
                return super.toString();
        }
    }

    public e(K2.i iVar) {
        this.f۳۳۳۳h = 0;
        b bVar = b.PLAIN;
        a aVar = a.AUTO;
        V2.c cVar = new V2.c();
        HashMap map = cVar.f۶۶۱۰a;
        map.put(String.class, new V2.d(4));
        map.put(Boolean.class, new F2.n(24));
        map.put(Character.class, new V2.d(4));
        map.put(UUID.class, new V2.d(5));
        map.put(byte[].class, new F2.n(25));
        V2.d dVar = new V2.d(2);
        map.put(short[].class, dVar);
        map.put(int[].class, dVar);
        map.put(long[].class, dVar);
        map.put(float[].class, dVar);
        map.put(double[].class, dVar);
        map.put(char[].class, dVar);
        map.put(boolean[].class, dVar);
        LinkedHashMap linkedHashMap = cVar.f۶۶۱۱b;
        linkedHashMap.put(Number.class, new V2.d(1));
        linkedHashMap.put(List.class, new F2.n(29));
        linkedHashMap.put(Map.class, new V2.d(0));
        linkedHashMap.put(Set.class, new V2.d(3));
        linkedHashMap.put(Iterator.class, new F2.n(28));
        linkedHashMap.put(new Object[0].getClass(), new F2.n(23));
        linkedHashMap.put(Date.class, new F2.n(26));
        linkedHashMap.put(Enum.class, new F2.n(27));
        linkedHashMap.put(Calendar.class, new F2.n(26));
        new HashMap();
        cVar.f۶۶۱۲c = bVar;
        cVar.f۶۶۱۳d = aVar;
        Map mapEmptyMap = Collections.emptyMap();
        map.put(null, new F2.n(22));
        a aVar2 = cVar.f۶۶۱۳d;
        if (aVar2 == null) {
            throw new NullPointerException("Use FlowStyle enum.");
        }
        b bVar2 = cVar.f۶۶۱۲c;
        bVar = bVar2 != null ? bVar2 : bVar;
        if (cVar.f۶۶۱۴e == null) {
            cVar.f۶۶۱۴e = new R2.a();
        }
        boolean z3 = cVar.f۶۶۱۴e.f۶۳۹۲b;
        X x3 = iVar.f۴۳۶۲m;
        W2.a aVar3 = new W2.a();
        aVar3.f۶۶۵۵a = new HashMap();
        aVar3.a(i.f۶۴۲۶l, W2.a.f۶۶۴۷b, "yYnNtTfFoO", 10);
        aVar3.a(i.f۶۴۲۳i, W2.a.f۶۶۴۹d, "-+0123456789", 1024);
        aVar3.a(i.f۶۴۲۴j, W2.a.f۶۶۴۸c, "-+0123456789.", 1024);
        aVar3.a(i.f۶۴۱۸d, W2.a.f۶۶۵۰e, "<", 10);
        i iVar2 = i.f۶۴۲۷m;
        aVar3.a(iVar2, W2.a.f۶۶۵۱f, "~nN\u0000", 10);
        aVar3.a(iVar2, W2.a.f۶۶۵۲g, null, 10);
        aVar3.a(i.f۶۴۲۵k, W2.a.f۶۶۵۳h, "0123456789", 50);
        aVar3.a(i.f۶۴۱۷c, W2.a.f۶۶۵۴i, "!&*", 10);
        if (x3 == null) {
            throw new NullPointerException("LoaderOptions must be provided");
        }
        if (!iVar.f۴۳۵۸i) {
            if (cVar.f۶۶۱۴e == null) {
                cVar.f۶۶۱۴e = new R2.a();
            }
            iVar.f۴۳۵۷h = cVar.f۶۶۱۴e;
            iVar.f۴۳۵۸i = true;
            Iterator it = iVar.f۴۳۶۱l.values().iterator();
            while (it.hasNext()) {
                ((d) it.next()).getClass();
            }
        } else if (!cVar.f۶۶۱۵f) {
            if (iVar.f۴۳۵۷h == null) {
                iVar.f۴۳۵۷h = new R2.a();
            }
            cVar.f۶۶۱۴e = iVar.f۴۳۵۷h;
            cVar.f۶۶۱۵f = true;
            Iterator it2 = mapEmptyMap.values().iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).getClass();
            }
        }
        this.f۳۳۳۶k = iVar;
        iVar.f۴۳۵۹j = true;
        iVar.f۴۳۶۰k = false;
        cVar.f۶۶۱۳d = aVar2;
        cVar.f۶۶۱۲c = bVar;
        if (cVar.f۶۶۱۴e == null) {
            cVar.f۶۶۱۴e = new R2.a();
        }
        R2.a aVar4 = cVar.f۶۶۱۴e;
        if (aVar4.f۶۳۹۲b != z3) {
            aVar4.f۶۳۹۲b = z3;
            aVar4.f۶۳۹۱a.clear();
        }
        this.f۳۳۳۷l = x3;
        this.f۳۳۳۵j = aVar3;
        this.f۳۳۳۴i = "Yaml:" + System.identityHashCode(this);
    }

    public e(Typeface typeface, p۰۴۴m1.b bVar) {
        int i3;
        int i4;
        this.f۳۳۳۳h = 5;
        this.f۳۳۳۷l = typeface;
        this.f۳۳۳۵j = bVar;
        this.f۳۳۳۶k = new s(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i5 = iA + bVar.f۷۰۰۱h;
            i3 = ((ByteBuffer) bVar.f۷۰۰۴k).getInt(((ByteBuffer) bVar.f۷۰۰۴k).getInt(i5) + i5);
        } else {
            i3 = 0;
        }
        this.f۳۳۳۴i = new char[i3 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + bVar.f۷۰۰۱h;
            i4 = ((ByteBuffer) bVar.f۷۰۰۴k).getInt(((ByteBuffer) bVar.f۷۰۰۴k).getInt(i6) + i6);
        } else {
            i4 = 0;
        }
        for (int i7 = 0; i7 < i4; i7++) {
            t tVar = new t(this, i7);
            p۰۴۴m1.a aVarC = tVar.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarC.f۷۰۰۴k).getInt(iA3 + aVarC.f۷۰۰۱h) : 0, (char[]) this.f۳۳۳۴i, i7 * 2);
            if (!(tVar.b() > 0)) {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
            ((s) this.f۳۳۳۶k).a(tVar, 0, tVar.b() - 1);
        }
    }

    public e(u0 u0Var, w0 w0Var, p۰۳۳j1.i iVar) {
        this.f۳۳۳۳h = 2;
        this.f۳۳۳۵j = u0Var;
        this.f۳۳۳۴i = "";
        this.f۳۳۳۶k = w0Var;
        this.f۳۳۳۷l = iVar;
    }

    public e(P p3, List list) {
        this.f۳۳۳۳h = 3;
        this.f۳۳۳۷l = p3;
        this.f۳۳۳۵j = E2.e.a();
        C۰۸۷۲n r3 = new C۰۸۷۲n(true);
        r3.R(null);
        this.f۳۳۳۴i = r3;
        this.f۳۳۳۶k = Z1.n.z0(list);
    }

    public e(String str, String str2, Map map, String str3) {
        this.f۳۳۳۳h = 1;
        this.f۳۳۳۴i = str;
        this.f۳۳۳۵j = str2;
        this.f۳۳۳۶k = map;
        this.f۳۳۳۷l = str3;
    }

    public e(InterfaceC۰۶۲۹s r3) {
        this.f۳۳۳۳h = 6;
        this.f۳۳۳۵j = r3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(A a3) {
        this(new q0(a3));
        this.f۳۳۳۳h = 6;
    }

    public e(InterfaceC۰۸۸۲y r3, C0 c3, M m3) {
        this.f۳۳۳۳h = 4;
        j.f(r3, "scope");
        this.f۳۳۳۵j = r3;
        this.f۳۳۳۴i = m3;
        this.f۳۳۳۶k = p۰۸۶y2.i.a(Integer.MAX_VALUE, 0, 6);
        this.f۳۳۳۷l = new X(24);
        p۰۷۸w2.X x3 = (p۰۷۸w2.X) r3.l().O(C۰۸۷۹v.f۱۱۷۶۲i);
        if (x3 != null) {
            x3.Q(new q(c3, this));
        }
    }
}
