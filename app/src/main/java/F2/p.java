package F2;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class p extends OutputStream {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f۲۱۳۱h;

    public p(q qVar) {
        this.f۲۱۳۱h = qVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.f۲۱۳۱h.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        q qVar = this.f۲۱۳۱h;
        if (qVar.f۲۱۳۴j) {
            return;
        }
        qVar.flush();
    }

    public final String toString() {
        return this.f۲۱۳۱h + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i3) throws IOException {
        q qVar = this.f۲۱۳۱h;
        if (qVar.f۲۱۳۴j) {
            throw new IOException("closed");
        }
        qVar.f۲۱۳۳i.G((byte) i3);
        qVar.a();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i3, int i4) throws IOException {
        p۰۴۵m2.j.f(bArr, "data");
        q qVar = this.f۲۱۳۱h;
        if (qVar.f۲۱۳۴j) {
            throw new IOException("closed");
        }
        qVar.f۲۱۳۳i.C(bArr, i3, i4);
        qVar.a();
    }
}
