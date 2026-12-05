package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import I1.AbstractC۰۲۷۲g1;
import com.youdidking.nightlineng.R;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class S1 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۱۸۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۱۸۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۵۱۸۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۱۸۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۱۸۴l;

    public S1(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, String str, String str2) {
        this.f۵۱۸۰h = 0;
        this.f۵۱۸۳k = r3;
        this.f۵۱۸۱i = str;
        this.f۵۱۸۲j = str2;
        this.f۵۱۸۴l = r4;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0127  */
    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        String str;
        switch (this.f۵۱۸۰h) {
            case 0:
                C۰۲۰۷q r15 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperDialog");
                if ((iIntValue & 17) == 16 && r15.F()) {
                    r15.U();
                } else {
                    InterfaceC۰۱۸۲d0 r3 = this.f۵۱۸۳k;
                    String str2 = (String) r3.getValue();
                    r15.Z(908275871);
                    Object objP = r15.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (objP == x3) {
                        objP = new C۰۳۷۷k1(25, r3);
                        r15.j0(objP);
                    }
                    r15.r(false);
                    p۰۰۰a.a.v(str2, (p۰۴۱l2.c) objP, p۰۶۸u.k.l(R.string.paste_link_label, r15), false, false, false, 4, r15, 1769520, 24);
                    T.n nVar = T.n.f۶۴۶۹b;
                    AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar, 10));
                    C۰۷۴۴d r5 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    p۰۵۸r.T tA = p۰۵۸r.S.a(new C۰۷۴۹i(8), T.b.f۶۴۵۰q, r15, 6);
                    int i3 = r15.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r6 = r15.n();
                    T.q qVarD = T.a.d(r15, nVar);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r8 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r15.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r15.d0();
                    if (r15.f۲۸۰۹O) {
                        r15.m(r8);
                    } else {
                        r15.m0();
                    }
                    C۰۱۸۱d.V(r15, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r15, r6, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r4 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r15.f۲۸۰۹O || !p۰۴۵m2.j.a(r15.P(), Integer.valueOf(i3))) {
                        A.k.p(i3, r15, i3, r4);
                    }
                    C۰۱۸۱d.V(r15, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    p۰۵۸r.U u3 = p۰۵۸r.U.f۱۰۱۷۲a;
                    String strL = p۰۶۸u.k.l(R.string.cancel_word, r15);
                    r15.Z(-500172255);
                    Object objP2 = r15.P();
                    InterfaceC۰۱۸۲d0 r11 = this.f۵۱۸۴l;
                    if (objP2 == x3) {
                        objP2 = new N0(12, r11);
                        r15.j0(objP2);
                    }
                    r15.r(false);
                    p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP2, u3.a(nVar, true), r15, 48, 0);
                    String strL2 = p۰۶۸u.k.l(R.string.add_word, r15);
                    r15.Z(-500165131);
                    String str3 = this.f۵۱۸۱i;
                    boolean zG = r15.g(str3);
                    String str4 = this.f۵۱۸۲j;
                    boolean zG2 = zG | r15.g(str4);
                    Object objP3 = r15.P();
                    if (zG2 || objP3 == x3) {
                        objP3 = new P1(r3, r11, str4, str3);
                        r15.j0(objP3);
                    }
                    r15.r(false);
                    p۰۰۰a.a.B(strL2, (p۰۴۱l2.a) objP3, u3.a(nVar, true), r15, 0, 0);
                    r15.r(true);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                C۰۲۰۷q r14 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue2 & 17) == 16 && r14.F()) {
                    r14.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.about_versions, r14), r14, 0);
                    String strL3 = p۰۶۸u.k.l(R.string.app_version_label, r14);
                    String str5 = this.f۵۱۸۱i;
                    p۰۰۰a.a.l(strL3, str5 == null ? "—" : str5, true, null, r14, 384, 8);
                    InterfaceC۰۱۸۲d0 r7 = this.f۵۱۸۳k;
                    List list = S2.f۵۱۸۵a;
                    String strL4 = (String) r7.getValue();
                    r14.Z(1797036694);
                    if (strL4 == null) {
                        strL4 = p۰۶۸u.k.l(R.string.not_yet, r14);
                    }
                    r14.r(false);
                    p۰۰۰a.a.l("Xray-core", strL4, true, null, r14, 390, 8);
                    String strL5 = (String) this.f۵۱۸۴l.getValue();
                    r14.Z(1797039833);
                    if (strL5 == null) {
                        strL5 = p۰۶۸u.k.l(R.string.not_yet, r14);
                    }
                    r14.r(false);
                    p۰۰۰a.a.l("sing-box", strL5, true, null, r14, 390, 8);
                    String strL6 = this.f۵۱۸۲j;
                    r14.Z(1797044733);
                    if (strL6 == null) {
                        strL6 = p۰۶۸u.k.l(R.string.core_bundled, r14);
                    }
                    r14.r(false);
                    p۰۰۰a.a.l("Mihomo (Clash.Meta)", strL6, true, null, r14, 390, 8);
                    p۰۰۰a.a.l(p۰۶۸u.k.l(R.string.alan_module, r14), p۰۶۸u.k.l(R.string.xray_only, r14), true, null, r14, 384, 8);
                    String strL7 = p۰۶۸u.k.l(R.string.rule_sets_label, r14);
                    List list2 = AbstractC۰۲۷۲g1.f۳۷۲۳a;
                    File file = AbstractC۰۲۷۲g1.f۳۷۲۴b;
                    if (file == null) {
                        str = "—";
                    } else {
                        List list3 = AbstractC۰۲۷۲g1.f۳۷۲۳a;
                        ArrayList arrayList = new ArrayList(Z1.p.W(list3));
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new File(file, (String) it.next()));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : arrayList) {
                            File file2 = (File) obj4;
                            if (file2.isFile() && file2.length() > 0) {
                                arrayList2.add(obj4);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            str = "—";
                        } else {
                            Iterator it2 = arrayList2.iterator();
                            if (!it2.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            long jLastModified = ((File) it2.next()).lastModified();
                            while (it2.hasNext()) {
                                long jLastModified2 = ((File) it2.next()).lastModified();
                                if (jLastModified < jLastModified2) {
                                    jLastModified = jLastModified2;
                                }
                            }
                            String str6 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date(jLastModified));
                            str = arrayList2.size() + "/" + AbstractC۰۲۷۲g1.f۳۷۲۳a.size() + " · " + str6;
                        }
                    }
                    p۰۰۰a.a.l(strL7, str, true, null, r14, 384, 8);
                    E.h2.b(A.k.f(T.n.f۶۴۶۹b, 6, r14, R.string.about_note, r14), null, ((E.r) r14.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r14.l(E.j2.f۱۵۳۵a)).f۱۵۲۳k, r14, 0, 0, 65530);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && r9.F()) {
                    r9.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-1452948247, new S1(this.f۵۱۸۱i, this.f۵۱۸۲j, this.f۵۱۸۳k, this.f۵۱۸۴l, 1), r9), r9, 384, 3);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }

    public /* synthetic */ S1(String str, String str2, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, int i3) {
        this.f۵۱۸۰h = i3;
        this.f۵۱۸۱i = str;
        this.f۵۱۸۲j = str2;
        this.f۵۱۸۳k = r3;
        this.f۵۱۸۴l = r4;
    }
}
