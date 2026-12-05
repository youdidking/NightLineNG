package F2;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۲۱۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۲۱۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۲۱۲۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ReentrantLock f۲۱۲۵k = new ReentrantLock();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RandomAccessFile f۲۱۲۶l;

    public j(boolean z3, RandomAccessFile randomAccessFile) {
        this.f۲۱۲۲h = z3;
        this.f۲۱۲۶l = randomAccessFile;
    }

    public static d a(j jVar) {
        if (!jVar.f۲۱۲۲h) {
            throw new IllegalStateException("file handle is read-only".toString());
        }
        ReentrantLock reentrantLock = jVar.f۲۱۲۵k;
        reentrantLock.lock();
        try {
            if (!(!jVar.f۲۱۲۳i)) {
                throw new IllegalStateException("closed".toString());
            }
            jVar.f۲۱۲۴j++;
            reentrantLock.unlock();
            return new d(jVar, 0L);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long b() {
        long length;
        ReentrantLock reentrantLock = this.f۲۱۲۵k;
        reentrantLock.lock();
        try {
            if (!(!this.f۲۱۲۳i)) {
                throw new IllegalStateException("closed".toString());
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.f۲۱۲۶l.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f۲۱۲۵k;
        reentrantLock.lock();
        try {
            if (this.f۲۱۲۳i) {
                reentrantLock.unlock();
                return;
            }
            this.f۲۱۲۳i = true;
            int i3 = this.f۲۱۲۴j;
            reentrantLock.unlock();
            if (i3 != 0) {
                return;
            }
            synchronized (this) {
                this.f۲۱۲۶l.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final e e(long j3) {
        ReentrantLock reentrantLock = this.f۲۱۲۵k;
        reentrantLock.lock();
        try {
            if (!(!this.f۲۱۲۳i)) {
                throw new IllegalStateException("closed".toString());
            }
            this.f۲۱۲۴j++;
            reentrantLock.unlock();
            return new e(this, j3);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.f۲۱۲۲h) {
            throw new IllegalStateException("file handle is read-only".toString());
        }
        ReentrantLock reentrantLock = this.f۲۱۲۵k;
        reentrantLock.lock();
        try {
            if (!(!this.f۲۱۲۳i)) {
                throw new IllegalStateException("closed".toString());
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.f۲۱۲۶l.getFD().sync();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
