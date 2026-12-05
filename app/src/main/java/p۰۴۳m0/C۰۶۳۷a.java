package p۰۴۳m0;

import A.k;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: m0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۳۷a implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۹۲۱۴b;

    public C۰۶۳۷a(int i3) {
        this.f۹۲۱۴b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C۰۶۳۷a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.d(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f۹۲۱۴b == ((C۰۶۳۷a) obj).f۹۲۱۴b;
    }

    public final int hashCode() {
        return this.f۹۲۱۴b;
    }

    public final String toString() {
        return k.j(new StringBuilder("AndroidPointerIcon(type="), this.f۹۲۱۴b, ')');
    }
}
