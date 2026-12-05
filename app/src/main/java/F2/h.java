package F2;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class h implements x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f۲۱۱۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Inflater f۲۱۱۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۲۱۱۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۲۱۲۰k;

    public h(G2.d dVar, Inflater inflater) {
        this.f۲۱۱۷h = p۰۰۰a.a.Q(dVar);
        this.f۲۱۱۸i = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f۲۱۲۰k) {
            return;
        }
        this.f۲۱۱۸i.end();
        this.f۲۱۲۰k = true;
        this.f۲۱۱۷h.close();
    }

    @Override // F2.x
    public final long n(a aVar, long j3) throws IOException {
        long j4;
        p۰۴۵m2.j.f(aVar, "sink");
        while (j3 >= 0) {
            if (!(!this.f۲۱۲۰k)) {
                throw new IllegalStateException("closed".toString());
            }
            b bVar = this.f۲۱۱۷h;
            Inflater inflater = this.f۲۱۱۸i;
            if (j3 == 0) {
                j4 = 0;
            } else {
                try {
                    t tVarA = aVar.A(1);
                    int iMin = (int) Math.min(j3, 8192 - tVarA.f۲۱۴۱c);
                    if (inflater.needsInput() && !bVar.J()) {
                        t tVar = bVar.I().f۲۰۹۷h;
                        p۰۴۵m2.j.c(tVar);
                        int i3 = tVar.f۲۱۴۱c;
                        int i4 = tVar.f۲۱۴۰b;
                        int i5 = i3 - i4;
                        this.f۲۱۱۹j = i5;
                        inflater.setInput(tVar.f۲۱۳۹a, i4, i5);
                    }
                    int iInflate = inflater.inflate(tVarA.f۲۱۳۹a, tVarA.f۲۱۴۱c, iMin);
                    int i6 = this.f۲۱۱۹j;
                    if (i6 != 0) {
                        int remaining = i6 - inflater.getRemaining();
                        this.f۲۱۱۹j -= remaining;
                        bVar.r(remaining);
                    }
                    if (iInflate > 0) {
                        tVarA.f۲۱۴۱c += iInflate;
                        j4 = iInflate;
                        aVar.f۲۰۹۸i += j4;
                    } else {
                        if (tVarA.f۲۱۴۰b == tVarA.f۲۱۴۱c) {
                            aVar.f۲۰۹۷h = tVarA.a();
                            u.a(tVarA);
                        }
                        j4 = 0;
                    }
                } catch (DataFormatException e3) {
                    throw new IOException(e3);
                }
            }
            if (j4 > 0) {
                return j4;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (bVar.J()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
    }
}
