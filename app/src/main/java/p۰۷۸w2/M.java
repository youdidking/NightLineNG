package p۰۷۸w2;

import B2.C;
import B2.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class M implements Runnable, Comparable, H {
    private volatile Object _heap;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f۱۱۶۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۱۶۸۶i = -1;

    public M(long j3) {
        this.f۱۱۶۸۵h = j3;
    }

    public final C a() {
        Object obj = this._heap;
        if (obj instanceof C) {
            return (C) obj;
        }
        return null;
    }

    @Override // p۰۷۸w2.H
    public final void b() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                x xVar = AbstractC۰۸۸۳z.f۱۱۷۶۸b;
                if (obj == xVar) {
                    return;
                }
                N n3 = obj instanceof N ? (N) obj : null;
                if (n3 != null) {
                    synchronized (n3) {
                        if (a() != null) {
                            n3.b(this.f۱۱۶۸۶i);
                        }
                    }
                }
                this._heap = xVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j3 = this.f۱۱۶۸۵h - ((M) obj).f۱۱۶۸۵h;
        if (j3 > 0) {
            return 1;
        }
        return j3 < 0 ? -1 : 0;
    }

    public final int d(long j3, N n3, O o3) {
        synchronized (this) {
            if (this._heap == AbstractC۰۸۸۳z.f۱۱۷۶۸b) {
                return 2;
            }
            synchronized (n3) {
                try {
                    M[] mArr = n3.f۵۸۳a;
                    M m3 = mArr != null ? mArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O.f۱۱۶۸۸n;
                    o3.getClass();
                    if (O.f۱۱۶۹۰p.get(o3) != 0) {
                        return 1;
                    }
                    if (m3 == null) {
                        n3.f۱۱۶۸۷c = j3;
                    } else {
                        long j4 = m3.f۱۱۶۸۵h;
                        if (j4 - j3 < 0) {
                            j3 = j4;
                        }
                        if (j3 - n3.f۱۱۶۸۷c > 0) {
                            n3.f۱۱۶۸۷c = j3;
                        }
                    }
                    long j5 = this.f۱۱۶۸۵h;
                    long j6 = n3.f۱۱۶۸۷c;
                    if (j5 - j6 < 0) {
                        this.f۱۱۶۸۵h = j6;
                    }
                    n3.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void e(N n3) {
        if (this._heap == AbstractC۰۸۸۳z.f۱۱۷۶۸b) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = n3;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f۱۱۶۸۵h + ']';
    }
}
