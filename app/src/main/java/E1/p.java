package E1;

import I1.L;
import I1.T;
import I1.U;
import O1.A0;
import com.youdidking.nightlineng.MainActivity;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.G;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۶۰i;

    public /* synthetic */ p(int i3, Object obj) {
        this.f۱۸۵۹h = i3;
        this.f۱۸۶۰i = obj;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() throws Exception {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj = this.f۱۸۶۰i;
        switch (this.f۱۸۵۹h) {
            case 0:
                ((MainActivity) obj).f۷۹۲۳G.r(new String[]{"*/*"});
                break;
            case 1:
                if (p۰۵۳o2.a.h()) {
                    AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) obj, null, 0, new A0(2, null), 3);
                }
                break;
            case 2:
                p۰۰۰a.a.K(new o(4, (U) obj));
                break;
            case 3:
                p۰۰۰a.a.K(new o(5, (T) obj));
                break;
            default:
                L.f۳۵۲۶a.b("RULES", "Custom Iran routing lists saved");
                G g3 = M1.w.f۴۵۶۲a;
                M1.w.d((String) obj);
                break;
        }
        return nVar;
    }
}
