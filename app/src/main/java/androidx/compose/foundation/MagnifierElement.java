package androidx.compose.foundation;

import B.f0;
import T.p;
import android.view.View;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۴۶n.X;
import p۰۴۶n.Y;
import p۰۴۶n.i0;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;
import p۰۸۸z0.t;

/* JADX INFO: loaded from: classes.dex */
public final class MagnifierElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۴۱l2.c f۷۰۴۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p۰۴۱l2.c f۷۰۴۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p۰۴۱l2.c f۷۰۴۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۷۰۴۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۷۰۴۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f۷۰۵۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۷۰۵۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f۷۰۵۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f۷۰۵۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f۷۰۵۴k;

    public MagnifierElement(f0 f0Var, p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2, float f3, boolean z3, long j3, float f4, float f5, boolean z4, i0 i0Var) {
        this.f۷۰۴۵b = f0Var;
        this.f۷۰۴۶c = cVar;
        this.f۷۰۴۷d = cVar2;
        this.f۷۰۴۸e = f3;
        this.f۷۰۴۹f = z3;
        this.f۷۰۵۰g = j3;
        this.f۷۰۵۱h = f4;
        this.f۷۰۵۲i = f5;
        this.f۷۰۵۳j = z4;
        this.f۷۰۵۴k = i0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.f۷۰۴۵b == magnifierElement.f۷۰۴۵b && this.f۷۰۴۶c == magnifierElement.f۷۰۴۶c && this.f۷۰۴۸e == magnifierElement.f۷۰۴۸e && this.f۷۰۴۹f == magnifierElement.f۷۰۴۹f && this.f۷۰۵۰g == magnifierElement.f۷۰۵۰g && N0.e.a(this.f۷۰۵۱h, magnifierElement.f۷۰۵۱h) && N0.e.a(this.f۷۰۵۲i, magnifierElement.f۷۰۵۲i) && this.f۷۰۵۳j == magnifierElement.f۷۰۵۳j && this.f۷۰۴۷d == magnifierElement.f۷۰۴۷d && j.a(this.f۷۰۵۴k, magnifierElement.f۷۰۵۴k);
    }

    public final int hashCode() {
        int iHashCode = this.f۷۰۴۵b.hashCode() * 31;
        p۰۴۱l2.c cVar = this.f۷۰۴۶c;
        int iC = H.c(H.a(this.f۷۰۵۲i, H.a(this.f۷۰۵۱h, H.b(H.c(H.a(this.f۷۰۴۸e, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f۷۰۴۹f), 31, this.f۷۰۵۰g), 31), 31), 31, this.f۷۰۵۳j);
        p۰۴۱l2.c cVar2 = this.f۷۰۴۷d;
        return this.f۷۰۵۴k.hashCode() + ((iC + (cVar2 != null ? cVar2.hashCode() : 0)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new X((f0) this.f۷۰۴۵b, this.f۷۰۴۶c, this.f۷۰۴۷d, this.f۷۰۴۸e, this.f۷۰۴۹f, this.f۷۰۵۰g, this.f۷۰۵۱h, this.f۷۰۵۲i, this.f۷۰۵۳j, this.f۷۰۵۴k);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        X x3 = (X) pVar;
        float f3 = x3.f۹۳۸۱x;
        long j3 = x3.f۹۳۸۳z;
        float f4 = x3.f۹۳۶۷A;
        boolean z3 = x3.f۹۳۸۲y;
        float f5 = x3.f۹۳۶۸B;
        boolean z4 = x3.C;
        i0 i0Var = x3.f۹۳۶۹D;
        View view = x3.f۹۳۷۰E;
        N0.b bVar = x3.f۹۳۷۱F;
        x3.f۹۳۷۸u = this.f۷۰۴۵b;
        x3.f۹۳۷۹v = this.f۷۰۴۶c;
        float f6 = this.f۷۰۴۸e;
        x3.f۹۳۸۱x = f6;
        boolean z5 = this.f۷۰۴۹f;
        x3.f۹۳۸۲y = z5;
        long j4 = this.f۷۰۵۰g;
        x3.f۹۳۸۳z = j4;
        float f7 = this.f۷۰۵۱h;
        x3.f۹۳۶۷A = f7;
        float f8 = this.f۷۰۵۲i;
        x3.f۹۳۶۸B = f8;
        boolean z6 = this.f۷۰۵۳j;
        x3.C = z6;
        x3.f۹۳۸۰w = this.f۷۰۴۷d;
        i0 i0Var2 = this.f۷۰۵۴k;
        x3.f۹۳۶۹D = i0Var2;
        View viewV = AbstractC۰۷۷۲g.v(x3);
        N0.b bVar2 = AbstractC۰۷۷۲g.t(x3).f۱۰۴۹۶x;
        if (x3.f۹۳۷۲G != null) {
            t tVar = Y.f۹۳۸۴a;
            if (((!Float.isNaN(f6) || !Float.isNaN(f3)) && f6 != f3 && !i0Var2.a()) || j4 != j3 || !N0.e.a(f7, f4) || !N0.e.a(f8, f5) || z5 != z3 || z6 != z4 || !j.a(i0Var2, i0Var) || !viewV.equals(view) || !j.a(bVar2, bVar)) {
                x3.J0();
            }
        }
        x3.K0();
    }
}
