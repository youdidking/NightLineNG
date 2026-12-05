package p۰۵۱o0;

import A.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۹۶۰۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۹۶۰۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۹۶۰۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۹۶۰۸d;

    public b(float f3, float f4, int i3, long j3) {
        this.f۹۶۰۵a = f3;
        this.f۹۶۰۶b = f4;
        this.f۹۶۰۷c = j3;
        this.f۹۶۰۸d = i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.f۹۶۰۵a == this.f۹۶۰۵a && bVar.f۹۶۰۶b == this.f۹۶۰۶b && bVar.f۹۶۰۷c == this.f۹۶۰۷c && bVar.f۹۶۰۸d == this.f۹۶۰۸d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۹۶۰۸d) + H.b(H.a(this.f۹۶۰۶b, Float.hashCode(this.f۹۶۰۵a) * 31, 31), 31, this.f۹۶۰۷c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb.append(this.f۹۶۰۵a);
        sb.append(",horizontalScrollPixels=");
        sb.append(this.f۹۶۰۶b);
        sb.append(",uptimeMillis=");
        sb.append(this.f۹۶۰۷c);
        sb.append(",deviceId=");
        return k.j(sb, this.f۹۶۰۸d, ')');
    }
}
