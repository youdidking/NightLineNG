package L1;

import java.util.Arrays;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۴۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۴۴۱۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۴۴۱۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f۴۴۱۶d;

    public d(String str, String str2, String str3, byte[] bArr) {
        j.f(bArr, "data");
        this.f۴۴۱۳a = str;
        this.f۴۴۱۴b = str2;
        this.f۴۴۱۵c = str3;
        this.f۴۴۱۶d = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return j.a(this.f۴۴۱۳a, dVar.f۴۴۱۳a) && j.a(this.f۴۴۱۴b, dVar.f۴۴۱۴b) && j.a(this.f۴۴۱۵c, dVar.f۴۴۱۵c) && j.a(this.f۴۴۱۶d, dVar.f۴۴۱۶d);
    }

    public final int hashCode() {
        int iHashCode = this.f۴۴۱۳a.hashCode() * 31;
        String str = this.f۴۴۱۴b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f۴۴۱۵c;
        return Arrays.hashCode(this.f۴۴۱۶d) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Part(name=" + this.f۴۴۱۳a + ", filename=" + this.f۴۴۱۴b + ", contentType=" + this.f۴۴۱۵c + ", data=" + Arrays.toString(this.f۴۴۱۶d) + ")";
    }

    public /* synthetic */ d(String str, String str2, byte[] bArr, int i3) {
        this(str, (String) null, (i3 & 4) != 0 ? null : str2, bArr);
    }
}
