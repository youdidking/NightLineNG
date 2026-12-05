package p۰۶۲s0;

import java.util.Comparator;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f۱۰۶۸۳b = new f0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۸۴a;

    public /* synthetic */ f0(int i3) {
        this.f۱۰۶۸۴a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        E e3 = (E) obj;
        E e4 = (E) obj2;
        switch (this.f۱۰۶۸۴a) {
            case 0:
                int iG = j.g(e4.f۱۰۴۸۹q, e3.f۱۰۴۸۹q);
                return iG != 0 ? iG : j.g(e3.hashCode(), e4.hashCode());
            default:
                int iG2 = j.g(e3.f۱۰۴۸۹q, e4.f۱۰۴۸۹q);
                return iG2 != 0 ? iG2 : j.g(e3.hashCode(), e4.hashCode());
        }
    }
}
