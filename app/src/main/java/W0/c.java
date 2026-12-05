package W0;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f۶۶۲۳e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۶۶۲۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۶۶۲۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۶۶۲۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۶۶۲۷d;

    public c(int i3, int i4, int i5, int i6) {
        this.f۶۶۲۴a = i3;
        this.f۶۶۲۵b = i4;
        this.f۶۶۲۶c = i5;
        this.f۶۶۲۷d = i6;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f۶۶۲۴a, cVar2.f۶۶۲۴a), Math.max(cVar.f۶۶۲۵b, cVar2.f۶۶۲۵b), Math.max(cVar.f۶۶۲۶c, cVar2.f۶۶۲۶c), Math.max(cVar.f۶۶۲۷d, cVar2.f۶۶۲۷d));
    }

    public static c b(int i3, int i4, int i5, int i6) {
        return (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) ? f۶۶۲۳e : new c(i3, i4, i5, i6);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return b.a(this.f۶۶۲۴a, this.f۶۶۲۵b, this.f۶۶۲۶c, this.f۶۶۲۷d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f۶۶۲۷d == cVar.f۶۶۲۷d && this.f۶۶۲۴a == cVar.f۶۶۲۴a && this.f۶۶۲۶c == cVar.f۶۶۲۶c && this.f۶۶۲۵b == cVar.f۶۶۲۵b;
    }

    public final int hashCode() {
        return (((((this.f۶۶۲۴a * 31) + this.f۶۶۲۵b) * 31) + this.f۶۶۲۶c) * 31) + this.f۶۶۲۷d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f۶۶۲۴a);
        sb.append(", top=");
        sb.append(this.f۶۶۲۵b);
        sb.append(", right=");
        sb.append(this.f۶۶۲۶c);
        sb.append(", bottom=");
        return A.k.j(sb, this.f۶۶۲۷d, '}');
    }
}
