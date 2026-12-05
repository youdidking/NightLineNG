package p۰۸۸z0;

import E.C۰۰۷۳e;
import J.d;
import T.p;
import Z1.w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۶q0.V;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۲s0.E;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.b0;
import p۰۶۸u.k;
import p۰۶۹u0.a;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f۱۲۳۹۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۱۲۳۹۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f۱۲۳۹۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f۱۲۳۹۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۱۲۳۹۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f۱۲۳۹۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۱۲۴۰۰g;

    public n(p pVar, boolean z3, E e3, j jVar) {
        this.f۱۲۳۹۴a = pVar;
        this.f۱۲۳۹۵b = z3;
        this.f۱۲۳۹۶c = e3;
        this.f۱۲۳۹۷d = jVar;
        this.f۱۲۴۰۰g = e3.f۱۰۴۸۱i;
    }

    public static /* synthetic */ List h(n nVar, boolean z3, int i3) {
        boolean z4 = (i3 & 1) != 0 ? !nVar.f۱۲۳۹۵b : false;
        if ((i3 & 2) != 0) {
            z3 = false;
        }
        return nVar.g(z4, z3, false);
    }

    public final n a(g gVar, c cVar) {
        j jVar = new j();
        jVar.f۱۲۳۹۰i = false;
        jVar.f۱۲۳۹۱j = false;
        cVar.i(jVar);
        n nVar = new n(new m(cVar), false, new E(this.f۱۲۴۰۰g + (gVar != null ? 1000000000 : 2000000000), true), jVar);
        nVar.f۱۲۳۹۸e = true;
        nVar.f۱۲۳۹۹f = this;
        return nVar;
    }

    public final void b(E e3, ArrayList arrayList, boolean z3) {
        d dVarU = e3.u();
        int i3 = dVarU.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarU.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e4 = (E) objArr[i4];
                if (e4.D() && (z3 || !e4.f۱۰۴۷۷K)) {
                    if (e4.C.f(8)) {
                        arrayList.add(a.a(e4, this.f۱۲۳۹۵b));
                    } else {
                        b(e4, arrayList, z3);
                    }
                }
                i4++;
            } while (i4 < i3);
        }
    }

    public final b0 c() {
        if (this.f۱۲۳۹۸e) {
            n nVarJ = j();
            if (nVarJ != null) {
                return nVarJ.c();
            }
            return null;
        }
        InterfaceC۰۷۷۸m r3 = a.g(this.f۱۲۳۹۶c);
        if (r3 == null) {
            r3 = this.f۱۲۳۹۴a;
        }
        return AbstractC۰۷۷۲g.r(r3, 8);
    }

    public final void d(List list) {
        List listO = o(false, false);
        int size = listO.size();
        for (int i3 = 0; i3 < size; i3++) {
            n nVar = (n) listO.get(i3);
            if (nVar.l()) {
                list.add(nVar);
            } else if (!nVar.f۱۲۳۹۷d.f۱۲۳۹۱j) {
                nVar.d(list);
            }
        }
    }

    public final Z.d e() {
        b0 b0VarC = c();
        if (b0VarC != null) {
            if (!b0VarC.Q0().f۶۴۸۲t) {
                b0VarC = null;
            }
            if (b0VarC != null) {
                return V.g(b0VarC).Y(b0VarC, true);
            }
        }
        return Z.d.f۶۷۹۵e;
    }

    public final Z.d f() {
        b0 b0VarC = c();
        if (b0VarC != null) {
            if (!b0VarC.Q0().f۶۴۸۲t) {
                b0VarC = null;
            }
            if (b0VarC != null) {
                return V.e(b0VarC);
            }
        }
        return Z.d.f۶۷۹۵e;
    }

    public final List g(boolean z3, boolean z4, boolean z5) {
        if (!z3 && this.f۱۲۳۹۷d.f۱۲۳۹۱j) {
            return w.f۶۸۷۷h;
        }
        if (!l()) {
            return o(z4, z5);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final j i() {
        boolean zL = l();
        j jVar = this.f۱۲۳۹۷d;
        if (!zL) {
            return jVar;
        }
        jVar.getClass();
        j jVar2 = new j();
        jVar2.f۱۲۳۹۰i = jVar.f۱۲۳۹۰i;
        jVar2.f۱۲۳۹۱j = jVar.f۱۲۳۹۱j;
        jVar2.f۱۲۳۸۹h.putAll(jVar.f۱۲۳۸۹h);
        n(jVar2);
        return jVar2;
    }

    public final n j() {
        E eS;
        n nVar = this.f۱۲۳۹۹f;
        if (nVar != null) {
            return nVar;
        }
        E eS2 = this.f۱۲۳۹۶c;
        boolean z3 = this.f۱۲۳۹۵b;
        if (!z3) {
            eS = null;
            break;
        }
        eS = eS2.s();
        while (true) {
            if (eS == null) {
                eS = null;
                break;
            }
            j jVarO = eS.o();
            boolean z4 = false;
            if (jVarO != null && jVarO.f۱۲۳۹۰i) {
                z4 = true;
            }
            if (z4) {
                break;
            }
            eS = eS.s();
        }
        if (eS == null) {
            do {
                eS2 = eS2.s();
                if (eS2 == null) {
                    eS = null;
                }
            } while (!eS2.C.f(8));
            eS = eS2;
        }
        if (eS == null) {
            return null;
        }
        return a.a(eS, z3);
    }

    public final List k() {
        return h(this, true, 4);
    }

    public final boolean l() {
        return this.f۱۲۳۹۵b && this.f۱۲۳۹۷d.f۱۲۳۹۰i;
    }

    public final boolean m() {
        j jVarO;
        if (this.f۱۲۳۹۸e || !k().isEmpty()) {
            return false;
        }
        E eS = this.f۱۲۳۹۶c;
        do {
            eS = eS.s();
            if (eS == null) {
                eS = null;
                break;
            }
            jVarO = eS.o();
        } while (!Boolean.valueOf(jVarO != null && jVarO.f۱۲۳۹۰i).booleanValue());
        return eS == null;
    }

    public final void n(j jVar) {
        if (this.f۱۲۳۹۷d.f۱۲۳۹۱j) {
            return;
        }
        List listO = o(false, false);
        int size = listO.size();
        for (int i3 = 0; i3 < size; i3++) {
            n nVar = (n) listO.get(i3);
            if (!nVar.l()) {
                for (Map.Entry entry : nVar.f۱۲۳۹۷d.f۱۲۳۸۹h.entrySet()) {
                    t tVar = (t) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = jVar.f۱۲۳۸۹h;
                    Object obj = linkedHashMap.get(tVar);
                    j.d(tVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objInvoke = tVar.f۱۲۴۵۱b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(tVar, objInvoke);
                    }
                }
                nVar.n(jVar);
            }
        }
    }

    public final List o(boolean z3, boolean z4) {
        if (this.f۱۲۳۹۸e) {
            return w.f۶۸۷۷h;
        }
        ArrayList arrayList = new ArrayList();
        b(this.f۱۲۳۹۶c, arrayList, z4);
        if (z3) {
            t tVar = q.f۱۲۴۴۰s;
            j jVar = this.f۱۲۳۹۷d;
            g gVar = (g) k.e(jVar, tVar);
            if (gVar != null && jVar.f۱۲۳۹۰i && (!arrayList.isEmpty())) {
                arrayList.add(a(gVar, new C۰۷۶۶a(18, gVar)));
            }
            t tVar2 = q.f۱۲۴۲۲a;
            LinkedHashMap linkedHashMap = jVar.f۱۲۳۸۹h;
            if (linkedHashMap.containsKey(tVar2) && (!arrayList.isEmpty()) && jVar.f۱۲۳۹۰i) {
                Object obj = linkedHashMap.get(tVar2);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                String str = list != null ? (String) Z1.n.f0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new C۰۰۷۳e(str, 4)));
                }
            }
        }
        return arrayList;
    }
}
