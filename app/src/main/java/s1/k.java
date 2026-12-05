package s1;

import android.util.Log;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.U;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import p۰۹۰z2.H;
import p۰۹۰z2.T;
import p۰۹۰z2.V;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f۱۰۸۰۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f۱۰۸۰۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f۱۰۸۰۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۱۰۸۰۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۹۰z2.C f۱۰۸۰۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p۰۹۰z2.C f۱۰۸۰۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F f۱۰۸۰۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f۱۰۸۱۰h;

    public k(z zVar, F f3) {
        p۰۴۵m2.j.f(f3, "navigator");
        this.f۱۰۸۱۰h = zVar;
        this.f۱۰۸۰۳a = new ReentrantLock(true);
        V vC = H.c(Z1.w.f۶۸۷۷h);
        this.f۱۰۸۰۴b = vC;
        V vC2 = H.c(Z1.y.f۶۸۷۹h);
        this.f۱۰۸۰۵c = vC2;
        this.f۱۰۸۰۷e = new p۰۹۰z2.C(vC);
        this.f۱۰۸۰۸f = new p۰۹۰z2.C(vC2);
        this.f۱۰۸۰۹g = f3;
    }

    public final void a(h hVar) {
        p۰۴۵m2.j.f(hVar, "backStackEntry");
        ReentrantLock reentrantLock = this.f۱۰۸۰۳a;
        reentrantLock.lock();
        try {
            V v3 = this.f۱۰۸۰۴b;
            ArrayList arrayListR0 = Z1.n.r0((Collection) v3.getValue(), hVar);
            v3.getClass();
            v3.l(null, arrayListR0);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    public final void b(h hVar) {
        ArrayList arrayListO;
        o oVar;
        U u3;
        p۰۴۵m2.j.f(hVar, "entry");
        z zVar = this.f۱۰۸۱۰h;
        boolean zA = p۰۴۵m2.j.a(zVar.f۱۰۸۹۷z.get(hVar), Boolean.TRUE);
        V v3 = this.f۱۰۸۰۵c;
        v3.l(null, Z1.H.V((Set) v3.getValue(), hVar));
        zVar.f۱۰۸۹۷z.remove(hVar);
        Z1.l lVar = zVar.f۱۰۸۷۸g;
        boolean zContains = lVar.contains(hVar);
        V v4 = zVar.f۱۰۸۸۰i;
        if (!zContains) {
            zVar.q(hVar);
            if (hVar.f۱۰۷۹۲o.f۷۵۱۷c.compareTo(EnumC۰۵۰۲o.f۷۵۰۸j) >= 0) {
                hVar.h(EnumC۰۵۰۲o.f۷۵۰۶h);
            }
            boolean z3 = lVar instanceof Collection;
            String str = hVar.f۱۰۷۹۰m;
            if (!z3 || !lVar.isEmpty()) {
                Iterator it = lVar.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (p۰۴۵m2.j.a(((h) it.next()).f۱۰۷۹۰m, str)) {
                        }
                    } else if (!zA && (oVar = zVar.f۱۰۸۸۷p) != null) {
                        p۰۴۵m2.j.f(str, "backStackEntryId");
                        u3 = (U) oVar.f۱۰۸۱۶b.remove(str);
                        if (u3 != null) {
                            u3.a();
                        }
                    }
                }
            } else if (!zA) {
                p۰۴۵m2.j.f(str, "backStackEntryId");
                u3 = (U) oVar.f۱۰۸۱۶b.remove(str);
                if (u3 != null) {
                    u3.a();
                }
            }
            zVar.r();
            arrayListO = zVar.o();
        } else {
            if (this.f۱۰۸۰۶d) {
                return;
            }
            zVar.r();
            ArrayList arrayListA0 = Z1.n.A0(lVar);
            V v5 = zVar.f۱۰۸۷۹h;
            v5.getClass();
            v5.l(null, arrayListA0);
            arrayListO = zVar.o();
        }
        v4.getClass();
        v4.l(null, arrayListO);
    }

    public final void c(h hVar, boolean z3) {
        p۰۴۵m2.j.f(hVar, "popUpTo");
        z zVar = this.f۱۰۸۱۰h;
        F fB = zVar.f۱۰۸۹۳v.b(hVar.f۱۰۷۸۶i.f۱۰۸۴۳h);
        if (!fB.equals(this.f۱۰۸۰۹g)) {
            Object obj = zVar.f۱۰۸۹۴w.get(fB);
            p۰۴۵m2.j.c(obj);
            ((k) obj).c(hVar, z3);
            return;
        }
        p۰۴۱l2.c cVar = zVar.f۱۰۸۹۶y;
        if (cVar != null) {
            cVar.i(hVar);
            d(hVar);
            return;
        }
        Z1.l lVar = zVar.f۱۰۸۷۸g;
        int iIndexOf = lVar.indexOf(hVar);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + hVar + " as it was not found on the current back stack");
            return;
        }
        int i3 = iIndexOf + 1;
        if (i3 != lVar.f۶۸۷۳j) {
            zVar.l(((h) lVar.get(i3)).f۱۰۷۸۶i.f۱۰۸۴۹n, true, false);
        }
        z.n(zVar, hVar);
        d(hVar);
        zVar.s();
        zVar.b();
    }

    public final void d(h hVar) {
        p۰۴۵m2.j.f(hVar, "popUpTo");
        ReentrantLock reentrantLock = this.f۱۰۸۰۳a;
        reentrantLock.lock();
        try {
            V v3 = this.f۱۰۸۰۴b;
            Iterable iterable = (Iterable) v3.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!(!p۰۴۵m2.j.a((h) obj, hVar))) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            v3.getClass();
            v3.l(null, arrayList);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2 A[EDGE_INSN: B:39:0x00a2->B:31:0x00a2 BREAK  A[LOOP:0: B:23:0x0075->B:40:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075 A[SYNTHETIC] */
    public final void e(h hVar, boolean z3) {
        ListIterator listIterator;
        Object objPrevious;
        h hVar2;
        h hVar3;
        T t3;
        p۰۴۵m2.j.f(hVar, "popUpTo");
        V v3 = this.f۱۰۸۰۵c;
        Iterable iterable = (Iterable) v3.getValue();
        boolean z4 = iterable instanceof Collection;
        p۰۹۰z2.C c3 = this.f۱۰۸۰۷e;
        if (z4 && ((Collection) iterable).isEmpty()) {
            v3.l(null, Z1.H.W((Set) v3.getValue(), hVar));
            List list = (List) c3.f۱۲۴۷۸h.getValue();
            listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                hVar3 = (h) objPrevious;
                if (!p۰۴۵m2.j.a(hVar3, hVar)) {
                    t3 = c3.f۱۲۴۷۸h;
                    if (((List) t3.getValue()).lastIndexOf(hVar3) < ((List) t3.getValue()).lastIndexOf(hVar)) {
                        break;
                        break;
                    }
                }
            }
            hVar2 = (h) objPrevious;
            if (hVar2 != null) {
                v3.l(null, Z1.H.W((Set) v3.getValue(), hVar2));
            }
            c(hVar, z3);
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((h) it.next()) == hVar) {
                    Iterable iterable2 = (Iterable) c3.f۱۲۴۷۸h.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (((h) it2.next()) != hVar);
                    }
                }
            }
            v3.l(null, Z1.H.W((Set) v3.getValue(), hVar));
            List list2 = (List) c3.f۱۲۴۷۸h.getValue();
            listIterator = list2.listIterator(list2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                hVar3 = (h) objPrevious;
                if (!p۰۴۵m2.j.a(hVar3, hVar)) {
                    t3 = c3.f۱۲۴۷۸h;
                    if (((List) t3.getValue()).lastIndexOf(hVar3) < ((List) t3.getValue()).lastIndexOf(hVar)) {
                        break;
                    }
                }
            }
            hVar2 = (h) objPrevious;
            if (hVar2 != null) {
                v3.l(null, Z1.H.W((Set) v3.getValue(), hVar2));
            }
            c(hVar, z3);
        }
        this.f۱۰۸۱۰h.f۱۰۸۹۷z.put(hVar, Boolean.valueOf(z3));
    }

    public final void f(h hVar) {
        p۰۴۵m2.j.f(hVar, "backStackEntry");
        z zVar = this.f۱۰۸۱۰h;
        F fB = zVar.f۱۰۸۹۳v.b(hVar.f۱۰۷۸۶i.f۱۰۸۴۳h);
        if (!fB.equals(this.f۱۰۸۰۹g)) {
            Object obj = zVar.f۱۰۸۹۴w.get(fB);
            if (obj == null) {
                throw new IllegalStateException(A.k.k(new StringBuilder("NavigatorBackStack for "), hVar.f۱۰۷۸۶i.f۱۰۸۴۳h, " should already be created").toString());
            }
            ((k) obj).f(hVar);
            return;
        }
        p۰۴۱l2.c cVar = zVar.f۱۰۸۹۵x;
        if (cVar != null) {
            cVar.i(hVar);
            a(hVar);
        } else {
            Log.i("NavController", "Ignoring add of destination " + hVar.f۱۰۷۸۶i + " outside of the call to navigate(). ");
        }
    }
}
