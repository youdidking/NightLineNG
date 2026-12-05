package I1;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: classes.dex */
public final class I extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f۳۴۹۷a;

    public I(J j3) {
        this.f۳۴۹۷a = j3;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        p۰۴۵m2.j.f(network, "network");
        this.f۳۴۹۷a.b();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        p۰۴۵m2.j.f(network, "network");
        p۰۴۵m2.j.f(networkCapabilities, "networkCapabilities");
        this.f۳۴۹۷a.b();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        p۰۴۵m2.j.f(network, "network");
        p۰۴۵m2.j.f(linkProperties, "linkProperties");
        this.f۳۴۹۷a.b();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        p۰۴۵m2.j.f(network, "network");
        this.f۳۴۹۷a.b();
    }
}
