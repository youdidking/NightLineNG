package androidx.room;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class D implements c2.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final V2.d f۷۵۳۵j = new V2.d(12);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c2.f f۷۵۳۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f۷۵۳۷i = new AtomicInteger(0);

    public D(c2.f fVar) {
        this.f۷۵۳۶h = fVar;
    }

    @Override // c2.i
    public final c2.i A(c2.h hVar) {
        return X.k.F(this, hVar);
    }

    @Override // c2.i
    public final Object G(Object obj, p۰۴۱l2.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // c2.i
    public final c2.g O(c2.h hVar) {
        return X.k.y(this, hVar);
    }

    @Override // c2.g
    public final c2.h getKey() {
        return f۷۵۳۵j;
    }

    @Override // c2.i
    public final c2.i k(c2.i iVar) {
        return X.k.I(this, iVar);
    }
}
