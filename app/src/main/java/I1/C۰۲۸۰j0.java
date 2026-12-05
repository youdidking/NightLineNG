package I1;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: renamed from: I1.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۲۸۰j0 implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۷۳۹h;

    public /* synthetic */ C۰۲۸۰j0(int i3) {
        this.f۳۷۳۹h = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.f۳۷۳۹h) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                long jLongValue2 = ((Long) obj2).longValue();
                p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                E.n(jLongValue, jLongValue2);
                E.f();
                return Y1.n.f۶۷۷۲a;
            default:
                String str = (String) obj;
                Proxy proxy = (Proxy) obj2;
                p۰۴۵m2.j.f(str, "url");
                p۰۴۵m2.j.f(proxy, "proxy");
                URLConnection uRLConnectionOpenConnection = new URL(str).openConnection(proxy);
                p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                return (HttpURLConnection) uRLConnectionOpenConnection;
        }
    }
}
