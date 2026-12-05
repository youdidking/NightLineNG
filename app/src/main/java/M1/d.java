package M1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۵۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f۴۵۱۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۴۵۱۵c;

    public d(String str, List list, long j3) {
        p۰۴۵m2.j.f(str, "serverId");
        this.f۴۵۱۳a = str;
        this.f۴۵۱۴b = list;
        this.f۴۵۱۵c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return p۰۴۵m2.j.a(this.f۴۵۱۳a, dVar.f۴۵۱۳a) && p۰۴۵m2.j.a(this.f۴۵۱۴b, dVar.f۴۵۱۴b) && this.f۴۵۱۵c == dVar.f۴۵۱۵c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۴۵۱۵c) + ((this.f۴۵۱۴b.hashCode() + (this.f۴۵۱۳a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AutoStartContext(serverId=" + this.f۴۵۱۳a + ", triedEngines=" + this.f۴۵۱۴b + ", lastAttemptAtMs=" + this.f۴۵۱۵c + ")";
    }
}
