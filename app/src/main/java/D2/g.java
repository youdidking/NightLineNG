package D2;

import p۰۷۸w2.Q;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends Q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f۸۷۰j;

    public g(int i3, int i4, long j3, String str) {
        this.f۸۷۰j = new b(i3, i4, j3, str);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void R(c2.i iVar, Runnable runnable) {
        b.e(this.f۸۷۰j, runnable, false, 6);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void S(c2.i iVar, Runnable runnable) {
        b.e(this.f۸۷۰j, runnable, true, 2);
    }
}
