package p۰۴۶n;

import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.J;
import p۰۰۱a0.r;
import p۰۰۷c0.b;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: n.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۵۵p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C۰۴۵۰g f۹۴۷۱a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f۹۴۷۲b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f۹۴۷۳c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J f۹۴۷۴d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۶۵۵p)) {
            return false;
        }
        C۰۶۵۵p r5 = (C۰۶۵۵p) obj;
        return j.a(this.f۹۴۷۱a, r5.f۹۴۷۱a) && j.a(this.f۹۴۷۲b, r5.f۹۴۷۲b) && j.a(this.f۹۴۷۳c, r5.f۹۴۷۳c) && j.a(this.f۹۴۷۴d, r5.f۹۴۷۴d);
    }

    public final int hashCode() {
        C۰۴۵۰g r3 = this.f۹۴۷۱a;
        int iHashCode = (r3 == null ? 0 : r3.hashCode()) * 31;
        r rVar = this.f۹۴۷۲b;
        int iHashCode2 = (iHashCode + (rVar == null ? 0 : rVar.hashCode())) * 31;
        b bVar = this.f۹۴۷۳c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        J j3 = this.f۹۴۷۴d;
        return iHashCode3 + (j3 != null ? j3.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f۹۴۷۱a + ", canvas=" + this.f۹۴۷۲b + ", canvasDrawScope=" + this.f۹۴۷۳c + ", borderPath=" + this.f۹۴۷۴d + ')';
    }
}
