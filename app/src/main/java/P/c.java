package P;

import p۰۴۵m2.j;
import p۰۶۷t2.i;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۶۱۱۸a;

    public c(int i3) {
        this.f۶۱۱۸a = i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.f۶۱۱۸a);
        sb.append(")@");
        int iHashCode = hashCode();
        i.b(16);
        String string = Integer.toString(iHashCode, 16);
        j.e(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        return sb.toString();
    }
}
