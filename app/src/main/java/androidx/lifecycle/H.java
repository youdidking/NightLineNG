package androidx.lifecycle;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class H implements r, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۷۴۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G f۷۴۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۷۴۶۷j;

    public H(String str, G g3) {
        this.f۷۴۶۵h = str;
        this.f۷۴۶۶i = g3;
    }

    public final void a(C۰۵۰۸v r3, p۰۸۱x1.e eVar) {
        p۰۴۵m2.j.f(eVar, "registry");
        p۰۴۵m2.j.f(r3, "lifecycle");
        if (!(!this.f۷۴۶۷j)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.f۷۴۶۷j = true;
        r3.a(this);
        eVar.d(this.f۷۴۶۵h, this.f۷۴۶۶i.f۷۴۶۴e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r3, EnumC۰۵۰۱n r4) {
        if (r4 == EnumC۰۵۰۱n.ON_DESTROY) {
            this.f۷۴۶۷j = false;
            r3.e().f(this);
        }
    }
}
