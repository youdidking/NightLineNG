package B0;

import p۰۰۱a0.N;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J f۴۳۹d = new J(0, 0, null, null, 0, 0, 0, 16777215);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f۴۴۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f۴۴۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f۴۴۲c;

    public J(long j3, long j4, G0.z zVar, G0.p pVar, long j5, int i3, long j6, int i4) {
        this(new C((i4 & 1) != 0 ? p۰۰۱a0.u.f۶۹۸۲g : j3, (i4 & 2) != 0 ? N0.m.f۴۶۱۲c : j4, (i4 & 4) != 0 ? null : zVar, (G0.v) null, (G0.w) null, (i4 & 32) != 0 ? null : pVar, (String) null, (i4 & 128) != 0 ? N0.m.f۴۶۱۲c : j5, (M0.a) null, (M0.n) null, (I0.b) null, p۰۰۱a0.u.f۶۹۸۲g, (M0.j) null, (N) null, (w) null, (p۰۰۷c0.e) null), new t((32768 & i4) != 0 ? Integer.MIN_VALUE : i3, Integer.MIN_VALUE, (i4 & 131072) != 0 ? N0.m.f۴۶۱۲c : j6, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }

    public static J a(J j3, long j4, long j5, G0.z zVar, G0.p pVar, long j6, long j7, x xVar, M0.g gVar, int i3) {
        M0.m cVar;
        long jB = (i3 & 1) != 0 ? j3.f۴۴۰a.f۳۹۴a.b() : j4;
        long j8 = (i3 & 2) != 0 ? j3.f۴۴۰a.f۳۹۵b : j5;
        G0.z zVar2 = (i3 & 4) != 0 ? j3.f۴۴۰a.f۳۹۶c : zVar;
        C c3 = j3.f۴۴۰a;
        G0.v vVar = c3.f۳۹۷d;
        G0.w wVar = c3.f۳۹۸e;
        G0.p pVar2 = (i3 & 32) != 0 ? c3.f۳۹۹f : pVar;
        String str = c3.f۴۰۰g;
        long j9 = (i3 & 128) != 0 ? c3.f۴۰۱h : j6;
        M0.a aVar = c3.f۴۰۲i;
        M0.n nVar = c3.f۴۰۳j;
        I0.b bVar = c3.f۴۰۴k;
        long j10 = j9;
        long j11 = c3.f۴۰۵l;
        M0.j jVar = c3.f۴۰۶m;
        N n3 = c3.f۴۰۷n;
        p۰۰۷c0.e eVar = c3.f۴۰۹p;
        t tVar = j3.f۴۴۱b;
        int i4 = tVar.f۵۱۲a;
        int i5 = tVar.f۵۱۳b;
        long j12 = (i3 & 131072) != 0 ? tVar.f۵۱۴c : j7;
        M0.o oVar = tVar.f۵۱۵d;
        x xVar2 = (524288 & i3) != 0 ? j3.f۴۴۲c : xVar;
        M0.g gVar2 = (i3 & 1048576) != 0 ? tVar.f۵۱۷f : gVar;
        int i6 = tVar.f۵۱۸g;
        M0.g gVar3 = gVar2;
        int i7 = tVar.f۵۱۹h;
        M0.p pVar3 = tVar.f۵۲۰i;
        if (p۰۰۱a0.u.c(jB, c3.f۳۹۴a.b())) {
            cVar = c3.f۳۹۴a;
        } else {
            cVar = jB != 16 ? new M0.c(jB) : M0.l.f۴۴۹۸a;
        }
        return new J(new C(cVar, j8, zVar2, vVar, wVar, pVar2, str, j10, aVar, nVar, bVar, j11, jVar, n3, xVar2 != null ? xVar2.f۵۲۷a : null, eVar), new t(i4, i5, j12, oVar, xVar2 != null ? xVar2.f۵۲۸b : null, gVar3, i6, i7, pVar3), xVar2);
    }

    public static J e(J j3, long j4, long j5, G0.z zVar, G0.v vVar, G0.p pVar, long j6, M0.j jVar, int i3, long j7, int i4) {
        long j8 = (i4 & 2) != 0 ? N0.m.f۴۶۱۲c : j5;
        G0.z zVar2 = (i4 & 4) != 0 ? null : zVar;
        G0.v vVar2 = (i4 & 8) != 0 ? null : vVar;
        G0.p pVar2 = (i4 & 32) != 0 ? null : pVar;
        long j9 = (i4 & 128) != 0 ? N0.m.f۴۶۱۲c : j6;
        long j10 = p۰۰۱a0.u.f۶۹۸۲g;
        M0.j jVar2 = (i4 & 4096) != 0 ? null : jVar;
        int i5 = (32768 & i4) != 0 ? Integer.MIN_VALUE : i3;
        long j11 = (i4 & 131072) != 0 ? N0.m.f۴۶۱۲c : j7;
        C cA = D.a(j3.f۴۴۰a, j4, null, Float.NaN, j8, zVar2, vVar2, null, pVar2, null, j9, null, null, null, j10, jVar2, null, null, null);
        t tVarA = u.a(j3.f۴۴۱b, i5, Integer.MIN_VALUE, j11, null, null, null, 0, Integer.MIN_VALUE, null);
        return (j3.f۴۴۰a == cA && j3.f۴۴۱b == tVarA) ? j3 : new J(cA, tVarA);
    }

    public final long b() {
        return this.f۴۴۰a.f۳۹۴a.b();
    }

    public final boolean c(J j3) {
        if (this != j3) {
            if (!p۰۴۵m2.j.a(this.f۴۴۱b, j3.f۴۴۱b) || !this.f۴۴۰a.a(j3.f۴۴۰a)) {
                return false;
            }
        }
        return true;
    }

    public final J d(J j3) {
        return (j3 == null || j3.equals(f۴۳۹d)) ? this : new J(this.f۴۴۰a.c(j3.f۴۴۰a), this.f۴۴۱b.a(j3.f۴۴۱b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j3 = (J) obj;
        return p۰۴۵m2.j.a(this.f۴۴۰a, j3.f۴۴۰a) && p۰۴۵m2.j.a(this.f۴۴۱b, j3.f۴۴۱b) && p۰۴۵m2.j.a(this.f۴۴۲c, j3.f۴۴۲c);
    }

    public final int hashCode() {
        int iHashCode = (this.f۴۴۱b.hashCode() + (this.f۴۴۰a.hashCode() * 31)) * 31;
        x xVar = this.f۴۴۲c;
        return iHashCode + (xVar != null ? xVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) p۰۰۱a0.u.i(b()));
        sb.append(", brush=");
        C c3 = this.f۴۴۰a;
        sb.append(c3.f۳۹۴a.c());
        sb.append(", alpha=");
        sb.append(c3.f۳۹۴a.a());
        sb.append(", fontSize=");
        sb.append((Object) N0.m.d(c3.f۳۹۵b));
        sb.append(", fontWeight=");
        sb.append(c3.f۳۹۶c);
        sb.append(", fontStyle=");
        sb.append(c3.f۳۹۷d);
        sb.append(", fontSynthesis=");
        sb.append(c3.f۳۹۸e);
        sb.append(", fontFamily=");
        sb.append(c3.f۳۹۹f);
        sb.append(", fontFeatureSettings=");
        sb.append(c3.f۴۰۰g);
        sb.append(", letterSpacing=");
        sb.append((Object) N0.m.d(c3.f۴۰۱h));
        sb.append(", baselineShift=");
        sb.append(c3.f۴۰۲i);
        sb.append(", textGeometricTransform=");
        sb.append(c3.f۴۰۳j);
        sb.append(", localeList=");
        sb.append(c3.f۴۰۴k);
        sb.append(", background=");
        p۰۳۸l.H.f(c3.f۴۰۵l, sb, ", textDecoration=");
        sb.append(c3.f۴۰۶m);
        sb.append(", shadow=");
        sb.append(c3.f۴۰۷n);
        sb.append(", drawStyle=");
        sb.append(c3.f۴۰۹p);
        sb.append(", textAlign=");
        t tVar = this.f۴۴۱b;
        sb.append((Object) M0.i.b(tVar.f۵۱۲a));
        sb.append(", textDirection=");
        sb.append((Object) M0.k.b(tVar.f۵۱۳b));
        sb.append(", lineHeight=");
        sb.append((Object) N0.m.d(tVar.f۵۱۴c));
        sb.append(", textIndent=");
        sb.append(tVar.f۵۱۵d);
        sb.append(", platformStyle=");
        sb.append(this.f۴۴۲c);
        sb.append(", lineHeightStyle=");
        sb.append(tVar.f۵۱۷f);
        sb.append(", lineBreak=");
        sb.append((Object) M0.e.a(tVar.f۵۱۸g));
        sb.append(", hyphens=");
        sb.append((Object) M0.d.b(tVar.f۵۱۹h));
        sb.append(", textMotion=");
        sb.append(tVar.f۵۲۰i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public J(C c3, t tVar) {
        w wVar = c3.f۴۰۸o;
        v vVar = tVar.f۵۱۶e;
        this(c3, tVar, (wVar == null && vVar == null) ? null : new x(wVar, vVar));
    }

    public J(C c3, t tVar, x xVar) {
        this.f۴۴۰a = c3;
        this.f۴۴۱b = tVar;
        this.f۴۴۲c = xVar;
    }
}
