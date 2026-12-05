package s1;

import android.os.Bundle;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.H;
import androidx.lifecycle.J;
import androidx.lifecycle.O;
import androidx.lifecycle.Q;
import androidx.lifecycle.T;

/* JADX INFO: renamed from: s1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۹۵e extends T implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p۰۸۱x1.e f۱۰۷۷۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C۰۵۰۸v f۱۰۷۸۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f۱۰۷۸۱c;

    @Override // androidx.lifecycle.Q
    public final O a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (this.f۱۰۷۸۰b == null) {
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        p۰۸۱x1.e eVar = this.f۱۰۷۷۹a;
        p۰۴۵m2.j.c(eVar);
        C۰۵۰۸v r3 = this.f۱۰۷۸۰b;
        p۰۴۵m2.j.c(r3);
        H hB = J.b(eVar, r3, canonicalName, this.f۱۰۷۸۱c);
        C۰۷۹۶f r4 = new C۰۷۹۶f(hB.f۷۴۶۶i);
        r4.a(hB);
        return r4;
    }

    @Override // androidx.lifecycle.Q
    public final O b(Class cls, p1.c cVar) {
        String str = (String) cVar.f۹۹۹۳a.get(r1.c.f۱۰۲۹۸a);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        p۰۸۱x1.e eVar = this.f۱۰۷۷۹a;
        if (eVar == null) {
            return new C۰۷۹۶f(J.d(cVar));
        }
        p۰۴۵m2.j.c(eVar);
        C۰۵۰۸v r4 = this.f۱۰۷۸۰b;
        p۰۴۵m2.j.c(r4);
        H hB = J.b(eVar, r4, str, this.f۱۰۷۸۱c);
        C۰۷۹۶f r5 = new C۰۷۹۶f(hB.f۷۴۶۶i);
        r5.a(hB);
        return r5;
    }

    @Override // androidx.lifecycle.T
    public final void d(O o3) {
        p۰۸۱x1.e eVar = this.f۱۰۷۷۹a;
        if (eVar != null) {
            C۰۵۰۸v r3 = this.f۱۰۷۸۰b;
            p۰۴۵m2.j.c(r3);
            J.a(o3, eVar, r3);
        }
    }
}
