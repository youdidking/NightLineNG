package I1;

import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import com.youdidking.nightlineng.R;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: I1.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۲۸۳k0 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۷۴۴h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۳۷۴۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۳۷۴۶j;

    public /* synthetic */ C۰۲۸۳k0(int i3, InterfaceC۰۱۸۲d0 r3) {
        this.f۳۷۴۵i = i3;
        this.f۳۷۴۶j = r3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        String string;
        switch (this.f۳۷۴۴h) {
            case 0:
                AbstractC۰۳۲۴z0 r3 = (AbstractC۰۳۲۴z0) this.f۳۷۴۶j;
                if (this.f۳۷۴۵i == r3.f۳۹۸۸m.get() && r3.f۳۹۹۴s != null) {
                    Context contextB = H1.m.b(r3);
                    J1.w wVar = J1.w.f۴۲۱۰a;
                    String str = J1.w.f۴۲۲۰k;
                    if (str != null) {
                        string = contextB.getString(R.string.aether_core_stopped_chain_ended, str);
                    } else {
                        string = contextB.getString(J1.w.f۴۲۱۹j ? R.string.aether_no_ech_key : R.string.aether_core_stopped);
                    }
                    p۰۴۵m2.j.c(string);
                    L.f۳۵۲۶a.b("VPN", "Aether core stopped; ending the connection: ".concat(string));
                    AbstractC۰۸۸۳z.r(r3.f۳۹۸۳h, null, 0, new C۰۲۹۵o0(r3, string, null), 3);
                }
                break;
            default:
                B2.e eVar = H1.m.f۳۱۸۱a;
                H1.m.e(new Z0(this.f۳۷۴۵i, 20));
                ((InterfaceC۰۱۸۲d0) this.f۳۷۴۶j).setValue(Boolean.FALSE);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ C۰۲۸۳k0(AbstractC۰۳۲۴z0 r3, int i3) {
        this.f۳۷۴۶j = r3;
        this.f۳۷۴۵i = i3;
    }
}
