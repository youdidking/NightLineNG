package B0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۵۱۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۵۱۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۵۱۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M0.o f۵۱۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f۵۱۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M0.g f۵۱۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۵۱۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۵۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M0.p f۵۲۰i;

    public t(int i3, int i4, long j3, M0.o oVar, v vVar, M0.g gVar, int i5, int i6, M0.p pVar) {
        this.f۵۱۲a = i3;
        this.f۵۱۳b = i4;
        this.f۵۱۴c = j3;
        this.f۵۱۵d = oVar;
        this.f۵۱۶e = vVar;
        this.f۵۱۷f = gVar;
        this.f۵۱۸g = i5;
        this.f۵۱۹h = i6;
        this.f۵۲۰i = pVar;
        if (N0.m.a(j3, N0.m.f۴۶۱۲c) || N0.m.c(j3) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + N0.m.c(j3) + ')').toString());
    }

    public final t a(t tVar) {
        if (tVar == null) {
            return this;
        }
        return u.a(this, tVar.f۵۱۲a, tVar.f۵۱۳b, tVar.f۵۱۴c, tVar.f۵۱۵d, tVar.f۵۱۶e, tVar.f۵۱۷f, tVar.f۵۱۸g, tVar.f۵۱۹h, tVar.f۵۲۰i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return M0.i.a(this.f۵۱۲a, tVar.f۵۱۲a) && M0.k.a(this.f۵۱۳b, tVar.f۵۱۳b) && N0.m.a(this.f۵۱۴c, tVar.f۵۱۴c) && p۰۴۵m2.j.a(this.f۵۱۵d, tVar.f۵۱۵d) && p۰۴۵m2.j.a(this.f۵۱۶e, tVar.f۵۱۶e) && p۰۴۵m2.j.a(this.f۵۱۷f, tVar.f۵۱۷f) && this.f۵۱۸g == tVar.f۵۱۸g && M0.d.a(this.f۵۱۹h, tVar.f۵۱۹h) && p۰۴۵m2.j.a(this.f۵۲۰i, tVar.f۵۲۰i);
    }

    public final int hashCode() {
        int iA = AbstractC۰۶۲۱j.a(this.f۵۱۳b, Integer.hashCode(this.f۵۱۲a) * 31, 31);
        N0.n[] nVarArr = N0.m.f۴۶۱۱b;
        int iB = p۰۳۸l.H.b(iA, 31, this.f۵۱۴c);
        M0.o oVar = this.f۵۱۵d;
        int iHashCode = (iB + (oVar != null ? oVar.hashCode() : 0)) * 31;
        v vVar = this.f۵۱۶e;
        int iHashCode2 = (iHashCode + (vVar != null ? vVar.hashCode() : 0)) * 31;
        M0.g gVar = this.f۵۱۷f;
        int iA2 = AbstractC۰۶۲۱j.a(this.f۵۱۹h, AbstractC۰۶۲۱j.a(this.f۵۱۸g, (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31, 31), 31);
        M0.p pVar = this.f۵۲۰i;
        return iA2 + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) M0.i.b(this.f۵۱۲a)) + ", textDirection=" + ((Object) M0.k.b(this.f۵۱۳b)) + ", lineHeight=" + ((Object) N0.m.d(this.f۵۱۴c)) + ", textIndent=" + this.f۵۱۵d + ", platformStyle=" + this.f۵۱۶e + ", lineHeightStyle=" + this.f۵۱۷f + ", lineBreak=" + ((Object) M0.e.a(this.f۵۱۸g)) + ", hyphens=" + ((Object) M0.d.b(this.f۵۱۹h)) + ", textMotion=" + this.f۵۲۰i + ')';
    }
}
