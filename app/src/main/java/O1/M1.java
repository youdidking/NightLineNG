package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import com.youdidking.nightlineng.R;
import java.util.Arrays;
import java.util.Set;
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

/* JADX INFO: loaded from: classes.dex */
public final class M1 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۹۸h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۹۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۰۰۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۰۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۰۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۰۳m;

    public M1(C۰۳۹۷p1 r3, InterfaceC۰۸۸۲y r4, String str, String str2, InterfaceC۰۱۸۲d0 r6) {
        this.f۵۰۰۲l = r3;
        this.f۵۰۰۰j = r4;
        this.f۴۹۹۹i = str;
        this.f۵۰۰۳m = str2;
        this.f۵۰۰۱k = r6;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        InterfaceC۰۸۸۲y r3 = this.f۵۰۰۰j;
        InterfaceC۰۱۸۲d0 r4 = this.f۵۰۰۱k;
        H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
        String str = this.f۴۹۹۹i;
        int i3 = 2;
        Object obj4 = this.f۵۰۰۳m;
        Object obj5 = this.f۵۰۰۲l;
        switch (this.f۴۹۹۸h) {
            case 0:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue & 17) == 16 && r8.F()) {
                    r8.U();
                } else {
                    Set set = (Set) r4.getValue();
                    C۰۳۹۷p1 r5 = (C۰۳۹۷p1) obj5;
                    H1.z zVar = r5.f۵۸۰۲a;
                    boolean zB0 = Z1.n.b0(set, zVar != null ? zVar.f۳۳۰۳a : null);
                    r8.Z(506101306);
                    boolean zI = r8.i(r5) | r8.i(r3) | r8.g(str) | r8.g((String) obj4);
                    Object objP = r8.P();
                    if (zI || objP == x3) {
                        objP = new L1((C۰۳۹۷p1) obj5, this.f۵۰۰۰j, this.f۵۰۰۱k, this.f۴۹۹۹i, (String) obj4, 0);
                        r8.j0(objP);
                    }
                    r8.r(false);
                    p۰۳۶k0.c.h(r5, zB0, (p۰۴۱l2.a) objP, r8, 0);
                }
                return nVar;
            default:
                C۰۲۰۷q r15 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperDialog");
                if ((iIntValue2 & 17) == 16 && r15.F()) {
                    r15.U();
                    return nVar;
                }
                E.h2.b(p۰۶۸u.k.l(R.string.delete_sub_title, r15), null, ((E.r) r15.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r15.l(E.j2.f۱۵۳۵a)).f۱۵۲۰h, r15, 0, 0, 65530);
                T.n nVar2 = T.n.f۶۴۶۹b;
                AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar2, 6));
                H1.z zVar2 = (H1.z) obj5;
                p۰۰۰a.a.d(String.format(str, Arrays.copyOf(new Object[]{zVar2.f۳۳۰۴b, Integer.valueOf(p۰۰۰a.a.L((H.Y0) obj4, zVar2))}, 2)), r15, 0);
                C۰۷۴۴d r7 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                p۰۵۸r.T tA = p۰۵۸r.S.a(new C۰۷۴۹i(8), T.b.f۶۴۵۰q, r15, 6);
                int i4 = r15.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r9 = r15.n();
                T.q qVarD = T.a.d(r15, nVar2);
                InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                C۰۷۸۰o r13 = C۰۷۷۵j.f۱۰۶۹۵b;
                if (!(r15.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r15.d0();
                if (r15.f۲۸۰۹O) {
                    r15.m(r13);
                } else {
                    r15.m0();
                }
                C۰۱۸۱d.V(r15, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                C۰۱۸۱d.V(r15, r9, C۰۷۷۵j.f۱۰۶۹۷d);
                C۰۷۷۴i r6 = C۰۷۷۵j.f۱۰۶۹۹f;
                if (r15.f۲۸۰۹O || !p۰۴۵m2.j.a(r15.P(), Integer.valueOf(i4))) {
                    A.k.p(i4, r15, i4, r6);
                }
                C۰۱۸۱d.V(r15, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                p۰۵۸r.U u3 = p۰۵۸r.U.f۱۰۱۷۲a;
                String strL = p۰۶۸u.k.l(R.string.cancel_word, r15);
                r15.Z(-641237208);
                Object objP2 = r15.P();
                if (objP2 == x3) {
                    objP2 = new N0(20, r4);
                    r15.j0(objP2);
                }
                r15.r(false);
                p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP2, u3.a(nVar2, true), r15, 48, 0);
                String strL2 = p۰۶۸u.k.l(R.string.delete_word, r15);
                r15.Z(-641229982);
                boolean zI2 = r15.i(r3) | r15.g(zVar2);
                Object objP3 = r15.P();
                if (zI2 || objP3 == x3) {
                    objP3 = new L1.a(zVar2, r4, (B2.e) r3, i3);
                    r15.j0(objP3);
                }
                r15.r(false);
                p۰۰۰a.a.B(strL2, (p۰۴۱l2.a) objP3, u3.a(nVar2, true), r15, 0, 0);
                r15.r(true);
                return nVar;
        }
    }

    public M1(String str, H1.z zVar, InterfaceC۰۱۸۲d0 r4, B2.e eVar, InterfaceC۰۱۸۲d0 r6) {
        this.f۴۹۹۹i = str;
        this.f۵۰۰۲l = zVar;
        this.f۵۰۰۳m = r4;
        this.f۵۰۰۰j = eVar;
        this.f۵۰۰۱k = r6;
    }
}
