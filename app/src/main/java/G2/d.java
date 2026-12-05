package G2;

import F2.x;
import java.io.IOException;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d implements x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f۲۵۲۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f۲۵۲۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f۲۵۲۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f۲۵۲۹k;

    public d(x xVar, long j3, boolean z3) {
        this.f۲۵۲۶h = xVar;
        this.f۲۵۲۷i = j3;
        this.f۲۵۲۸j = z3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f۲۵۲۶h.close();
    }

    @Override // F2.x
    public final long n(F2.a aVar, long j3) throws IOException {
        j.f(aVar, "sink");
        long j4 = this.f۲۵۲۹k;
        long j5 = this.f۲۵۲۷i;
        if (j4 > j5) {
            j3 = 0;
        } else if (this.f۲۵۲۸j) {
            long j6 = j5 - j4;
            if (j6 == 0) {
                return -1L;
            }
            j3 = Math.min(j3, j6);
        }
        long jN = this.f۲۵۲۶h.n(aVar, j3);
        if (jN != -1) {
            this.f۲۵۲۹k += jN;
        }
        long j7 = this.f۲۵۲۹k;
        if ((j7 >= j5 || jN != -1) && j7 <= j5) {
            return jN;
        }
        if (jN > 0 && j7 > j5) {
            long j8 = aVar.f۲۰۹۸i - (j7 - j5);
            F2.a aVar2 = new F2.a();
            while (aVar.n(aVar2, 8192L) != -1) {
            }
            aVar.q(aVar2, j8);
            aVar2.r(aVar2.f۲۰۹۸i);
        }
        throw new IOException("expected " + j5 + " bytes but got " + this.f۲۵۲۹k);
    }

    public final String toString() {
        return d.class.getSimpleName() + '(' + this.f۲۵۲۶h + ')';
    }
}
