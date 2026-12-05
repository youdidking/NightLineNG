package F2;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class s implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f۲۱۳۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f۲۱۳۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۲۱۳۸j;

    public s(x xVar) {
        p۰۴۵m2.j.f(xVar, "source");
        this.f۲۱۳۶h = xVar;
        this.f۲۱۳۷i = new a();
    }

    @Override // F2.b
    public final int H() throws EOFException {
        e(4L);
        return this.f۲۱۳۷i.H();
    }

    @Override // F2.b
    public final a I() {
        return this.f۲۱۳۷i;
    }

    @Override // F2.b
    public final boolean J() {
        if (!(!this.f۲۱۳۸j)) {
            throw new IllegalStateException("closed".toString());
        }
        a aVar = this.f۲۱۳۷i;
        return aVar.J() && this.f۲۱۳۶h.n(aVar, 8192L) == -1;
    }

    @Override // F2.b
    public final byte P() throws EOFException {
        e(1L);
        return this.f۲۱۳۷i.P();
    }

    public final short a() throws EOFException {
        e(2L);
        return this.f۲۱۳۷i.k();
    }

    public final String b(long j3) throws EOFException {
        e(j3);
        return this.f۲۱۳۷i.m(j3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f۲۱۳۸j) {
            return;
        }
        this.f۲۱۳۸j = true;
        this.f۲۱۳۶h.close();
        a aVar = this.f۲۱۳۷i;
        aVar.r(aVar.f۲۰۹۸i);
    }

    public final void e(long j3) throws EOFException {
        a aVar;
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        if (!(!this.f۲۱۳۸j)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            aVar = this.f۲۱۳۷i;
            if (aVar.f۲۰۹۸i >= j3) {
                return;
            }
        } while (this.f۲۱۳۶h.n(aVar, 8192L) != -1);
        throw new EOFException();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f۲۱۳۸j;
    }

    @Override // F2.b
    public final long l() throws EOFException {
        e(8L);
        return this.f۲۱۳۷i.l();
    }

    @Override // F2.x
    public final long n(a aVar, long j3) {
        p۰۴۵m2.j.f(aVar, "sink");
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        if (!(!this.f۲۱۳۸j)) {
            throw new IllegalStateException("closed".toString());
        }
        a aVar2 = this.f۲۱۳۷i;
        if (aVar2.f۲۰۹۸i == 0 && this.f۲۱۳۶h.n(aVar2, 8192L) == -1) {
            return -1L;
        }
        return aVar2.n(aVar, Math.min(j3, aVar2.f۲۰۹۸i));
    }

    @Override // F2.b
    public final void r(long j3) throws EOFException {
        if (!(!this.f۲۱۳۸j)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j3 > 0) {
            a aVar = this.f۲۱۳۷i;
            if (aVar.f۲۰۹۸i == 0 && this.f۲۱۳۶h.n(aVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j3, aVar.f۲۰۹۸i);
            aVar.r(jMin);
            j3 -= jMin;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        p۰۴۵m2.j.f(byteBuffer, "sink");
        a aVar = this.f۲۱۳۷i;
        if (aVar.f۲۰۹۸i == 0 && this.f۲۱۳۶h.n(aVar, 8192L) == -1) {
            return -1;
        }
        return aVar.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.f۲۱۳۶h + ')';
    }
}
