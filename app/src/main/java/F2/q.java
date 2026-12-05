package F2;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public final class q implements w, WritableByteChannel {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f۲۱۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f۲۱۳۳i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۲۱۳۴j;

    public q(d dVar) {
        this.f۲۱۳۲h = dVar;
    }

    public final void a() {
        if (!(!this.f۲۱۳۴j)) {
            throw new IllegalStateException("closed".toString());
        }
        a aVar = this.f۲۱۳۳i;
        long j3 = aVar.f۲۰۹۸i;
        if (j3 == 0) {
            j3 = 0;
        } else {
            t tVar = aVar.f۲۰۹۷h;
            p۰۴۵m2.j.c(tVar);
            t tVar2 = tVar.f۲۱۴۵g;
            p۰۴۵m2.j.c(tVar2);
            int i3 = tVar2.f۲۱۴۱c;
            if (i3 < 8192 && tVar2.f۲۱۴۳e) {
                j3 -= (long) (i3 - tVar2.f۲۱۴۰b);
            }
        }
        if (j3 > 0) {
            this.f۲۱۳۲h.q(aVar, j3);
        }
    }

    @Override // F2.w, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws Throwable {
        w wVar = this.f۲۱۳۲h;
        if (this.f۲۱۳۴j) {
            return;
        }
        a aVar = this.f۲۱۳۳i;
        long j3 = aVar.f۲۰۹۸i;
        if (j3 > 0) {
            wVar.q(aVar, j3);
        }
        th = null;
        try {
            wVar.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f۲۱۳۴j = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // F2.w, java.io.Flushable
    public final void flush() {
        if (!(!this.f۲۱۳۴j)) {
            throw new IllegalStateException("closed".toString());
        }
        a aVar = this.f۲۱۳۳i;
        long j3 = aVar.f۲۰۹۸i;
        w wVar = this.f۲۱۳۲h;
        if (j3 > 0) {
            wVar.q(aVar, j3);
        }
        wVar.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f۲۱۳۴j;
    }

    @Override // F2.w
    public final void q(a aVar, long j3) {
        p۰۴۵m2.j.f(aVar, "source");
        if (!(!this.f۲۱۳۴j)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f۲۱۳۳i.q(aVar, j3);
        a();
    }

    public final String toString() {
        return "buffer(" + this.f۲۱۳۲h + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        p۰۴۵m2.j.f(byteBuffer, "source");
        if (!(!this.f۲۱۳۴j)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.f۲۱۳۳i.write(byteBuffer);
        a();
        return iWrite;
    }
}
