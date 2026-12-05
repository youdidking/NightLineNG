package androidx.lifecycle;

import G0.C۰۱۷۲l;
import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2.d f۷۴۶۸a = new V2.d(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2.d f۷۴۶۹b = new V2.d(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2.d f۷۴۷۰c = new V2.d(8);

    public static final void a(O o3, p۰۸۱x1.e eVar, C۰۵۰۸v r4) {
        AutoCloseable autoCloseable;
        p۰۴۵m2.j.f(eVar, "registry");
        p۰۴۵m2.j.f(r4, "lifecycle");
        r1.b bVar = o3.f۷۴۸۳a;
        if (bVar != null) {
            synchronized (bVar.f۱۰۲۹۴a) {
                autoCloseable = (AutoCloseable) bVar.f۱۰۲۹۵b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        H h3 = (H) autoCloseable;
        if (h3 == null || h3.f۷۴۶۷j) {
            return;
        }
        h3.a(r4, eVar);
        m(r4, eVar);
    }

    public static final H b(p۰۸۱x1.e eVar, C۰۵۰۸v r3, String str, Bundle bundle) {
        p۰۴۵m2.j.f(eVar, "registry");
        p۰۴۵m2.j.f(r3, "lifecycle");
        Bundle bundleA = eVar.a(str);
        Class[] clsArr = G.f۷۴۵۹f;
        H h3 = new H(str, c(bundleA, bundle));
        h3.a(r3, eVar);
        m(r3, eVar);
        return h3;
    }

    public static G c(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new G();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                p۰۴۵m2.j.e(str, "key");
                map.put(str, bundle2.get(str));
            }
            return new G(map);
        }
        ClassLoader classLoader = G.class.getClassLoader();
        p۰۴۵m2.j.c(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = parcelableArrayList.get(i3);
            p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i3));
        }
        return new G(linkedHashMap);
    }

    public static final G d(p1.c cVar) {
        V2.d dVar = f۷۴۶۸a;
        LinkedHashMap linkedHashMap = cVar.f۹۹۹۳a;
        p۰۸۱x1.f fVar = (p۰۸۱x1.f) linkedHashMap.get(dVar);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        V v3 = (V) linkedHashMap.get(f۷۴۶۹b);
        if (v3 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f۷۴۷۰c);
        String str = (String) linkedHashMap.get(r1.c.f۱۰۲۹۸a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        p۰۸۱x1.d dVarB = fVar.c().b();
        K k2 = dVarB instanceof K ? (K) dVarB : null;
        if (k2 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = i(v3).f۷۴۷۵b;
        G g3 = (G) linkedHashMap2.get(str);
        if (g3 != null) {
            return g3;
        }
        Class[] clsArr = G.f۷۴۵۹f;
        k2.b();
        Bundle bundle2 = k2.f۷۴۷۳c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = k2.f۷۴۷۳c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = k2.f۷۴۷۳c;
        if (bundle5 != null && bundle5.isEmpty()) {
            k2.f۷۴۷۳c = null;
        }
        G gC = c(bundle3, bundle);
        linkedHashMap2.put(str, gC);
        return gC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(Activity activity, EnumC۰۵۰۱n r3) {
        p۰۴۵m2.j.f(activity, "activity");
        p۰۴۵m2.j.f(r3, "event");
        if (activity instanceof InterfaceC۰۵۰۶t) {
            C۰۵۰۸v r4 = ((InterfaceC۰۵۰۶t) activity).e();
            if (r4 instanceof C۰۵۰۸v) {
                r4.d(r3);
            }
        }
    }

    public static final void f(p۰۸۱x1.f fVar) {
        p۰۴۵m2.j.f(fVar, "<this>");
        EnumC۰۵۰۲o r3 = fVar.e().f۷۵۱۷c;
        if (r3 != EnumC۰۵۰۲o.f۷۵۰۷i && r3 != EnumC۰۵۰۲o.f۷۵۰۸j) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (fVar.c().b() == null) {
            K k2 = new K(fVar.c(), (V) fVar);
            fVar.c().d("androidx.lifecycle.internal.SavedStateHandlesProvider", k2);
            fVar.e().a(new p۰۸۱x1.b(2, k2));
        }
    }

    public static final InterfaceC۰۵۰۶t g(View view) {
        p۰۴۵m2.j.f(view, "<this>");
        return (InterfaceC۰۵۰۶t) p۰۶۷t2.h.m(p۰۶۷t2.h.o(p۰۶۷t2.h.n(view, W.f۷۴۸۹j), W.f۷۴۹۰k));
    }

    public static final V h(View view) {
        p۰۴۵m2.j.f(view, "<this>");
        return (V) p۰۶۷t2.h.m(p۰۶۷t2.h.o(p۰۶۷t2.h.n(view, W.f۷۴۹۱l), W.f۷۴۹۲m));
    }

    public static final L i(V v3) {
        p۰۴۵m2.j.f(v3, "<this>");
        I i3 = new I();
        U uD = v3.d();
        p1.b bVarA = v3 instanceof InterfaceC۰۴۹۷j ? ((InterfaceC۰۴۹۷j) v3).a() : p1.a.f۹۹۹۲b;
        p۰۴۵m2.j.f(bVarA, "defaultCreationExtras");
        return (L) new C۰۱۷۲l(uD, i3, bVarA).o(p۰۴۵m2.v.a(L.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static void j(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            D.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new D());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new E(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static final void k(View view, InterfaceC۰۵۰۶t r3) {
        p۰۴۵m2.j.f(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, r3);
    }

    public static final void l(View view, V v3) {
        p۰۴۵m2.j.f(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, v3);
    }

    public static void m(C۰۵۰۸v r3, p۰۸۱x1.e eVar) {
        EnumC۰۵۰۲o r4 = r3.f۷۵۱۷c;
        if (r4 == EnumC۰۵۰۲o.f۷۵۰۷i || r4.compareTo(EnumC۰۵۰۲o.f۷۵۰۹k) >= 0) {
            eVar.e();
        } else {
            r3.a(new C۰۴۹۴g(r3, eVar));
        }
    }
}
