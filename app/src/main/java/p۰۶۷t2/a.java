package p۰۶۷t2;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f۱۱۵۱۵a;

    public a(f fVar) {
        this.f۱۱۵۱۵a = new AtomicReference(fVar);
    }

    @Override // p۰۶۷t2.f
    public final Iterator iterator() {
        f fVar = (f) this.f۱۱۵۱۵a.getAndSet(null);
        if (fVar != null) {
            return fVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
