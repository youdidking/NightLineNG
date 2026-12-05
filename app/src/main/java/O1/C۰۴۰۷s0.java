package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import com.youdidking.nightlineng.R;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.C۰۷۶۱v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۰۷s0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۸۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۸۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۸۳۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۸۳۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۳۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۳۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۳۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Context f۵۸۳۸p;

    public /* synthetic */ C۰۴۰۷s0(String str, InterfaceC۰۱۸۲d0 r3, B2.e eVar, InterfaceC۰۱۸۲d0 r4, String str2, String str3, String str4, Context context, int i3) {
        this.f۵۸۳۰h = i3;
        this.f۵۸۳۱i = str;
        this.f۵۸۳۲j = r3;
        this.f۵۸۳۳k = eVar;
        this.f۵۸۳۴l = r4;
        this.f۵۸۳۵m = str2;
        this.f۵۸۳۶n = str3;
        this.f۵۸۳۷o = str4;
        this.f۵۸۳۸p = context;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        boolean z3;
        switch (this.f۵۸۳۰h) {
            case 0:
                C۰۷۶۱v r3 = (C۰۷۶۱v) obj;
                C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f(r3, "$this$PaperCard");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= r9.g(r3) ? 4 : 2;
                }
                int i3 = iIntValue;
                if ((i3 & 19) == 18 && r9.F()) {
                    r9.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.assets_app_kicker, r9), r9, 0);
                    String str = this.f۵۸۳۱i;
                    if (str == null) {
                        str = "—";
                    }
                    p۰۰۰a.a.l("NightLineNG", str, true, null, r9, 390, 8);
                    T.n nVar = T.n.f۶۴۶۹b;
                    float f3 = 6;
                    AbstractC۰۷۴۵e.a(r9, androidx.compose.foundation.layout.c.e(nVar, f3));
                    InterfaceC۰۱۸۲d0 r4 = this.f۵۸۳۲j;
                    String strL = p۰۶۸u.k.l(((Boolean) r4.getValue()).booleanValue() ? R.string.updating_word : R.string.app_update_check, r9);
                    r9.Z(-390041735);
                    boolean zG = r9.g(r4);
                    InterfaceC۰۸۸۲y r5 = this.f۵۸۳۳k;
                    boolean zI = zG | r9.i(r5);
                    InterfaceC۰۱۸۲d0 r15 = this.f۵۸۳۴l;
                    boolean zG2 = zI | r9.g(r15) | r9.g(this.f۵۸۳۵m) | r9.g(this.f۵۸۳۶n) | r9.g(this.f۵۸۳۷o);
                    Object objP = r9.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (zG2 || objP == x3) {
                        objP = new C۰۳۹۶p0((B2.e) r5, this.f۵۸۳۲j, this.f۵۸۳۱i, this.f۵۸۳۵m, this.f۵۸۳۶n, this.f۵۸۳۷o, this.f۵۸۳۴l);
                        r9.j0(objP);
                    }
                    r9.r(false);
                    p۰۰۰a.a.y(strL, (p۰۴۱l2.a) objP, false, androidx.compose.foundation.layout.c.c(nVar, 1.0f), r9, 3072, 4);
                    String str2 = (String) r15.getValue();
                    r9.Z(-390013191);
                    if (str2 == null) {
                        z3 = false;
                    } else {
                        AbstractC۰۷۴۵e.a(r9, androidx.compose.foundation.layout.c.e(nVar, f3));
                        z3 = false;
                        p۰۰۰a.a.d(str2, r9, 0);
                    }
                    r9.r(z3);
                    String strT = A.k.t(nVar, 8, r9, R.string.app_update_open, r9);
                    r9.Z(-390003971);
                    boolean z4 = (i3 & 14) == 4;
                    Context context = this.f۵۸۳۸p;
                    boolean zI2 = z4 | r9.i(context);
                    Object objP2 = r9.P();
                    if (zI2 || objP2 == x3) {
                        objP2 = new C۰۴۰۰q0(r3, context, 0);
                        r9.j0(objP2);
                    }
                    r9.r(false);
                    p۰۰۰a.a.B(strT, (p۰۴۱l2.a) objP2, androidx.compose.foundation.layout.c.c(nVar, 1.0f), r9, 384, 0);
                }
                break;
            default:
                C۰۲۰۷q r6 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r6.F()) {
                    r6.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-870672246, new C۰۴۰۷s0(this.f۵۸۳۱i, this.f۵۸۳۲j, (B2.e) this.f۵۸۳۳k, this.f۵۸۳۴l, this.f۵۸۳۵m, this.f۵۸۳۶n, this.f۵۸۳۷o, this.f۵۸۳۸p, 0), r6), r6, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
