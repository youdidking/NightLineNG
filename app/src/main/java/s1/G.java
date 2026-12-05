package s1;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f۱۰۷۶۹b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f۱۰۷۷۰a = new LinkedHashMap();

    public final void a(F f3) {
        p۰۴۵m2.j.f(f3, "navigator");
        String strF = Y0.d.F(f3.getClass());
        if (strF.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        LinkedHashMap linkedHashMap = this.f۱۰۷۷۰a;
        F f4 = (F) linkedHashMap.get(strF);
        if (p۰۴۵m2.j.a(f4, f3)) {
            return;
        }
        boolean z3 = false;
        if (f4 != null && f4.f۱۰۷۶۸b) {
            z3 = true;
        }
        if (!(!z3)) {
            throw new IllegalStateException(("Navigator " + f3 + " is replacing an already attached " + f4).toString());
        }
        if (!f3.f۱۰۷۶۸b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + f3 + " is already attached to another NavController").toString());
    }

    public final F b(String str) {
        p۰۴۵m2.j.f(str, "name");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        F f3 = (F) this.f۱۰۷۷۰a.get(str);
        if (f3 != null) {
            return f3;
        }
        throw new IllegalStateException(A.k.g("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
