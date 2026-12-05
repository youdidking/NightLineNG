package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;
import android.content.Context;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۷۵۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۷۵۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۷۶۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۷۶۱k;

    public /* synthetic */ C(int i3, Object obj, Object obj2, boolean z3) {
        this.f۴۷۵۸h = i3;
        this.f۴۷۵۹i = z3;
        this.f۴۷۶۰j = obj;
        this.f۴۷۶۱k = obj2;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۴۷۵۸h) {
            case 0:
                boolean z3 = this.f۴۷۵۹i;
                Context context = (Context) this.f۴۷۶۰j;
                if (!z3) {
                    J1.w wVar = J1.w.f۴۲۱۰a;
                    Process process = J1.w.f۴۲۱۳d;
                    if (process != null) {
                        try {
                            process.exitValue();
                        } catch (IllegalThreadStateException unused) {
                            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
                            String string = context.getString(R.string.aether_disconnect_first);
                            p۰۴۵m2.j.e(string, "getString(...)");
                            M1.w.c(string);
                        }
                    }
                    AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) this.f۴۷۶۱k, null, 0, new E(context, null), 3);
                    break;
                } else {
                    p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
                    String string2 = context.getString(R.string.aether_disconnect_first);
                    p۰۴۵m2.j.e(string2, "getString(...)");
                    M1.w.c(string2);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                boolean z4 = this.f۴۷۵۹i;
                H.Y0 y3 = (H.Y0) this.f۴۷۶۰j;
                if (!z4) {
                    return (List) y3.getValue();
                }
                List list = (List) y3.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C۰۲۹۰m1 r3 = (C۰۲۹۰m1) obj;
                    String str = r3.f۳۷۹۱b;
                    InterfaceC۰۱۸۲d0 r5 = (InterfaceC۰۱۸۲d0) this.f۴۷۶۱k;
                    if (!p۰۷۱u2.g.y(str, (String) r5.getValue(), true)) {
                        if (p۰۷۱u2.g.y(r3.f۳۷۹۵d, (String) r5.getValue(), true)) {
                        }
                    }
                    arrayList.add(obj);
                }
                return arrayList;
        }
    }
}
