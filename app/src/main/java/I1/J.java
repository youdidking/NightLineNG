package I1;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.HandlerThread;
import io.nekohasekai.libbox.InterfaceUpdateListener;
import java.net.NetworkInterface;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f۳۵۰۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceUpdateListener f۳۵۰۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HandlerThread f۳۵۰۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I f۳۵۰۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f۳۵۰۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۳۵۰۶f = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۳۵۰۷g;

    public J(ConnectivityManager connectivityManager) {
        this.f۳۵۰۱a = connectivityManager;
    }

    public final void a(InterfaceUpdateListener interfaceUpdateListener, String str, int i3, boolean z3) {
        Object objS;
        if (str.equals(this.f۳۵۰۵e) && i3 == this.f۳۵۰۶f && z3 == this.f۳۵۰۷g) {
            return;
        }
        this.f۳۵۰۵e = str;
        this.f۳۵۰۶f = i3;
        this.f۳۵۰۷g = z3;
        try {
            interfaceUpdateListener.updateDefaultInterface(str, i3, z3, false);
            objS = Y1.n.f۶۷۷۲a;
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("Default interface update failed: ", thA.getMessage(), L.f۳۵۲۶a, "SING-BOX");
        }
    }

    public final void b() {
        Object objS;
        Object objS2;
        String interfaceName;
        Object objS3;
        Object objS4;
        ConnectivityManager connectivityManager = this.f۳۵۰۱a;
        InterfaceUpdateListener interfaceUpdateListener = this.f۳۵۰۲b;
        if (interfaceUpdateListener == null) {
            return;
        }
        try {
            objS = connectivityManager.getActiveNetwork();
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        Network network = (Network) objS;
        boolean z3 = false;
        if (network == null) {
            a(interfaceUpdateListener, "", -1, false);
            return;
        }
        try {
            objS2 = connectivityManager.getLinkProperties(network);
        } catch (Throwable th2) {
            objS2 = Y0.d.s(th2);
        }
        if (objS2 instanceof Y1.i) {
            objS2 = null;
        }
        LinkProperties linkProperties = (LinkProperties) objS2;
        if (linkProperties == null || (interfaceName = linkProperties.getInterfaceName()) == null) {
            return;
        }
        try {
            NetworkInterface byName = NetworkInterface.getByName(interfaceName);
            objS3 = byName != null ? Integer.valueOf(byName.getIndex()) : null;
        } catch (Throwable th3) {
            objS3 = Y0.d.s(th3);
        }
        if (objS3 instanceof Y1.i) {
            objS3 = null;
        }
        Integer num = (Integer) objS3;
        if (num != null) {
            int iIntValue = num.intValue();
            try {
                objS4 = connectivityManager.getNetworkCapabilities(network);
            } catch (Throwable th4) {
                objS4 = Y0.d.s(th4);
            }
            NetworkCapabilities networkCapabilities = (NetworkCapabilities) (objS4 instanceof Y1.i ? null : objS4);
            if (networkCapabilities != null && !networkCapabilities.hasCapability(11)) {
                z3 = true;
            }
            a(interfaceUpdateListener, interfaceName, iIntValue, z3);
        }
    }

    public final void c() {
        I i3 = this.f۳۵۰۴d;
        if (i3 != null) {
            try {
                this.f۳۵۰۱a.unregisterNetworkCallback(i3);
            } catch (Throwable th) {
                Y0.d.s(th);
            }
        }
        this.f۳۵۰۴d = null;
        this.f۳۵۰۲b = null;
        this.f۳۵۰۵e = null;
        this.f۳۵۰۶f = Integer.MIN_VALUE;
        HandlerThread handlerThread = this.f۳۵۰۳c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.f۳۵۰۳c = null;
    }
}
