package F2;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class r extends InputStream {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f۲۱۳۵h;

    public r(s sVar) {
        this.f۲۱۳۵h = sVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        s sVar = this.f۲۱۳۵h;
        if (sVar.f۲۱۳۸j) {
            throw new IOException("closed");
        }
        return (int) Math.min(sVar.f۲۱۳۷i.f۲۰۹۸i, Integer.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f۲۱۳۵h.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        s sVar = this.f۲۱۳۵h;
        if (sVar.f۲۱۳۸j) {
            throw new IOException("closed");
        }
        a aVar = sVar.f۲۱۳۷i;
        if (aVar.f۲۰۹۸i == 0 && sVar.f۲۱۳۶h.n(aVar, 8192L) == -1) {
            return -1;
        }
        return aVar.P() & 255;
    }

    public final String toString() {
        return this.f۲۱۳۵h + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        p۰۴۵m2.j.f(bArr, "data");
        s sVar = this.f۲۱۳۵h;
        if (sVar.f۲۱۳۸j) {
            throw new IOException("closed");
        }
        p۰۳۶k0.c.K(bArr.length, i3, i4);
        a aVar = sVar.f۲۱۳۷i;
        if (aVar.f۲۰۹۸i == 0 && sVar.f۲۱۳۶h.n(aVar, 8192L) == -1) {
            return -1;
        }
        return aVar.f(bArr, i3, i4);
    }
}
