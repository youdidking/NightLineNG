package p۰۳۸l;

import p۰۴۲m.InterfaceC۰۶۳۶z;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۸۷۵۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC۰۶۳۶z f۸۷۵۷b;

    public G(float f3, InterfaceC۰۶۳۶z r3) {
        this.f۸۷۵۶a = f3;
        this.f۸۷۵۷b = r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g3 = (G) obj;
        return Float.compare(this.f۸۷۵۶a, g3.f۸۷۵۶a) == 0 && j.a(this.f۸۷۵۷b, g3.f۸۷۵۷b);
    }

    public final int hashCode() {
        return this.f۸۷۵۷b.hashCode() + (Float.hashCode(this.f۸۷۵۶a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.f۸۷۵۶a + ", animationSpec=" + this.f۸۷۵۷b + ')';
    }
}
