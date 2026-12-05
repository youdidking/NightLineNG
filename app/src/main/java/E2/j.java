package E2;

import B2.v;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class j extends v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicReferenceArray f۱۹۰۰l;

    public j(long j3, j jVar, int i3) {
        super(j3, jVar, i3);
        this.f۱۹۰۰l = new AtomicReferenceArray(i.f۱۸۹۹f);
    }

    @Override // B2.v
    public final int f() {
        return i.f۱۸۹۹f;
    }

    @Override // B2.v
    public final void g(int i3, c2.i iVar) {
        this.f۱۹۰۰l.set(i3, i.f۱۸۹۸e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f۶۳۶j + ", hashCode=" + hashCode() + ']';
    }
}
