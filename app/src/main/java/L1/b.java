package L1;

import A.k;
import java.util.Arrays;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f۴۴۱۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۴۴۱۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۴۴۱۲c;

    public b(String str, String str2, byte[] bArr) {
        j.f(str, "version");
        this.f۴۴۱۰a = bArr;
        this.f۴۴۱۱b = str;
        this.f۴۴۱۲c = str2;
    }

    public final String a() {
        return this.f۴۴۱۲c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.a(this.f۴۴۱۰a, bVar.f۴۴۱۰a) && j.a(this.f۴۴۱۱b, bVar.f۴۴۱۱b) && j.a(this.f۴۴۱۲c, bVar.f۴۴۱۲c);
    }

    public final int hashCode() {
        return this.f۴۴۱۲c.hashCode() + k.b(Arrays.hashCode(this.f۴۴۱۰a) * 31, 31, this.f۴۴۱۱b);
    }

    public final String toString() {
        String string = Arrays.toString(this.f۴۴۱۰a);
        StringBuilder sb = new StringBuilder("Bundle(bytes=");
        sb.append(string);
        sb.append(", version=");
        sb.append(this.f۴۴۱۱b);
        sb.append(", sha256=");
        return k.k(sb, this.f۴۴۱۲c, ")");
    }
}
