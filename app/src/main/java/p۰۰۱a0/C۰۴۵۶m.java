package p۰۰۱a0;

import android.graphics.ColorFilter;
import p۰۳۸l.H;

/* JADX INFO: renamed from: a0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۵۶m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorFilter f۶۹۶۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۶۹۶۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۶۹۶۹c;

    public C۰۴۵۶m(long j3, int i3, ColorFilter colorFilter) {
        this.f۶۹۶۷a = colorFilter;
        this.f۶۹۶۸b = j3;
        this.f۶۹۶۹c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۴۵۶m)) {
            return false;
        }
        C۰۴۵۶m r8 = (C۰۴۵۶m) obj;
        return u.c(this.f۶۹۶۸b, r8.f۶۹۶۸b) && K.o(this.f۶۹۶۹c, r8.f۶۹۶۹c);
    }

    public final int hashCode() {
        int i3 = u.f۶۹۸۳h;
        return Integer.hashCode(this.f۶۹۶۹c) + (Long.hashCode(this.f۶۹۶۸b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        H.f(this.f۶۹۶۸b, sb, ", blendMode=");
        int i3 = this.f۶۹۶۹c;
        if (K.o(i3, 0)) {
            str = "Clear";
        } else if (K.o(i3, 1)) {
            str = "Src";
        } else if (K.o(i3, 2)) {
            str = "Dst";
        } else if (K.o(i3, 3)) {
            str = "SrcOver";
        } else if (K.o(i3, 4)) {
            str = "DstOver";
        } else if (K.o(i3, 5)) {
            str = "SrcIn";
        } else if (K.o(i3, 6)) {
            str = "DstIn";
        } else if (K.o(i3, 7)) {
            str = "SrcOut";
        } else if (K.o(i3, 8)) {
            str = "DstOut";
        } else if (K.o(i3, 9)) {
            str = "SrcAtop";
        } else if (K.o(i3, 10)) {
            str = "DstAtop";
        } else if (K.o(i3, 11)) {
            str = "Xor";
        } else if (K.o(i3, 12)) {
            str = "Plus";
        } else if (K.o(i3, 13)) {
            str = "Modulate";
        } else if (K.o(i3, 14)) {
            str = "Screen";
        } else if (K.o(i3, 15)) {
            str = "Overlay";
        } else if (K.o(i3, 16)) {
            str = "Darken";
        } else if (K.o(i3, 17)) {
            str = "Lighten";
        } else if (K.o(i3, 18)) {
            str = "ColorDodge";
        } else if (K.o(i3, 19)) {
            str = "ColorBurn";
        } else if (K.o(i3, 20)) {
            str = "HardLight";
        } else if (K.o(i3, 21)) {
            str = "Softlight";
        } else if (K.o(i3, 22)) {
            str = "Difference";
        } else if (K.o(i3, 23)) {
            str = "Exclusion";
        } else if (K.o(i3, 24)) {
            str = "Multiply";
        } else if (K.o(i3, 25)) {
            str = "Hue";
        } else if (K.o(i3, 26)) {
            str = "Saturation";
        } else if (K.o(i3, 27)) {
            str = "Color";
        } else {
            str = K.o(i3, 28) ? "Luminosity" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
