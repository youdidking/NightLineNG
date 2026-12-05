package O1;

import java.util.List;

/* JADX INFO: renamed from: O1.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۹۷p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H1.z f۵۸۰۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f۵۸۰۳b;

    public C۰۳۹۷p1(H1.z zVar, List list) {
        p۰۴۵m2.j.f(list, "servers");
        this.f۵۸۰۲a = zVar;
        this.f۵۸۰۳b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۳۹۷p1)) {
            return false;
        }
        C۰۳۹۷p1 r5 = (C۰۳۹۷p1) obj;
        return p۰۴۵m2.j.a(this.f۵۸۰۲a, r5.f۵۸۰۲a) && p۰۴۵m2.j.a(this.f۵۸۰۳b, r5.f۵۸۰۳b);
    }

    public final int hashCode() {
        H1.z zVar = this.f۵۸۰۲a;
        return this.f۵۸۰۳b.hashCode() + ((zVar == null ? 0 : zVar.hashCode()) * 31);
    }

    public final String toString() {
        return "ServerGroup(subscription=" + this.f۵۸۰۲a + ", servers=" + this.f۵۸۰۳b + ")";
    }
}
