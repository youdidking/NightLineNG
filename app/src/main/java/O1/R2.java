package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۵۸r.C۰۷۶۱v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class R2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۱۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۵۱۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۱۶۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f۵۱۶۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۱۶۵l;

    public /* synthetic */ R2(boolean z3, B2.e eVar, Context context, InterfaceC۰۱۸۲d0 r4, int i3) {
        this.f۵۱۶۱h = i3;
        this.f۵۱۶۲i = z3;
        this.f۵۱۶۳j = eVar;
        this.f۵۱۶۴k = context;
        this.f۵۱۶۵l = r4;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        H.Y0 y3 = this.f۵۱۶۵l;
        InterfaceC۰۸۸۲y r3 = this.f۵۱۶۳j;
        switch (this.f۵۱۶۱h) {
            case 0:
                C۰۲۰۷q r14 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r14.F()) {
                    r14.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.private_doh, r14), r14, 0);
                    String strL = p۰۶۸u.k.l(R.string.private_doh, r14);
                    List list = S2.f۵۱۸۵a;
                    boolean z3 = ((H1.o) y3.getValue()).f۳۱۹۵I;
                    r14.Z(176190984);
                    Object objP = r14.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (objP == x3) {
                        objP = new C۰۴۰۲q2(2);
                        r14.j0(objP);
                    }
                    r14.r(false);
                    p۰۰۰a.a.G(strL, z3, (p۰۴۱l2.c) objP, null, false, r14, 384, 24);
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.private_doh_note, r14), r14, 0);
                    T.n nVar2 = T.n.f۶۴۶۹b;
                    p۰۰۰a.a.n(A.k.f(nVar2, 6, r14, R.string.sub_profile, r14), r14, 0);
                    List listS = Z1.o.S(p۰۶۸u.k.l(R.string.panel_profile_baseline, r14), p۰۶۸u.k.l(R.string.panel_profile_fragment, r14));
                    int i3 = ((H1.o) y3.getValue()).f۳۲۵۲u == I1.Y0.f۳۶۴۱i ? 1 : 0;
                    r14.Z(176209985);
                    Object objP2 = r14.P();
                    if (objP2 == x3) {
                        objP2 = new C۰۴۰۲q2(3);
                        r14.j0(objP2);
                    }
                    r14.r(false);
                    p۰۰۰a.a.C(listS, i3, (p۰۴۱l2.c) objP2, null, r14, 384);
                    if (this.f۵۱۶۲i) {
                        String strF = A.k.f(nVar2, 10, r14, R.string.press_pass, r14);
                        r14.Z(176225400);
                        boolean zI = r14.i(r3);
                        Context context = this.f۵۱۶۴k;
                        boolean zI2 = zI | r14.i(context);
                        Object objP3 = r14.P();
                        if (zI2 || objP3 == x3) {
                            objP3 = new M1.k((B2.e) r3, 9, context);
                            r14.j0(objP3);
                        }
                        r14.r(false);
                        p۰۰۰a.a.B(strF, (p۰۴۱l2.a) objP3, androidx.compose.foundation.layout.c.c(nVar2, 1.0f), r14, 384, 0);
                    }
                }
                break;
            default:
                C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r9.F()) {
                    r9.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-1984007191, new R2(this.f۵۱۶۲i, (B2.e) r3, this.f۵۱۶۴k, (InterfaceC۰۱۸۲d0) y3, 0), r9), r9, 384, 3);
                }
                break;
        }
        return nVar;
    }
}
