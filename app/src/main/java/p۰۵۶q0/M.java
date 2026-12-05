package p۰۵۶q0;

import N0.j;
import T.p;
import p۰۴۱l2.c;
import p۰۶۲s0.InterfaceC۰۷۸۷w;

/* JADX INFO: loaded from: classes.dex */
public final class M extends p implements InterfaceC۰۷۸۷w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f۱۰۰۴۰u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f۱۰۰۴۱v;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۷w
    public final void G(long j3) {
        if (j.a(this.f۱۰۰۴۱v, j3)) {
            return;
        }
        this.f۱۰۰۴۰u.i(new j(j3));
        this.f۱۰۰۴۱v = j3;
    }

    @Override // T.p
    public final boolean x0() {
        return true;
    }
}
