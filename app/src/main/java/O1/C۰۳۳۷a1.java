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
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۳۷a1 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۲۱h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۳۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۳۲۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۳۲۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۵۳۲۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۵۳۲۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۵۳۲۷n;

    public C۰۳۳۷a1(B2.e eVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, Context context, p۰۴۱l2.a aVar) {
        this.f۵۳۲۳j = eVar;
        this.f۵۳۲۵l = context;
        this.f۵۳۲۶m = aVar;
        this.f۵۳۲۲i = r3;
        this.f۵۳۲۴k = r4;
        this.f۵۳۲۷n = r5;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj4 = this.f۵۳۲۷n;
        Object obj5 = this.f۵۳۲۶m;
        Object obj6 = this.f۵۳۲۵l;
        InterfaceC۰۸۸۲y r6 = this.f۵۳۲۳j;
        p۰۵۸r.U u3 = p۰۵۸r.U.f۱۰۱۷۲a;
        H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
        T.n nVar2 = T.n.f۶۴۶۹b;
        int i3 = 6;
        switch (this.f۵۳۲۱h) {
            case 0:
                C۰۲۰۷q r7 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperDialog");
                if ((iIntValue & 17) == 16 && r7.F()) {
                    r7.U();
                } else {
                    E.h2.b(p۰۶۸u.k.l(R.string.install_sub_prompt_title, r7), null, ((E.r) r7.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r7.l(E.j2.f۱۵۳۵a)).f۱۵۲۰h, r7, 0, 0, 65530);
                    p۰۰۰a.a.d(A.k.t(nVar2, 6, r7, R.string.install_sub_prompt_body, r7), r7, 0);
                    C۰۷۴۴d r3 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    p۰۵۸r.T tA = p۰۵۸r.S.a(new C۰۷۴۹i(8), T.b.f۶۴۵۰q, r7, 6);
                    int i4 = r7.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r10 = r7.n();
                    T.q qVarD = T.a.d(r7, nVar2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r14 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r7.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r7.d0();
                    if (r7.f۲۸۰۹O) {
                        r7.m(r14);
                    } else {
                        r7.m0();
                    }
                    C۰۱۸۱d.V(r7, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r7, r10, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r4 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r7.f۲۸۰۹O || !p۰۴۵m2.j.a(r7.P(), Integer.valueOf(i4))) {
                        A.k.p(i4, r7, i4, r4);
                    }
                    C۰۱۸۱d.V(r7, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    String strL = p۰۶۸u.k.l(R.string.install_sub_prompt_no, r7);
                    r7.Z(1238880090);
                    Object objP = r7.P();
                    InterfaceC۰۱۸۲d0 r9 = this.f۵۳۲۲i;
                    if (objP == x3) {
                        objP = new N0(2, r9);
                        r7.j0(objP);
                    }
                    r7.r(false);
                    p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP, u3.a(nVar2, true), r7, 48, 0);
                    String strL2 = p۰۶۸u.k.l(R.string.install_sub_prompt_yes, r7);
                    r7.Z(1238887639);
                    Context context = (Context) obj6;
                    p۰۴۱l2.a aVar = (p۰۴۱l2.a) obj5;
                    boolean zI = r7.i(r6) | r7.i(context) | r7.g(aVar);
                    Object objP2 = r7.P();
                    if (zI || objP2 == x3) {
                        objP2 = new C۰۳۸۸n0((B2.e) r6, r9, this.f۵۳۲۴k, (InterfaceC۰۱۸۲d0) obj4, context, aVar);
                        r7.j0(objP2);
                    }
                    r7.r(false);
                    p۰۰۰a.a.B(strL2, (p۰۴۱l2.a) objP2, u3.a(nVar2, true), r7, 0, 0);
                    r7.r(true);
                }
                return nVar;
            default:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperDialog");
                if ((iIntValue2 & 17) == 16 && r8.F()) {
                    r8.U();
                } else {
                    E.h2.b(p۰۶۸u.k.l(R.string.restore_backup, r8), null, ((E.r) r8.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r8.l(E.j2.f۱۵۳۵a)).f۱۵۲۰h, r8, 0, 0, 65530);
                    float f3 = 10;
                    AbstractC۰۷۴۵e.a(r8, androidx.compose.foundation.layout.c.e(nVar2, f3));
                    InterfaceC۰۱۸۲d0 r13 = this.f۵۳۲۲i;
                    String str = (String) r13.getValue();
                    r8.Z(1900186782);
                    Object objP3 = r8.P();
                    if (objP3 == x3) {
                        objP3 = new Z1(i3, r13);
                        r8.j0(objP3);
                    }
                    r8.r(false);
                    p۰۰۰a.a.v(str, (p۰۴۱l2.c) objP3, p۰۶۸u.k.l(R.string.paste_link_label, r8), false, false, false, 4, r8, 1769520, 24);
                    AbstractC۰۷۴۵e.a(r8, androidx.compose.foundation.layout.c.e(nVar2, f3));
                    C۰۷۴۴d r5 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    p۰۵۸r.T tA2 = p۰۵۸r.S.a(new C۰۷۴۹i(8), T.b.f۶۴۵۰q, r8, 6);
                    int i5 = r8.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r15 = r8.n();
                    T.q qVarD2 = T.a.d(r8, nVar2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r16 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r8.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r8.d0();
                    if (r8.f۲۸۰۹O) {
                        r8.m(r16);
                    } else {
                        r8.m0();
                    }
                    C۰۱۸۱d.V(r8, tA2, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r8, r15, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r11 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r8.f۲۸۰۹O || !p۰۴۵m2.j.a(r8.P(), Integer.valueOf(i5))) {
                        A.k.p(i5, r8, i5, r11);
                    }
                    C۰۱۸۱d.V(r8, qVarD2, C۰۷۷۵j.f۱۰۶۹۶c);
                    String strL3 = p۰۶۸u.k.l(R.string.cancel_word, r8);
                    r8.Z(-494320928);
                    Object objP4 = r8.P();
                    InterfaceC۰۱۸۲d0 r12 = this.f۵۳۲۴k;
                    if (objP4 == x3) {
                        objP4 = new N0(23, r12);
                        r8.j0(objP4);
                    }
                    r8.r(false);
                    p۰۰۰a.a.B(strL3, (p۰۴۱l2.a) objP4, u3.a(nVar2, true), r8, 48, 0);
                    String strL4 = p۰۶۸u.k.l(R.string.import_word, r8);
                    r8.Z(-494312431);
                    String str2 = (String) obj6;
                    String str3 = (String) obj5;
                    String str4 = (String) obj4;
                    boolean zI2 = r8.i(r6) | r8.g(str2) | r8.g(str3) | r8.g(str4);
                    Object objP5 = r8.P();
                    if (zI2 || objP5 == x3) {
                        objP5 = new C۰۳۸۸n0((B2.e) r6, this.f۵۳۲۲i, r12, str3, str4, str2);
                        r8.j0(objP5);
                    }
                    r8.r(false);
                    p۰۰۰a.a.B(strL4, (p۰۴۱l2.a) objP5, u3.a(nVar2, true), r8, 0, 0);
                    r8.r(true);
                }
                return nVar;
        }
    }

    public C۰۳۳۷a1(B2.e eVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, String str, String str2, String str3) {
        this.f۵۳۲۲i = r3;
        this.f۵۳۲۳j = eVar;
        this.f۵۳۲۵l = str;
        this.f۵۳۲۶m = str2;
        this.f۵۳۲۷n = str3;
        this.f۵۳۲۴k = r4;
    }
}
