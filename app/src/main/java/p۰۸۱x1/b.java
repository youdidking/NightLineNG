package p۰۸۱x1;

import A.k;
import android.os.Bundle;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۴۹۶i;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.J;
import androidx.lifecycle.K;
import androidx.lifecycle.O;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.r;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p۰۰۳b.C۰۵۲۲h;
import p۰۰۳b.l;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۱۴۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۱۲۱۴۳i;

    public /* synthetic */ b(int i3, Object obj) {
        this.f۱۲۱۴۲h = i3;
        this.f۱۲۱۴۳i = obj;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r7, EnumC۰۵۰۱n r8) {
        switch (this.f۱۲۱۴۲h) {
            case 0:
                if (r8 != EnumC۰۵۰۱n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                r7.e().f(this);
                f fVar = (f) this.f۱۲۱۴۳i;
                Bundle bundleA = fVar.c().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(c.class);
                        j.e(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                j.e(objNewInstance, "{\n                constr…wInstance()\n            }");
                                if (!(fVar instanceof V)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                                }
                                U uD = ((V) fVar).d();
                                e eVarC = fVar.c();
                                LinkedHashMap linkedHashMap = uD.f۷۴۸۸a;
                                for (String str2 : new HashSet(linkedHashMap.keySet())) {
                                    j.f(str2, "key");
                                    O o3 = (O) linkedHashMap.get(str2);
                                    j.c(o3);
                                    J.a(o3, eVarC, fVar.e());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    eVarC.e();
                                }
                            } catch (Exception e3) {
                                throw new RuntimeException("Failed to instantiate " + str, e3);
                            }
                        } catch (NoSuchMethodException e4) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e4);
                        }
                    } catch (ClassNotFoundException e5) {
                        throw new RuntimeException(k.g("Class ", str, " wasn't found"), e5);
                    }
                }
                return;
            case 1:
                new HashMap();
                InterfaceC۰۴۹۶i[] r9 = (InterfaceC۰۴۹۶i[]) this.f۱۲۱۴۳i;
                if (r9.length > 0) {
                    InterfaceC۰۴۹۶i r10 = r9[0];
                    throw null;
                }
                if (r9.length <= 0) {
                    return;
                }
                InterfaceC۰۴۹۶i r11 = r9[0];
                throw null;
            case 2:
                if (r8 != EnumC۰۵۰۱n.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + r8).toString());
                }
                r7.e().f(this);
                ((K) this.f۱۲۱۴۳i).b();
                return;
            default:
                l lVar = (l) this.f۱۲۱۴۳i;
                if (lVar.f۷۶۷۴l == null) {
                    C۰۵۲۲h r12 = (C۰۵۲۲h) lVar.getLastNonConfigurationInstance();
                    if (r12 != null) {
                        lVar.f۷۶۷۴l = r12.f۷۶۵۵a;
                    }
                    if (lVar.f۷۶۷۴l == null) {
                        lVar.f۷۶۷۴l = new U();
                    }
                }
                lVar.f۶۴۹۲h.f(this);
                return;
        }
    }

    public b(f fVar) {
        this.f۱۲۱۴۲h = 0;
        j.f(fVar, "owner");
        this.f۱۲۱۴۳i = fVar;
    }
}
