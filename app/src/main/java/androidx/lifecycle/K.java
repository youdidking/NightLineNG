package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class K implements p۰۸۱x1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۸۱x1.e f۷۴۷۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۷۴۷۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f۷۴۷۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y1.k f۷۴۷۴d;

    public K(p۰۸۱x1.e eVar, V v3) {
        p۰۴۵m2.j.f(eVar, "savedStateRegistry");
        p۰۴۵m2.j.f(v3, "viewModelStoreOwner");
        this.f۷۴۷۱a = eVar;
        this.f۷۴۷۴d = X.k.E(new A.h(17, v3));
    }

    @Override // p۰۸۱x1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f۷۴۷۳c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((L) this.f۷۴۷۴d.getValue()).f۷۴۷۵b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((G) entry.getValue()).f۷۴۶۴e.a();
            if (!p۰۴۵m2.j.a(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f۷۴۷۲b = false;
        return bundle;
    }

    public final void b() {
        if (this.f۷۴۷۲b) {
            return;
        }
        Bundle bundleA = this.f۷۴۷۱a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f۷۴۷۳c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleA != null) {
            bundle.putAll(bundleA);
        }
        this.f۷۴۷۳c = bundle;
        this.f۷۴۷۲b = true;
    }
}
