package O1;

import H.C۰۲۰۷q;
import com.youdidking.nightlineng.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: renamed from: O1.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۸۶m2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۷۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۷۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۷۰۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۷۱۰k;

    public /* synthetic */ C۰۳۸۶m2(p۰۴۱l2.a aVar, p۰۴۱l2.a aVar2, p۰۴۱l2.a aVar3, int i3) {
        this.f۵۷۰۷h = i3;
        this.f۵۷۰۸i = aVar;
        this.f۵۷۰۹j = aVar2;
        this.f۵۷۱۰k = aVar3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        switch (this.f۵۷۰۷h) {
            case 0:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r8.F()) {
                    r8.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.tools_kicker, r8), r8, 0);
                    p۰۵۳o2.a.r(R.drawable.nl_ic_gauge, R.string.desk_paneltools, R.string.desk_paneltools_sub, this.f۵۷۰۸i, r8, 0);
                    p۰۵۳o2.a.r(R.drawable.nl_ic_install, R.string.desk_install, R.string.desk_install_sub, this.f۵۷۰۹j, r8, 0);
                    p۰۵۳o2.a.r(R.drawable.nl_ic_logs, R.string.desk_wire, R.string.desk_wire_sub, this.f۵۷۱۰k, r8, 0);
                }
                break;
            default:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-1541518403, new C۰۳۸۶m2(this.f۵۷۰۸i, this.f۵۷۰۹j, this.f۵۷۱۰k, 0), r3), r3, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
