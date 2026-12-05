package O1;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import android.content.Context;
import com.youdidking.nightlineng.R;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class F2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۸۵۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۴۸۵۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۸۵۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۴۸۵۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f۴۸۶۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۶۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۶۲n;

    public /* synthetic */ F2(B2.e eVar, InterfaceC۰۱۸۲d0 r3, String str, Context context, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, int i3) {
        this.f۴۸۵۶h = i3;
        this.f۴۸۵۷i = eVar;
        this.f۴۸۵۸j = r3;
        this.f۴۸۵۹k = str;
        this.f۴۸۶۰l = context;
        this.f۴۸۶۱m = r5;
        this.f۴۸۶۲n = r6;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        H.Y0 y3 = this.f۴۸۵۸j;
        InterfaceC۰۸۸۲y r3 = this.f۴۸۵۷i;
        switch (this.f۴۸۵۶h) {
            case 0:
                C۰۲۰۷q r13 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r13.F()) {
                    r13.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.history_backups, r13), r13, 0);
                    p۰۰۰a.a.l(p۰۶۸u.k.l(R.string.app_backup, r13), p۰۶۸u.k.l(R.string.export_word, r13), false, null, r13, 384, 8);
                    C۰۷۴۴d r6 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    float f3 = 8;
                    C۰۷۴۹i r7 = new C۰۷۴۹i(f3);
                    T.n nVar2 = T.n.f۶۴۶۹b;
                    p۰۵۸r.T tA = p۰۵۸r.S.a(r7, T.b.f۶۴۵۰q, r13, 6);
                    int i3 = r13.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r8 = r13.n();
                    T.q qVarD = T.a.d(r13, nVar2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r10 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r13.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r13.d0();
                    if (r13.f۲۸۰۹O) {
                        r13.m(r10);
                    } else {
                        r13.m0();
                    }
                    C۰۱۸۱d.V(r13, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r13, r8, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r9 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r13.f۲۸۰۹O || !p۰۴۵m2.j.a(r13.P(), Integer.valueOf(i3))) {
                        A.k.p(i3, r13, i3, r9);
                    }
                    C۰۱۸۱d.V(r13, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    p۰۵۸r.U u3 = p۰۵۸r.U.f۱۰۱۷۲a;
                    String strL = p۰۶۸u.k.l(R.string.export_word, r13);
                    r13.Z(-17513510);
                    boolean zI = r13.i(r3) | r13.g(y3);
                    String str = this.f۴۸۵۹k;
                    boolean zG = zI | r13.g(str);
                    Context context = this.f۴۸۶۰l;
                    boolean zI2 = zG | r13.i(context);
                    Object objP = r13.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (zI2 || objP == x3) {
                        objP = new P1((B2.e) r3, str, (InterfaceC۰۱۸۲d0) y3, context);
                        r13.j0(objP);
                    }
                    r13.r(false);
                    p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP, u3.a(nVar2, true), r13, 0, 0);
                    String strL2 = p۰۶۸u.k.l(R.string.import_word, r13);
                    r13.Z(-17475971);
                    Object objP2 = r13.P();
                    if (objP2 == x3) {
                        objP2 = new M1.k(this.f۴۸۶۱m, 7, this.f۴۸۶۲n);
                        r13.j0(objP2);
                    }
                    r13.r(false);
                    p۰۰۰a.a.B(strL2, (p۰۴۱l2.a) objP2, u3.a(nVar2, true), r13, 48, 0);
                    r13.r(true);
                    p۰۰۰a.a.d(A.k.t(nVar2, 6, r13, R.string.backup_warning, r13), r13, 0);
                    p۰۰۰a.a.l(A.k.t(nVar2, f3, r13, R.string.core_history, r13), p۰۶۸u.k.l(R.string.tierb_releases, r13), false, null, r13, 384, 8);
                    p۰۰۰a.a.l(p۰۶۸u.k.l(R.string.refresh_history, r13), "ETag / 304", true, null, r13, 432, 8);
                }
                return nVar;
            default:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r11.F()) {
                    r11.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1395438183, new F2((B2.e) r3, (InterfaceC۰۱۸۲d0) y3, this.f۴۸۵۹k, this.f۴۸۶۰l, this.f۴۸۶۱m, this.f۴۸۶۲n, 0), r11), r11, 384, 3);
                }
                return nVar;
        }
    }
}
