package E;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.C۰۴۵۷n;
import p۰۲۱g0.AbstractC۰۵۵۲b;
import p۰۲۱g0.C۰۵۵۶f;
import p۰۵۸r.AbstractC۰۷۵۶p;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T.q f۱۰۳۹a;

    static {
        T.n nVar = T.n.f۶۴۶۹b;
        float f3 = G.e.f۲۲۱۳a;
        f۱۰۳۹a = androidx.compose.foundation.layout.c.i(nVar, G.e.f۲۲۱۳a);
    }

    /* JADX WARN: Code duplicated, block: B:91:0x013b  */
    public static final void a(p۰۱۷f0.b bVar, String str, T.q qVar, long j3, C۰۲۰۷q r21, int i3, int i4) {
        int i5;
        long j4;
        C۰۴۵۶m r5;
        T.q qVarA;
        r21.b0(-2142239481);
        if ((i3 & 6) == 0) {
            i5 = (r21.i(bVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= r21.g(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= r21.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            j4 = j3;
            i5 |= ((i4 & 8) == 0 && r21.f(j4)) ? 2048 : 1024;
        } else {
            j4 = j3;
        }
        if ((i5 & 1171) == 1170 && r21.F()) {
            r21.U();
        } else {
            r21.W();
            if ((i3 & 1) != 0 && !r21.D()) {
                r21.U();
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                }
            } else if ((i4 & 8) != 0) {
                j4 = ((p۰۰۱a0.u) r21.l(A.f۸۸۹a)).f۶۹۸۴a;
                i5 &= -7169;
            }
            r21.s();
            boolean z3 = (((i5 & 7168) ^ 3072) > 2048 && r21.f(j4)) || (i5 & 3072) == 2048;
            Object objP = r21.P();
            H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
            if (z3 || objP == x3) {
                if (p۰۰۱a0.u.c(j4, p۰۰۱a0.u.f۶۹۸۲g)) {
                    r5 = null;
                } else {
                    r5 = new C۰۴۵۶m(j4, 5, Build.VERSION.SDK_INT >= 29 ? C۰۴۵۷n.f۶۹۷۰a.a(j4, 5) : new PorterDuffColorFilter(p۰۰۱a0.K.C(j4), p۰۰۱a0.K.F(5)));
                }
                objP = r5;
                r21.j0(objP);
            }
            C۰۴۵۶m r8 = (C۰۴۵۶m) objP;
            r21.Z(-2144891392);
            T.q qVar2 = T.n.f۶۴۶۹b;
            if (str != null) {
                boolean z4 = (i5 & 112) == 32;
                Object objP2 = r21.P();
                if (z4 || objP2 == x3) {
                    objP2 = new C۰۰۷۳e(str, 1);
                    r21.j0(objP2);
                }
                qVarA = p۰۸۸z0.l.a(qVar2, false, (p۰۴۱l2.c) objP2);
            } else {
                qVarA = qVar2;
            }
            r21.r(false);
            if (Z.f.a(bVar.d(), 9205357640488583168L)) {
                qVar2 = f۱۰۳۹a;
            } else {
                long jD = bVar.d();
                if (Float.isInfinite(Z.f.d(jD)) && Float.isInfinite(Z.f.b(jD))) {
                    qVar2 = f۱۰۳۹a;
                }
            }
            AbstractC۰۷۵۶p.a(androidx.compose.ui.draw.a.d(qVar.j(qVar2), bVar, r8).j(qVarA), r21, 0);
        }
        long j5 = j4;
        C۰۲۱۵u0 r9 = r21.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new M(bVar, str, qVar, j5, i3, i4);
        }
    }

    public static final void b(C۰۵۵۶f r15, String str, T.q qVar, long j3, C۰۲۰۷q r20, int i3) {
        int i4;
        T.q qVar2;
        int i5;
        long j4;
        T.q qVar3;
        long j5;
        r20.b0(-126890956);
        if ((i3 & 6) == 0) {
            i4 = (r20.g(r15) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r20.g(str) ? 32 : 16;
        }
        int i6 = i4 | 384;
        if ((i3 & 3072) == 0) {
            i6 = i4 | 1408;
        }
        if ((i6 & 1171) == 1170 && r20.F()) {
            r20.U();
            qVar3 = qVar;
            j5 = j3;
        } else {
            r20.W();
            if ((i3 & 1) == 0 || r20.D()) {
                qVar2 = T.n.f۶۴۶۹b;
                i5 = i6 & (-7169);
                j4 = ((p۰۰۱a0.u) r20.l(A.f۸۸۹a)).f۶۹۸۴a;
            } else {
                r20.U();
                i5 = i6 & (-7169);
                qVar2 = qVar;
                j4 = j3;
            }
            r20.s();
            a(AbstractC۰۵۵۲b.c(r15, r20), str, qVar2, j4, r20, (i5 & 112) | 8 | (i5 & 896), 0);
            qVar3 = qVar2;
            j5 = j4;
        }
        C۰۲۱۵u0 r7 = r20.v();
        if (r7 != null) {
            r7.f۲۸۶۳d = new L(r15, str, qVar3, j5, i3);
        }
    }
}
