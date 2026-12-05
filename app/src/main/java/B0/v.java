package B0;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f۵۲۳c = new v(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۵۲۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۵۲۵b;

    public v() {
        this.f۵۲۴a = false;
        this.f۵۲۵b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f۵۲۴a == vVar.f۵۲۴a && this.f۵۲۵b == vVar.f۵۲۵b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۵۲۵b) + (Boolean.hashCode(this.f۵۲۴a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f۵۲۴a + ", emojiSupportMatch=" + ((Object) C۰۰۳۷i.a(this.f۵۲۵b)) + ')';
    }

    public v(int i3, boolean z3) {
        this.f۵۲۴a = z3;
        this.f۵۲۵b = i3;
    }
}
