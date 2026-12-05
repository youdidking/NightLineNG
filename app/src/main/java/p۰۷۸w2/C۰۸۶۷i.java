package p۰۷۸w2;

import B2.AbstractC۰۰۴۱a;
import B2.h;
import B2.x;
import Y1.n;
import c2.d;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: w2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۶۷i extends Z {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C۰۸۶۵g f۱۱۷۳۳l;

    public C۰۸۶۷i(C۰۸۶۵g r3) {
        this.f۱۱۷۳۳l = r3;
    }

    @Override // p۰۴۱l2.c
    public final /* bridge */ /* synthetic */ Object i(Object obj) throws IllegalAccessException, InvocationTargetException {
        o((Throwable) obj);
        return n.f۶۷۷۲a;
    }

    @Override // p۰۷۸w2.b0
    public final void o(Throwable th) throws IllegalAccessException, InvocationTargetException {
        g0 g0VarN = n();
        C۰۸۶۵g r3 = this.f۱۱۷۳۳l;
        Throwable thR = r3.r(g0VarN);
        if (r3.x()) {
            d dVar = r3.f۱۱۷۲۷k;
            j.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            h hVar = (h) dVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.f۶۰۱o;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                x xVar = AbstractC۰۰۴۱a.f۵۹۱d;
                if (j.a(obj, xVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, xVar, thR)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != xVar) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(hVar) == obj);
                }
            }
        }
        r3.q(thR);
        if (r3.x()) {
            return;
        }
        r3.m();
    }
}
