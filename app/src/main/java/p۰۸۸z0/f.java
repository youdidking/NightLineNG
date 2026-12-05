package p۰۸۸z0;

import A.k;
import p۰۴۵m2.j;
import p۰۶۰r2.a;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f۱۲۳۵۵c = new f(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f۱۲۳۵۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۲۳۵۷b = 0;

    public f(a aVar) {
        this.f۱۲۳۵۶a = aVar;
        if (!(!Float.isNaN(0.0f))) {
            throw new IllegalArgumentException("current must not be NaN".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        fVar.getClass();
        return j.a(this.f۱۲۳۵۶a, fVar.f۱۲۳۵۶a) && this.f۱۲۳۵۷b == fVar.f۱۲۳۵۷b;
    }

    public final int hashCode() {
        return ((this.f۱۲۳۵۶a.hashCode() + (Float.hashCode(0.0f) * 31)) * 31) + this.f۱۲۳۵۷b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=0.0, range=");
        sb.append(this.f۱۲۳۵۶a);
        sb.append(", steps=");
        return k.j(sb, this.f۱۲۳۵۷b, ')');
    }
}
