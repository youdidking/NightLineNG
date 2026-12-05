package androidx.compose.foundation.gestures;

import T.p;
import p۰۳۸l.H;
import p۰۴۱l2.f;
import p۰۴۵m2.j;
import p۰۵۴p.C۰۶۷۳e;
import p۰۵۴p.X;
import p۰۵۵q.l;
import p۰۶۲s0.U;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class DraggableElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f۷۰۷۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f۷۰۷۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۷۰۷۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f۷۰۷۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۷۰۷۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f۷۰۷۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f۷۰۸۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f۷۰۸۱i;

    public DraggableElement(s sVar, boolean z3, l lVar, boolean z4, f fVar, f fVar2, boolean z5) {
        X x3 = X.f۹۷۹۵h;
        this.f۷۰۷۴b = sVar;
        this.f۷۰۷۵c = x3;
        this.f۷۰۷۶d = z3;
        this.f۷۰۷۷e = lVar;
        this.f۷۰۷۸f = z4;
        this.f۷۰۷۹g = fVar;
        this.f۷۰۸۰h = fVar2;
        this.f۷۰۸۱i = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return j.a(this.f۷۰۷۴b, draggableElement.f۷۰۷۴b) && this.f۷۰۷۵c == draggableElement.f۷۰۷۵c && this.f۷۰۷۶d == draggableElement.f۷۰۷۶d && j.a(this.f۷۰۷۷e, draggableElement.f۷۰۷۷e) && this.f۷۰۷۸f == draggableElement.f۷۰۷۸f && j.a(this.f۷۰۷۹g, draggableElement.f۷۰۷۹g) && j.a(this.f۷۰۸۰h, draggableElement.f۷۰۸۰h) && this.f۷۰۸۱i == draggableElement.f۷۰۸۱i;
    }

    public final int hashCode() {
        int iC = H.c((this.f۷۰۷۵c.hashCode() + (this.f۷۰۷۴b.hashCode() * 31)) * 31, 31, this.f۷۰۷۶d);
        l lVar = this.f۷۰۷۷e;
        return Boolean.hashCode(this.f۷۰۸۱i) + ((this.f۷۰۸۰h.hashCode() + ((this.f۷۰۷۹g.hashCode() + H.c((iC + (lVar != null ? lVar.hashCode() : 0)) * 31, 31, this.f۷۰۷۸f)) * 31)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        C۰۶۷۳e r3 = C۰۶۷۳e.f۹۸۴۹k;
        boolean z3 = this.f۷۰۷۶d;
        l lVar = this.f۷۰۷۷e;
        X x3 = this.f۷۰۷۵c;
        p۰۵۴p.U u3 = new p۰۵۴p.U(r3, z3, lVar, x3);
        u3.f۹۷۶۲E = this.f۷۰۷۴b;
        u3.f۹۷۶۳F = x3;
        u3.f۹۷۶۴G = this.f۷۰۷۸f;
        u3.f۹۷۶۵H = this.f۷۰۷۹g;
        u3.f۹۷۶۶I = this.f۷۰۸۰h;
        u3.f۹۷۶۷J = this.f۷۰۸۱i;
        return u3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        boolean z3;
        boolean z4;
        p۰۵۴p.U u3 = (p۰۵۴p.U) pVar;
        C۰۶۷۳e r3 = C۰۶۷۳e.f۹۸۴۹k;
        s sVar = u3.f۹۷۶۲E;
        s sVar2 = this.f۷۰۷۴b;
        if (j.a(sVar, sVar2)) {
            z3 = false;
        } else {
            u3.f۹۷۶۲E = sVar2;
            z3 = true;
        }
        X x3 = u3.f۹۷۶۳F;
        X x4 = this.f۷۰۷۵c;
        if (x3 != x4) {
            u3.f۹۷۶۳F = x4;
            z3 = true;
        }
        boolean z5 = u3.f۹۷۶۷J;
        boolean z6 = this.f۷۰۸۱i;
        if (z5 != z6) {
            u3.f۹۷۶۷J = z6;
            z4 = true;
        } else {
            z4 = z3;
        }
        u3.f۹۷۶۵H = this.f۷۰۷۹g;
        u3.f۹۷۶۶I = this.f۷۰۸۰h;
        u3.f۹۷۶۴G = this.f۷۰۷۸f;
        u3.T0(r3, this.f۷۰۷۶d, this.f۷۰۷۷e, x4, z4);
    }
}
