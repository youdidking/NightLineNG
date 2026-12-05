package p۰۶۵t0;

import X.k;
import java.util.Comparator;
import p۰۶۲s0.E;
import p۰۸۸z0.n;

/* JADX INFO: loaded from: classes.dex */
public final class D implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۰۲۶a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f۱۱۰۲۷b;

    public D(Comparator comparator) {
        this.f۱۱۰۲۷b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f۱۱۰۲۶a) {
            case 0:
                int iCompare = this.f۱۱۰۲۷b.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return E.f۱۰۴۶۷P.compare(((n) obj).f۱۲۳۹۶c, ((n) obj2).f۱۲۳۹۶c);
            default:
                int iCompare2 = this.f۱۱۰۲۷b.compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : k.v(Integer.valueOf(((n) obj).f۱۲۴۰۰g), Integer.valueOf(((n) obj2).f۱۲۴۰۰g));
        }
    }

    public D(D d3) {
        this.f۱۱۰۲۷b = d3;
    }
}
