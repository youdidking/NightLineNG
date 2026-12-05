package H0;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۹۹۶a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public static String b(int i3) {
        if (a(i3, 0)) {
            return "Unspecified";
        }
        if (a(i3, 1)) {
            return "Text";
        }
        if (a(i3, 2)) {
            return "Ascii";
        }
        if (a(i3, 3)) {
            return "Number";
        }
        if (a(i3, 4)) {
            return "Phone";
        }
        if (a(i3, 5)) {
            return "Uri";
        }
        if (a(i3, 6)) {
            return "Email";
        }
        if (a(i3, 7)) {
            return "Password";
        }
        if (a(i3, 8)) {
            return "NumberPassword";
        }
        return a(i3, 9) ? "Decimal" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f۲۹۹۶a == ((o) obj).f۲۹۹۶a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۲۹۹۶a);
    }

    public final String toString() {
        return b(this.f۲۹۹۶a);
    }
}
