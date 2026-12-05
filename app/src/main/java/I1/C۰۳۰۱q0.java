package I1;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.lang.reflect.InvocationTargetException;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: I1.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۰۱q0 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۳۲۴z0 f۳۸۸۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f۳۸۹۰b;

    public C۰۳۰۱q0(AbstractC۰۳۲۴z0 r3, ConnectivityManager connectivityManager) {
        this.f۳۸۸۹a = r3;
        this.f۳۸۹۰b = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) throws IllegalAccessException, InvocationTargetException {
        Object objS;
        EnumC۰۲۷۱g0 r3;
        p۰۴۵m2.j.f(network, "network");
        try {
            NetworkCapabilities networkCapabilities = this.f۳۸۹۰b.getNetworkCapabilities(network);
            objS = Boolean.valueOf(networkCapabilities != null && networkCapabilities.hasTransport(4));
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Object obj = Boolean.FALSE;
        if (objS instanceof Y1.i) {
            objS = obj;
        }
        boolean zBooleanValue = ((Boolean) objS).booleanValue();
        C۰۲۷۴h0 r4 = this.f۳۸۸۹a.C;
        synchronized (r4) {
            try {
                if (zBooleanValue) {
                    r3 = EnumC۰۲۷۱g0.f۳۷۱۹h;
                } else {
                    Object obj2 = r4.f۳۷۲۹h;
                    r4.f۳۷۲۹h = network;
                    r3 = (obj2 == null || obj2.equals(network)) ? EnumC۰۲۷۱g0.f۳۷۲۰i : EnumC۰۲۷۱g0.f۳۷۲۱j;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iOrdinal = r3.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                try {
                    this.f۳۸۸۹a.setUnderlyingNetworks(new Network[]{network});
                    return;
                } catch (Throwable th3) {
                    Y0.d.s(th3);
                    return;
                }
            }
            if (iOrdinal != 2) {
                throw new B1.c();
            }
            try {
                this.f۳۸۸۹a.setUnderlyingNetworks(new Network[]{network});
            } catch (Throwable th4) {
                Y0.d.s(th4);
            }
            if (H1.m.a().C) {
                AbstractC۰۳۲۴z0 r6 = this.f۳۸۸۹a;
                p۰۷۸w2.n0 n0Var = r6.f۳۹۸۱D;
                if (n0Var != null) {
                    n0Var.b(null);
                }
                r6.f۳۹۸۱D = AbstractC۰۸۸۳z.r(r6.f۳۹۸۳h, null, 0, new C۰۳۰۹t0(r6, null), 3);
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        boolean zEquals;
        p۰۴۵m2.j.f(network, "network");
        C۰۲۷۴h0 r3 = this.f۳۸۸۹a.C;
        synchronized (r3) {
            zEquals = network.equals(r3.f۳۷۲۹h);
        }
        if (zEquals) {
            try {
                this.f۳۸۸۹a.setUnderlyingNetworks(null);
            } catch (Throwable th) {
                Y0.d.s(th);
            }
        }
    }
}
