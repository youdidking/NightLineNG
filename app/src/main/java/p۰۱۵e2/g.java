package p۰۱۵e2;

import c2.d;
import c2.i;
import c2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends a {
    public g(d dVar) {
        super(dVar);
        if (dVar != null && dVar.getContext() != j.f۷۹۱۸h) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // c2.d
    public final i getContext() {
        return j.f۷۹۱۸h;
    }
}
