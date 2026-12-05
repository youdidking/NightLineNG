package p۰۹۰z2;

import A2.AbstractC۰۰۰۱b;
import A2.AbstractC۰۰۰۲c;
import A2.AbstractC۰۰۰۳d;
import c2.d;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC۰۰۰۳d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۲۵۳۳a = AtomicReferenceFieldUpdater.newUpdater(W.class, Object.class, "_state");
    private volatile Object _state;

    @Override // A2.AbstractC۰۰۰۳d
    public final boolean a(AbstractC۰۰۰۱b r3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۵۳۳a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, H.f۱۲۴۹۹b);
        return true;
    }

    @Override // A2.AbstractC۰۰۰۳d
    public final d[] b(AbstractC۰۰۰۱b r3) {
        f۱۲۵۳۳a.set(this, null);
        return AbstractC۰۰۰۲c.f۱۰۹a;
    }
}
