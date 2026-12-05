package F2;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class e implements x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f۲۱۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f۲۱۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۲۱۰۸j;

    public e(j jVar, long j3) {
        p۰۴۵m2.j.f(jVar, "fileHandle");
        this.f۲۱۰۶h = jVar;
        this.f۲۱۰۷i = j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f۲۱۰۸j) {
            return;
        }
        this.f۲۱۰۸j = true;
        j jVar = this.f۲۱۰۶h;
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

    @Override // F2.x
    public final long n(a aVar, long j3) {
        long j4;
        long j5;
        long j6;
        int i3;
        p۰۴۵m2.j.f(aVar, "sink");
        int i4 = 1;
        if (!(!this.f۲۱۰۸j)) {
            throw new IllegalStateException("closed".toString());
        }
        j jVar = this.f۲۱۰۶h;
        long j7 = this.f۲۱۰۷i;
        jVar.getClass();
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        long j8 = j3 + j7;
        long j9 = j7;
        while (true) {
            if (j9 < j8) {
                t tVarA = aVar.A(i4);
                byte[] bArr = tVarA.f۲۱۳۹a;
                int i5 = tVarA.f۲۱۴۱c;
                j4 = j7;
                int iMin = (int) Math.min(j8 - j9, 8192 - i5);
                synchronized (jVar) {
                    p۰۴۵m2.j.f(bArr, "array");
                    jVar.f۲۱۲۶l.seek(j9);
                    i3 = 0;
                    while (true) {
                        if (i3 < iMin) {
                            int i6 = jVar.f۲۱۲۶l.read(bArr, i5, iMin - i3);
                            if (i6 != -1) {
                                i3 += i6;
                            } else if (i3 == 0) {
                                i3 = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i3 == -1) {
                    if (tVarA.f۲۱۴۰b == tVarA.f۲۱۴۱c) {
                        aVar.f۲۰۹۷h = tVarA.a();
                        u.a(tVarA);
                    }
                    if (j4 == j9) {
                        j6 = -1;
                        j5 = -1;
                        break;
                    }
                } else {
                    tVarA.f۲۱۴۱c += i3;
                    long j10 = i3;
                    j9 += j10;
                    aVar.f۲۰۹۸i += j10;
                    j7 = j4;
                    i4 = 1;
                }
            } else {
                j4 = j7;
            }
            j5 = j9 - j4;
            j6 = -1;
            break;
        }
        if (j5 != j6) {
            this.f۲۱۰۷i += j5;
        }
        return j5;
    }
}
