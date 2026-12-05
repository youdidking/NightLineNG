package B0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۲۹a f۵۰۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۵۰۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۵۰۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۵۰۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۵۰۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۵۰۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f۵۰۸g;

    public q(C۰۰۲۹a r3, int i3, int i4, int i5, int i6, float f3, float f4) {
        this.f۵۰۲a = r3;
        this.f۵۰۳b = i3;
        this.f۵۰۴c = i4;
        this.f۵۰۵d = i5;
        this.f۵۰۶e = i6;
        this.f۵۰۷f = f3;
        this.f۵۰۸g = f4;
    }

    public final long a(long j3, boolean z3) {
        if (z3) {
            int i3 = I.f۴۳۷c;
            long j4 = I.f۴۳۶b;
            if (I.a(j3, j4)) {
                return j4;
            }
        }
        int i4 = I.f۴۳۷c;
        int i5 = (int) (j3 >> 32);
        int i6 = this.f۵۰۳b;
        return p۰۳۶k0.c.u(i5 + i6, ((int) (j3 & 4294967295L)) + i6);
    }

    public final int b(int i3) {
        int i4 = this.f۵۰۴c;
        int i5 = this.f۵۰۳b;
        return X.k.s(i3, i5, i4) - i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return p۰۴۵m2.j.a(this.f۵۰۲a, qVar.f۵۰۲a) && this.f۵۰۳b == qVar.f۵۰۳b && this.f۵۰۴c == qVar.f۵۰۴c && this.f۵۰۵d == qVar.f۵۰۵d && this.f۵۰۶e == qVar.f۵۰۶e && Float.compare(this.f۵۰۷f, qVar.f۵۰۷f) == 0 && Float.compare(this.f۵۰۸g, qVar.f۵۰۸g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۵۰۸g) + p۰۳۸l.H.a(this.f۵۰۷f, AbstractC۰۶۲۱j.a(this.f۵۰۶e, AbstractC۰۶۲۱j.a(this.f۵۰۵d, AbstractC۰۶۲۱j.a(this.f۵۰۴c, AbstractC۰۶۲۱j.a(this.f۵۰۳b, this.f۵۰۲a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.f۵۰۲a);
        sb.append(", startIndex=");
        sb.append(this.f۵۰۳b);
        sb.append(", endIndex=");
        sb.append(this.f۵۰۴c);
        sb.append(", startLineIndex=");
        sb.append(this.f۵۰۵d);
        sb.append(", endLineIndex=");
        sb.append(this.f۵۰۶e);
        sb.append(", top=");
        sb.append(this.f۵۰۷f);
        sb.append(", bottom=");
        return A.k.i(sb, this.f۵۰۸g, ')');
    }
}
