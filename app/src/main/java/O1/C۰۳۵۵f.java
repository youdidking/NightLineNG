package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import com.youdidking.nightlineng.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۶۰u;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: renamed from: O1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۵۵f implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۴۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۴۲۶i;

    public /* synthetic */ C۰۳۵۵f(p۰۴۱l2.a aVar, int i3) {
        this.f۵۴۲۵h = i3;
        this.f۵۴۲۶i = aVar;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        T.n nVar = T.n.f۶۴۶۹b;
        p۰۴۱l2.a aVar = this.f۵۴۲۶i;
        Y1.n nVar2 = Y1.n.f۶۷۷۲a;
        switch (this.f۵۴۲۵h) {
            case 0:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    AbstractC۰۳۸۷n.b(R.string.desk_alan, R.string.alan_kicker_sub, aVar, r3, 0);
                }
                return nVar2;
            case 1:
                C۰۲۰۷q r4 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r4.F()) {
                    r4.U();
                } else {
                    AbstractC۰۳۸۷n.b(R.string.desk_singbox, R.string.singbox_kicker_sub, aVar, r4, 0);
                }
                return nVar2;
            case 2:
                C۰۲۰۷q r5 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && r5.F()) {
                    r5.U();
                } else {
                    AbstractC۰۳۸۷n.b(R.string.desk_xray, R.string.xray_kicker_sub, aVar, r5, 0);
                }
                return nVar2;
            case 3:
                C۰۲۰۷q r6 = (C۰۲۰۷q) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue4 & 17) == 16 && r6.F()) {
                    r6.U();
                } else {
                    C۰۷۴۴d r7 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    C۰۷۶۰u r8 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r6, 0);
                    int i3 = r6.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r11 = r6.n();
                    T.q qVarD = T.a.d(r6, nVar);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r14 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r6.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r6.d0();
                    if (r6.f۲۸۰۹O) {
                        r6.m(r14);
                    } else {
                        r6.m0();
                    }
                    C۰۱۸۱d.V(r6, r8, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r6, r11, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r9 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r6.f۲۸۰۹O || !p۰۴۵m2.j.a(r6.P(), Integer.valueOf(i3))) {
                        A.k.p(i3, r6, i3, r9);
                    }
                    C۰۱۸۱d.V(r6, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    p۰۰۰a.a.b(aVar, p۰۶۸u.k.l(R.string.back, r6), r6, 0);
                    float f3 = 10;
                    p۰۰۰a.a.A(A.k.t(nVar, f3, r6, R.string.desk_cores_assets, r6), null, ((E.r) r6.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۵o, r6, 0);
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.desk_cores_assets_sub, r6), r6, 0);
                    AbstractC۰۷۴۵e.a(r6, androidx.compose.foundation.layout.c.e(nVar, f3));
                    r6.r(true);
                }
                return nVar2;
            case 4:
                C۰۲۰۷q r10 = (C۰۲۰۷q) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue5 & 17) == 16 && r10.F()) {
                    r10.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.headline_kicker, r10), r10, 0);
                    E.h2.b(p۰۶۸u.k.l(R.string.no_servers_yet, r10), null, ((E.r) r10.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r10.l(E.j2.f۱۵۳۵a)).f۱۵۱۸f, r10, 0, 0, 65530);
                    p۰۰۰a.a.d(A.k.t(nVar, 6, r10, R.string.no_servers_note, r10), r10, 0);
                    String strL = p۰۶۸u.k.l(R.string.add_server, r10);
                    r10.Z(292253225);
                    boolean zG = r10.g(aVar);
                    Object objP = r10.P();
                    if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new N1.g(aVar, 5);
                        r10.j0(objP);
                    }
                    r10.r(false);
                    p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP, androidx.compose.foundation.layout.c.c(nVar, 1.0f), r10, 384, 0);
                }
                return nVar2;
            case 5:
                C۰۲۰۷q r12 = (C۰۲۰۷q) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue6 & 17) == 16 && r12.F()) {
                    r12.U();
                } else {
                    p۰۰۰a.a.j(R.string.desk_masque, R.string.masque_kicker_sub, this.f۵۴۲۶i, null, r12, 0, 8);
                }
                return nVar2;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                C۰۲۰۷q r13 = (C۰۲۰۷q) obj2;
                int iIntValue7 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue7 & 17) == 16 && r13.F()) {
                    r13.U();
                } else {
                    p۰۰۰a.a.j(R.string.desk_warp, R.string.warp_kicker_sub, this.f۵۴۲۶i, Integer.valueOf(R.drawable.nl_ic_cloudflare), r13, 0, 0);
                }
                return nVar2;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                C۰۲۰۷q r15 = (C۰۲۰۷q) obj2;
                int iIntValue8 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue8 & 17) == 16 && r15.F()) {
                    r15.U();
                } else {
                    C۰۷۴۴d r16 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    C۰۷۶۰u r17 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r15, 0);
                    int i4 = r15.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r18 = r15.n();
                    T.q qVarD2 = T.a.d(r15, nVar);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r19 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r15.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r15.d0();
                    if (r15.f۲۸۰۹O) {
                        r15.m(r19);
                    } else {
                        r15.m0();
                    }
                    C۰۱۸۱d.V(r15, r17, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r15, r18, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r20 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r15.f۲۸۰۹O || !p۰۴۵m2.j.a(r15.P(), Integer.valueOf(i4))) {
                        A.k.p(i4, r15, i4, r20);
                    }
                    C۰۱۸۱d.V(r15, qVarD2, C۰۷۷۵j.f۱۰۶۹۶c);
                    p۰۰۰a.a.b(aVar, p۰۶۸u.k.l(R.string.back, r15), r15, 0);
                    float f4 = 6;
                    p۰۰۰a.a.n(A.k.t(nVar, f4, r15, R.string.install_kicker, r15), r15, 0);
                    E.h2.b(A.k.t(nVar, 4, r15, R.string.install_headline, r15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r15.l(E.j2.f۱۵۳۵a)).f۱۵۱۷e, r15, 0, 0, 65534);
                    p۰۰۰a.a.d(A.k.t(nVar, f4, r15, R.string.install_intro, r15), r15, 0);
                    r15.r(true);
                }
                return nVar2;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                C۰۲۰۷q r21 = (C۰۲۰۷q) obj2;
                int iIntValue9 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue9 & 17) == 16 && r21.F()) {
                    r21.U();
                } else {
                    C۰۷۴۴d r22 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    C۰۷۶۰u r23 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r21, 0);
                    int i5 = r21.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r110 = r21.n();
                    T.q qVarD3 = T.a.d(r21, nVar);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r111 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r21.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r21.d0();
                    if (r21.f۲۸۰۹O) {
                        r21.m(r111);
                    } else {
                        r21.m0();
                    }
                    C۰۱۸۱d.V(r21, r23, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r21, r110, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r24 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r21.f۲۸۰۹O || !p۰۴۵m2.j.a(r21.P(), Integer.valueOf(i5))) {
                        A.k.p(i5, r21, i5, r24);
                    }
                    C۰۱۸۱d.V(r21, qVarD3, C۰۷۷۵j.f۱۰۶۹۶c);
                    p۰۰۰a.a.b(aVar, p۰۶۸u.k.l(R.string.back, r21), r21, 0);
                    float f5 = 10;
                    p۰۰۰a.a.A(A.k.t(nVar, f5, r21, R.string.desk_profile, r21), null, ((E.r) r21.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۵o, r21, 0);
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.profile_kicker_sub, r21), r21, 0);
                    AbstractC۰۷۴۵e.a(r21, androidx.compose.foundation.layout.c.e(nVar, f5));
                    r21.r(true);
                }
                return nVar2;
            case 9:
                C۰۲۰۷q r25 = (C۰۲۰۷q) obj2;
                int iIntValue10 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue10 & 17) == 16 && r25.F()) {
                    r25.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.desk_archives, r25), r25, 0);
                    p۰۵۳o2.a.r(R.drawable.nl_ic_archives, R.string.desk_archives, R.string.desk_archives_sub, this.f۵۴۲۶i, r25, 0);
                    E.h2.b(A.k.t(nVar, 6, r25, R.string.more_version, r25), null, ((E.r) r25.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G1.l.f۲۵۱۶c, r25, 0, 0, 65530);
                }
                return nVar2;
            case 10:
                C۰۲۰۷q r26 = (C۰۲۰۷q) obj2;
                int iIntValue11 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue11 & 17) == 16 && r26.F()) {
                    r26.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1006979780, new C۰۳۵۵f(aVar, 9), r26), r26, 384, 3);
                }
                return nVar2;
            case 11:
                C۰۲۰۷q r27 = (C۰۲۰۷q) obj2;
                int iIntValue12 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue12 & 17) == 16 && r27.F()) {
                    r27.U();
                } else {
                    S2.d(R.string.desk_archives, R.string.archives_kicker_sub, aVar, r27, 0);
                }
                return nVar2;
            case 12:
                C۰۲۰۷q r28 = (C۰۲۰۷q) obj2;
                int iIntValue13 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue13 & 17) == 16 && r28.F()) {
                    r28.U();
                } else {
                    S2.d(R.string.desk_wire, R.string.wire_kicker_sub, aVar, r28, 0);
                }
                return nVar2;
            default:
                C۰۲۰۷q r29 = (C۰۲۰۷q) obj2;
                int iIntValue14 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue14 & 17) == 16 && r29.F()) {
                    r29.U();
                } else {
                    S2.d(R.string.desk_paneltools, R.string.paneltools_kicker_sub, aVar, r29, 0);
                }
                return nVar2;
        }
    }
}
