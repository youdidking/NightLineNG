package E2;

import B2.x;
import X.k;
import Y1.n;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public final class d extends h implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۸۸۳h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner");
    private volatile Object owner;

    public d(boolean z3) {
        super(z3 ? 1 : 0);
        this.owner = z3 ? null : e.f۱۸۸۴a;
    }

    public final Object c(c2.d dVar, Object obj) {
        boolean zD = d(obj);
        n nVar = n.f۶۷۷۲a;
        if (zD) {
            return nVar;
        }
        C۰۸۶۵g r3 = AbstractC۰۸۸۳z.l(k.C(dVar));
        try {
            a(new c(this, r3, obj));
            Object objS = r3.s();
            p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
            if (objS != aVar) {
                objS = nVar;
            }
            return objS == aVar ? objS : nVar;
        } catch (Throwable th) {
            r3.A();
            throw th;
        }
    }

    public final boolean d(Object obj) {
        int i3;
        char c3;
        char c4;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f۱۸۹۱g;
            int i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = this.f۱۸۹۲a;
            if (i4 > i5) {
                do {
                    i3 = atomicIntegerFieldUpdater.get(this);
                    if (i3 <= i5) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, i5));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۸۸۳h;
                if (i4 <= 0) {
                    if (obj != null) {
                        while (true) {
                            if (Math.max(atomicIntegerFieldUpdater.get(this), 0) != 0) {
                                c4 = 0;
                                break;
                            }
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != e.f۱۸۸۴a) {
                                if (obj2 != obj) {
                                    c4 = 2;
                                    break;
                                }
                                c4 = 1;
                                break;
                            }
                        }
                        if (c4 == 1) {
                            c3 = 2;
                            break;
                        }
                        if (c4 != 2) {
                        }
                    }
                    c3 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i4, i4 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    c3 = 0;
                    break;
                }
            }
        }
        if (c3 == 0) {
            return true;
        }
        if (c3 == 1) {
            return false;
        }
        if (c3 != 2) {
            throw new IllegalStateException("unexpected".toString());
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    public final void e(Object obj) {
        while (Math.max(h.f۱۸۹۱g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۸۸۳h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            x xVar = e.f۱۸۸۴a;
            if (obj2 != xVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, xVar)) {
                        b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC۰۸۸۳z.j(this));
        sb.append("[isLocked=");
        sb.append(Math.max(h.f۱۸۹۱g.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f۱۸۸۳h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
