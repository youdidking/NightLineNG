package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class C1 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۷۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۷۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۷۶۷j;

    public /* synthetic */ C1(H.Y0 y3, Object obj, int i3) {
        this.f۴۷۶۵h = i3;
        this.f۴۷۶۶i = y3;
        this.f۴۷۶۷j = obj;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۴۷۶۵h) {
            case 0:
                ((InterfaceC۰۱۸۲d0) this.f۴۷۶۶i).setValue(null);
                p۰۳۶k0.c.w(0.0f, (InterfaceC۰۱۸۲d0) this.f۴۷۶۷j);
                break;
            default:
                p۰۹۰z2.V v3 = I1.E.f۳۴۳۹e;
                Iterator it = ((List) this.f۴۷۶۶i.getValue()).iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (p۰۴۵m2.j.a(((C۰۲۹۰m1) it.next()).f۳۷۸۹a, ((C۰۲۹۰m1) this.f۴۷۶۷j).f۳۷۸۹a)) {
                        Integer numValueOf = Integer.valueOf(i3);
                        v3.getClass();
                        v3.l(null, numValueOf);
                    } else {
                        i3++;
                    }
                    break;
                }
                i3 = -1;
                Integer numValueOf2 = Integer.valueOf(i3);
                v3.getClass();
                v3.l(null, numValueOf2);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
