package B0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: B0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۳۴f implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f۴۶۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f۴۶۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f۴۶۶d;

    static {
        p۰۸۷z.s sVar = B.f۳۷۴a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C۰۰۳۴f(String str, ArrayList arrayList, int i3) {
        List list = (i3 & 2) != 0 ? Z1.w.f۶۸۷۷h : arrayList;
        this(str, list.isEmpty() ? null : list, null, null);
    }

    public final List a() {
        List list = this.f۴۶۴b;
        return list == null ? Z1.w.f۶۸۷۷h : list;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C۰۰۳۴f subSequence(int i3, int i4) {
        if (i3 > i4) {
            throw new IllegalArgumentException(("start (" + i3 + ") should be less or equal to end (" + i4 + ')').toString());
        }
        String str = this.f۴۶۳a;
        if (i3 == 0 && i4 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i3, i4);
        p۰۴۵m2.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C۰۰۳۴f(strSubstring, AbstractC۰۰۳۵g.a(this.f۴۶۴b, i3, i4), AbstractC۰۰۳۵g.a(this.f۴۶۵c, i3, i4), AbstractC۰۰۳۵g.a(this.f۴۶۶d, i3, i4));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i3) {
        return this.f۴۶۳a.charAt(i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۳۴f)) {
            return false;
        }
        C۰۰۳۴f r5 = (C۰۰۳۴f) obj;
        return p۰۴۵m2.j.a(this.f۴۶۳a, r5.f۴۶۳a) && p۰۴۵m2.j.a(this.f۴۶۴b, r5.f۴۶۴b) && p۰۴۵m2.j.a(this.f۴۶۵c, r5.f۴۶۵c) && p۰۴۵m2.j.a(this.f۴۶۶d, r5.f۴۶۶d);
    }

    public final int hashCode() {
        int iHashCode = this.f۴۶۳a.hashCode() * 31;
        List list = this.f۴۶۴b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f۴۶۵c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f۴۶۶d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f۴۶۳a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f۴۶۳a;
    }

    public C۰۰۳۴f(String str, List list, List list2, List list3) {
        this.f۴۶۳a = str;
        this.f۴۶۴b = list;
        this.f۴۶۵c = list2;
        this.f۴۶۶d = list3;
        if (list2 != null) {
            List listU0 = Z1.n.u0(list2, new C۰۰۳۳e());
            int size = listU0.size();
            int i3 = -1;
            int i4 = 0;
            while (i4 < size) {
                C۰۰۳۲d r3 = (C۰۰۳۲d) listU0.get(i4);
                if (r3.f۴۶۰b < i3) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
                int length = this.f۴۶۳a.length();
                int i5 = r3.f۴۶۱c;
                if (i5 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + r3.f۴۶۰b + ", " + i5 + ") is out of boundary").toString());
                }
                i4++;
                i3 = i5;
            }
        }
    }
}
