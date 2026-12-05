package Y1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۶۷۶۴h;

    public static final Throwable a(Object obj) {
        if (obj instanceof i) {
            return ((i) obj).f۶۷۶۳h;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return p۰۴۵m2.j.a(this.f۶۷۶۴h, ((j) obj).f۶۷۶۴h);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f۶۷۶۴h;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f۶۷۶۴h;
        if (obj instanceof i) {
            return obj.toString();
        }
        return "Success(" + obj + ')';
    }
}
