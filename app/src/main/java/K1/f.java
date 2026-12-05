package K1;

import Z1.w;
import java.util.List;
import p۰۳۸l.H;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۲۷۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۴۲۷۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۴۲۷۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۲۷۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f۴۲۷۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۴۲۷۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f۴۲۷۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f۴۲۷۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۴۲۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f۴۲۷۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f۴۲۸۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f۴۲۸۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f۴۲۸۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f۴۲۸۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f۴۲۸۴o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f۴۲۸۵p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f۴۲۸۶q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f۴۲۸۷r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f۴۲۸۸s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f۴۲۸۹t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f۴۲۹۰u;

    public f(String str, String str2, String str3, String str4, String str5, int i3, String str6, List list, int i4, String str7, boolean z3, int i5, int i6, int i7, int i8, int i9, String str8, boolean z4, int i10, int i11, String str9, int i12) {
        String str10 = (i12 & 16) != 0 ? "none" : str5;
        String str11 = (i12 & 64) != 0 ? "none" : str6;
        List list2 = (i12 & 128) != 0 ? w.f۶۸۷۷h : list;
        int i13 = (i12 & 256) != 0 ? 0 : i4;
        String str12 = (i12 & 512) != 0 ? "none" : str7;
        int i14 = (i12 & 2048) != 0 ? 0 : i5;
        int i15 = (i12 & 4096) != 0 ? 0 : i6;
        int i16 = (i12 & 8192) != 0 ? 0 : i7;
        int i17 = (i12 & 16384) != 0 ? 0 : i8;
        int i18 = (32768 & i12) != 0 ? 1 : i9;
        String str13 = (65536 & i12) != 0 ? "none" : str8;
        boolean z5 = (131072 & i12) != 0 ? false : z4;
        int i19 = (i12 & 262144) != 0 ? 0 : i10;
        int i20 = (i12 & 524288) != 0 ? 0 : i11;
        String str14 = (i12 & 1048576) != 0 ? "none" : str9;
        int i21 = i20;
        p۰۴۵m2.j.f(str10, "preamble");
        p۰۴۵m2.j.f(str11, "urgentMode");
        p۰۴۵m2.j.f(list2, "forwardCuts");
        p۰۴۵m2.j.f(str12, "splitMode");
        p۰۴۵m2.j.f(str13, "recordEnvelope");
        p۰۴۵m2.j.f(str14, "hybridMode");
        this.f۴۲۷۰a = str;
        this.f۴۲۷۱b = str2;
        this.f۴۲۷۲c = str3;
        this.f۴۲۷۳d = str4;
        this.f۴۲۷۴e = str10;
        this.f۴۲۷۵f = i3;
        this.f۴۲۷۶g = str11;
        this.f۴۲۷۷h = list2;
        this.f۴۲۷۸i = i13;
        this.f۴۲۷۹j = str12;
        this.f۴۲۸۰k = z3;
        this.f۴۲۸۱l = i14;
        this.f۴۲۸۲m = i15;
        this.f۴۲۸۳n = i16;
        this.f۴۲۸۴o = i17;
        this.f۴۲۸۵p = i18;
        this.f۴۲۸۶q = str13;
        this.f۴۲۸۷r = z5;
        this.f۴۲۸۸s = i19;
        this.f۴۲۸۹t = i21;
        this.f۴۲۹۰u = str14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return p۰۴۵m2.j.a(this.f۴۲۷۰a, fVar.f۴۲۷۰a) && p۰۴۵m2.j.a(this.f۴۲۷۱b, fVar.f۴۲۷۱b) && p۰۴۵m2.j.a(this.f۴۲۷۲c, fVar.f۴۲۷۲c) && p۰۴۵m2.j.a(this.f۴۲۷۳d, fVar.f۴۲۷۳d) && p۰۴۵m2.j.a(this.f۴۲۷۴e, fVar.f۴۲۷۴e) && this.f۴۲۷۵f == fVar.f۴۲۷۵f && p۰۴۵m2.j.a(this.f۴۲۷۶g, fVar.f۴۲۷۶g) && p۰۴۵m2.j.a(this.f۴۲۷۷h, fVar.f۴۲۷۷h) && this.f۴۲۷۸i == fVar.f۴۲۷۸i && p۰۴۵m2.j.a(this.f۴۲۷۹j, fVar.f۴۲۷۹j) && this.f۴۲۸۰k == fVar.f۴۲۸۰k && this.f۴۲۸۱l == fVar.f۴۲۸۱l && this.f۴۲۸۲m == fVar.f۴۲۸۲m && this.f۴۲۸۳n == fVar.f۴۲۸۳n && this.f۴۲۸۴o == fVar.f۴۲۸۴o && this.f۴۲۸۵p == fVar.f۴۲۸۵p && p۰۴۵m2.j.a(this.f۴۲۸۶q, fVar.f۴۲۸۶q) && this.f۴۲۸۷r == fVar.f۴۲۸۷r && this.f۴۲۸۸s == fVar.f۴۲۸۸s && this.f۴۲۸۹t == fVar.f۴۲۸۹t && p۰۴۵m2.j.a(this.f۴۲۹۰u, fVar.f۴۲۹۰u);
    }

    public final int hashCode() {
        return this.f۴۲۹۰u.hashCode() + AbstractC۰۶۲۱j.a(this.f۴۲۸۹t, AbstractC۰۶۲۱j.a(this.f۴۲۸۸s, H.c(A.k.b(AbstractC۰۶۲۱j.a(this.f۴۲۸۵p, AbstractC۰۶۲۱j.a(this.f۴۲۸۴o, AbstractC۰۶۲۱j.a(this.f۴۲۸۳n, AbstractC۰۶۲۱j.a(this.f۴۲۸۲m, AbstractC۰۶۲۱j.a(this.f۴۲۸۱l, H.c(A.k.b(AbstractC۰۶۲۱j.a(this.f۴۲۷۸i, (this.f۴۲۷۷h.hashCode() + A.k.b(AbstractC۰۶۲۱j.a(this.f۴۲۷۵f, A.k.b(A.k.b(A.k.b(A.k.b(this.f۴۲۷۰a.hashCode() * 31, 31, this.f۴۲۷۱b), 31, this.f۴۲۷۲c), 31, this.f۴۲۷۳d), 31, this.f۴۲۷۴e), 31), 31, this.f۴۲۷۶g)) * 31, 31), 31, this.f۴۲۷۹j), 31, this.f۴۲۸۰k), 31), 31), 31), 31), 31), 31, this.f۴۲۸۶q), 31, this.f۴۲۸۷r), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BypassVector(vectorId=");
        sb.append(this.f۴۲۷۰a);
        sb.append(", codeName=");
        sb.append(this.f۴۲۷۱b);
        sb.append(", family=");
        sb.append(this.f۴۲۷۲c);
        sb.append(", summary=");
        sb.append(this.f۴۲۷۳d);
        sb.append(", preamble=");
        sb.append(this.f۴۲۷۴e);
        sb.append(", outerVersion=");
        sb.append(this.f۴۲۷۵f);
        sb.append(", urgentMode=");
        sb.append(this.f۴۲۷۶g);
        sb.append(", forwardCuts=");
        sb.append(this.f۴۲۷۷h);
        sb.append(", secondUrgentDelta=");
        sb.append(this.f۴۲۷۸i);
        sb.append(", splitMode=");
        sb.append(this.f۴۲۷۹j);
        sb.append(", coalesceFlight2=");
        sb.append(this.f۴۲۸۰k);
        sb.append(", fragSliceMin=");
        sb.append(this.f۴۲۸۱l);
        sb.append(", fragSliceMax=");
        sb.append(this.f۴۲۸۲m);
        sb.append(", fragDelayMinMs=");
        sb.append(this.f۴۲۸۳n);
        sb.append(", fragDelayMaxMs=");
        sb.append(this.f۴۲۸۴o);
        sb.append(", fragFlights=");
        sb.append(this.f۴۲۸۵p);
        sb.append(", recordEnvelope=");
        sb.append(this.f۴۲۸۶q);
        sb.append(", uplinkOobShield=");
        sb.append(this.f۴۲۸۷r);
        sb.append(", uplinkMssClamp=");
        sb.append(this.f۴۲۸۸s);
        sb.append(", tailAnchorBytes=");
        sb.append(this.f۴۲۸۹t);
        sb.append(", hybridMode=");
        return A.k.k(sb, this.f۴۲۹۰u, ")");
    }
}
