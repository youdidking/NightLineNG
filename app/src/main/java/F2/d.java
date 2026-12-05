package F2;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class d implements w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f۲۱۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f۲۱۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۲۱۰۵j;

    public d(j jVar, long j3) {
        p۰۴۵m2.j.f(jVar, "fileHandle");
        this.f۲۱۰۳h = jVar;
        this.f۲۱۰۴i = j3;
    }

    @Override // F2.w, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f۲۱۰۵j) {
            return;
        }
        this.f۲۱۰۵j = true;
        j jVar = this.f۲۱۰۳h;
        ReentrantLock reentrantLock = jVar.f۲۱۲۵k;
        reentrantLock.lock();
        try {
            int i3 = jVar.f۲۱۲۴j - 1;
            jVar.f۲۱۲۴j = i3;
            if (i3 == 0 && jVar.f۲۱۲۳i) {
                reentrantLock.unlock();
                synchronized (jVar) {
                    jVar.f۲۱۲۶l.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // F2.w, java.io.Flushable
    public final void flush() {
        if (!(!this.f۲۱۰۵j)) {
            throw new IllegalStateException("closed".toString());
        }
        j jVar = this.f۲۱۰۳h;
        synchronized (jVar) {
            jVar.f۲۱۲۶l.getFD().sync();
        }
    }

    @Override // F2.w
    public final void q(a aVar, long j3) {
        p۰۴۵m2.j.f(aVar, "source");
        if (!(!this.f۲۱۰۵j)) {
            throw new IllegalStateException("closed".toString());
        }
        j jVar = this.f۲۱۰۳h;
        long j4 = this.f۲۱۰۴i;
        jVar.getClass();
        p۰۳۶k0.c.K(aVar.f۲۰۹۸i, 0L, j3);
        long j5 = j4 + j3;
        while (j4 < j5) {
            t tVar = aVar.f۲۰۹۷h;
            p۰۴۵m2.j.c(tVar);
            int iMin = (int) Math.min(j5 - j4, tVar.f۲۱۴۱c - tVar.f۲۱۴۰b);
            byte[] bArr = tVar.f۲۱۳۹a;
            int i3 = tVar.f۲۱۴۰b;
            synchronized (jVar) {
                p۰۴۵m2.j.f(bArr, "array");
                jVar.f۲۱۲۶l.seek(j4);
                jVar.f۲۱۲۶l.write(bArr, i3, iMin);
            }
            int i4 = tVar.f۲۱۴۰b + iMin;
            tVar.f۲۱۴۰b = i4;
            long j6 = iMin;
            j4 += j6;
            aVar.f۲۰۹۸i -= j6;
            if (i4 == tVar.f۲۱۴۱c) {
                aVar.f۲۰۹۷h = tVar.a();
                u.a(tVar);
            }
        }
        this.f۲۱۰۴i += j3;
    }
}
