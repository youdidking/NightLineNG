package Z0;

import B.X;
import J0.k;
import java.util.ArrayList;
import java.util.List;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۰۹h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۶۸۱۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۶۸۱۱j;

    public a(X x3, int i3) {
        this.f۶۸۱۱j = x3;
        this.f۶۸۱۰i = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f۶۸۰۹h) {
            case 0:
                s sVar = (s) ((X) this.f۶۸۱۱j).f۲۳۱h;
                if (sVar != null) {
                    sVar.G(this.f۶۸۱۰i);
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) this.f۶۸۱۱j;
                int size = arrayList.size();
                int i3 = 0;
                if (this.f۶۸۱۰i == 1) {
                    while (i3 < size) {
                        J0.g gVar = (J0.g) arrayList.get(i3);
                        gVar.f۴۰۵۱a.setValue(Boolean.TRUE);
                        gVar.f۴۰۵۲b.f۲۳۱h = new k(true);
                        i3++;
                    }
                } else {
                    while (i3 < size) {
                        ((J0.g) arrayList.get(i3)).f۴۰۵۲b.f۲۳۱h = J0.j.f۴۰۵۵a;
                        i3++;
                    }
                }
                break;
        }
    }

    public a(List list, int i3, Throwable th) {
        X.d.n(list, "initCallbacks cannot be null");
        this.f۶۸۱۱j = new ArrayList(list);
        this.f۶۸۱۰i = i3;
    }
}
