package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.C۰۷۶۱v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class N2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۰۲۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۵۰۲۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۲۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۲۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۳۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۰۳۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۳۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۳۳o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۳۴p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۳۵q;

    public /* synthetic */ N2(boolean z3, String str, String str2, InterfaceC۰۱۸۲d0 r4, B2.e eVar, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, InterfaceC۰۱۸۲d0 r8, InterfaceC۰۱۸۲d0 r9, int i3) {
        this.f۵۰۲۶h = i3;
        this.f۵۰۲۷i = z3;
        this.f۵۰۲۸j = str;
        this.f۵۰۲۹k = str2;
        this.f۵۰۳۰l = r4;
        this.f۵۰۳۱m = eVar;
        this.f۵۰۳۲n = r6;
        this.f۵۰۳۳o = r7;
        this.f۵۰۳۴p = r8;
        this.f۵۰۳۵q = r9;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        InterfaceC۰۸۸۲y r3 = this.f۵۰۳۱m;
        switch (this.f۵۰۲۶h) {
            case 0:
                C۰۲۰۷q r12 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r12.F()) {
                    r12.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.desk_paneltools, r12), r12, 0);
                    if (!this.f۵۰۲۷i) {
                        r12.Z(1160920765);
                        p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.panel_none_note, r12), r12, 0);
                        r12.r(false);
                    } else {
                        r12.Z(1161091141);
                        G1.d dVarA = G1.f.a(r12);
                        String strL = p۰۶۸u.k.l(R.string.panel_health_latency, r12);
                        List list = S2.f۵۱۸۵a;
                        InterfaceC۰۱۸۲d0 r13 = this.f۵۰۳۲n;
                        String str = (String) r13.getValue();
                        String str2 = this.f۵۰۲۸j;
                        if (str == null) {
                            str = str2;
                        }
                        String str3 = (String) r13.getValue();
                        String str4 = this.f۵۰۲۹k;
                        p۰۰۰a.a.l(strL, str, true, p۰۴۵m2.j.a(str3, str4) ? new p۰۰۱a0.u(dVarA.f۲۴۸۶c) : null, r12, 384, 0);
                        String strL2 = p۰۶۸u.k.l(R.string.conn_country, r12);
                        InterfaceC۰۱۸۲d0 r11 = this.f۵۰۳۳o;
                        String str5 = (String) r11.getValue();
                        if (str5 == null) {
                            str5 = str2;
                        }
                        p۰۰۰a.a.l(strL2, str5, true, p۰۴۵m2.j.a((String) r11.getValue(), str4) ? new p۰۰۱a0.u(dVarA.f۲۴۸۶c) : null, r12, 384, 0);
                        String strL3 = p۰۶۸u.k.l(R.string.speed_probe, r12);
                        InterfaceC۰۱۸۲d0 r14 = this.f۵۰۳۴p;
                        String str6 = (String) r14.getValue();
                        if (str6 == null) {
                            str6 = str2;
                        }
                        p۰۰۰a.a.l(strL3, str6, true, p۰۴۵m2.j.a((String) r14.getValue(), str4) ? new p۰۰۱a0.u(dVarA.f۲۴۸۶c) : null, r12, 384, 0);
                        AbstractC۰۷۴۵e.a(r12, androidx.compose.foundation.layout.c.e(T.n.f۶۴۶۹b, 8));
                        InterfaceC۰۱۸۲d0 r4 = this.f۵۰۳۰l;
                        String strL4 = p۰۶۸u.k.l(((Boolean) r4.getValue()).booleanValue() ? R.string.updating_word : R.string.run_word, r12);
                        r12.Z(176041865);
                        boolean zG = r12.g(r4) | r12.i(r3) | r12.g(r13) | r12.g(str4) | r12.g(r11) | r12.g(r14);
                        Object objP = r12.P();
                        if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                            objP = new C۰۳۹۶p0((B2.e) r3, this.f۵۰۳۵q, this.f۵۰۳۰l, this.f۵۰۳۲n, this.f۵۰۲۹k, this.f۵۰۳۳o, this.f۵۰۳۴p);
                            r12.j0(objP);
                        }
                        r12.r(false);
                        p۰۰۰a.a.y(strL4, (p۰۴۱l2.a) objP, false, null, r12, 0, 12);
                        r12.r(false);
                    }
                }
                break;
            default:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r8.F()) {
                    r8.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(349050477, new N2(this.f۵۰۲۷i, this.f۵۰۲۸j, this.f۵۰۲۹k, this.f۵۰۳۰l, (B2.e) r3, this.f۵۰۳۲n, this.f۵۰۳۳o, this.f۵۰۳۴p, this.f۵۰۳۵q, 0), r8), r8, 384, 3);
                }
                break;
        }
        return nVar;
    }
}
