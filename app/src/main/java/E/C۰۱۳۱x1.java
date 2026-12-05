package E;

/* JADX INFO: renamed from: E.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۳۱x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۷۵w.d f۱۷۸۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۷۵w.d f۱۷۹۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p۰۷۵w.d f۱۷۹۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p۰۷۵w.d f۱۷۹۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۷۵w.d f۱۷۹۳e;

    public C۰۱۳۱x1() {
        p۰۷۵w.d dVar = AbstractC۰۱۲۸w1.f۱۷۸۱a;
        p۰۷۵w.d dVar2 = AbstractC۰۱۲۸w1.f۱۷۸۲b;
        p۰۷۵w.d dVar3 = AbstractC۰۱۲۸w1.f۱۷۸۳c;
        p۰۷۵w.d dVar4 = AbstractC۰۱۲۸w1.f۱۷۸۴d;
        p۰۷۵w.d dVar5 = AbstractC۰۱۲۸w1.f۱۷۸۵e;
        this.f۱۷۸۹a = dVar;
        this.f۱۷۹۰b = dVar2;
        this.f۱۷۹۱c = dVar3;
        this.f۱۷۹۲d = dVar4;
        this.f۱۷۹۳e = dVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۱۳۱x1)) {
            return false;
        }
        C۰۱۳۱x1 r5 = (C۰۱۳۱x1) obj;
        return p۰۴۵m2.j.a(this.f۱۷۸۹a, r5.f۱۷۸۹a) && p۰۴۵m2.j.a(this.f۱۷۹۰b, r5.f۱۷۹۰b) && p۰۴۵m2.j.a(this.f۱۷۹۱c, r5.f۱۷۹۱c) && p۰۴۵m2.j.a(this.f۱۷۹۲d, r5.f۱۷۹۲d) && p۰۴۵m2.j.a(this.f۱۷۹۳e, r5.f۱۷۹۳e);
    }

    public final int hashCode() {
        return this.f۱۷۹۳e.hashCode() + ((this.f۱۷۹۲d.hashCode() + ((this.f۱۷۹۱c.hashCode() + ((this.f۱۷۹۰b.hashCode() + (this.f۱۷۸۹a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f۱۷۸۹a + ", small=" + this.f۱۷۹۰b + ", medium=" + this.f۱۷۹۱c + ", large=" + this.f۱۷۹۲d + ", extraLarge=" + this.f۱۷۹۳e + ')';
    }
}
