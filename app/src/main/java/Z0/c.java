package Z0;

import java.util.ArrayList;
import p۰۳۱j.H;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۶۸۱۴b;

    public /* synthetic */ c(int i3, Object obj) {
        this.f۶۸۱۳a = i3;
        this.f۶۸۱۴b = obj;
    }

    public final void a(Object obj) {
        e eVar = (e) obj;
        switch (this.f۶۸۱۳a) {
            case 0:
                if (eVar == null) {
                    eVar = new e(-3);
                }
                ((s) this.f۶۸۱۴b).I(eVar);
                return;
            default:
                synchronized (f.f۶۸۲۲c) {
                    try {
                        H h3 = f.f۶۸۲۳d;
                        ArrayList arrayList = (ArrayList) h3.get((String) this.f۶۸۱۴b);
                        if (arrayList == null) {
                            return;
                        }
                        h3.remove((String) this.f۶۸۱۴b);
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ((c) arrayList.get(i3)).a(eVar);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
