package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: O1.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۴۰۴r1 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۸۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۸۲۳i;

    public /* synthetic */ C۰۴۰۴r1(int i3, InterfaceC۰۱۸۲d0 r3) {
        this.f۵۸۲۲h = i3;
        this.f۵۸۲۳i = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۵۸۲۲h) {
            case 0:
                C۰۲۹۰m1 r6 = (C۰۲۹۰m1) obj;
                p۰۴۵m2.j.f(r6, "server");
                p۰۹۰z2.V v3 = I1.E.f۳۴۳۹e;
                Iterator it = ((List) this.f۵۸۲۳i.getValue()).iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (p۰۴۵m2.j.a(((C۰۲۹۰m1) it.next()).f۳۷۸۹a, r6.f۳۷۸۹a)) {
                        Integer numValueOf = Integer.valueOf(i3);
                        v3.getClass();
                        v3.l(null, numValueOf);
                        return Y1.n.f۶۷۷۲a;
                    }
                    i3++;
                }
                i3 = -1;
                Integer numValueOf2 = Integer.valueOf(i3);
                v3.getClass();
                v3.l(null, numValueOf2);
                return Y1.n.f۶۷۷۲a;
            default:
                return ((H1.z) ((List) this.f۵۸۲۳i.getValue()).get(((Integer) obj).intValue())).f۳۳۰۳a;
        }
    }
}
