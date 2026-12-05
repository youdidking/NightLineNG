package p۰۲۱g0;

import java.util.List;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.K;
import p۰۳۸l.H;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class J extends H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۸۱۲۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f۸۱۳۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۸۱۳۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC۰۴۵۹p f۸۱۳۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f۸۱۳۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AbstractC۰۴۵۹p f۸۱۳۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f۸۱۳۵n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f۸۱۳۶o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f۸۱۳۷p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f۸۱۳۸q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f۸۱۳۹r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f۸۱۴۰s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f۸۱۴۱t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f۸۱۴۲u;

    public J(String str, List list, int i3, AbstractC۰۴۵۹p r4, float f3, AbstractC۰۴۵۹p r6, float f4, float f5, int i4, int i5, float f6, float f7, float f8, float f9) {
        this.f۸۱۲۹h = str;
        this.f۸۱۳۰i = list;
        this.f۸۱۳۱j = i3;
        this.f۸۱۳۲k = r4;
        this.f۸۱۳۳l = f3;
        this.f۸۱۳۴m = r6;
        this.f۸۱۳۵n = f4;
        this.f۸۱۳۶o = f5;
        this.f۸۱۳۷p = i4;
        this.f۸۱۳۸q = i5;
        this.f۸۱۳۹r = f6;
        this.f۸۱۴۰s = f7;
        this.f۸۱۴۱t = f8;
        this.f۸۱۴۲u = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J.class == obj.getClass()) {
            J j3 = (J) obj;
            return j.a(this.f۸۱۲۹h, j3.f۸۱۲۹h) && j.a(this.f۸۱۳۲k, j3.f۸۱۳۲k) && this.f۸۱۳۳l == j3.f۸۱۳۳l && j.a(this.f۸۱۳۴m, j3.f۸۱۳۴m) && this.f۸۱۳۵n == j3.f۸۱۳۵n && this.f۸۱۳۶o == j3.f۸۱۳۶o && K.r(this.f۸۱۳۷p, j3.f۸۱۳۷p) && K.s(this.f۸۱۳۸q, j3.f۸۱۳۸q) && this.f۸۱۳۹r == j3.f۸۱۳۹r && this.f۸۱۴۰s == j3.f۸۱۴۰s && this.f۸۱۴۱t == j3.f۸۱۴۱t && this.f۸۱۴۲u == j3.f۸۱۴۲u && this.f۸۱۳۱j == j3.f۸۱۳۱j && j.a(this.f۸۱۳۰i, j3.f۸۱۳۰i);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f۸۱۳۰i.hashCode() + (this.f۸۱۲۹h.hashCode() * 31)) * 31;
        AbstractC۰۴۵۹p r3 = this.f۸۱۳۲k;
        int iA = H.a(this.f۸۱۳۳l, (iHashCode + (r3 != null ? r3.hashCode() : 0)) * 31, 31);
        AbstractC۰۴۵۹p r4 = this.f۸۱۳۴m;
        return Integer.hashCode(this.f۸۱۳۱j) + H.a(this.f۸۱۴۲u, H.a(this.f۸۱۴۱t, H.a(this.f۸۱۴۰s, H.a(this.f۸۱۳۹r, AbstractC۰۶۲۱j.a(this.f۸۱۳۸q, AbstractC۰۶۲۱j.a(this.f۸۱۳۷p, H.a(this.f۸۱۳۶o, H.a(this.f۸۱۳۵n, (iA + (r4 != null ? r4.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
