package p۰۶۱s;

import B.C۰۰۱۵l;
import E.C۰۰۹۵l0;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import P.b;
import Y0.d;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۴t.C۰۸۰۳f;
import p۰۶۴t.C۰۸۰۵h;
import p۰۶۴t.r;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f۱۰۳۳۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f۱۰۳۳۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f۱۰۳۴۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f۱۰۳۴۱d;

    public i(v vVar, g gVar, c cVar, C۰۰۱۵l r4) {
        this.f۱۰۳۳۸a = vVar;
        this.f۱۰۳۳۹b = gVar;
        this.f۱۰۳۴۰c = cVar;
        this.f۱۰۳۴۱d = r4;
    }

    public final void a(int i3, Object obj, C۰۲۰۷q r11, int i4) {
        int i5;
        r11.b0(-462424778);
        if ((i4 & 6) == 0) {
            i5 = (r11.e(i3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= r11.i(obj) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= r11.g(this) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && r11.F()) {
            r11.U();
        } else {
            d.c(obj, i3, this.f۱۰۳۳۸a.f۱۰۴۵۳q, b.c(-824725566, new C۰۰۹۵l0(i3, 5, this), r11), r11, ((i5 >> 3) & 14) | 3072 | ((i5 << 3) & 112));
        }
        C۰۲۱۵u0 r12 = r11.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new h(this, i3, obj, i4);
        }
    }

    public final Object b(int i3) {
        g gVar = this.f۱۰۳۳۹b;
        gVar.getClass();
        C۰۸۰۵h r3 = gVar.f۱۰۳۳۳a.f(i3);
        return ((f) r3.f۱۰۹۵۳c).f۱۰۳۳۱b.i(Integer.valueOf(i3 - r3.f۱۰۹۵۱a));
    }

    public final int c() {
        g gVar = this.f۱۰۳۳۹b;
        gVar.getClass();
        return gVar.f۱۰۳۳۳a.f۳۲۰a;
    }

    public final Object d(int i3) {
        Object objI;
        Object objB = this.f۱۰۳۴۱d.b(i3);
        if (objB != null) {
            return objB;
        }
        g gVar = this.f۱۰۳۳۹b;
        gVar.getClass();
        C۰۸۰۵h r3 = gVar.f۱۰۳۳۳a.f(i3);
        int i4 = i3 - r3.f۱۰۹۵۱a;
        c cVar = ((f) r3.f۱۰۹۵۳c).f۱۰۳۳۰a;
        return (cVar == null || (objI = cVar.i(Integer.valueOf(i4))) == null) ? new C۰۸۰۳f(i3) : objI;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return j.a(this.f۱۰۳۳۹b, ((i) obj).f۱۰۳۳۹b);
    }

    public final int hashCode() {
        return this.f۱۰۳۳۹b.hashCode();
    }
}
