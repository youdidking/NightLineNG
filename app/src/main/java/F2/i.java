package F2;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class i implements x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InputStream f۲۱۲۱h;

    public i(FileInputStream fileInputStream) {
        this.f۲۱۲۱h = fileInputStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f۲۱۲۱h.close();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    @Override // F2.x
    public final long n(a aVar, long j3) throws IOException {
        boolean z3;
        p۰۴۵m2.j.f(aVar, "sink");
        if (j3 == 0) {
            return 0L;
        }
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        try {
            t tVarA = aVar.A(1);
            int i3 = this.f۲۱۲۱h.read(tVarA.f۲۱۳۹a, tVarA.f۲۱۴۱c, (int) Math.min(j3, 8192 - tVarA.f۲۱۴۱c));
            if (i3 != -1) {
                tVarA.f۲۱۴۱c += i3;
                long j4 = i3;
                aVar.f۲۰۹۸i += j4;
                return j4;
            }
            if (tVarA.f۲۱۴۰b != tVarA.f۲۱۴۱c) {
                return -1L;
            }
            aVar.f۲۰۹۷h = tVarA.a();
            u.a(tVarA);
            return -1L;
        } catch (AssertionError e3) {
            int i4 = m.f۲۱۲۷a;
            if (e3.getCause() != null) {
                String message = e3.getMessage();
                z3 = message != null ? p۰۷۱u2.g.y(message, "getsockname failed", false) : false;
            }
            if (z3) {
                throw new IOException(e3);
            }
            throw e3;
        }
    }

    public final String toString() {
        return "source(" + this.f۲۱۲۱h + ')';
    }
}
