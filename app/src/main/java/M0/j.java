package M0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f۴۴۹۳b = new j(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f۴۴۹۴c = new j(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f۴۴۹۵d = new j(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۴۹۶a;

    public j(int i3) {
        this.f۴۴۹۶a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return this.f۴۴۹۶a == ((j) obj).f۴۴۹۶a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f۴۴۹۶a;
    }

    public final String toString() {
        StringBuilder sb;
        int i3 = this.f۴۴۹۶a;
        if (i3 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i3 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i3 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            sb = new StringBuilder("TextDecoration.");
            sb.append((String) arrayList.get(0));
        } else {
            sb = new StringBuilder("TextDecoration[");
            sb.append(p۰۳۶k0.c.Y(arrayList, ", ", null, 62));
            sb.append(']');
        }
        return sb.toString();
    }
}
