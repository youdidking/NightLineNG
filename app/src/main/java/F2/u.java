package F2;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f۲۱۴۶a = new t(new byte[0], 0, 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f۲۱۴۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f۲۱۴۸c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f۲۱۴۷b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i3 = 0; i3 < iHighestOneBit; i3++) {
            atomicReferenceArr[i3] = new AtomicReference();
        }
        f۲۱۴۸c = atomicReferenceArr;
    }

    public static final void a(t tVar) {
        p۰۴۵m2.j.f(tVar, "segment");
        if (tVar.f۲۱۴۴f != null || tVar.f۲۱۴۵g != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (tVar.f۲۱۴۲d) {
            return;
        }
        AtomicReference atomicReference = f۲۱۴۸c[(int) (Thread.currentThread().getId() & (((long) f۲۱۴۷b) - 1))];
        t tVar2 = f۲۱۴۶a;
        t tVar3 = (t) atomicReference.getAndSet(tVar2);
        if (tVar3 == tVar2) {
            return;
        }
        int i3 = tVar3 != null ? tVar3.f۲۱۴۱c : 0;
        if (i3 >= 65536) {
            atomicReference.set(tVar3);
            return;
        }
        tVar.f۲۱۴۴f = tVar3;
        tVar.f۲۱۴۰b = 0;
        tVar.f۲۱۴۱c = i3 + 8192;
        atomicReference.set(tVar);
    }

    public static final t b() {
        AtomicReference atomicReference = f۲۱۴۸c[(int) (Thread.currentThread().getId() & (((long) f۲۱۴۷b) - 1))];
        t tVar = f۲۱۴۶a;
        t tVar2 = (t) atomicReference.getAndSet(tVar);
        if (tVar2 == tVar) {
            return new t();
        }
        if (tVar2 == null) {
            atomicReference.set(null);
            return new t();
        }
        atomicReference.set(tVar2.f۲۱۴۴f);
        tVar2.f۲۱۴۴f = null;
        tVar2.f۲۱۴۱c = 0;
        return tVar2;
    }
}
