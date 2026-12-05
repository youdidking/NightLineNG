package Z1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class A implements Iterable, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۳۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۶۸۳۶i;

    public /* synthetic */ A(int i3, Object obj) {
        this.f۶۸۳۵h = i3;
        this.f۶۸۳۶i = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f۶۸۳۵h) {
            case 0:
                return new B((Iterator) ((p۰۴۱l2.a) this.f۶۸۳۶i).invoke());
            default:
                return ((p۰۶۷t2.f) this.f۶۸۳۶i).iterator();
        }
    }
}
