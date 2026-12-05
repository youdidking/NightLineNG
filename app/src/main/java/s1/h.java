package s1;

import B.T;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.InterfaceC۰۴۹۷j;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.J;
import androidx.lifecycle.M;
import androidx.lifecycle.P;
import androidx.lifecycle.Q;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC۰۵۰۶t, V, InterfaceC۰۴۹۷j, p۰۸۱x1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f۱۰۷۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f۱۰۷۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f۱۰۷۸۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EnumC۰۵۰۲o f۱۰۷۸۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f۱۰۷۸۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f۱۰۷۹۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bundle f۱۰۷۹۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C۰۵۰۸v f۱۰۷۹۲o = new C۰۵۰۸v(this);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final T f۱۰۷۹۳p = new T(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۱۰۷۹۴q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public EnumC۰۵۰۲o f۱۰۷۹۵r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final M f۱۰۷۹۶s;

    public h(Context context, u uVar, Bundle bundle, EnumC۰۵۰۲o r4, o oVar, String str, Bundle bundle2) {
        this.f۱۰۷۸۵h = context;
        this.f۱۰۷۸۶i = uVar;
        this.f۱۰۷۸۷j = bundle;
        this.f۱۰۷۸۸k = r4;
        this.f۱۰۷۸۹l = oVar;
        this.f۱۰۷۹۰m = str;
        this.f۱۰۷۹۱n = bundle2;
        Y1.k kVarE = X.k.E(new C۰۷۹۷g(this, 0));
        X.k.E(new C۰۷۹۷g(this, 1));
        this.f۱۰۷۹۵r = EnumC۰۵۰۲o.f۷۵۰۷i;
        this.f۱۰۷۹۶s = (M) kVarE.getValue();
    }

    @Override // androidx.lifecycle.InterfaceC۰۴۹۷j
    public final p1.c a() {
        p1.c cVar = new p1.c();
        Context context = this.f۱۰۷۸۵h;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        LinkedHashMap linkedHashMap = cVar.f۹۹۹۳a;
        if (application != null) {
            linkedHashMap.put(P.f۷۴۸۵d, application);
        }
        linkedHashMap.put(J.f۷۴۶۸a, this);
        linkedHashMap.put(J.f۷۴۶۹b, this);
        Bundle bundleG = g();
        if (bundleG != null) {
            linkedHashMap.put(J.f۷۴۷۰c, bundleG);
        }
        return cVar;
    }

    @Override // p۰۸۱x1.f
    public final p۰۸۱x1.e c() {
        return (p۰۸۱x1.e) this.f۱۰۷۹۳p.f۲۱۷d;
    }

    @Override // androidx.lifecycle.V
    public final U d() {
        if (!this.f۱۰۷۹۴q) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        }
        if (this.f۱۰۷۹۲o.f۷۵۱۷c == EnumC۰۵۰۲o.f۷۵۰۶h) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        o oVar = this.f۱۰۷۸۹l;
        if (oVar == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
        }
        String str = this.f۱۰۷۹۰m;
        p۰۴۵m2.j.f(str, "backStackEntryId");
        LinkedHashMap linkedHashMap = oVar.f۱۰۸۱۶b;
        U u3 = (U) linkedHashMap.get(str);
        if (u3 != null) {
            return u3;
        }
        U u4 = new U();
        linkedHashMap.put(str, u4);
        return u4;
    }

    @Override // androidx.lifecycle.InterfaceC۰۵۰۶t
    public final C۰۵۰۸v e() {
        return this.f۱۰۷۹۲o;
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!p۰۴۵m2.j.a(this.f۱۰۷۹۰m, hVar.f۱۰۷۹۰m) || !p۰۴۵m2.j.a(this.f۱۰۷۸۶i, hVar.f۱۰۷۸۶i) || !p۰۴۵m2.j.a(this.f۱۰۷۹۲o, hVar.f۱۰۷۹۲o) || !p۰۴۵m2.j.a((p۰۸۱x1.e) this.f۱۰۷۹۳p.f۲۱۷d, (p۰۸۱x1.e) hVar.f۱۰۷۹۳p.f۲۱۷d)) {
            return false;
        }
        Bundle bundle = this.f۱۰۷۸۷j;
        Bundle bundle2 = hVar.f۱۰۷۸۷j;
        if (!p۰۴۵m2.j.a(bundle, bundle2)) {
            if (bundle == null || (setKeySet = bundle.keySet()) == null) {
                return false;
            }
            Set<String> set = setKeySet;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str : set) {
                    if (!p۰۴۵m2.j.a(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // androidx.lifecycle.InterfaceC۰۴۹۷j
    public final Q f() {
        return this.f۱۰۷۹۶s;
    }

    public final Bundle g() {
        Bundle bundle = this.f۱۰۷۸۷j;
        if (bundle == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    public final void h(EnumC۰۵۰۲o r3) {
        p۰۴۵m2.j.f(r3, "maxState");
        this.f۱۰۷۹۵r = r3;
        i();
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.f۱۰۷۸۶i.hashCode() + (this.f۱۰۷۹۰m.hashCode() * 31);
        Bundle bundle = this.f۱۰۷۸۷j;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i3 = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i3 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return ((p۰۸۱x1.e) this.f۱۰۷۹۳p.f۲۱۷d).hashCode() + ((this.f۱۰۷۹۲o.hashCode() + (iHashCode * 31)) * 31);
    }

    public final void i() {
        if (!this.f۱۰۷۹۴q) {
            T t3 = this.f۱۰۷۹۳p;
            t3.f();
            this.f۱۰۷۹۴q = true;
            if (this.f۱۰۷۸۹l != null) {
                J.f(this);
            }
            t3.g(this.f۱۰۷۹۱n);
        }
        this.f۱۰۷۹۲o.g(this.f۱۰۷۸۸k.ordinal() < this.f۱۰۷۹۵r.ordinal() ? this.f۱۰۷۸۸k : this.f۱۰۷۹۵r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(h.class.getSimpleName());
        sb.append("(" + this.f۱۰۷۹۰m + ')');
        sb.append(" destination=");
        sb.append(this.f۱۰۷۸۶i);
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "sb.toString()");
        return string;
    }
}
