package s1;

import E.U;
import G0.C۰۱۷۲l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import p۰۴۲m.C۰۶۱۲a;
import p۰۹۰z2.H;
import p۰۹۰z2.V;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f۱۰۸۶۹A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ArrayList f۱۰۸۷۰B;
    public final p۰۹۰z2.G C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p۰۹۰z2.B f۱۰۸۷۱D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f۱۰۸۷۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f۱۰۸۷۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w f۱۰۸۷۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f۱۰۸۷۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Parcelable[] f۱۰۸۷۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۰۸۷۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z1.l f۱۰۸۷۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V f۱۰۸۷۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final V f۱۰۸۸۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p۰۹۰z2.C f۱۰۸۸۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۸۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۸۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۸۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۸۵n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC۰۵۰۶t f۱۰۸۸۶o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public o f۱۰۸۸۷p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f۱۰۸۸۸q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public EnumC۰۵۰۲o f۱۰۸۸۹r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final j f۱۰۸۹۰s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p۰۰۳b.E f۱۰۸۹۱t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f۱۰۸۹۲u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final G f۱۰۸۹۳v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۹۴w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p۰۴۱l2.c f۱۰۸۹۵x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p۰۴۱l2.c f۱۰۸۹۶y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۹۷z;

    public z(Context context) {
        p۰۴۵m2.j.f(context, "context");
        this.f۱۰۸۷۲a = context;
        for (Object obj : p۰۶۷t2.h.n(context, C۰۷۹۲b.f۱۰۷۷۲k)) {
            if (((Context) obj) instanceof Activity) {
                this.f۱۰۸۷۳b = (Activity) obj;
                this.f۱۰۸۷۸g = new Z1.l();
                Z1.w wVar = Z1.w.f۶۸۷۷h;
                this.f۱۰۸۷۹h = H.c(wVar);
                V vC = H.c(wVar);
                this.f۱۰۸۸۰i = vC;
                this.f۱۰۸۸۱j = new p۰۹۰z2.C(vC);
                this.f۱۰۸۸۲k = new LinkedHashMap();
                this.f۱۰۸۸۳l = new LinkedHashMap();
                this.f۱۰۸۸۴m = new LinkedHashMap();
                this.f۱۰۸۸۵n = new LinkedHashMap();
                this.f۱۰۸۸۸q = new CopyOnWriteArrayList();
                this.f۱۰۸۸۹r = EnumC۰۵۰۲o.f۷۵۰۷i;
                this.f۱۰۸۹۰s = new j(0, this);
                this.f۱۰۸۹۱t = new p۰۰۳b.E(this);
                this.f۱۰۸۹۲u = true;
                G g3 = new G();
                this.f۱۰۸۹۳v = g3;
                this.f۱۰۸۹۴w = new LinkedHashMap();
                this.f۱۰۸۹۷z = new LinkedHashMap();
                g3.a(new y(g3));
                g3.a(new C۰۷۹۳c(this.f۱۰۸۷۲a));
                this.f۱۰۸۷۰B = new ArrayList();
                X.k.E(new m(this, 0));
                p۰۹۰z2.G gB = H.b(1, 0, 2, 2);
                this.C = gB;
                this.f۱۰۸۷۱D = new p۰۹۰z2.B(gB);
            }
        }
        obj = null;
        this.f۱۰۸۷۳b = (Activity) obj;
        this.f۱۰۸۷۸g = new Z1.l();
        Z1.w wVar2 = Z1.w.f۶۸۷۷h;
        this.f۱۰۸۷۹h = H.c(wVar2);
        V vC2 = H.c(wVar2);
        this.f۱۰۸۸۰i = vC2;
        this.f۱۰۸۸۱j = new p۰۹۰z2.C(vC2);
        this.f۱۰۸۸۲k = new LinkedHashMap();
        this.f۱۰۸۸۳l = new LinkedHashMap();
        this.f۱۰۸۸۴m = new LinkedHashMap();
        this.f۱۰۸۸۵n = new LinkedHashMap();
        this.f۱۰۸۸۸q = new CopyOnWriteArrayList();
        this.f۱۰۸۸۹r = EnumC۰۵۰۲o.f۷۵۰۷i;
        this.f۱۰۸۹۰s = new j(0, this);
        this.f۱۰۸۹۱t = new p۰۰۳b.E(this);
        this.f۱۰۸۹۲u = true;
        G g4 = new G();
        this.f۱۰۸۹۳v = g4;
        this.f۱۰۸۹۴w = new LinkedHashMap();
        this.f۱۰۸۹۷z = new LinkedHashMap();
        g4.a(new y(g4));
        g4.a(new C۰۷۹۳c(this.f۱۰۸۷۲a));
        this.f۱۰۸۷۰B = new ArrayList();
        X.k.E(new m(this, 0));
        p۰۹۰z2.G gB2 = H.b(1, 0, 2, 2);
        this.C = gB2;
        this.f۱۰۸۷۱D = new p۰۹۰z2.B(gB2);
    }

    public static void j(z zVar, String str, C c3, int i3) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            c3 = null;
        }
        zVar.getClass();
        int i4 = u.f۱۰۸۴۲p;
        Uri uri = Uri.parse(Y0.d.t(str));
        p۰۴۵m2.j.b(uri);
        C۰۱۷۲l r6 = new C۰۱۷۲l(uri, obj, obj, 15);
        w wVar = zVar.f۱۰۸۷۴c;
        if (wVar == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + r6 + ". Navigation graph has not been set for NavController " + zVar + '.').toString());
        }
        t tVarG = wVar.g(r6);
        if (tVarG == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + r6 + " cannot be found in the navigation graph " + zVar.f۱۰۸۷۴c);
        }
        Bundle bundle = tVarG.f۱۰۸۳۸i;
        u uVar = tVarG.f۱۰۸۳۷h;
        Bundle bundleC = uVar.c(bundle);
        if (bundleC == null) {
            bundleC = new Bundle();
        }
        Intent intent = new Intent();
        intent.setDataAndType(uri, null);
        intent.setAction(null);
        bundleC.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        zVar.i(uVar, bundleC, c3);
    }

    public static /* synthetic */ void n(z zVar, h hVar) {
        zVar.m(hVar, false, new Z1.l());
    }

    public final void a(u uVar, Bundle bundle, h hVar, List list) {
        Object objPrevious;
        Object objPrevious2;
        u uVar2 = hVar.f۱۰۷۸۶i;
        boolean z3 = uVar2 instanceof InterfaceC۰۷۹۴d;
        boolean z4 = true;
        Z1.l lVar = this.f۱۰۸۷۸g;
        if (!z3) {
            while (!lVar.isEmpty() && (((h) lVar.last()).f۱۰۷۸۶i instanceof InterfaceC۰۷۹۴d) && l(((h) lVar.last()).f۱۰۷۸۶i.f۱۰۸۴۹n, true, false)) {
            }
        }
        Z1.l<h> lVar2 = new Z1.l();
        boolean z5 = uVar instanceof w;
        Context context = this.f۱۰۸۷۲a;
        Object obj = null;
        if (z5) {
            u uVar3 = uVar2;
            do {
                p۰۴۵m2.j.c(uVar3);
                uVar3 = uVar3.f۱۰۸۴۴i;
                if (uVar3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!p۰۴۵m2.j.a(((h) objPrevious2).f۱۰۷۸۶i, uVar3));
                    h hVarA = (h) objPrevious2;
                    if (hVarA == null) {
                        hVarA = V2.d.a(context, uVar3, bundle, g(), this.f۱۰۸۸۷p);
                    }
                    lVar2.g(hVarA);
                    if ((!lVar.isEmpty()) && ((h) lVar.last()).f۱۰۷۸۶i == uVar3) {
                        n(this, (h) lVar.last());
                    }
                }
                if (uVar3 == null) {
                    break;
                }
            } while (uVar3 != uVar);
        }
        u uVar4 = lVar2.isEmpty() ? uVar2 : ((h) lVar2.first()).f۱۰۷۸۶i;
        while (uVar4 != null && d(uVar4.f۱۰۸۴۹n) != uVar4) {
            uVar4 = uVar4.f۱۰۸۴۴i;
            if (uVar4 != null) {
                Bundle bundle2 = (bundle == null || bundle.isEmpty() != z4) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!p۰۴۵m2.j.a(((h) objPrevious).f۱۰۷۸۶i, uVar4));
                h hVarA2 = (h) objPrevious;
                if (hVarA2 == null) {
                    hVarA2 = V2.d.a(context, uVar4, uVar4.c(bundle2), g(), this.f۱۰۸۸۷p);
                }
                lVar2.g(hVarA2);
            }
            z4 = true;
        }
        if (!lVar2.isEmpty()) {
            uVar2 = ((h) lVar2.first()).f۱۰۷۸۶i;
        }
        while (!lVar.isEmpty() && (((h) lVar.last()).f۱۰۷۸۶i instanceof w)) {
            u uVar5 = ((h) lVar.last()).f۱۰۷۸۶i;
            p۰۴۵m2.j.d(uVar5, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((w) uVar5).k(uVar2.f۱۰۸۴۹n, false) != null) {
                break;
            } else {
                n(this, (h) lVar.last());
            }
        }
        h hVar2 = (h) (lVar.isEmpty() ? null : lVar.f۶۸۷۲i[lVar.f۶۸۷۱h]);
        if (hVar2 == null) {
            hVar2 = (h) (lVar2.isEmpty() ? null : lVar2.f۶۸۷۲i[lVar2.f۶۸۷۱h]);
        }
        if (!p۰۴۵m2.j.a(hVar2 != null ? hVar2.f۱۰۷۸۶i : null, this.f۱۰۸۷۴c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                u uVar6 = ((h) objPrevious3).f۱۰۷۸۶i;
                w wVar = this.f۱۰۸۷۴c;
                p۰۴۵m2.j.c(wVar);
                if (p۰۴۵m2.j.a(uVar6, wVar)) {
                    obj = objPrevious3;
                    break;
                }
            }
            h hVarA3 = (h) obj;
            if (hVarA3 == null) {
                w wVar2 = this.f۱۰۸۷۴c;
                p۰۴۵m2.j.c(wVar2);
                w wVar3 = this.f۱۰۸۷۴c;
                p۰۴۵m2.j.c(wVar3);
                hVarA3 = V2.d.a(context, wVar2, wVar3.c(bundle), g(), this.f۱۰۸۸۷p);
            }
            lVar2.g(hVarA3);
        }
        for (h hVar3 : lVar2) {
            Object obj2 = this.f۱۰۸۹۴w.get(this.f۱۰۸۹۳v.b(hVar3.f۱۰۷۸۶i.f۱۰۸۴۳h));
            if (obj2 == null) {
                throw new IllegalStateException(A.k.k(new StringBuilder("NavigatorBackStack for "), uVar.f۱۰۸۴۳h, " should already be created").toString());
            }
            ((k) obj2).a(hVar3);
        }
        lVar.addAll(lVar2);
        lVar.i(hVar);
        for (h hVar4 : Z1.n.r0(lVar2, hVar)) {
            w wVar4 = hVar4.f۱۰۷۸۶i.f۱۰۸۴۴i;
            if (wVar4 != null) {
                h(hVar4, e(wVar4.f۱۰۸۴۹n));
            }
        }
    }

    public final boolean b() {
        Z1.l lVar;
        while (true) {
            lVar = this.f۱۰۸۷۸g;
            if (lVar.isEmpty() || !(((h) lVar.last()).f۱۰۷۸۶i instanceof w)) {
                break;
            }
            n(this, (h) lVar.last());
        }
        h hVar = (h) lVar.m();
        ArrayList arrayList = this.f۱۰۸۷۰B;
        if (hVar != null) {
            arrayList.add(hVar);
        }
        this.f۱۰۸۶۹A++;
        r();
        int i3 = this.f۱۰۸۶۹A - 1;
        this.f۱۰۸۶۹A = i3;
        if (i3 == 0) {
            ArrayList<h> arrayListA0 = Z1.n.A0(arrayList);
            arrayList.clear();
            for (h hVar2 : arrayListA0) {
                Iterator it = this.f۱۰۸۸۸q.iterator();
                if (it.hasNext()) {
                    p۰۳۸l.H.h(it.next());
                    u uVar = hVar2.f۱۰۷۸۶i;
                    hVar2.g();
                    throw null;
                }
                this.C.d(hVar2);
            }
            ArrayList arrayListA1 = Z1.n.A0(lVar);
            V v3 = this.f۱۰۸۷۹h;
            v3.getClass();
            v3.l(null, arrayListA1);
            ArrayList arrayListO = o();
            V v4 = this.f۱۰۸۸۰i;
            v4.getClass();
            v4.l(null, arrayListO);
        }
        return hVar != null;
    }

    public final boolean c(ArrayList arrayList, u uVar, boolean z3, boolean z4) {
        String str;
        p۰۴۵m2.q qVar = new p۰۴۵m2.q();
        Z1.l lVar = new Z1.l();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            F f3 = (F) it.next();
            p۰۴۵m2.q qVar2 = new p۰۴۵m2.q();
            h hVar = (h) this.f۱۰۸۷۸g.last();
            this.f۱۰۸۹۶y = new U(qVar2, qVar, this, z4, lVar);
            f3.e(hVar, z4);
            this.f۱۰۸۹۶y = null;
            if (!qVar2.f۹۳۰۸h) {
                break;
            }
        }
        if (z4) {
            LinkedHashMap linkedHashMap = this.f۱۰۸۸۴m;
            if (!z3) {
                p۰۶۷t2.d dVar = new p۰۶۷t2.d(new p۰۶۷t2.e(p۰۶۷t2.h.n(uVar, C۰۷۹۲b.f۱۰۷۷۳l), new l(this, 0), 1), (byte) 0);
                while (dVar.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((u) dVar.next()).f۱۰۸۴۹n);
                    i iVar = (i) (lVar.isEmpty() ? null : lVar.f۶۸۷۲i[lVar.f۶۸۷۱h]);
                    linkedHashMap.put(numValueOf, iVar != null ? iVar.f۱۰۷۹۷h : null);
                }
            }
            if (!lVar.isEmpty()) {
                i iVar2 = (i) lVar.first();
                p۰۶۷t2.d dVar2 = new p۰۶۷t2.d(new p۰۶۷t2.e(p۰۶۷t2.h.n(d(iVar2.f۱۰۷۹۸i), C۰۷۹۲b.f۱۰۷۷۴m), new l(this, 1), 1), (byte) 0);
                while (true) {
                    boolean zHasNext = dVar2.hasNext();
                    str = iVar2.f۱۰۷۹۷h;
                    if (!zHasNext) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((u) dVar2.next()).f۱۰۸۴۹n), str);
                }
                if (linkedHashMap.values().contains(str)) {
                    this.f۱۰۸۸۵n.put(str, lVar);
                }
            }
        }
        s();
        return qVar.f۹۳۰۸h;
    }

    public final u d(int i3) {
        u uVar;
        w wVar;
        w wVar2 = this.f۱۰۸۷۴c;
        if (wVar2 == null) {
            return null;
        }
        if (wVar2.f۱۰۸۴۹n == i3) {
            return wVar2;
        }
        h hVar = (h) this.f۱۰۸۷۸g.m();
        if (hVar == null || (uVar = hVar.f۱۰۷۸۶i) == null) {
            uVar = this.f۱۰۸۷۴c;
            p۰۴۵m2.j.c(uVar);
        }
        if (uVar.f۱۰۸۴۹n == i3) {
            return uVar;
        }
        if (uVar instanceof w) {
            wVar = (w) uVar;
        } else {
            wVar = uVar.f۱۰۸۴۴i;
            p۰۴۵m2.j.c(wVar);
        }
        return wVar.k(i3, true);
    }

    public final h e(int i3) {
        Object objPrevious;
        Z1.l lVar = this.f۱۰۸۷۸g;
        ListIterator listIterator = lVar.listIterator(lVar.b());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((h) objPrevious).f۱۰۷۸۶i.f۱۰۸۴۹n != i3);
        h hVar = (h) objPrevious;
        if (hVar != null) {
            return hVar;
        }
        StringBuilder sbL = A.k.l(i3, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        h hVar2 = (h) lVar.m();
        sbL.append(hVar2 != null ? hVar2.f۱۰۷۸۶i : null);
        throw new IllegalArgumentException(sbL.toString().toString());
    }

    public final w f() {
        w wVar = this.f۱۰۸۷۴c;
        if (wVar == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
        }
        p۰۴۵m2.j.d(wVar, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return wVar;
    }

    public final EnumC۰۵۰۲o g() {
        return this.f۱۰۸۸۶o == null ? EnumC۰۵۰۲o.f۷۵۰۸j : this.f۱۰۸۸۹r;
    }

    public final void h(h hVar, h hVar2) {
        this.f۱۰۸۸۲k.put(hVar, hVar2);
        LinkedHashMap linkedHashMap = this.f۱۰۸۸۳l;
        if (linkedHashMap.get(hVar2) == null) {
            linkedHashMap.put(hVar2, new AtomicInteger(0));
        }
        Object obj = linkedHashMap.get(hVar2);
        p۰۴۵m2.j.c(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c1  */
    public final void i(u uVar, Bundle bundle, C c3) {
        boolean zL;
        LinkedHashMap linkedHashMap;
        boolean z3;
        boolean z4;
        int i3;
        u uVar2;
        int iNextIndex;
        int iNextIndex2;
        LinkedHashMap linkedHashMap2 = this.f۱۰۸۹۴w;
        Iterator it = linkedHashMap2.values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).f۱۰۸۰۶d = true;
        }
        p۰۴۵m2.q qVar = new p۰۴۵m2.q();
        G g3 = this.f۱۰۸۹۳v;
        Z1.l lVar = this.f۱۰۸۷۸g;
        if (c3 != null) {
            c3.getClass();
            boolean z5 = c3.f۱۰۷۵۷e;
            boolean z6 = c3.f۱۰۷۵۶d;
            int i4 = c3.f۱۰۷۵۵c;
            if (i4 != -1) {
                zL = l(i4, z6, z5);
            } else {
                zL = false;
            }
        } else {
            zL = false;
        }
        Bundle bundleC = uVar.c(bundle);
        if (c3 != null && c3.f۱۰۷۵۴b && this.f۱۰۸۸۴m.containsKey(Integer.valueOf(uVar.f۱۰۸۴۹n))) {
            qVar.f۹۳۰۸h = p(uVar.f۱۰۸۴۹n, bundleC, c3);
            linkedHashMap = linkedHashMap2;
            z3 = zL;
            z4 = false;
        } else {
            if (c3 == null || !c3.f۱۰۷۵۳a) {
                linkedHashMap = linkedHashMap2;
                z3 = zL;
                z4 = false;
            } else {
                h hVar = (h) lVar.m();
                if (uVar instanceof w) {
                    int i5 = w.f۱۰۸۵۴u;
                    i3 = X.d.y((w) uVar).f۱۰۸۴۹n;
                } else {
                    i3 = uVar.f۱۰۸۴۹n;
                }
                if (hVar == null || (uVar2 = hVar.f۱۰۷۸۶i) == null || i3 != uVar2.f۱۰۸۴۹n) {
                    linkedHashMap = linkedHashMap2;
                    z3 = zL;
                    z4 = false;
                } else {
                    Z1.l<h> lVar2 = new Z1.l();
                    ListIterator listIterator = lVar.listIterator(lVar.b());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            if (((h) listIterator.previous()).f۱۰۷۸۶i == uVar) {
                                iNextIndex = listIterator.nextIndex();
                                break;
                            }
                        } else {
                            iNextIndex = -1;
                            break;
                        }
                    }
                    while (Z1.o.R(lVar) >= iNextIndex) {
                        h hVar2 = (h) lVar.s();
                        q(hVar2);
                        h hVar3 = new h(hVar2.f۱۰۷۸۵h, hVar2.f۱۰۷۸۶i, hVar2.f۱۰۷۸۶i.c(bundle), hVar2.f۱۰۷۸۸k, hVar2.f۱۰۷۸۹l, hVar2.f۱۰۷۹۰m, hVar2.f۱۰۷۹۱n);
                        hVar3.f۱۰۷۸۸k = hVar2.f۱۰۷۸۸k;
                        hVar3.h(hVar2.f۱۰۷۹۵r);
                        lVar2.g(hVar3);
                        iNextIndex = iNextIndex;
                        zL = zL;
                        linkedHashMap2 = linkedHashMap2;
                    }
                    linkedHashMap = linkedHashMap2;
                    z3 = zL;
                    for (h hVar4 : lVar2) {
                        w wVar = hVar4.f۱۰۷۸۶i.f۱۰۸۴۴i;
                        if (wVar != null) {
                            h(hVar4, e(wVar.f۱۰۸۴۹n));
                        }
                        lVar.i(hVar4);
                    }
                    for (h hVar5 : lVar2) {
                        F fB = g3.b(hVar5.f۱۰۷۸۶i.f۱۰۸۴۳h);
                        u uVar3 = hVar5.f۱۰۷۸۶i;
                        if (!(uVar3 instanceof u)) {
                            uVar3 = null;
                        }
                        if (uVar3 != null) {
                            D d3 = new D();
                            d3.f۱۰۷۶۳b = true;
                            B b3 = d3.f۱۰۷۶۲a;
                            b3.getClass();
                            b3.getClass();
                            b3.getClass();
                            b3.getClass();
                            b3.getClass();
                            b3.getClass();
                            fB.c(uVar3);
                            k kVarB = fB.b();
                            ReentrantLock reentrantLock = kVarB.f۱۰۸۰۳a;
                            reentrantLock.lock();
                            try {
                                ArrayList arrayListA0 = Z1.n.A0((Collection) kVarB.f۱۰۸۰۷e.f۱۲۴۷۸h.getValue());
                                ListIterator listIterator2 = arrayListA0.listIterator(arrayListA0.size());
                                while (true) {
                                    if (listIterator2.hasPrevious()) {
                                        if (p۰۴۵m2.j.a(((h) listIterator2.previous()).f۱۰۷۹۰m, hVar5.f۱۰۷۹۰m)) {
                                            iNextIndex2 = listIterator2.nextIndex();
                                            break;
                                        }
                                    } else {
                                        iNextIndex2 = -1;
                                        break;
                                    }
                                }
                                arrayListA0.set(iNextIndex2, hVar5);
                                V v3 = kVarB.f۱۰۸۰۴b;
                                v3.getClass();
                                v3.l(null, arrayListA0);
                                reentrantLock.unlock();
                            } catch (Throwable th) {
                                reentrantLock.unlock();
                                throw th;
                            }
                        }
                    }
                    z4 = true;
                }
            }
            if (!z4) {
                h hVarA = V2.d.a(this.f۱۰۸۷۲a, uVar, bundleC, g(), this.f۱۰۸۸۷p);
                F fB2 = g3.b(uVar.f۱۰۸۴۳h);
                List listF = X.d.F(hVarA);
                this.f۱۰۸۹۵x = new C۰۶۱۲a(qVar, this, uVar, bundleC);
                fB2.d(listF, c3);
                this.f۱۰۸۹۵x = null;
            }
        }
        s();
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            ((k) it2.next()).f۱۰۸۰۶d = false;
        }
        if (z3 || qVar.f۹۳۰۸h || z4) {
            b();
        } else {
            r();
        }
    }

    public final void k() {
        Z1.l lVar = this.f۱۰۸۷۸g;
        if (lVar.isEmpty()) {
            return;
        }
        h hVar = (h) lVar.m();
        u uVar = hVar != null ? hVar.f۱۰۷۸۶i : null;
        p۰۴۵m2.j.c(uVar);
        if (l(uVar.f۱۰۸۴۹n, true, false)) {
            b();
        }
    }

    public final boolean l(int i3, boolean z3, boolean z4) {
        u uVar;
        Z1.l lVar = this.f۱۰۸۷۸g;
        if (lVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = Z1.n.s0(lVar).iterator();
        do {
            if (!it.hasNext()) {
                uVar = null;
                break;
            }
            uVar = ((h) it.next()).f۱۰۷۸۶i;
            F fB = this.f۱۰۸۹۳v.b(uVar.f۱۰۸۴۳h);
            if (z3 || uVar.f۱۰۸۴۹n != i3) {
                arrayList.add(fB);
            }
        } while (uVar.f۱۰۸۴۹n != i3);
        if (uVar != null) {
            return c(arrayList, uVar, z3, z4);
        }
        int i4 = u.f۱۰۸۴۲p;
        Log.i("NavController", "Ignoring popBackStack to destination " + Y0.d.B(this.f۱۰۸۷۲a, i3) + " as it was not found on the current back stack");
        return false;
    }

    public final void m(h hVar, boolean z3, Z1.l lVar) {
        o oVar;
        p۰۹۰z2.C c3;
        Set set;
        Z1.l lVar2 = this.f۱۰۸۷۸g;
        h hVar2 = (h) lVar2.last();
        if (!p۰۴۵m2.j.a(hVar2, hVar)) {
            throw new IllegalStateException(("Attempted to pop " + hVar.f۱۰۷۸۶i + ", which is not the top of the back stack (" + hVar2.f۱۰۷۸۶i + ')').toString());
        }
        lVar2.s();
        k kVar = (k) this.f۱۰۸۹۴w.get(this.f۱۰۸۹۳v.b(hVar2.f۱۰۷۸۶i.f۱۰۸۴۳h));
        boolean z4 = true;
        if ((kVar == null || (c3 = kVar.f۱۰۸۰۸f) == null || (set = (Set) c3.f۱۲۴۷۸h.getValue()) == null || !set.contains(hVar2)) && !this.f۱۰۸۸۳l.containsKey(hVar2)) {
            z4 = false;
        }
        EnumC۰۵۰۲o r4 = hVar2.f۱۰۷۹۲o.f۷۵۱۷c;
        EnumC۰۵۰۲o r3 = EnumC۰۵۰۲o.f۷۵۰۸j;
        if (r4.compareTo(r3) >= 0) {
            if (z3) {
                hVar2.h(r3);
                lVar.g(new i(hVar2));
            }
            if (z4) {
                hVar2.h(r3);
            } else {
                hVar2.h(EnumC۰۵۰۲o.f۷۵۰۶h);
                q(hVar2);
            }
        }
        if (z3 || z4 || (oVar = this.f۱۰۸۸۷p) == null) {
            return;
        }
        String str = hVar2.f۱۰۷۹۰m;
        p۰۴۵m2.j.f(str, "backStackEntryId");
        androidx.lifecycle.U u3 = (androidx.lifecycle.U) oVar.f۱۰۸۱۶b.remove(str);
        if (u3 != null) {
            u3.a();
        }
    }

    public final ArrayList o() {
        EnumC۰۵۰۲o r3;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f۱۰۸۹۴w.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            r3 = EnumC۰۵۰۲o.f۷۵۰۹k;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((k) it.next()).f۱۰۸۰۸f.f۱۲۴۷۸h.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                h hVar = (h) obj;
                if (!arrayList.contains(hVar) && hVar.f۱۰۷۹۵r.compareTo(r3) < 0) {
                    arrayList2.add(obj);
                }
            }
            Z1.t.Y(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f۱۰۸۷۸g) {
            h hVar2 = (h) obj2;
            if (!arrayList.contains(hVar2) && hVar2.f۱۰۷۹۵r.compareTo(r3) >= 0) {
                arrayList3.add(obj2);
            }
        }
        Z1.t.Y(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((h) obj3).f۱۰۷۸۶i instanceof w)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean p(int i3, Bundle bundle, C c3) {
        u uVarF;
        h hVar;
        u uVar;
        w wVar;
        u uVarK;
        LinkedHashMap linkedHashMap = this.f۱۰۸۸۴m;
        if (!linkedHashMap.containsKey(Integer.valueOf(i3))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i3));
        Collection collectionValues = linkedHashMap.values();
        p۰۴۵m2.j.f(collectionValues, "<this>");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (Boolean.valueOf(p۰۴۵m2.j.a((String) it.next(), str)).booleanValue()) {
                it.remove();
            }
        }
        Z1.l<i> lVar = (Z1.l) p۰۴۵m2.x.c(this.f۱۰۸۸۵n).remove(str);
        ArrayList arrayList = new ArrayList();
        h hVar2 = (h) this.f۱۰۸۷۸g.m();
        if (hVar2 == null || (uVarF = hVar2.f۱۰۷۸۶i) == null) {
            uVarF = f();
        }
        if (lVar != null) {
            for (i iVar : lVar) {
                int i4 = iVar.f۱۰۷۹۸i;
                if (uVarF.f۱۰۸۴۹n == i4) {
                    uVarK = uVarF;
                } else {
                    if (uVarF instanceof w) {
                        wVar = (w) uVarF;
                    } else {
                        wVar = uVarF.f۱۰۸۴۴i;
                        p۰۴۵m2.j.c(wVar);
                    }
                    uVarK = wVar.k(i4, true);
                }
                Context context = this.f۱۰۸۷۲a;
                if (uVarK == null) {
                    int i5 = u.f۱۰۸۴۲p;
                    throw new IllegalStateException(("Restore State failed: destination " + Y0.d.B(context, iVar.f۱۰۷۹۸i) + " cannot be found from the current destination " + uVarF).toString());
                }
                arrayList.add(iVar.a(context, uVarK, g(), this.f۱۰۸۸۷p));
                uVarF = uVarK;
            }
        }
        ArrayList<List> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((h) obj).f۱۰۷۸۶i instanceof w)) {
                arrayList3.add(obj);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (true) {
            String str2 = null;
            if (!it2.hasNext()) {
                break;
            }
            h hVar3 = (h) it2.next();
            List list = (List) Z1.n.m0(arrayList2);
            if (list != null && (hVar = (h) Z1.n.l0(list)) != null && (uVar = hVar.f۱۰۷۸۶i) != null) {
                str2 = uVar.f۱۰۸۴۳h;
            }
            if (p۰۴۵m2.j.a(str2, hVar3.f۱۰۷۸۶i.f۱۰۸۴۳h)) {
                list.add(hVar3);
            } else {
                arrayList2.add(Z1.o.T(hVar3));
            }
        }
        p۰۴۵m2.q qVar = new p۰۴۵m2.q();
        for (List list2 : arrayList2) {
            F fB = this.f۱۰۸۹۳v.b(((h) Z1.n.e0(list2)).f۱۰۷۸۶i.f۱۰۸۴۳h);
            this.f۱۰۸۹۵x = new Q0.f(qVar, arrayList, new p۰۴۵m2.s(), this, bundle, 1);
            fB.d(list2, c3);
            this.f۱۰۸۹۵x = null;
        }
        return qVar.f۹۳۰۸h;
    }

    public final void q(h hVar) {
        p۰۴۵m2.j.f(hVar, "child");
        h hVar2 = (h) this.f۱۰۸۸۲k.remove(hVar);
        if (hVar2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f۱۰۸۸۳l;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(hVar2);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            k kVar = (k) this.f۱۰۸۹۴w.get(this.f۱۰۸۹۳v.b(hVar2.f۱۰۷۸۶i.f۱۰۸۴۳h));
            if (kVar != null) {
                kVar.b(hVar2);
            }
            linkedHashMap.remove(hVar2);
        }
    }

    public final void r() {
        AtomicInteger atomicInteger;
        p۰۹۰z2.C c3;
        Set set;
        ArrayList<h> arrayListA0 = Z1.n.A0(this.f۱۰۸۷۸g);
        if (arrayListA0.isEmpty()) {
            return;
        }
        u uVar = ((h) Z1.n.l0(arrayListA0)).f۱۰۷۸۶i;
        ArrayList arrayList = new ArrayList();
        if (uVar instanceof InterfaceC۰۷۹۴d) {
            Iterator it = Z1.n.s0(arrayListA0).iterator();
            while (it.hasNext()) {
                u uVar2 = ((h) it.next()).f۱۰۷۸۶i;
                arrayList.add(uVar2);
                if (!(uVar2 instanceof InterfaceC۰۷۹۴d) && !(uVar2 instanceof w)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (h hVar : Z1.n.s0(arrayListA0)) {
            EnumC۰۵۰۲o r6 = hVar.f۱۰۷۹۵r;
            u uVar3 = hVar.f۱۰۷۸۶i;
            EnumC۰۵۰۲o r8 = EnumC۰۵۰۲o.f۷۵۱۰l;
            EnumC۰۵۰۲o r9 = EnumC۰۵۰۲o.f۷۵۰۹k;
            if (uVar != null && uVar3.f۱۰۸۴۹n == uVar.f۱۰۸۴۹n) {
                if (r6 != r8) {
                    k kVar = (k) this.f۱۰۸۹۴w.get(this.f۱۰۸۹۳v.b(uVar3.f۱۰۸۴۳h));
                    if (p۰۴۵m2.j.a((kVar == null || (c3 = kVar.f۱۰۸۰۸f) == null || (set = (Set) c3.f۱۲۴۷۸h.getValue()) == null) ? null : Boolean.valueOf(set.contains(hVar)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.f۱۰۸۸۳l.get(hVar)) != null && atomicInteger.get() == 0)) {
                        map.put(hVar, r9);
                    } else {
                        map.put(hVar, r8);
                    }
                }
                u uVar4 = (u) Z1.n.f0(arrayList);
                if (uVar4 != null && uVar4.f۱۰۸۴۹n == uVar3.f۱۰۸۴۹n) {
                    Z1.t.Z(arrayList);
                }
                uVar = uVar.f۱۰۸۴۴i;
            } else if ((!arrayList.isEmpty()) && uVar3.f۱۰۸۴۹n == ((u) Z1.n.e0(arrayList)).f۱۰۸۴۹n) {
                u uVar5 = (u) Z1.t.Z(arrayList);
                if (r6 == r8) {
                    hVar.h(r9);
                } else if (r6 != r9) {
                    map.put(hVar, r9);
                }
                w wVar = uVar5.f۱۰۸۴۴i;
                if (wVar != null && !arrayList.contains(wVar)) {
                    arrayList.add(wVar);
                }
            } else {
                hVar.h(EnumC۰۵۰۲o.f۷۵۰۸j);
            }
        }
        for (h hVar2 : arrayListA0) {
            EnumC۰۵۰۲o r3 = (EnumC۰۵۰۲o) map.get(hVar2);
            if (r3 != null) {
                hVar2.h(r3);
            } else {
                hVar2.i();
            }
        }
    }

    public final void s() {
        int i3;
        boolean z3 = false;
        if (this.f۱۰۸۹۲u) {
            Z1.l lVar = this.f۱۰۸۷۸g;
            if ((lVar instanceof Collection) && lVar.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it = lVar.iterator();
                i3 = 0;
                while (it.hasNext()) {
                    if ((!(((h) it.next()).f۱۰۷۸۶i instanceof w)) && (i3 = i3 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i3 > 1) {
                z3 = true;
            }
        }
        p۰۰۳b.E e3 = this.f۱۰۸۹۱t;
        e3.f۷۶۹۷a = z3;
        p۰۴۱l2.a aVar = e3.f۷۶۹۹c;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
