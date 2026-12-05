package O1;

import H.C۰۲۰۷q;
import com.youdidking.nightlineng.R;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: renamed from: O1.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۸۰l0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۵۷۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۵۷۶i;

    public /* synthetic */ C۰۳۸۰l0(String str, int i3) {
        this.f۵۵۷۵h = i3;
        this.f۵۵۷۶i = str;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f۵۵۷۵h) {
            case 0:
                C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r9.F()) {
                    r9.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.assets_cores_kicker, r9), r9, 0);
                    p۰۰۰a.a.l("Xray-core", "26.11.9", true, null, r9, 390, 8);
                    p۰۰۰a.a.l("sing-box", "1.14.7", true, null, r9, 390, 8);
                    r9.Z(-390100793);
                    String strL = this.f۵۵۷۶i;
                    if (strL == null) {
                        strL = p۰۶۸u.k.l(R.string.core_bundled, r9);
                    }
                    r9.r(false);
                    p۰۰۰a.a.l("Mihomo (Clash.Meta)", strL, true, null, r9, 390, 8);
                    p۰۰۰a.a.l("Aether", "2.4.0", true, null, r9, 390, 8);
                    p۰۰۰a.a.l("usque (MASQUE)", "4.2.1", true, null, r9, 390, 8);
                    p۰۰۰a.a.d(A.k.f(T.n.f۶۴۶۹b, 6, r9, R.string.how_updates_body, r9), r9, 0);
                }
                break;
            default:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-2011215858, new C۰۳۸۰l0(this.f۵۵۷۶i, 0), r3), r3, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
