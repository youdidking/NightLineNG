package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class M extends T implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f۷۴۷۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f۷۴۷۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f۷۴۷۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۵۰۸v f۷۴۷۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۸۱x1.e f۷۴۸۰e;

    public M(Application application, p۰۸۱x1.f fVar, Bundle bundle) {
        P p3;
        p۰۴۵m2.j.f(fVar, "owner");
        this.f۷۴۸۰e = fVar.c();
        this.f۷۴۷۹d = fVar.e();
        this.f۷۴۷۸c = bundle;
        this.f۷۴۷۶a = application;
        if (application != null) {
            if (P.f۷۴۸۴c == null) {
                P.f۷۴۸۴c = new P(application);
            }
            p3 = P.f۷۴۸۴c;
            p۰۴۵m2.j.c(p3);
        } else {
            p3 = new P(null);
        }
        this.f۷۴۷۷b = p3;
    }

    @Override // androidx.lifecycle.Q
    public final O a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.Q
    public final O b(Class cls, p1.c cVar) {
        r1.c cVar2 = r1.c.f۱۰۲۹۸a;
        LinkedHashMap linkedHashMap = cVar.f۹۹۹۳a;
        String str = (String) linkedHashMap.get(cVar2);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(J.f۷۴۶۸a) == null || linkedHashMap.get(J.f۷۴۶۹b) == null) {
            if (this.f۷۴۷۹d != null) {
                return e(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(P.f۷۴۸۵d);
        boolean zIsAssignableFrom = AbstractC۰۴۸۸a.class.isAssignableFrom(cls);
        Constructor constructorA = N.a(cls, (!zIsAssignableFrom || application == null) ? N.f۷۴۸۲b : N.f۷۴۸۱a);
        if (constructorA == null) {
            return this.f۷۴۷۷b.b(cls, cVar);
        }
        return (!zIsAssignableFrom || application == null) ? N.b(cls, constructorA, J.d(cVar)) : N.b(cls, constructorA, application, J.d(cVar));
    }

    @Override // androidx.lifecycle.T
    public final void d(O o3) {
        C۰۵۰۸v r3 = this.f۷۴۷۹d;
        if (r3 != null) {
            p۰۸۱x1.e eVar = this.f۷۴۸۰e;
            p۰۴۵m2.j.c(eVar);
            J.a(o3, eVar, r3);
        }
    }

    public final O e(Class cls, String str) {
        C۰۵۰۸v r3 = this.f۷۴۷۹d;
        if (r3 == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC۰۴۸۸a.class.isAssignableFrom(cls);
        Application application = this.f۷۴۷۶a;
        Constructor constructorA = N.a(cls, (!zIsAssignableFrom || application == null) ? N.f۷۴۸۲b : N.f۷۴۸۱a);
        if (constructorA == null) {
            if (application != null) {
                return this.f۷۴۷۷b.a(cls);
            }
            if (S.f۷۴۸۷a == null) {
                S.f۷۴۸۷a = new S();
            }
            S s3 = S.f۷۴۸۷a;
            p۰۴۵m2.j.c(s3);
            return s3.a(cls);
        }
        p۰۸۱x1.e eVar = this.f۷۴۸۰e;
        p۰۴۵m2.j.c(eVar);
        H hB = J.b(eVar, r3, str, this.f۷۴۷۸c);
        G g3 = hB.f۷۴۶۶i;
        O oB = (!zIsAssignableFrom || application == null) ? N.b(cls, constructorA, g3) : N.b(cls, constructorA, application, g3);
        oB.a(hB);
        return oB;
    }
}
