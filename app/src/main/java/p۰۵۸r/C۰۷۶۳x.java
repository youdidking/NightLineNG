package p۰۵۸r;

import N0.k;
import T.c;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: r.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۳x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f۱۰۲۷۹a;

    public C۰۷۶۳x(c cVar) {
        this.f۱۰۲۷۹a = cVar;
    }

    public final int a(int i3, k kVar) {
        return this.f۱۰۲۷۹a.a(0, i3, kVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C۰۷۶۳x) && j.a(this.f۱۰۲۷۹a, ((C۰۷۶۳x) obj).f۱۰۲۷۹a);
    }

    public final int hashCode() {
        return this.f۱۰۲۷۹a.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f۱۰۲۷۹a + ')';
    }
}
