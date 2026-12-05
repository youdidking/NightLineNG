package O1;

import B0.C۰۰۳۴f;
import I1.C۰۲۹۰m1;
import java.io.IOException;
import org.json.JSONException;
import p۰۶۵t0.C۰۸۲۲h;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;

/* JADX INFO: loaded from: classes.dex */
public final class N1 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۲۹۰m1 f۵۰۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۱۹f0 f۵۰۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۲۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۲۵k;

    public N1(C۰۲۹۰m1 r3, InterfaceC۰۸۱۹f0 r4, String str, String str2) {
        this.f۵۰۲۲h = r3;
        this.f۵۰۲۳i = r4;
        this.f۵۰۲۴j = str;
        this.f۵۰۲۵k = str2;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() throws JSONException, IOException {
        String strS = I1.C1.s(this.f۵۰۲۲h);
        if (strS.length() > 0) {
            ((C۰۸۲۲h) this.f۵۰۲۳i).b(new C۰۰۳۴f(strS, null, 6));
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            M1.w.b(this.f۵۰۲۴j);
        } else {
            p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
            M1.w.c(this.f۵۰۲۵k);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
