package p۰۵۰o;

import E.f2;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import R.r;
import T.n;
import p۰۴۱l2.a;
import p۰۴۱l2.f;
import p۰۷۹x.C۰۸۹۲i;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f۹۵۷۷a = new r();

    public static void b(i iVar, C۰۸۹۲i r9, boolean z3, a aVar) {
        n nVar = n.f۶۴۶۹b;
        iVar.getClass();
        iVar.f۹۵۷۷a.add(new P.a(262103052, new h(r9, z3, nVar, null, aVar, 0), true));
    }

    public final void a(b bVar, C۰۲۰۷q r8, int i3) {
        r8.b0(1320309496);
        int i4 = (i3 & 6) == 0 ? (r8.g(bVar) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= r8.g(this) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && r8.F()) {
            r8.U();
        } else {
            r rVar = this.f۹۵۷۷a;
            int size = rVar.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((f) rVar.get(i5)).f(bVar, r8, Integer.valueOf(i4 & 14));
            }
        }
        C۰۲۱۵u0 r9 = r8.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new f2(i3, 6, this, bVar);
        }
    }
}
