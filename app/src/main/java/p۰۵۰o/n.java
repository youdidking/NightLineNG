package p۰۵۰o;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۵۹۴a = C۰۱۸۱d.O(k.f۹۵۹۲a, X.f۲۷۲۶m);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            return j.a((m) ((n) obj).f۹۵۹۴a.getValue(), (m) this.f۹۵۹۴a.getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((m) this.f۹۵۹۴a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((m) this.f۹۵۹۴a.getValue()) + ')';
    }
}
