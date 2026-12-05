package androidx.compose.foundation.text.modifiers;

import B0.C۰۰۳۴f;
import B0.J;
import G0.o;
import T.p;
import java.util.List;
import p۰۰۱a0.v;
import p۰۳۸l.H;
import p۰۴۱l2.c;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۵۳o2.a;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
public final class TextAnnotatedStringElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۰۳۴f f۷۱۶۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f۷۱۶۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f۷۱۶۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f۷۱۶۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۷۱۶۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f۷۱۶۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۷۱۶۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۷۱۶۸i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v f۷۱۷۱l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f۷۱۶۹j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f۷۱۷۰k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f۷۱۷۲m = null;

    public TextAnnotatedStringElement(C۰۰۳۴f r3, J j3, o oVar, c cVar, int i3, boolean z3, int i4, int i5, v vVar) {
        this.f۷۱۶۱b = r3;
        this.f۷۱۶۲c = j3;
        this.f۷۱۶۳d = oVar;
        this.f۷۱۶۴e = cVar;
        this.f۷۱۶۵f = i3;
        this.f۷۱۶۶g = z3;
        this.f۷۱۶۷h = i4;
        this.f۷۱۶۸i = i5;
        this.f۷۱۷۱l = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return j.a(this.f۷۱۷۱l, textAnnotatedStringElement.f۷۱۷۱l) && j.a(this.f۷۱۶۱b, textAnnotatedStringElement.f۷۱۶۱b) && j.a(this.f۷۱۶۲c, textAnnotatedStringElement.f۷۱۶۲c) && j.a(this.f۷۱۶۹j, textAnnotatedStringElement.f۷۱۶۹j) && j.a(this.f۷۱۶۳d, textAnnotatedStringElement.f۷۱۶۳d) && this.f۷۱۶۴e == textAnnotatedStringElement.f۷۱۶۴e && this.f۷۱۷۲m == textAnnotatedStringElement.f۷۱۷۲m && a.Q(this.f۷۱۶۵f, textAnnotatedStringElement.f۷۱۶۵f) && this.f۷۱۶۶g == textAnnotatedStringElement.f۷۱۶۶g && this.f۷۱۶۷h == textAnnotatedStringElement.f۷۱۶۷h && this.f۷۱۶۸i == textAnnotatedStringElement.f۷۱۶۸i && this.f۷۱۷۰k == textAnnotatedStringElement.f۷۱۷۰k && j.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = (this.f۷۱۶۳d.hashCode() + ((this.f۷۱۶۲c.hashCode() + (this.f۷۱۶۱b.hashCode() * 31)) * 31)) * 31;
        c cVar = this.f۷۱۶۴e;
        int iC = (((H.c(AbstractC۰۶۲۱j.a(this.f۷۱۶۵f, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f۷۱۶۶g) + this.f۷۱۶۷h) * 31) + this.f۷۱۶۸i) * 31;
        List list = this.f۷۱۶۹j;
        int iHashCode2 = (iC + (list != null ? list.hashCode() : 0)) * 31;
        c cVar2 = this.f۷۱۷۰k;
        int iHashCode3 = (iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0)) * 961;
        v vVar = this.f۷۱۷۱l;
        int iHashCode4 = (iHashCode3 + (vVar != null ? vVar.hashCode() : 0)) * 31;
        c cVar3 = this.f۷۱۷۲m;
        return iHashCode4 + (cVar3 != null ? cVar3.hashCode() : 0);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        c cVar = this.f۷۱۷۰k;
        c cVar2 = this.f۷۱۷۲m;
        C۰۰۳۴f r3 = this.f۷۱۶۱b;
        J j3 = this.f۷۱۶۲c;
        o oVar = this.f۷۱۶۳d;
        c cVar3 = this.f۷۱۶۴e;
        int i3 = this.f۷۱۶۵f;
        boolean z3 = this.f۷۱۶۶g;
        int i4 = this.f۷۱۶۷h;
        int i5 = this.f۷۱۶۸i;
        List list = this.f۷۱۶۹j;
        v vVar = this.f۷۱۷۱l;
        A.j jVar = new A.j();
        jVar.f۶۵u = r3;
        jVar.f۶۶v = j3;
        jVar.f۶۷w = oVar;
        jVar.f۶۸x = cVar3;
        jVar.f۶۹y = i3;
        jVar.f۷۰z = z3;
        jVar.f۵۶A = i4;
        jVar.f۵۷B = i5;
        jVar.C = list;
        jVar.f۵۸D = cVar;
        jVar.f۵۹E = vVar;
        jVar.f۶۰F = cVar2;
        return jVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        A.j jVar = (A.j) pVar;
        v vVar = jVar.f۵۹E;
        v vVar2 = this.f۷۱۷۱l;
        boolean z3 = true;
        boolean z4 = !j.a(vVar2, vVar);
        jVar.f۵۹E = vVar2;
        if (!z4) {
            J j3 = jVar.f۶۶v;
            J j4 = this.f۷۱۶۲c;
            if (j4 == j3) {
                j4.getClass();
            } else if (j4.f۴۴۰a.b(j3.f۴۴۰a)) {
            }
            z3 = false;
        }
        jVar.I0(z3, jVar.N0(this.f۷۱۶۱b), jVar.M0(this.f۷۱۶۲c, this.f۷۱۶۸i, this.f۷۱۶۷h, this.f۷۱۶۶g, this.f۷۱۶۳d, this.f۷۱۶۵f), jVar.L0(this.f۷۱۶۴e, this.f۷۱۷۲m));
    }
}
