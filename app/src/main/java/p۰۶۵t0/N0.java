package p۰۶۵t0;

import java.util.List;
import p۰۳۱j.AbstractC۰۵۹۵j;
import p۰۳۱j.q;
import p۰۳۱j.r;
import p۰۸۸z0.j;
import p۰۸۸z0.n;

/* JADX INFO: loaded from: classes.dex */
public final class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f۱۱۱۳۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f۱۱۱۳۷b;

    public N0(n nVar, q qVar) {
        this.f۱۱۱۳۶a = nVar.f۱۲۳۹۷d;
        int[] iArr = AbstractC۰۵۹۵j.f۸۵۸۴a;
        this.f۱۱۱۳۷b = new r();
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        for (int i3 = 0; i3 < size; i3++) {
            n nVar2 = (n) listH.get(i3);
            if (qVar.b(nVar2.f۱۲۴۰۰g)) {
                this.f۱۱۱۳۷b.a(nVar2.f۱۲۴۰۰g);
            }
        }
    }
}
