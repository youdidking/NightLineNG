package androidx.compose.foundation.text.modifiers;

import A.e;
import A.n;
import B0.J;
import G0.o;
import T.p;
import p۰۰۱a0.v;
import p۰۳۶k0.c;
import p۰۳۸l.H;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۵۳o2.a;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۷۱۷۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f۷۱۷۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f۷۱۷۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۷۱۷۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۷۱۷۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۷۱۷۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۷۱۷۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f۷۱۸۰i;

    public TextStringSimpleElement(String str, J j3, o oVar, int i3, boolean z3, int i4, int i5, v vVar) {
        this.f۷۱۷۳b = str;
        this.f۷۱۷۴c = j3;
        this.f۷۱۷۵d = oVar;
        this.f۷۱۷۶e = i3;
        this.f۷۱۷۷f = z3;
        this.f۷۱۷۸g = i4;
        this.f۷۱۷۹h = i5;
        this.f۷۱۸۰i = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return j.a(this.f۷۱۸۰i, textStringSimpleElement.f۷۱۸۰i) && j.a(this.f۷۱۷۳b, textStringSimpleElement.f۷۱۷۳b) && j.a(this.f۷۱۷۴c, textStringSimpleElement.f۷۱۷۴c) && j.a(this.f۷۱۷۵d, textStringSimpleElement.f۷۱۷۵d) && a.Q(this.f۷۱۷۶e, textStringSimpleElement.f۷۱۷۶e) && this.f۷۱۷۷f == textStringSimpleElement.f۷۱۷۷f && this.f۷۱۷۸g == textStringSimpleElement.f۷۱۷۸g && this.f۷۱۷۹h == textStringSimpleElement.f۷۱۷۹h;
    }

    public final int hashCode() {
        int iC = (((H.c(AbstractC۰۶۲۱j.a(this.f۷۱۷۶e, (this.f۷۱۷۵d.hashCode() + ((this.f۷۱۷۴c.hashCode() + (this.f۷۱۷۳b.hashCode() * 31)) * 31)) * 31, 31), 31, this.f۷۱۷۷f) + this.f۷۱۷۸g) * 31) + this.f۷۱۷۹h) * 31;
        v vVar = this.f۷۱۸۰i;
        return iC + (vVar != null ? vVar.hashCode() : 0);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        n nVar = new n();
        nVar.f۸۲u = this.f۷۱۷۳b;
        nVar.f۸۳v = this.f۷۱۷۴c;
        nVar.f۸۴w = this.f۷۱۷۵d;
        nVar.f۸۵x = this.f۷۱۷۶e;
        nVar.f۸۶y = this.f۷۱۷۷f;
        nVar.f۸۷z = this.f۷۱۷۸g;
        nVar.f۷۷A = this.f۷۱۷۹h;
        nVar.f۷۸B = this.f۷۱۸۰i;
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        boolean z3;
        boolean z4;
        n nVar = (n) pVar;
        v vVar = nVar.f۷۸B;
        v vVar2 = this.f۷۱۸۰i;
        boolean z5 = true;
        boolean z6 = !j.a(vVar2, vVar);
        nVar.f۷۸B = vVar2;
        J j3 = this.f۷۱۷۴c;
        if (z6) {
            z3 = true;
        } else {
            J j4 = nVar.f۸۳v;
            if (j3 == j4) {
                j3.getClass();
            } else if (!j3.f۴۴۰a.b(j4.f۴۴۰a)) {
                z3 = true;
            }
            z3 = false;
        }
        String str = nVar.f۸۲u;
        String str2 = this.f۷۱۷۳b;
        if (j.a(str, str2)) {
            z4 = false;
        } else {
            nVar.f۸۲u = str2;
            nVar.f۸۱F = null;
            z4 = true;
        }
        boolean z7 = !nVar.f۸۳v.c(j3);
        nVar.f۸۳v = j3;
        int i3 = nVar.f۷۷A;
        int i4 = this.f۷۱۷۹h;
        if (i3 != i4) {
            nVar.f۷۷A = i4;
            z7 = true;
        }
        int i5 = nVar.f۸۷z;
        int i6 = this.f۷۱۷۸g;
        if (i5 != i6) {
            nVar.f۸۷z = i6;
            z7 = true;
        }
        boolean z8 = nVar.f۸۶y;
        boolean z9 = this.f۷۱۷۷f;
        if (z8 != z9) {
            nVar.f۸۶y = z9;
            z7 = true;
        }
        o oVar = nVar.f۸۴w;
        o oVar2 = this.f۷۱۷۵d;
        if (!j.a(oVar, oVar2)) {
            nVar.f۸۴w = oVar2;
            z7 = true;
        }
        int i7 = nVar.f۸۵x;
        int i8 = this.f۷۱۷۶e;
        if (a.Q(i7, i8)) {
            z5 = z7;
        } else {
            nVar.f۸۵x = i8;
        }
        if (z4 || z5) {
            e eVarI0 = nVar.I0();
            String str3 = nVar.f۸۲u;
            J j5 = nVar.f۸۳v;
            o oVar3 = nVar.f۸۴w;
            int i9 = nVar.f۸۵x;
            boolean z10 = nVar.f۸۶y;
            int i10 = nVar.f۸۷z;
            int i11 = nVar.f۷۷A;
            eVarI0.f۲۸a = str3;
            eVarI0.f۲۹b = j5;
            eVarI0.f۳۰c = oVar3;
            eVarI0.f۳۱d = i9;
            eVarI0.f۳۲e = z10;
            eVarI0.f۳۳f = i10;
            eVarI0.f۳۴g = i11;
            eVarI0.f۳۷j = null;
            eVarI0.f۴۱n = null;
            eVarI0.f۴۲o = null;
            eVarI0.f۴۴q = -1;
            eVarI0.f۴۵r = -1;
            eVarI0.f۴۳p = c.S(0, 0, 0, 0);
            eVarI0.f۳۹l = p۰۰۰a.a.m(0, 0);
            eVarI0.f۳۸k = false;
        }
        if (nVar.f۶۴۸۲t) {
            if (z4 || (z3 && nVar.f۸۰E != null)) {
                AbstractC۰۷۷۲g.o(nVar);
            }
            if (z4 || z5) {
                AbstractC۰۷۷۲g.n(nVar);
                AbstractC۰۷۷۲g.m(nVar);
            }
            if (z3) {
                AbstractC۰۷۷۲g.m(nVar);
            }
        }
    }
}
