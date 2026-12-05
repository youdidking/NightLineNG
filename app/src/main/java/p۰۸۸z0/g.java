package p۰۸۸z0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۲۳۵۸a;

    public /* synthetic */ g(int i3) {
        this.f۱۲۳۵۸a = i3;
    }

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f۱۲۳۵۸a == ((g) obj).f۱۲۳۵۸a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۲۳۵۸a);
    }

    public final String toString() {
        int i3 = this.f۱۲۳۵۸a;
        if (a(i3, 0)) {
            return "Button";
        }
        if (a(i3, 1)) {
            return "Checkbox";
        }
        if (a(i3, 2)) {
            return "Switch";
        }
        if (a(i3, 3)) {
            return "RadioButton";
        }
        if (a(i3, 4)) {
            return "Tab";
        }
        if (a(i3, 5)) {
            return "Image";
        }
        return a(i3, 6) ? "DropdownList" : "Unknown";
    }
}
