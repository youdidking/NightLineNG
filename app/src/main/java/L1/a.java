package L1;

import B0.C۰۰۳۴f;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import H1.z;
import I1.H;
import M1.w;
import O1.A2;
import O1.S2;
import Y1.n;
import java.util.List;
import p۰۴۵m2.u;
import p۰۶۵t0.C۰۸۲۲h;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۷z.s;
import p۰۹۰z2.G;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۴۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۴۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۴۰۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۴۰۹k;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i3) {
        this.f۴۴۰۶h = i3;
        this.f۴۴۰۷i = obj;
        this.f۴۴۰۸j = obj2;
        this.f۴۴۰۹k = obj3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        n nVar = n.f۶۷۷۲a;
        Object obj = this.f۴۴۰۸j;
        Object obj2 = this.f۴۴۰۷i;
        Object obj3 = this.f۴۴۰۹k;
        switch (this.f۴۴۰۶h) {
            case 0:
                s.D((u) obj2, (p۰۴۵m2.s) obj, (s) obj3, "package", "running", 20);
                break;
            case 1:
                p۰۳۶k0.c.q((InterfaceC۰۱۸۲d0) obj2, false);
                ((InterfaceC۰۱۸۲d0) obj).setValue("");
                ((InterfaceC۰۱۸۲d0) obj3).setValue(Boolean.TRUE);
                break;
            case 2:
                ((InterfaceC۰۱۸۲d0) obj).setValue(null);
                AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) obj3, null, 0, new A2((z) obj2, null), 3);
                break;
            case 3:
                ((C۰۸۲۲h) ((InterfaceC۰۸۱۹f0) obj2)).b(new C۰۰۳۴f(((H) obj).f۳۴۸۵b, null, 6));
                G g3 = w.f۴۵۶۲a;
                w.b((String) obj3);
                break;
            default:
                List list = S2.f۵۱۸۵a;
                ((C۰۸۲۲h) ((InterfaceC۰۸۱۹f0) obj2)).b(new C۰۰۳۴f(Z1.n.k0((List) ((Y0) obj3).getValue(), "\n", null, null, null, 62), null, 6));
                G g4 = w.f۴۵۶۲a;
                w.b((String) obj);
                break;
        }
        return nVar;
    }
}
