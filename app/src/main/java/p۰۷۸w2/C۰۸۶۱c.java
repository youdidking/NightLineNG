package p۰۷۸w2;

import c2.i;
import java.util.concurrent.locks.LockSupport;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: w2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۶۱c extends AbstractC۰۸۵۹a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Thread f۱۱۷۰۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final P f۱۱۷۰۷l;

    public C۰۸۶۱c(i iVar, Thread thread, P p3) {
        super(iVar, true);
        this.f۱۱۷۰۶k = thread;
        this.f۱۱۷۰۷l = p3;
    }

    @Override // p۰۷۸w2.g0
    public final void s(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f۱۱۷۰۶k;
        if (j.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
