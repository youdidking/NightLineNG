package p۰۲۱g0;

import M.g;
import java.util.Iterator;
import java.util.List;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class F extends H implements Iterable, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۸۱۱۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f۸۱۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f۸۱۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f۸۱۱۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f۸۱۱۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f۸۱۱۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f۸۱۱۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f۸۱۱۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f۸۱۱۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f۸۱۲۰q;

    public F(String str, float f3, float f4, float f5, float f6, float f7, float f8, float f9, List list, List list2) {
        this.f۸۱۱۱h = str;
        this.f۸۱۱۲i = f3;
        this.f۸۱۱۳j = f4;
        this.f۸۱۱۴k = f5;
        this.f۸۱۱۵l = f6;
        this.f۸۱۱۶m = f7;
        this.f۸۱۱۷n = f8;
        this.f۸۱۱۸o = f9;
        this.f۸۱۱۹p = list;
        this.f۸۱۲۰q = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof F)) {
            F f3 = (F) obj;
            return j.a(this.f۸۱۱۱h, f3.f۸۱۱۱h) && this.f۸۱۱۲i == f3.f۸۱۱۲i && this.f۸۱۱۳j == f3.f۸۱۱۳j && this.f۸۱۱۴k == f3.f۸۱۱۴k && this.f۸۱۱۵l == f3.f۸۱۱۵l && this.f۸۱۱۶m == f3.f۸۱۱۶m && this.f۸۱۱۷n == f3.f۸۱۱۷n && this.f۸۱۱۸o == f3.f۸۱۱۸o && j.a(this.f۸۱۱۹p, f3.f۸۱۱۹p) && j.a(this.f۸۱۲۰q, f3.f۸۱۲۰q);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۸۱۲۰q.hashCode() + ((this.f۸۱۱۹p.hashCode() + H.a(this.f۸۱۱۸o, H.a(this.f۸۱۱۷n, H.a(this.f۸۱۱۶m, H.a(this.f۸۱۱۵l, H.a(this.f۸۱۱۴k, H.a(this.f۸۱۱۳j, H.a(this.f۸۱۱۲i, this.f۸۱۱۱h.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g(this);
    }
}
