package p۰۶۵t0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p۰۸۰x0.a;
import p۰۸۰x0.c;

/* JADX INFO: loaded from: classes.dex */
public final class O implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Configuration f۱۱۱۳۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f۱۱۱۳۹i;

    public O(Configuration configuration, c cVar) {
        this.f۱۱۱۳۸h = configuration;
        this.f۱۱۱۳۹i = cVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f۱۱۱۳۸h;
        int iUpdateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.f۱۱۱۳۹i.f۱۲۱۳۹a.entrySet().iterator();
        while (it.hasNext()) {
            a aVar = (a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (aVar == null || Configuration.needNewResources(iUpdateFrom, aVar.f۱۲۱۳۶b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f۱۱۱۳۹i.f۱۲۱۳۹a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        this.f۱۱۱۳۹i.f۱۲۱۳۹a.clear();
    }
}
