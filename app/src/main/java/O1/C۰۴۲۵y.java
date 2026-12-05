package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import I1.C۰۲۹۰m1;
import J1.EnumC۰۳۲۶b;
import android.content.Context;
import android.os.Build;
import com.youdidking.nightlineng.R;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۰u;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: renamed from: O1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۲۵y implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۰۷۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۶۰۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۶۰۷۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۶۰۷۳k;

    public /* synthetic */ C۰۴۲۵y(Object obj, Object obj2, Object obj3, int i3) {
        this.f۶۰۷۰h = i3;
        this.f۶۰۷۱i = obj;
        this.f۶۰۷۲j = obj2;
        this.f۶۰۷۳k = obj3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        int i3 = 6;
        int i4 = 1;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        T.n nVar2 = T.n.f۶۴۶۹b;
        Object obj4 = this.f۶۰۷۱i;
        Object obj5 = this.f۶۰۷۳k;
        Object obj6 = this.f۶۰۷۲j;
        switch (this.f۶۰۷۰h) {
            case 0:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    C۰۷۴۴d r4 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    C۰۷۶۰u r5 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r3, 0);
                    int i5 = r3.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r6 = r3.n();
                    T.q qVarD = T.a.d(r3, nVar2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r13 = C۰۷۷۵j.f۱۰۶۹۵b;
                    boolean z3 = r3.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
                    if (!z3) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r3.d0();
                    if (r3.f۲۸۰۹O) {
                        r3.m(r13);
                    } else {
                        r3.m0();
                    }
                    C۰۷۷۴i r15 = C۰۷۷۵j.f۱۰۶۹۸e;
                    C۰۱۸۱d.V(r3, r5, r15);
                    C۰۷۷۴i r7 = C۰۷۷۵j.f۱۰۶۹۷d;
                    C۰۱۸۱d.V(r3, r6, r7);
                    C۰۷۷۴i r8 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), Integer.valueOf(i5))) {
                        A.k.p(i5, r3, i5, r8);
                    }
                    C۰۷۷۴i r9 = C۰۷۷۵j.f۱۰۶۹۶c;
                    C۰۱۸۱d.V(r3, qVarD, r9);
                    p۰۰۰a.a.b((p۰۴۱l2.a) obj4, p۰۶۸u.k.l(R.string.back, r3), r3, 0);
                    AbstractC۰۷۴۵e.a(r3, androidx.compose.foundation.layout.c.e(nVar2, 10));
                    p۰۵۸r.T tA = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, T.b.f۶۴۵۱r, r3, 48);
                    int i6 = r3.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r10 = r3.n();
                    T.q qVarD2 = T.a.d(r3, nVar2);
                    if (!z3) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r3.d0();
                    if (r3.f۲۸۰۹O) {
                        r3.m(r13);
                    } else {
                        r3.m0();
                    }
                    C۰۱۸۱d.V(r3, tA, r15);
                    C۰۱۸۱d.V(r3, r10, r7);
                    if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), Integer.valueOf(i6))) {
                        A.k.p(i6, r3, i6, r8);
                    }
                    C۰۱۸۱d.V(r3, qVarD2, r9);
                    p۰۱۷f0.b bVarI = p۰۶۷t2.i.i(R.drawable.nl_ic_cloudflare, r3, 0);
                    H.Z0 z4 = AbstractC۰۱۱۷t.f۱۷۱۰a;
                    E.N.a(bVarI, null, androidx.compose.foundation.layout.c.i(nVar2, G1.b.f۲۴۷۴b), ((E.r) r3.l(z4)).f۱۶۵۵o, r3, 48, 0);
                    AbstractC۰۷۴۵e.a(r3, androidx.compose.foundation.layout.c.l(G1.c.f۲۴۷۹d));
                    p۰۰۰a.a.A("Aether", null, ((E.r) r3.l(z4)).f۱۶۵۵o, r3, 6);
                    r3.r(true);
                    r3.Z(122427199);
                    J1.w wVar = J1.w.f۴۲۱۰a;
                    if (!J1.w.f((Context) obj6)) {
                        AbstractC۰۷۴۵e.a(r3, androidx.compose.foundation.layout.c.e(nVar2, 8));
                        E.h2.b(p۰۶۸u.k.l(Build.VERSION.SDK_INT < 29 ? R.string.aether_needs_newer_android : R.string.aether_binary_missing, r3), null, ((G1.d) obj5).f۲۴۸۶c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r3.l(E.j2.f۱۵۳۵a)).f۱۵۲۳k, r3, 0, 0, 65530);
                    }
                    r3.r(false);
                    r3.r(true);
                }
                return nVar;
            case 1:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r11.F()) {
                    r11.U();
                } else {
                    List listP = p۰۰۰a.a.P((J1.x) obj4, (EnumC۰۳۲۶b) obj6, (EnumC۰۳۲۶b) obj5);
                    if (!listP.isEmpty()) {
                        AbstractC۰۷۴۵e.a(r11, androidx.compose.foundation.layout.c.e(nVar2, 12));
                        p۰۰۰a.a.t(null, false, P.b.c(-1346618566, new M1.r(i4, listP), r11), r11, 384, 3);
                    }
                }
                return nVar;
            case 2:
                C۰۲۰۷q r16 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperDialog");
                if ((iIntValue3 & 17) == 16 && r16.F()) {
                    r16.U();
                } else {
                    E.h2.b(p۰۶۸u.k.l(R.string.delete_server_title, r16), null, ((E.r) r16.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r16.l(E.j2.f۱۵۳۵a)).f۱۵۲۰h, r16, 0, 0, 65530);
                    AbstractC۰۷۴۵e.a(r16, androidx.compose.foundation.layout.c.e(nVar2, 6));
                    C۰۲۹۰m1 r12 = (C۰۲۹۰m1) obj6;
                    p۰۰۰a.a.d(String.format((String) obj4, Arrays.copyOf(new Object[]{r12.f۳۷۹۱b}, 1)), r16, 0);
                    C۰۷۴۴d r14 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    p۰۵۸r.T tA2 = p۰۵۸r.S.a(new C۰۷۴۹i(8), T.b.f۶۴۵۰q, r16, 6);
                    int i7 = r16.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r17 = r16.n();
                    T.q qVarD3 = T.a.d(r16, nVar2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r18 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r16.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r16.d0();
                    if (r16.f۲۸۰۹O) {
                        r16.m(r18);
                    } else {
                        r16.m0();
                    }
                    C۰۱۸۱d.V(r16, tA2, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r16, r17, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r19 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r16.f۲۸۰۹O || !p۰۴۵m2.j.a(r16.P(), Integer.valueOf(i7))) {
                        A.k.p(i7, r16, i7, r19);
                    }
                    C۰۱۸۱d.V(r16, qVarD3, C۰۷۷۵j.f۱۰۶۹۶c);
                    p۰۵۸r.U u3 = p۰۵۸r.U.f۱۰۱۷۲a;
                    String strL = p۰۶۸u.k.l(R.string.cancel_word, r16);
                    r16.Z(-183741374);
                    Object objP = r16.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    InterfaceC۰۱۸۲d0 r110 = (InterfaceC۰۱۸۲d0) obj5;
                    if (objP == x3) {
                        objP = new N0(13, r110);
                        r16.j0(objP);
                    }
                    r16.r(false);
                    p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP, u3.a(nVar2, true), r16, 48, 0);
                    String strL2 = p۰۶۸u.k.l(R.string.delete_word, r16);
                    r16.Z(-183734148);
                    boolean zG = r16.g(r12);
                    Object objP2 = r16.P();
                    if (zG || objP2 == x3) {
                        objP2 = new M1.k(r12, i3, r110);
                        r16.j0(objP2);
                    }
                    r16.r(false);
                    p۰۰۰a.a.B(strL2, (p۰۴۱l2.a) objP2, u3.a(nVar2, true), r16, 0, 0);
                    r16.r(true);
                }
                return nVar;
            default:
                C۰۲۰۷q r20 = (C۰۲۰۷q) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue4 & 17) == 16 && r20.F()) {
                    r20.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.desk_foundry, r20), r20, 0);
                    String strL3 = (String) ((InterfaceC۰۱۸۲d0) obj6).getValue();
                    r20.Z(-6446602);
                    if (strL3 == null) {
                        strL3 = p۰۶۸u.k.l(R.string.not_yet, r20);
                    }
                    r20.r(false);
                    p۰۰۰a.a.l("Xray-core", strL3, true, null, r20, 390, 8);
                    String strL4 = (String) ((InterfaceC۰۱۸۲d0) obj5).getValue();
                    r20.Z(-6443719);
                    if (strL4 == null) {
                        strL4 = p۰۶۸u.k.l(R.string.not_yet, r20);
                    }
                    r20.r(false);
                    p۰۰۰a.a.l("sing-box", strL4, true, null, r20, 390, 8);
                    r20.Z(-6439587);
                    String str = (String) obj4;
                    String strL5 = str == null ? p۰۶۸u.k.l(R.string.core_bundled, r20) : str;
                    r20.r(false);
                    p۰۰۰a.a.l("Mihomo (Clash.Meta)", strL5, true, null, r20, 390, 8);
                    p۰۰۰a.a.l(p۰۶۸u.k.l(R.string.channel, r20), p۰۶۸u.k.l(R.string.stable, r20), false, null, r20, 0, 12);
                    E.h2.b(A.k.f(nVar2, 6, r20, R.string.how_updates_body, r20), null, ((E.r) r20.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r20.l(E.j2.f۱۵۳۵a)).f۱۵۲۳k, r20, 0, 0, 65530);
                }
                return nVar;
        }
    }
}
