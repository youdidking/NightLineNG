package p۰۸۱x1;

import android.os.Bundle;
import androidx.lifecycle.C۰۴۹۸k;
import androidx.lifecycle.C۰۵۰۸v;
import java.util.Iterator;
import java.util.Map;
import p۰۲۷i.b;
import p۰۲۷i.c;
import p۰۲۷i.f;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۱۲۱۴۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f۱۲۱۴۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۱۲۱۴۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f۱۲۱۴۸e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f۱۲۱۴۴a = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۲۱۴۹f = true;

    public final Bundle a(String str) {
        j.f(str, "key");
        if (!this.f۱۲۱۴۷d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f۱۲۱۴۶c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f۱۲۱۴۶c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f۱۲۱۴۶c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f۱۲۱۴۶c = null;
        }
        return bundle2;
    }

    public final d b() {
        String str;
        d dVar;
        Iterator it = this.f۱۲۱۴۴a.iterator();
        do {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            j.e(entry, "components");
            str = (String) entry.getKey();
            dVar = (d) entry.getValue();
        } while (!j.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dVar;
    }

    public final void c(C۰۵۰۸v r4) {
        if (!(!this.f۱۲۱۴۵b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        r4.a(new s1.j(1, this));
        this.f۱۲۱۴۵b = true;
    }

    public final void d(String str, d dVar) {
        Object obj;
        j.f(str, "key");
        j.f(dVar, "provider");
        f fVar = this.f۱۲۱۴۴a;
        c cVarB = fVar.b(str);
        if (cVarB != null) {
            obj = cVarB.f۸۴۸۷i;
        } else {
            c cVar = new c(str, dVar);
            fVar.f۸۴۹۶k++;
            c cVar2 = fVar.f۸۴۹۴i;
            if (cVar2 == null) {
                fVar.f۸۴۹۳h = cVar;
            } else {
                cVar2.f۸۴۸۸j = cVar;
                cVar.f۸۴۸۹k = cVar2;
            }
            fVar.f۸۴۹۴i = cVar;
            obj = null;
        }
        if (((d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void e() {
        if (!this.f۱۲۱۴۹f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        a aVar = this.f۱۲۱۴۸e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f۱۲۱۴۸e = aVar;
        try {
            C۰۴۹۸k.class.getDeclaredConstructor(null);
            a aVar2 = this.f۱۲۱۴۸e;
            if (aVar2 != null) {
                aVar2.f۱۲۱۴۱a.add(C۰۴۹۸k.class.getName());
            }
        } catch (NoSuchMethodException e3) {
            throw new IllegalArgumentException("Class " + C۰۴۹۸k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
        }
    }
}
