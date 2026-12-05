package p۰۴۲m;

import E.C۰۰۹۵l0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import H.X;
import J.d;
import p۰۴۱l2.e;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۸۹۵۱a = new d(new E[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۹۸l0 f۸۹۵۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f۸۹۵۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۱۹۸l0 f۸۹۵۴d;

    public H() {
        Boolean bool = Boolean.FALSE;
        X x3 = X.f۲۷۲۶m;
        this.f۸۹۵۲b = C۰۱۸۱d.O(bool, x3);
        this.f۸۹۵۳c = Long.MIN_VALUE;
        this.f۸۹۵۴d = C۰۱۸۱d.O(Boolean.TRUE, x3);
    }

    public final void a(int i3, C۰۲۰۷q r8) {
        int i4;
        r8.b0(-318043801);
        if ((i3 & 6) == 0) {
            i4 = (r8.i(this) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r8.F()) {
            r8.U();
        } else {
            Object objP = r8.P();
            X x3 = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == x3) {
                objP = C۰۱۸۱d.O(null, X.f۲۷۲۶m);
                r8.j0(objP);
            }
            InterfaceC۰۱۸۲d0 r3 = (InterfaceC۰۱۸۲d0) objP;
            if (((Boolean) this.f۸۹۵۴d.getValue()).booleanValue() || ((Boolean) this.f۸۹۵۲b.getValue()).booleanValue()) {
                r8.Z(1719915818);
                boolean zI = r8.i(this);
                Object objP2 = r8.P();
                if (zI || objP2 == x3) {
                    objP2 = new G(r3, this, null);
                    r8.j0(objP2);
                }
                C۰۱۸۱d.e(r8, this, (e) objP2);
            } else {
                r8.Z(1721436120);
            }
            r8.r(false);
        }
        C۰۲۱۵u0 r9 = r8.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new C۰۰۹۵l0(i3, 3, this);
        }
    }
}
