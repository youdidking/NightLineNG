package I2;

import T2.f;
import java.util.AbstractQueue;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractQueue {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ T2.a f۴۰۰۳h;

    public a(f fVar) {
        this.f۴۰۰۳h = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final Object peek() {
        return ((f) this.f۴۰۰۳h).f();
    }

    @Override // java.util.Queue
    public final Object poll() {
        return ((f) this.f۴۰۰۳h).d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        throw new UnsupportedOperationException();
    }
}
