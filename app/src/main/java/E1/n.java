package E1;

import com.youdidking.nightlineng.MainActivity;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements p۰۱۲e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۵۶a;

    public /* synthetic */ n(Object obj) {
        this.f۱۸۵۶a = obj;
    }

    public void a() {
        p۰۴۱l2.e eVar = (p۰۴۱l2.e) this.f۱۸۵۶a;
        synchronized (R.n.f۶۳۲۰b) {
            R.n.f۶۳۲۵g = Z1.n.p0(R.n.f۶۳۲۵g, eVar);
        }
    }

    @Override // p۰۱۲e.b
    public void c(Object obj) {
        p۰۱۲e.a aVar = (p۰۱۲e.a) obj;
        Set set = MainActivity.f۷۹۲۱H;
        p۰۴۵m2.j.f(aVar, "result");
        M1.e.f۴۵۱۶a.b((MainActivity) this.f۱۸۵۶a, aVar.f۸۰۶۰h == -1);
    }
}
