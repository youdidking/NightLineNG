package E;

import F.AbstractC۰۱۵۶t;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import com.youdidking.nightlineng.R;

/* JADX INFO: renamed from: E.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۸۲h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۰۸۲h f۱۴۶۰a = new C۰۰۸۲h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f۱۴۶۱b;

    static {
        float f3 = G.k.f۲۲۸۲a;
        float f4 = G.k.f۲۲۸۴c;
        f۱۴۶۱b = 640;
    }

    public final void a(T.q qVar, float f3, float f4, p۰۰۱a0.O o3, long j3, C۰۲۰۷q r29, int i3) {
        T.q qVar2;
        float f5;
        float f6;
        p۰۰۱a0.O o4;
        long jD;
        T.q qVar3;
        p۰۰۱a0.O o5;
        long j4;
        float f7;
        float f8;
        r29.b0(-1364277227);
        int i4 = i3 | 438;
        if ((i3 & 3072) == 0) {
            i4 = i3 | 1462;
        }
        if ((i3 & 24576) == 0) {
            i4 |= 8192;
        }
        if ((i4 & 9363) == 9362 && r29.F()) {
            r29.U();
            qVar3 = qVar;
            f7 = f3;
            f8 = f4;
            o5 = o3;
            j4 = j3;
        } else {
            r29.W();
            if ((i3 & 1) == 0 || r29.D()) {
                T.n nVar = T.n.f۶۴۶۹b;
                float f9 = G.k.f۲۲۸۳b;
                float f10 = G.k.f۲۲۸۲a;
                qVar2 = nVar;
                f5 = f9;
                f6 = f10;
                o4 = ((C۰۱۳۱x1) r29.l(AbstractC۰۱۳۴y1.f۱۷۹۹a)).f۱۷۹۳e;
                jD = AbstractC۰۱۱۷t.d(19, r29);
            } else {
                r29.U();
                qVar2 = qVar;
                f5 = f3;
                f6 = f4;
                o4 = o3;
                jD = j3;
            }
            r29.s();
            String strB = AbstractC۰۱۵۶t.b(R.string.m3c_bottom_sheet_drag_handle_description, r29);
            T.q qVarI = androidx.compose.foundation.layout.a.i(qVar2, 0.0f, B1.f۹۰۲a, 1);
            boolean zG = r29.g(strB);
            Object objP = r29.P();
            if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new C۰۰۷۳e(strB, 0);
                r29.j0(objP);
            }
            b2.a(p۰۸۸z0.l.a(qVarI, false, (p۰۴۱l2.c) objP), o4, jD, 0L, 0.0f, 0.0f, null, P.b.c(-1039573072, new C۰۰۷۶f(f5, f6), r29), r29, 12582912, 120);
            qVar3 = qVar2;
            o5 = o4;
            j4 = jD;
            f7 = f5;
            f8 = f6;
        }
        C۰۲۱۵u0 r9 = r29.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new C۰۰۷۹g(this, qVar3, f7, f8, o5, j4, i3);
        }
    }
}
