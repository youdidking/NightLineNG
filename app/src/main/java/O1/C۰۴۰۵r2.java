package O1;

import H.C۰۲۰۷q;
import com.youdidking.nightlineng.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: renamed from: O1.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۰۵r2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۸۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۸۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۸۲۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۸۲۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۸۲۸l;

    public /* synthetic */ C۰۴۰۵r2(p۰۴۱l2.a aVar, p۰۴۱l2.a aVar2, p۰۴۱l2.a aVar3, p۰۴۱l2.a aVar4, int i3) {
        this.f۵۸۲۴h = i3;
        this.f۵۸۲۵i = aVar;
        this.f۵۸۲۶j = aVar2;
        this.f۵۸۲۷k = aVar3;
        this.f۵۸۲۸l = aVar4;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        switch (this.f۵۸۲۴h) {
            case 0:
                C۰۲۰۷q r12 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r12.F()) {
                    r12.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.advanced_kicker, r12), r12, 0);
                    p۰۵۳o2.a.r(R.drawable.nl_ic_xray, R.string.desk_xray, R.string.desk_xray_sub, this.f۵۸۲۵i, r12, 0);
                    p۰۵۳o2.a.r(R.drawable.nl_ic_singbox, R.string.desk_singbox, R.string.desk_singbox_sub, this.f۵۸۲۶j, r12, 0);
                    p۰۵۳o2.a.r(R.drawable.nl_ic_shield, R.string.desk_alan, R.string.desk_alan_sub, this.f۵۸۲۷k, r12, 0);
                    p۰۵۳o2.a.r(R.drawable.nl_ic_refresh, R.string.desk_cores_assets, R.string.desk_cores_assets_sub, this.f۵۸۲۸l, r12, 0);
                }
                break;
            default:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1862374271, new C۰۴۰۵r2(this.f۵۸۲۵i, this.f۵۸۲۶j, this.f۵۸۲۷k, this.f۵۸۲۸l, 0), r3), r3, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
