package p۰۰۷c0;

import p۰۰۱a0.K;
import p۰۳۸l.H;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۷۸۸۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۸۸۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۷۸۸۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۷۸۹۰d;

    public h(float f3, float f4, int i3, int i4, int i5) {
        f4 = (i5 & 2) != 0 ? 4.0f : f4;
        i3 = (i5 & 4) != 0 ? 0 : i3;
        i4 = (i5 & 8) != 0 ? 0 : i4;
        this.f۷۸۸۷a = f3;
        this.f۷۸۸۸b = f4;
        this.f۷۸۸۹c = i3;
        this.f۷۸۹۰d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f۷۸۸۷a != hVar.f۷۸۸۷a || this.f۷۸۸۸b != hVar.f۷۸۸۸b || !K.r(this.f۷۸۸۹c, hVar.f۷۸۸۹c) || !K.s(this.f۷۸۹۰d, hVar.f۷۸۹۰d)) {
            return false;
        }
        hVar.getClass();
        return j.a(null, null);
    }

    public final int hashCode() {
        return AbstractC۰۶۲۱j.a(this.f۷۸۹۰d, AbstractC۰۶۲۱j.a(this.f۷۸۸۹c, H.a(this.f۷۸۸۸b, Float.hashCode(this.f۷۸۸۷a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f۷۸۸۷a);
        sb.append(", miter=");
        sb.append(this.f۷۸۸۸b);
        sb.append(", cap=");
        int i3 = this.f۷۸۸۹c;
        String str2 = "Unknown";
        if (K.r(i3, 0)) {
            str = "Butt";
        } else if (K.r(i3, 1)) {
            str = "Round";
        } else {
            str = K.r(i3, 2) ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i4 = this.f۷۸۹۰d;
        if (K.s(i4, 0)) {
            str2 = "Miter";
        } else if (K.s(i4, 1)) {
            str2 = "Round";
        } else if (K.s(i4, 2)) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
