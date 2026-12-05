package p۰۹۰z2;

import c2.d;
import p۰۴۵m2.j;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.H;

/* JADX INFO: loaded from: classes.dex */
public final class E implements H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G f۱۲۴۷۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f۱۲۴۸۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۱۲۴۸۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f۱۲۴۸۲k;

    public E(G g3, long j3, Object obj, C۰۸۶۵g r5) {
        this.f۱۲۴۷۹h = g3;
        this.f۱۲۴۸۰i = j3;
        this.f۱۲۴۸۱j = obj;
        this.f۱۲۴۸۲k = r5;
    }

    @Override // p۰۷۸w2.H
    public final void b() {
        G g3 = this.f۱۲۴۷۹h;
        synchronized (g3) {
            if (this.f۱۲۴۸۰i < g3.q()) {
                return;
            }
            Object[] objArr = g3.f۱۲۴۹۳o;
            j.c(objArr);
            long j3 = this.f۱۲۴۸۰i;
            if (objArr[((int) j3) & (objArr.length - 1)] == this) {
                H.e(objArr, j3, H.f۱۲۴۹۸a);
                g3.l();
            }
        }
    }
}
