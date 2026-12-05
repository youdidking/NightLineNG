package p۰۶۵t0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p۰۸۰x0.d;

/* JADX INFO: loaded from: classes.dex */
public final class P implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f۱۱۱۴۲h;

    public P(d dVar) {
        this.f۱۱۱۴۲h = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        d dVar = this.f۱۱۱۴۲h;
        synchronized (dVar) {
            dVar.f۱۲۱۴۰a.a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        d dVar = this.f۱۱۱۴۲h;
        synchronized (dVar) {
            dVar.f۱۲۱۴۰a.a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        d dVar = this.f۱۱۱۴۲h;
        synchronized (dVar) {
            dVar.f۱۲۱۴۰a.a();
        }
    }
}
