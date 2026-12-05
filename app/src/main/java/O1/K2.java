package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import android.content.Context;
import com.youdidking.nightlineng.R;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;

/* JADX INFO: loaded from: classes.dex */
public final class K2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۶۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ I1.H f۴۹۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۱۹f0 f۴۹۶۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۶۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f۴۹۶۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۶۸m;

    public /* synthetic */ K2(I1.H h3, InterfaceC۰۸۱۹f0 r3, String str, Context context, InterfaceC۰۱۸۲d0 r5, int i3) {
        this.f۴۹۶۳h = i3;
        this.f۴۹۶۴i = h3;
        this.f۴۹۶۵j = r3;
        this.f۴۹۶۶k = str;
        this.f۴۹۶۷l = context;
        this.f۴۹۶۸m = r5;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i3 = 8;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        switch (this.f۴۹۶۳h) {
            case 0:
                C۰۲۰۷q r7 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r7.F()) {
                    r7.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.last_crash, r7), r7, 0);
                    I1.H h3 = this.f۴۹۶۴i;
                    E.h2.b(h3.f۳۴۸۴a, null, ((E.r) r7.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G1.l.f۲۵۱۶c, r7, 0, 0, 65530);
                    T.n nVar2 = T.n.f۶۴۶۹b;
                    float f3 = 8;
                    AbstractC۰۷۴۵e.a(r7, androidx.compose.foundation.layout.c.e(nVar2, f3));
                    C۰۷۴۴d r6 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    p۰۵۸r.T tA = p۰۵۸r.S.a(new C۰۷۴۹i(f3), T.b.f۶۴۵۰q, r7, 6);
                    int i4 = r7.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r8 = r7.n();
                    T.q qVarD = T.a.d(r7, nVar2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r9 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r7.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r7.d0();
                    if (r7.f۲۸۰۹O) {
                        r7.m(r9);
                    } else {
                        r7.m0();
                    }
                    C۰۱۸۱d.V(r7, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r7, r8, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r7.f۲۸۰۹O || !p۰۴۵m2.j.a(r7.P(), Integer.valueOf(i4))) {
                        A.k.p(i4, r7, i4, r5);
                    }
                    C۰۱۸۱d.V(r7, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    p۰۵۸r.U u3 = p۰۵۸r.U.f۱۰۱۷۲a;
                    String strL = p۰۶۸u.k.l(R.string.view_word, r7);
                    r7.Z(1061358808);
                    Object objP = r7.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (objP == x3) {
                        objP = new N0(24, this.f۴۹۶۸m);
                        r7.j0(objP);
                    }
                    r7.r(false);
                    p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP, u3.a(nVar2, true), r7, 48, 0);
                    String strL2 = p۰۶۸u.k.l(R.string.copy_word, r7);
                    r7.Z(1061367216);
                    InterfaceC۰۸۱۹f0 r10 = this.f۴۹۶۵j;
                    boolean zI = r7.i(r10) | r7.g(h3);
                    String str = this.f۴۹۶۶k;
                    boolean zG = zI | r7.g(str);
                    Object objP2 = r7.P();
                    if (zG || objP2 == x3) {
                        objP2 = new L1.a(r10, h3, str, 3);
                        r7.j0(objP2);
                    }
                    r7.r(false);
                    p۰۰۰a.a.B(strL2, (p۰۴۱l2.a) objP2, u3.a(nVar2, true), r7, 0, 0);
                    String strL3 = p۰۶۸u.k.l(R.string.share_word, r7);
                    r7.Z(1061380664);
                    boolean zG2 = r7.g(h3);
                    Context context = this.f۴۹۶۷l;
                    boolean zI2 = zG2 | r7.i(context);
                    Object objP3 = r7.P();
                    if (zI2 || objP3 == x3) {
                        objP3 = new M1.k(context, i3, h3);
                        r7.j0(objP3);
                    }
                    r7.r(false);
                    p۰۰۰a.a.B(strL3, (p۰۴۱l2.a) objP3, u3.a(nVar2, true), r7, 0, 0);
                    r7.r(true);
                }
                return nVar;
            default:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r11.F()) {
                    r11.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-1762061375, new K2(this.f۴۹۶۴i, this.f۴۹۶۵j, this.f۴۹۶۶k, this.f۴۹۶۷l, this.f۴۹۶۸m, 0), r11), r11, 384, 3);
                }
                return nVar;
        }
    }
}
