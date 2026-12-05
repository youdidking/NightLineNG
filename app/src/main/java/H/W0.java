package H;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class W0 implements Iterable, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H0 f۲۷۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۲۷۲۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۱۸۱d f۲۷۲۱j;

    public W0(H0 h1, int i3, O o3, C۰۱۸۱d r4) {
        this.f۲۷۱۹h = h1;
        this.f۲۷۲۰i = i3;
        this.f۲۷۲۱j = r4;
        o3.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new N(this.f۲۷۱۹h, this.f۲۷۲۰i, null, this.f۲۷۲۱j);
    }
}
