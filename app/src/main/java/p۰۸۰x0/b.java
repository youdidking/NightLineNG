package p۰۸۰x0;

import A.k;
import android.content.res.Resources;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources.Theme f۱۲۱۳۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۲۱۳۸b;

    public b(Resources.Theme theme, int i3) {
        this.f۱۲۱۳۷a = theme;
        this.f۱۲۱۳۸b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.a(this.f۱۲۱۳۷a, bVar.f۱۲۱۳۷a) && this.f۱۲۱۳۸b == bVar.f۱۲۱۳۸b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۲۱۳۸b) + (this.f۱۲۱۳۷a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.f۱۲۱۳۷a);
        sb.append(", id=");
        return k.j(sb, this.f۱۲۱۳۸b, ')');
    }
}
