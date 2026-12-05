package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import com.youdidking.nightlineng.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class u2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H1.z f۵۹۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۵۹۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۵۹۰۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۹۱۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۹۱۱l;

    public u2(H1.z zVar, int i3, boolean z3, p۰۴۱l2.a aVar, p۰۴۱l2.a aVar2) {
        this.f۵۹۰۷h = zVar;
        this.f۵۹۰۸i = i3;
        this.f۵۹۰۹j = z3;
        this.f۵۹۱۰k = aVar;
        this.f۵۹۱۱l = aVar2;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        H.Z0 z3;
        T.n nVar;
        boolean z4;
        String strL;
        String strO;
        String strL2;
        StringBuilder sb;
        T.n nVar2;
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj2;
        int iIntValue = ((Number) obj3).intValue();
        p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
        if ((iIntValue & 17) == 16 && r4.F()) {
            r4.U();
        } else {
            T.h hVar = T.b.f۶۴۵۱r;
            T.n nVar3 = T.n.f۶۴۶۹b;
            p۰۵۸r.T tA = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, hVar, r4, 48);
            int i3 = r4.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r6 = r4.n();
            T.q qVarD = T.a.d(r4, nVar3);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r15 = C۰۷۷۵j.f۱۰۶۹۵b;
            boolean z5 = r4.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
            if (!z5) {
                C۰۱۸۱d.J();
                throw null;
            }
            r4.d0();
            if (r4.f۲۸۰۹O) {
                r4.m(r15);
            } else {
                r4.m0();
            }
            C۰۷۷۴i r13 = C۰۷۷۵j.f۱۰۶۹۸e;
            C۰۱۸۱d.V(r4, tA, r13);
            C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۷d;
            C۰۱۸۱d.V(r4, r6, r3);
            C۰۷۷۴i r11 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r4.f۲۸۰۹O || !p۰۴۵m2.j.a(r4.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r4, i3, r11);
            }
            C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۶c;
            C۰۱۸۱d.V(r4, qVarD, r5);
            p۰۵۸r.U u3 = p۰۵۸r.U.f۱۰۱۷۲a;
            H1.z zVar = this.f۵۹۰۷h;
            String str = zVar.f۳۳۰۴b;
            H.Z0 z6 = E.j2.f۱۵۳۵a;
            B0.J j3 = ((E.i2) r4.l(z6)).f۱۵۱۸f;
            H.Z0 z7 = AbstractC۰۱۱۷t.f۱۷۱۰a;
            E.h2.b(str, u3.a(nVar3, true), ((E.r) r4.l(z7)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j3, r4, 0, 3120, 55288);
            C۰۲۰۷q r7 = r4;
            r7.Z(-73649643);
            if (zVar.f۳۳۰۵c) {
                p۰۰۰a.a.c("NIGHTLINE", N1.e.f۴۶۳۲i, r7, 54);
            }
            r7.r(false);
            r7.r(true);
            String str2 = zVar.f۳۳۱۱i;
            String str3 = (str2 == null || !(p۰۷۱u2.g.H(str2) ^ true) || str2.equals(zVar.f۳۳۰۴b)) ? null : str2;
            r7.Z(2093251988);
            if (str3 == null) {
                z3 = z7;
                nVar = nVar3;
                z4 = false;
            } else {
                AbstractC۰۷۴۵e.a(r7, androidx.compose.foundation.layout.c.e(nVar3, 2));
                z3 = z7;
                nVar = nVar3;
                E.h2.b(str3, null, ((E.r) r7.l(z7)).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r7.l(z6)).f۱۵۲۳k, r7, 0, 0, 65530);
                r7 = r7;
                z4 = false;
            }
            r7.r(z4);
            float f3 = 4;
            T.n nVar4 = nVar;
            AbstractC۰۷۴۵e.a(r7, androidx.compose.foundation.layout.c.e(nVar4, f3));
            C۰۲۰۷q r47 = r7;
            E.h2.b(p۰۶۸u.k.m(R.string.sub_servers_count, new Object[]{Integer.valueOf(this.f۵۹۰۸i)}, r7), null, ((E.r) r7.l(z3)).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G1.l.f۲۵۱۶c, r47, 0, 0, 65530);
            String strL3 = p۰۶۸u.k.l(R.string.last_updated_word, r47);
            Long l3 = zVar.f۳۳۰۶d;
            if (l3 != null) {
                strL = new SimpleDateFormat("yyyy-MM-dd · HH:mm", Locale.US).format(new Date(l3.longValue()));
            } else {
                strL = null;
            }
            r47.Z(2093269830);
            if (strL == null) {
                strL = p۰۶۸u.k.l(R.string.sub_never_updated, r47);
            }
            r47.r(false);
            p۰۰۰a.a.l(strL3, strL, true, null, r47, 384, 8);
            Long l4 = zVar.f۳۳۰۷e;
            long jLongValue = l4 != null ? l4.longValue() : 0L;
            Long l5 = zVar.f۳۳۰۸f;
            long jLongValue2 = jLongValue + (l5 != null ? l5.longValue() : 0L);
            r47.Z(2093284922);
            if (l4 != null || l5 != null) {
                String strL4 = p۰۶۸u.k.l(R.string.sub_traffic_label, r47);
                r47.Z(2093291316);
                Long l6 = zVar.f۳۳۰۹g;
                if (l6 == null || l6.longValue() <= 0) {
                    strO = p۰۰۰a.a.O(jLongValue2);
                    strL2 = p۰۶۸u.k.l(R.string.sub_unlimited, r47);
                    sb = new StringBuilder();
                } else {
                    strO = p۰۰۰a.a.O(jLongValue2);
                    strL2 = p۰۰۰a.a.O(l6.longValue());
                    sb = new StringBuilder();
                }
                sb.append(strO);
                sb.append(" / ");
                sb.append(strL2);
                String string = sb.toString();
                r47.r(false);
                p۰۰۰a.a.l(strL4, string, true, null, r47, 384, 8);
            }
            r47.r(false);
            Long l7 = zVar.f۳۳۱۰h;
            if (l7 == null || l7.longValue() <= 0) {
                l7 = null;
            }
            r47.Z(2093302855);
            if (l7 != null) {
                long jLongValue3 = l7.longValue();
                String strL5 = p۰۶۸u.k.l(R.string.sub_expires_label, r47);
                String str4 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date(jLongValue3 * 1000));
                p۰۴۵m2.j.e(str4, "format(...)");
                p۰۰۰a.a.l(strL5, str4, true, null, r47, 384, 8);
            }
            r47.r(false);
            r47.Z(2093310738);
            if (zVar.f۳۳۱۲j) {
                nVar2 = nVar4;
                p۰۰۰a.a.c(A.k.t(nVar2, 6, r47, R.string.sub_inactive, r47), N1.e.f۴۶۳۳j, r47, 48);
                p۰۰۰a.a.d(A.k.t(nVar2, f3, r47, R.string.sub_inactive_note, r47), r47, 0);
            } else {
                nVar2 = nVar4;
            }
            r47.r(false);
            float f4 = 8;
            AbstractC۰۷۴۵e.a(r47, androidx.compose.foundation.layout.c.e(nVar2, f4));
            p۰۵۸r.T tA2 = p۰۵۸r.S.a(new C۰۷۴۹i(f4), T.b.f۶۴۵۰q, r47, 6);
            int i4 = r47.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r8 = r47.n();
            T.q qVarD2 = T.a.d(r47, nVar2);
            if (!z5) {
                C۰۱۸۱d.J();
                throw null;
            }
            r47.d0();
            if (r47.f۲۸۰۹O) {
                r47.m(r15);
            } else {
                r47.m0();
            }
            C۰۱۸۱d.V(r47, tA2, r13);
            C۰۱۸۱d.V(r47, r8, r3);
            if (r47.f۲۸۰۹O || !p۰۴۵m2.j.a(r47.P(), Integer.valueOf(i4))) {
                A.k.p(i4, r47, i4, r11);
            }
            C۰۱۸۱d.V(r47, qVarD2, r5);
            p۰۰۰a.a.B(p۰۶۸u.k.l(this.f۵۹۰۹j ? R.string.updating_word : R.string.update_word, r47), this.f۵۹۱۰k, u3.a(nVar2, true), r47, 0, 0);
            p۰۰۰a.a.B(p۰۶۸u.k.l(R.string.delete_word, r47), this.f۵۹۱۱l, u3.a(nVar2, true), r47, 0, 0);
            r47.r(true);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
