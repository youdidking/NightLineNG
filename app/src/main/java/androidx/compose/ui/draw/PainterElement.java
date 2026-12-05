package androidx.compose.ui.draw;

import T.d;
import T.p;
import Z.f;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۱۷f0.b;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۵۶q0.K;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class PainterElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f۷۱۸۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۷۱۹۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f۷۱۹۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f۷۱۹۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۷۱۹۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۴۵۶m f۷۱۹۴g;

    public PainterElement(b bVar, boolean z3, d dVar, K k2, float f3, C۰۴۵۶m r6) {
        this.f۷۱۸۹b = bVar;
        this.f۷۱۹۰c = z3;
        this.f۷۱۹۱d = dVar;
        this.f۷۱۹۲e = k2;
        this.f۷۱۹۳f = f3;
        this.f۷۱۹۴g = r6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return j.a(this.f۷۱۸۹b, painterElement.f۷۱۸۹b) && this.f۷۱۹۰c == painterElement.f۷۱۹۰c && j.a(this.f۷۱۹۱d, painterElement.f۷۱۹۱d) && j.a(this.f۷۱۹۲e, painterElement.f۷۱۹۲e) && Float.compare(this.f۷۱۹۳f, painterElement.f۷۱۹۳f) == 0 && j.a(this.f۷۱۹۴g, painterElement.f۷۱۹۴g);
    }

    public final int hashCode() {
        int iA = H.a(this.f۷۱۹۳f, (this.f۷۱۹۲e.hashCode() + ((this.f۷۱۹۱d.hashCode() + H.c(this.f۷۱۸۹b.hashCode() * 31, 31, this.f۷۱۹۰c)) * 31)) * 31, 31);
        C۰۴۵۶m r3 = this.f۷۱۹۴g;
        return iA + (r3 == null ? 0 : r3.hashCode());
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        X.j jVar = new X.j();
        jVar.f۶۶۶۹u = this.f۷۱۸۹b;
        jVar.f۶۶۷۰v = this.f۷۱۹۰c;
        jVar.f۶۶۷۱w = this.f۷۱۹۱d;
        jVar.f۶۶۷۲x = this.f۷۱۹۲e;
        jVar.f۶۶۷۳y = this.f۷۱۹۳f;
        jVar.f۶۶۷۴z = this.f۷۱۹۴g;
        return jVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        X.j jVar = (X.j) pVar;
        boolean z3 = jVar.f۶۶۷۰v;
        b bVar = this.f۷۱۸۹b;
        boolean z4 = this.f۷۱۹۰c;
        boolean z5 = z3 != z4 || (z4 && !f.a(jVar.f۶۶۶۹u.d(), bVar.d()));
        jVar.f۶۶۶۹u = bVar;
        jVar.f۶۶۷۰v = z4;
        jVar.f۶۶۷۱w = this.f۷۱۹۱d;
        jVar.f۶۶۷۲x = this.f۷۱۹۲e;
        jVar.f۶۶۷۳y = this.f۷۱۹۳f;
        jVar.f۶۶۷۴z = this.f۷۱۹۴g;
        if (z5) {
            AbstractC۰۷۷۲g.n(jVar);
        }
        AbstractC۰۷۷۲g.m(jVar);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f۷۱۸۹b + ", sizeToIntrinsics=" + this.f۷۱۹۰c + ", alignment=" + this.f۷۱۹۱d + ", contentScale=" + this.f۷۱۹۲e + ", alpha=" + this.f۷۱۹۳f + ", colorFilter=" + this.f۷۱۹۴g + ')';
    }
}
