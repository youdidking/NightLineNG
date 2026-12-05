package G0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۳۸۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f۲۳۸۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۲۳۸۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f۲۳۸۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۲۳۸۹e;

    public F(int i3, z zVar, int i4, y yVar, int i5) {
        this.f۲۳۸۵a = i3;
        this.f۲۳۸۶b = zVar;
        this.f۲۳۸۷c = i4;
        this.f۲۳۸۸d = yVar;
        this.f۲۳۸۹e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f3 = (F) obj;
        if (this.f۲۳۸۵a != f3.f۲۳۸۵a) {
            return false;
        }
        if (!p۰۴۵m2.j.a(this.f۲۳۸۶b, f3.f۲۳۸۶b)) {
            return false;
        }
        if (v.a(this.f۲۳۸۷c, f3.f۲۳۸۷c) && p۰۴۵m2.j.a(this.f۲۳۸۸d, f3.f۲۳۸۸d)) {
            return p۰۵۳o2.a.O(this.f۲۳۸۹e, f3.f۲۳۸۹e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۲۳۸۸d.f۲۴۶۲a.hashCode() + AbstractC۰۶۲۱j.a(this.f۲۳۸۹e, AbstractC۰۶۲۱j.a(this.f۲۳۸۷c, ((this.f۲۳۸۵a * 31) + this.f۲۳۸۶b.f۲۴۷۰h) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.f۲۳۸۵a + ", weight=" + this.f۲۳۸۶b + ", style=" + ((Object) v.b(this.f۲۳۸۷c)) + ", loadingStrategy=" + ((Object) p۰۵۳o2.a.v0(this.f۲۳۸۹e)) + ')';
    }
}
