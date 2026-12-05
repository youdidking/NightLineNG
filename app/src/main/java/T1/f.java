package T1;

import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f۶۵۰۰a = new HashSet();

    public final void a() {
        if (p۰۰۰a.a.f۶۸۸۸e == null) {
            p۰۰۰a.a.f۶۸۸۸e = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() != p۰۰۰a.a.f۶۸۸۸e) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
        Iterator it = this.f۶۵۰۰a.iterator();
        if (it.hasNext()) {
            H.h(it.next());
            throw null;
        }
    }
}
