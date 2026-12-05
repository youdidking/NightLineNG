package J1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: J1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۳۰f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f۴۱۵۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f۴۱۵۱b;

    public C۰۳۳۰f(x xVar, ArrayList arrayList) {
        this.f۴۱۵۰a = xVar;
        this.f۴۱۵۱b = arrayList;
    }

    public final boolean a() {
        List<C۰۳۲۹e> list = this.f۴۱۵۱b;
        if (!list.isEmpty()) {
            if (list.isEmpty()) {
                return true;
            }
            for (C۰۳۲۹e r3 : list) {
                if (!r3.f۴۱۴۸b || r3.f۴۱۴۹c == null) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۳۳۰f)) {
            return false;
        }
        C۰۳۳۰f r5 = (C۰۳۳۰f) obj;
        return this.f۴۱۵۰a == r5.f۴۱۵۰a && p۰۴۵m2.j.a(this.f۴۱۵۱b, r5.f۴۱۵۱b);
    }

    public final int hashCode() {
        return this.f۴۱۵۱b.hashCode() + (this.f۴۱۵۰a.hashCode() * 31);
    }

    public final String toString() {
        return "Status(protocol=" + this.f۴۱۵۰a + ", files=" + this.f۴۱۵۱b + ")";
    }
}
