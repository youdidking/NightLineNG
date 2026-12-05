package p۰۷۸w2;

import c2.d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: w2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۶۶h extends C۰۸۷۴p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۱۱۷۳۱c = AtomicIntegerFieldUpdater.newUpdater(C۰۸۶۶h.class, "_resumed");
    private volatile int _resumed;

    public C۰۸۶۶h(d dVar, Throwable th, boolean z3) {
        if (th == null) {
            th = new CancellationException("Continuation " + dVar + " was cancelled normally");
        }
        super(th, z3);
        this._resumed = 0;
    }
}
