package p۰۷۷w1;

import java.util.ArrayList;
import java.util.List;
import p۰۴۵m2.j;
import p۰۷۱u2.n;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۱۱۶۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۱۱۶۶۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f۱۱۶۶۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f۱۱۶۶۶d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public d(String str, boolean z3, List list, List list2) {
        this.f۱۱۶۶۳a = str;
        this.f۱۱۶۶۴b = z3;
        this.f۱۱۶۶۵c = list;
        this.f۱۱۶۶۶d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                list2.add("ASC");
            }
        }
        this.f۱۱۶۶۶d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f۱۱۶۶۴b != dVar.f۱۱۶۶۴b || !j.a(this.f۱۱۶۶۵c, dVar.f۱۱۶۶۵c) || !j.a(this.f۱۱۶۶۶d, dVar.f۱۱۶۶۶d)) {
            return false;
        }
        String str = this.f۱۱۶۶۳a;
        boolean zU = n.u(str, "index_", false);
        String str2 = dVar.f۱۱۶۶۳a;
        return zU ? n.u(str2, "index_", false) : str.equals(str2);
    }

    public final int hashCode() {
        String str = this.f۱۱۶۶۳a;
        return this.f۱۱۶۶۶d.hashCode() + ((this.f۱۱۶۶۵c.hashCode() + ((((n.u(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f۱۱۶۶۴b ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "Index{name='" + this.f۱۱۶۶۳a + "', unique=" + this.f۱۱۶۶۴b + ", columns=" + this.f۱۱۶۶۵c + ", orders=" + this.f۱۱۶۶۶d + "'}";
    }
}
