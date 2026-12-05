package B0;

/* JADX INFO: renamed from: B0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۳۷i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۷۶a;

    public static String a(int i3) {
        if (i3 == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i3 == 1) {
            return "EmojiSupportMatch.None";
        }
        if (i3 == 2) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i3 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C۰۰۳۷i) {
            return this.f۴۷۶a == ((C۰۰۳۷i) obj).f۴۷۶a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۷۶a);
    }

    public final String toString() {
        return a(this.f۴۷۶a);
    }
}
