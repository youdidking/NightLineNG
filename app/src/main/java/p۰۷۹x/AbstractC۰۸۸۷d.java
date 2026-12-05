package p۰۷۹x;

import B.InterfaceC۰۰۱۷n;
import F.I;
import F.M;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import T.b;
import T.n;
import T.q;
import p۰۴۱l2.c;
import p۰۵۳o2.a;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۸۸z0.l;

/* JADX INFO: renamed from: x.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۸۷d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f۱۱۹۲۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f۱۱۹۲۳b;

    static {
        float f3 = 25;
        f۱۱۹۲۲a = f3;
        f۱۱۹۲۳b = (f3 * 2.0f) / 2.4142137f;
    }

    public static final void a(InterfaceC۰۰۱۷n r9, q qVar, long j3, C۰۲۰۷q r13, int i3) {
        int i4;
        int i5;
        r13.b0(1776202187);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? r13.g(r9) : r13.i(r9) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r13.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= 128;
        }
        if ((i4 & 147) == 146 && r13.F()) {
            r13.U();
        } else {
            r13.W();
            if ((i3 & 1) == 0 || r13.D()) {
                i5 = i4 & (-897);
                j3 = 9205357640488583168L;
            } else {
                r13.U();
                i5 = i4 & (-897);
            }
            r13.s();
            int i6 = i5 & 14;
            boolean z3 = i6 == 4 || ((i5 & 8) != 0 && r13.i(r9));
            Object objP = r13.P();
            if (z3 || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new C۰۷۶۶a(13, r9);
                r13.j0(objP);
            }
            a.i(r9, b.f۶۴۴۲i, P.b.c(-1653527038, new M(2, j3, l.a(qVar, false, (c) objP)), r13), r13, i6 | 432);
        }
        long j4 = j3;
        C۰۲۱۵u0 r11 = r13.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new I(r9, qVar, j4, i3);
        }
    }

    public static final void b(q qVar, C۰۲۰۷q r4, int i3, int i4) {
        int i5;
        r4.b0(694251107);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (r4.g(qVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i5 & 3) == 2 && r4.F()) {
            r4.U();
        } else {
            if (i6 != 0) {
                qVar = n.f۶۴۶۹b;
            }
            AbstractC۰۷۴۵e.a(r4, T.a.b(androidx.compose.foundation.layout.c.j(qVar, f۱۱۹۲۳b, f۱۱۹۲۲a), C۰۸۸۶c.f۱۱۹۱۲i));
        }
        C۰۲۱۵u0 r5 = r4.v();
        if (r5 != null) {
            r5.f۲۸۶۳d = new C۰۸۸۴a(qVar, i3, i4);
        }
    }
}
