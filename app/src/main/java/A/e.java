package A;

import B0.C۰۰۲۹a;
import B0.J;
import B0.s;
import G0.o;
import Z1.w;
import p۰۷۹x.L;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f۲۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J f۲۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f۳۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۳۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۳۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۳۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۳۴g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N0.b f۳۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C۰۰۲۹a f۳۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۳۸k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f۴۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s f۴۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public N0.k f۴۲o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f۳۵h = a.f۰a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f۳۹l = p۰۰۰a.a.m(0, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f۴۳p = p۰۳۶k0.c.S(0, 0, 0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۴۴q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f۴۵r = -1;

    public e(String str, J j3, o oVar, int i3, boolean z3, int i4, int i5) {
        this.f۲۸a = str;
        this.f۲۹b = j3;
        this.f۳۰c = oVar;
        this.f۳۱d = i3;
        this.f۳۲e = z3;
        this.f۳۳f = i4;
        this.f۳۴g = i5;
    }

    public final int a(int i3, N0.k kVar) {
        int i4 = this.f۴۴q;
        int i5 = this.f۴۵r;
        if (i3 == i4 && i4 != -1) {
            return i5;
        }
        int iK = L.k(b(p۰۳۶k0.c.c(0, i3, 0, Integer.MAX_VALUE), kVar).b());
        this.f۴۴q = i3;
        this.f۴۵r = iK;
        return iK;
    }

    public final C۰۰۲۹a b(long j3, N0.k kVar) {
        int i3;
        s sVarD = d(kVar);
        long jV = p۰۰۰a.a.V(j3, this.f۳۲e, this.f۳۱d, sVarD.c());
        boolean z3 = this.f۳۲e;
        int i4 = this.f۳۱d;
        int i5 = this.f۳۳f;
        if (z3 || !p۰۵۳o2.a.Q(i4, 2)) {
            if (i5 < 1) {
                i5 = 1;
            }
            i3 = i5;
        } else {
            i3 = 1;
        }
        return new C۰۰۲۹a((J0.d) sVarD, i3, p۰۵۳o2.a.Q(this.f۳۱d, 2), jV);
    }

    public final void c(N0.b bVar) {
        long jA;
        N0.b bVar2 = this.f۳۶i;
        if (bVar != null) {
            int i3 = a.f۱b;
            jA = a.a(bVar.b(), bVar.r());
        } else {
            jA = a.f۰a;
        }
        if (bVar2 == null) {
            this.f۳۶i = bVar;
            this.f۳۵h = jA;
            return;
        }
        if (bVar == null || this.f۳۵h != jA) {
            this.f۳۶i = bVar;
            this.f۳۵h = jA;
            this.f۳۷j = null;
            this.f۴۱n = null;
            this.f۴۲o = null;
            this.f۴۴q = -1;
            this.f۴۵r = -1;
            this.f۴۳p = p۰۳۶k0.c.S(0, 0, 0, 0);
            this.f۳۹l = p۰۰۰a.a.m(0, 0);
            this.f۳۸k = false;
        }
    }

    public final s d(N0.k kVar) {
        s dVar = this.f۴۱n;
        if (dVar == null || kVar != this.f۴۲o || dVar.b()) {
            this.f۴۲o = kVar;
            String str = this.f۲۸a;
            J jO0 = p۰۵۳o2.a.o0(this.f۲۹b, kVar);
            N0.b bVar = this.f۳۶i;
            p۰۴۵m2.j.c(bVar);
            o oVar = this.f۳۰c;
            w wVar = w.f۶۸۷۷h;
            dVar = new J0.d(str, jO0, wVar, wVar, oVar, bVar);
        }
        this.f۴۱n = dVar;
        return dVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f۳۷j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j3 = this.f۳۵h;
        int i3 = a.f۱b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j3 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j3 & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
