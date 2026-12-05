package p۰۷۸w2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: w2.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۸۷۴p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۱۱۷۴۲b = AtomicIntegerFieldUpdater.newUpdater(C۰۸۷۴p.class, "_handled");
    private volatile int _handled;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f۱۱۷۴۳a;

    public C۰۸۷۴p(Throwable th, boolean z3) {
        this.f۱۱۷۴۳a = th;
        this._handled = z3 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f۱۱۷۴۳a + ']';
    }
}
