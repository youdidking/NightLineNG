package androidx.lifecycle;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1.b f۷۴۸۳a = new r1.b();

    public final void a(H h3) {
        AutoCloseable autoCloseable;
        r1.b bVar = this.f۷۴۸۳a;
        if (bVar != null) {
            if (bVar.f۱۰۲۹۷d) {
                r1.b.a(h3);
                return;
            }
            synchronized (bVar.f۱۰۲۹۴a) {
                autoCloseable = (AutoCloseable) bVar.f۱۰۲۹۵b.put("androidx.lifecycle.savedstate.vm.tag", h3);
            }
            r1.b.a(autoCloseable);
        }
    }

    public final void b() {
        r1.b bVar = this.f۷۴۸۳a;
        if (bVar != null && !bVar.f۱۰۲۹۷d) {
            bVar.f۱۰۲۹۷d = true;
            synchronized (bVar.f۱۰۲۹۴a) {
                try {
                    Iterator it = bVar.f۱۰۲۹۵b.values().iterator();
                    while (it.hasNext()) {
                        r1.b.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = bVar.f۱۰۲۹۶c.iterator();
                    while (it2.hasNext()) {
                        r1.b.a((AutoCloseable) it2.next());
                    }
                    bVar.f۱۰۲۹۶c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c();
    }

    public void c() {
    }
}
