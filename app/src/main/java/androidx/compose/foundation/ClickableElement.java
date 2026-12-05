package androidx.compose.foundation;

import T.p;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۴۶n.C۰۶۶۱w;
import p۰۵۵q.l;
import p۰۶۲s0.U;
import p۰۸۸z0.g;

/* JADX INFO: loaded from: classes.dex */
final class ClickableElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f۷۰۳۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p۰۴۶n.U f۷۰۳۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۷۰۳۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f۷۰۳۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f۷۰۴۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p۰۴۱l2.a f۷۰۴۱g;

    public ClickableElement(l lVar, p۰۴۶n.U u3, boolean z3, String str, g gVar, p۰۴۱l2.a aVar) {
        this.f۷۰۳۶b = lVar;
        this.f۷۰۳۷c = u3;
        this.f۷۰۳۸d = z3;
        this.f۷۰۳۹e = str;
        this.f۷۰۴۰f = gVar;
        this.f۷۰۴۱g = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return j.a(this.f۷۰۳۶b, clickableElement.f۷۰۳۶b) && j.a(this.f۷۰۳۷c, clickableElement.f۷۰۳۷c) && this.f۷۰۳۸d == clickableElement.f۷۰۳۸d && j.a(this.f۷۰۳۹e, clickableElement.f۷۰۳۹e) && j.a(this.f۷۰۴۰f, clickableElement.f۷۰۴۰f) && this.f۷۰۴۱g == clickableElement.f۷۰۴۱g;
    }

    public final int hashCode() {
        l lVar = this.f۷۰۳۶b;
        int iHashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        p۰۴۶n.U u3 = this.f۷۰۳۷c;
        int iC = H.c((iHashCode + (u3 != null ? u3.hashCode() : 0)) * 31, 31, this.f۷۰۳۸d);
        String str = this.f۷۰۳۹e;
        int iHashCode2 = (iC + (str != null ? str.hashCode() : 0)) * 31;
        g gVar = this.f۷۰۴۰f;
        return this.f۷۰۴۱g.hashCode() + ((iHashCode2 + (gVar != null ? Integer.hashCode(gVar.f۱۲۳۵۸a) : 0)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new C۰۶۶۱w(this.f۷۰۳۶b, this.f۷۰۳۷c, this.f۷۰۳۸d, this.f۷۰۳۹e, this.f۷۰۴۰f, this.f۷۰۴۱g);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((C۰۶۶۱w) pVar).O0(this.f۷۰۳۶b, this.f۷۰۳۷c, this.f۷۰۳۸d, this.f۷۰۳۹e, this.f۷۰۴۰f, this.f۷۰۴۱g);
    }
}
