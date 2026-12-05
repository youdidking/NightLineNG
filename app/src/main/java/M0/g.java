package M0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f۴۴۸۶c = new g(f.f۴۴۸۴b, 17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۴۴۸۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۴۸۸b;

    public g(float f3, int i3) {
        this.f۴۴۸۷a = f3;
        this.f۴۴۸۸b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        float f3 = gVar.f۴۴۸۷a;
        float f4 = f.f۴۴۸۳a;
        return Float.compare(this.f۴۴۸۷a, f3) == 0 && this.f۴۴۸۸b == gVar.f۴۴۸۸b;
    }

    public final int hashCode() {
        float f3 = f.f۴۴۸۳a;
        return Integer.hashCode(this.f۴۴۸۸b) + (Float.hashCode(this.f۴۴۸۷a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f3 = this.f۴۴۸۷a;
        if (f3 == 0.0f) {
            float f4 = f.f۴۴۸۳a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f3 == f.f۴۴۸۳a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f3 == f.f۴۴۸۴b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f3 == f.f۴۴۸۵c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f3 + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i3 = this.f۴۴۸۸b;
        if (i3 == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i3 == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i3 == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i3 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
