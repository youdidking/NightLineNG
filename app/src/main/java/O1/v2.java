package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import java.util.List;
import java.util.Set;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class v2 implements p۰۴۱l2.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۹۲۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۹۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۵۹۲۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۹۳۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۹۳۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۹۳۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۹۳۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۹۳۴o;

    public v2(B2.e eVar, String str, String str2, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, InterfaceC۰۱۸۲d0 r8) {
        this.f۵۹۲۷h = eVar;
        this.f۵۹۲۸i = str;
        this.f۵۹۲۹j = str2;
        this.f۵۹۳۰k = r4;
        this.f۵۹۳۱l = r5;
        this.f۵۹۳۲m = r6;
        this.f۵۹۳۳n = r7;
        this.f۵۹۳۴o = r8;
    }

    @Override // p۰۴۱l2.g
    public final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        C۰۲۰۷q r13 = (C۰۲۰۷q) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= r13.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & 145) == 144 && r13.F()) {
            r13.U();
        } else {
            H1.z zVar = (H1.z) ((List) this.f۵۹۳۱l.getValue()).get(iIntValue);
            int iL = p۰۰۰a.a.L(this.f۵۹۳۲m, zVar);
            boolean zContains = ((Set) this.f۵۹۳۳n.getValue()).contains(zVar.f۳۳۰۳a);
            r13.Z(-641409597);
            InterfaceC۰۸۸۲y r7 = this.f۵۹۲۷h;
            boolean zI = r13.i(r7) | r13.g(this.f۵۹۲۸i) | r13.g(this.f۵۹۲۹j) | r13.g(zVar);
            Object objP = r13.P();
            H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
            if (zI || objP == x3) {
                L1 l3 = new L1(zVar, this.f۵۹۲۷h, this.f۵۹۳۳n, this.f۵۹۲۸i, this.f۵۹۲۹j, 1);
                r13.j0(l3);
                objP = l3;
            }
            p۰۴۱l2.a aVar = (p۰۴۱l2.a) objP;
            r13.r(false);
            r13.Z(-641408089);
            H.Y0 y3 = this.f۵۹۳۰k;
            boolean zG = r13.g(y3) | r13.i(r7) | r13.g(zVar);
            Object objP2 = r13.P();
            if (zG || objP2 == x3) {
                P1 p3 = new P1(zVar, y3, this.f۵۹۳۴o, r7, 2);
                r13.j0(p3);
                objP2 = p3;
            }
            r13.r(false);
            p۰۰۰a.a.E(zVar, iL, zContains, aVar, (p۰۴۱l2.a) objP2, r13, 0);
            AbstractC۰۷۴۵e.a(r13, androidx.compose.foundation.layout.c.e(T.n.f۶۴۶۹b, 10));
        }
        return Y1.n.f۶۷۷۲a;
    }
}
