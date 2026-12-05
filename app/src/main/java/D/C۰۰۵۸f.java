package D;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p۰۴۶n.O;
import p۰۴۶n.P;

/* JADX INFO: renamed from: D.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۵۸f implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۷۵۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۵۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y0 f۷۵۸c;

    public C۰۰۵۸f(boolean z3, float f3, InterfaceC۰۱۸۲d0 r3) {
        this.f۷۵۶a = z3;
        this.f۷۵۷b = f3;
        this.f۷۵۸c = r3;
    }

    @Override // p۰۴۶n.O
    public final P a(p۰۵۵q.k kVar, C۰۲۰۷q r13) {
        long jB;
        r13.Z(988743187);
        z zVar = (z) r13.l(B.f۷۱۶a);
        Y0 y3 = this.f۷۵۸c;
        if (((p۰۰۱a0.u) y3.getValue()).f۶۹۸۴a != p۰۰۱a0.u.f۶۹۸۲g) {
            r13.Z(-303571590);
            r13.r(false);
            jB = ((p۰۰۱a0.u) y3.getValue()).f۶۹۸۴a;
        } else {
            r13.Z(-303521246);
            jB = zVar.b(r13);
            r13.r(false);
        }
        InterfaceC۰۱۸۲d0 r8 = C۰۱۸۱d.R(new p۰۰۱a0.u(jB), r13);
        InterfaceC۰۱۸۲d0 r9 = C۰۱۸۱d.R(zVar.a(r13), r13);
        r13.Z(331259447);
        ViewGroup viewGroupB = C.b((View) r13.l(AndroidCompositionLocals_androidKt.f۷۲۵۱f));
        boolean zG = r13.g(kVar) | r13.g(this) | r13.g(viewGroupB);
        Object objP = r13.P();
        Object obj = C۰۱۹۹m.f۲۷۷۱a;
        if (zG || objP == obj) {
            objP = new C۰۰۵۳a(this.f۷۵۶a, this.f۷۵۷b, r8, r9, viewGroupB);
            r13.j0(objP);
        }
        C۰۰۵۳a r3 = (C۰۰۵۳a) objP;
        r13.r(false);
        boolean zG2 = r13.g(kVar) | r13.i(r3);
        Object objP2 = r13.P();
        if (zG2 || objP2 == obj) {
            objP2 = new C۰۰۵۹g(kVar, r3, null);
            r13.j0(objP2);
        }
        C۰۱۸۱d.f(r3, kVar, (p۰۴۱l2.e) objP2, r13);
        r13.r(false);
        return r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۵۸f)) {
            return false;
        }
        C۰۰۵۸f r5 = (C۰۰۵۸f) obj;
        return this.f۷۵۶a == r5.f۷۵۶a && N0.e.a(this.f۷۵۷b, r5.f۷۵۷b) && p۰۴۵m2.j.a(this.f۷۵۸c, r5.f۷۵۸c);
    }

    public final int hashCode() {
        return this.f۷۵۸c.hashCode() + p۰۳۸l.H.a(this.f۷۵۷b, Boolean.hashCode(this.f۷۵۶a) * 31, 31);
    }
}
