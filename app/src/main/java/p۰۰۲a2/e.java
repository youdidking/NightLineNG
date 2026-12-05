package p۰۰۲a2;

import V2.d;
import androidx.datastore.preferences.protobuf.C۰۴۶۹g;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۰۰۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۷۰۰۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۷۰۰۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f۷۰۰۴k;

    public e(int i3) {
        switch (i3) {
            case 2:
                if (d.f۶۶۱۶i == null) {
                    d.f۶۶۱۶i = new d(22);
                }
                break;
            default:
                this.f۷۰۰۲i = 100;
                this.f۷۰۰۳j = Integer.MAX_VALUE;
                break;
        }
    }

    public abstract boolean A(int i3);

    public int a(int i3) {
        if (i3 < this.f۷۰۰۳j) {
            return ((ByteBuffer) this.f۷۰۰۴k).getShort(this.f۷۰۰۲i + i3);
        }
        return 0;
    }

    public void b() {
        if (((f) this.f۷۰۰۴k).f۷۰۱۳o != this.f۷۰۰۳j) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract void c(int i3);

    public abstract int d();

    public void e() {
        while (true) {
            int i3 = this.f۷۰۰۱h;
            f fVar = (f) this.f۷۰۰۴k;
            if (i3 >= fVar.f۷۰۱۱m || fVar.f۷۰۰۸j[i3] >= 0) {
                return;
            } else {
                this.f۷۰۰۱h = i3 + 1;
            }
        }
    }

    public abstract boolean f();

    public abstract void g(int i3);

    public abstract int h(int i3);

    public boolean hasNext() {
        return this.f۷۰۰۱h < ((f) this.f۷۰۰۴k).f۷۰۱۱m;
    }

    public abstract boolean i();

    public abstract C۰۴۶۹g j();

    public abstract double k();

    public abstract int l();

    public abstract int m();

    public abstract long n();

    public abstract float o();

    public abstract int p();

    public abstract long q();

    public abstract int r();

    public void remove() {
        b();
        if (this.f۷۰۰۲i == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
        f fVar = (f) this.f۷۰۰۴k;
        fVar.c();
        fVar.l(this.f۷۰۰۲i);
        this.f۷۰۰۲i = -1;
        this.f۷۰۰۳j = fVar.f۷۰۱۳o;
    }

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract String v();

    public abstract String w();

    public abstract int x();

    public abstract int y();

    public abstract long z();
}
