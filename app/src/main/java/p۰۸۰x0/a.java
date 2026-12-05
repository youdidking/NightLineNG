package p۰۸۰x0;

import A.k;
import p۰۲۱g0.C۰۵۵۶f;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۵۵۶f f۱۲۱۳۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۲۱۳۶b;

    public a(C۰۵۵۶f r3, int i3) {
        this.f۱۲۱۳۵a = r3;
        this.f۱۲۱۳۶b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.f۱۲۱۳۵a, aVar.f۱۲۱۳۵a) && this.f۱۲۱۳۶b == aVar.f۱۲۱۳۶b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۲۱۳۶b) + (this.f۱۲۱۳۵a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.f۱۲۱۳۵a);
        sb.append(", configFlags=");
        return k.j(sb, this.f۱۲۱۳۶b, ')');
    }
}
