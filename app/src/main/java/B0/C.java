package B0;

import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.N;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0.m f۳۹۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۳۹۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G0.z f۳۹۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G0.v f۳۹۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G0.w f۳۹۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G0.p f۳۹۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f۴۰۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f۴۰۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M0.a f۴۰۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final M0.n f۴۰۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final I0.b f۴۰۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f۴۰۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final M0.j f۴۰۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final N f۴۰۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final w f۴۰۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p۰۰۷c0.e f۴۰۹p;

    public C(long j3, long j4, G0.z zVar, G0.v vVar, G0.w wVar, G0.p pVar, String str, long j5, M0.a aVar, M0.n nVar, I0.b bVar, long j6, M0.j jVar, N n3, int i3) {
        this((i3 & 1) != 0 ? p۰۰۱a0.u.f۶۹۸۲g : j3, (i3 & 2) != 0 ? N0.m.f۴۶۱۲c : j4, (i3 & 4) != 0 ? null : zVar, (i3 & 8) != 0 ? null : vVar, (i3 & 16) != 0 ? null : wVar, (i3 & 32) != 0 ? null : pVar, (i3 & 64) != 0 ? null : str, (i3 & 128) != 0 ? N0.m.f۴۶۱۲c : j5, (i3 & 256) != 0 ? null : aVar, (i3 & 512) != 0 ? null : nVar, (i3 & 1024) != 0 ? null : bVar, (i3 & 2048) != 0 ? p۰۰۱a0.u.f۶۹۸۲g : j6, (i3 & 4096) != 0 ? null : jVar, (i3 & 8192) != 0 ? null : n3, (w) null, (p۰۰۷c0.e) null);
    }

    public final boolean a(C c3) {
        if (this == c3) {
            return true;
        }
        return N0.m.a(this.f۳۹۵b, c3.f۳۹۵b) && p۰۴۵m2.j.a(this.f۳۹۶c, c3.f۳۹۶c) && p۰۴۵m2.j.a(this.f۳۹۷d, c3.f۳۹۷d) && p۰۴۵m2.j.a(this.f۳۹۸e, c3.f۳۹۸e) && p۰۴۵m2.j.a(this.f۳۹۹f, c3.f۳۹۹f) && p۰۴۵m2.j.a(this.f۴۰۰g, c3.f۴۰۰g) && N0.m.a(this.f۴۰۱h, c3.f۴۰۱h) && p۰۴۵m2.j.a(this.f۴۰۲i, c3.f۴۰۲i) && p۰۴۵m2.j.a(this.f۴۰۳j, c3.f۴۰۳j) && p۰۴۵m2.j.a(this.f۴۰۴k, c3.f۴۰۴k) && p۰۰۱a0.u.c(this.f۴۰۵l, c3.f۴۰۵l) && p۰۴۵m2.j.a(this.f۴۰۸o, c3.f۴۰۸o);
    }

    public final boolean b(C c3) {
        return p۰۴۵m2.j.a(this.f۳۹۴a, c3.f۳۹۴a) && p۰۴۵m2.j.a(this.f۴۰۶m, c3.f۴۰۶m) && p۰۴۵m2.j.a(this.f۴۰۷n, c3.f۴۰۷n) && p۰۴۵m2.j.a(this.f۴۰۹p, c3.f۴۰۹p);
    }

    public final C c(C c3) {
        if (c3 == null) {
            return this;
        }
        M0.m mVar = c3.f۳۹۴a;
        return D.a(this, mVar.b(), mVar.c(), mVar.a(), c3.f۳۹۵b, c3.f۳۹۶c, c3.f۳۹۷d, c3.f۳۹۸e, c3.f۳۹۹f, c3.f۴۰۰g, c3.f۴۰۱h, c3.f۴۰۲i, c3.f۴۰۳j, c3.f۴۰۴k, c3.f۴۰۵l, c3.f۴۰۶m, c3.f۴۰۷n, c3.f۴۰۸o, c3.f۴۰۹p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c3 = (C) obj;
        return a(c3) && b(c3);
    }

    public final int hashCode() {
        M0.m mVar = this.f۳۹۴a;
        long jB = mVar.b();
        int i3 = p۰۰۱a0.u.f۶۹۸۳h;
        int iHashCode = Long.hashCode(jB) * 31;
        AbstractC۰۴۵۹p r3 = mVar.c();
        int iHashCode2 = (Float.hashCode(mVar.a()) + ((iHashCode + (r3 != null ? r3.hashCode() : 0)) * 31)) * 31;
        N0.n[] nVarArr = N0.m.f۴۶۱۱b;
        int iB = p۰۳۸l.H.b(iHashCode2, 31, this.f۳۹۵b);
        G0.z zVar = this.f۳۹۶c;
        int i4 = (iB + (zVar != null ? zVar.f۲۴۷۰h : 0)) * 31;
        G0.v vVar = this.f۳۹۷d;
        int iHashCode3 = (i4 + (vVar != null ? Integer.hashCode(vVar.f۲۴۶۰a) : 0)) * 31;
        G0.w wVar = this.f۳۹۸e;
        int iHashCode4 = (iHashCode3 + (wVar != null ? Integer.hashCode(wVar.f۲۴۶۱a) : 0)) * 31;
        G0.p pVar = this.f۳۹۹f;
        int iHashCode5 = (iHashCode4 + (pVar != null ? pVar.hashCode() : 0)) * 31;
        String str = this.f۴۰۰g;
        int iB2 = p۰۳۸l.H.b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f۴۰۱h);
        M0.a aVar = this.f۴۰۲i;
        int iHashCode6 = (iB2 + (aVar != null ? Float.hashCode(aVar.f۴۴۷۶a) : 0)) * 31;
        M0.n nVar = this.f۴۰۳j;
        int iHashCode7 = (iHashCode6 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        I0.b bVar = this.f۴۰۴k;
        int iB3 = p۰۳۸l.H.b((iHashCode7 + (bVar != null ? bVar.f۳۳۹۸h.hashCode() : 0)) * 31, 31, this.f۴۰۵l);
        M0.j jVar = this.f۴۰۶m;
        int i5 = (iB3 + (jVar != null ? jVar.f۴۴۹۶a : 0)) * 31;
        N n3 = this.f۴۰۷n;
        int iHashCode8 = (i5 + (n3 != null ? n3.hashCode() : 0)) * 31;
        w wVar2 = this.f۴۰۸o;
        int iHashCode9 = (iHashCode8 + (wVar2 != null ? wVar2.hashCode() : 0)) * 31;
        p۰۰۷c0.e eVar = this.f۴۰۹p;
        return iHashCode9 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        M0.m mVar = this.f۳۹۴a;
        sb.append((Object) p۰۰۱a0.u.i(mVar.b()));
        sb.append(", brush=");
        sb.append(mVar.c());
        sb.append(", alpha=");
        sb.append(mVar.a());
        sb.append(", fontSize=");
        sb.append((Object) N0.m.d(this.f۳۹۵b));
        sb.append(", fontWeight=");
        sb.append(this.f۳۹۶c);
        sb.append(", fontStyle=");
        sb.append(this.f۳۹۷d);
        sb.append(", fontSynthesis=");
        sb.append(this.f۳۹۸e);
        sb.append(", fontFamily=");
        sb.append(this.f۳۹۹f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f۴۰۰g);
        sb.append(", letterSpacing=");
        sb.append((Object) N0.m.d(this.f۴۰۱h));
        sb.append(", baselineShift=");
        sb.append(this.f۴۰۲i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f۴۰۳j);
        sb.append(", localeList=");
        sb.append(this.f۴۰۴k);
        sb.append(", background=");
        p۰۳۸l.H.f(this.f۴۰۵l, sb, ", textDecoration=");
        sb.append(this.f۴۰۶m);
        sb.append(", shadow=");
        sb.append(this.f۴۰۷n);
        sb.append(", platformStyle=");
        sb.append(this.f۴۰۸o);
        sb.append(", drawStyle=");
        sb.append(this.f۴۰۹p);
        sb.append(')');
        return sb.toString();
    }

    public C(long j3, long j4, G0.z zVar, G0.v vVar, G0.w wVar, G0.p pVar, String str, long j5, M0.a aVar, M0.n nVar, I0.b bVar, long j6, M0.j jVar, N n3, w wVar2, p۰۰۷c0.e eVar) {
        this(j3 != 16 ? new M0.c(j3) : M0.l.f۴۴۹۸a, j4, zVar, vVar, wVar, pVar, str, j5, aVar, nVar, bVar, j6, jVar, n3, wVar2, eVar);
    }

    public C(M0.m mVar, long j3, G0.z zVar, G0.v vVar, G0.w wVar, G0.p pVar, String str, long j4, M0.a aVar, M0.n nVar, I0.b bVar, long j5, M0.j jVar, N n3, w wVar2, p۰۰۷c0.e eVar) {
        this.f۳۹۴a = mVar;
        this.f۳۹۵b = j3;
        this.f۳۹۶c = zVar;
        this.f۳۹۷d = vVar;
        this.f۳۹۸e = wVar;
        this.f۳۹۹f = pVar;
        this.f۴۰۰g = str;
        this.f۴۰۱h = j4;
        this.f۴۰۲i = aVar;
        this.f۴۰۳j = nVar;
        this.f۴۰۴k = bVar;
        this.f۴۰۵l = j5;
        this.f۴۰۶m = jVar;
        this.f۴۰۷n = n3;
        this.f۴۰۸o = wVar2;
        this.f۴۰۹p = eVar;
    }
}
