package B2;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۶۲۱e = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_next");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۶۲۲f = AtomicLongFieldUpdater.newUpdater(o.class, "_state");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f۶۲۳g = new x("REMOVE_FROZEN", 0);
    private volatile Object _next;
    private volatile long _state;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۶۲۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۶۲۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۶۲۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceArray f۶۲۷d;

    public o(int i3, boolean z3) {
        this.f۶۲۴a = i3;
        this.f۶۲۵b = z3;
        int i4 = i3 - 1;
        this.f۶۲۶c = i4;
        this.f۶۲۷d = new AtomicReferenceArray(i3);
        if (i4 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((i3 & i4) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f۶۲۲f;
            long j3 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j3) != 0) {
                return (2305843009213693952L & j3) != 0 ? 2 : 1;
            }
            int i3 = (int) (1073741823 & j3);
            int i4 = (int) ((1152921503533105152L & j3) >> 30);
            int i5 = this.f۶۲۶c;
            if (((i4 + 2) & i5) == (i3 & i5)) {
                return 1;
            }
            boolean z3 = this.f۶۲۵b;
            AtomicReferenceArray atomicReferenceArray = this.f۶۲۷d;
            if (z3 || atomicReferenceArray.get(i4 & i5) == null) {
                if (f۶۲۲f.compareAndSet(this, j3, ((-1152921503533105153L) & j3) | (((long) ((i4 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i4 & i5, obj);
                    o oVarC = this;
                    while ((atomicLongFieldUpdater.get(oVarC) & 1152921504606846976L) != 0) {
                        oVarC = oVarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = oVarC.f۶۲۷d;
                        int i6 = oVarC.f۶۲۶c & i4;
                        Object obj2 = atomicReferenceArray2.get(i6);
                        if ((obj2 instanceof n) && ((n) obj2).f۶۲۰a == i4) {
                            atomicReferenceArray2.set(i6, obj);
                        } else {
                            oVarC = null;
                        }
                        if (oVarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i7 = this.f۶۲۴a;
                if (i7 < 1024 || ((i4 - i3) & 1073741823) > (i7 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        do {
            atomicLongFieldUpdater = f۶۲۲f;
            j3 = atomicLongFieldUpdater.get(this);
            if ((j3 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j3) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, 2305843009213693952L | j3));
        return true;
    }

    public final o c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        while (true) {
            atomicLongFieldUpdater = f۶۲۲f;
            j3 = atomicLongFieldUpdater.get(this);
            if ((j3 & 1152921504606846976L) != 0) {
                break;
            }
            long j4 = j3 | 1152921504606846976L;
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j4)) {
                j3 = j4;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۶۲۱e;
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            if (oVar != null) {
                return oVar;
            }
            o oVar2 = new o(this.f۶۲۴a * 2, this.f۶۲۵b);
            int i3 = (int) (1073741823 & j3);
            int i4 = (int) ((1152921503533105152L & j3) >> 30);
            while (true) {
                int i5 = this.f۶۲۶c;
                int i6 = i3 & i5;
                if (i6 == (i5 & i4)) {
                    break;
                }
                Object nVar = this.f۶۲۷d.get(i6);
                if (nVar == null) {
                    nVar = new n(i3);
                }
                oVar2.f۶۲۷d.set(oVar2.f۶۲۶c & i3, nVar);
                i3++;
            }
            atomicLongFieldUpdater.set(oVar2, (-1152921504606846977L) & j3);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, oVar2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f۶۲۲f;
            long j3 = atomicLongFieldUpdater.get(this);
            if ((j3 & 1152921504606846976L) != 0) {
                return f۶۲۳g;
            }
            int i3 = (int) (j3 & 1073741823);
            int i4 = this.f۶۲۶c;
            int i5 = i3 & i4;
            if ((((int) ((1152921503533105152L & j3) >> 30)) & i4) == i5) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.f۶۲۷d;
            Object obj = atomicReferenceArray.get(i5);
            boolean z3 = this.f۶۲۵b;
            if (obj == null) {
                if (z3) {
                    return null;
                }
            } else {
                if (obj instanceof n) {
                    return null;
                }
                long j4 = (i3 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(this, j3, (j3 & (-1073741824)) | j4)) {
                    atomicReferenceArray.set(i5, null);
                    return obj;
                }
                if (z3) {
                    o oVarC = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f۶۲۲f;
                        long j5 = atomicLongFieldUpdater2.get(oVarC);
                        int i6 = (int) (j5 & 1073741823);
                        if ((j5 & 1152921504606846976L) != 0) {
                            oVarC = oVarC.c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(oVarC, j5, (j5 & (-1073741824)) | j4)) {
                                oVarC.f۶۲۷d.set(oVarC.f۶۲۶c & i6, null);
                                oVarC = null;
                            } else {
                                continue;
                            }
                        }
                        if (oVarC == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
