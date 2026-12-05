package I1;

import java.io.Closeable;
import java.io.IOException;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.ListIterator;

/* JADX INFO: renamed from: I1.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۶۰c1 implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Proxy f۳۶۸۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f۳۶۸۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۳۶۸۴j;

    public C۰۲۶۰c1(C۰۲۵۴a1 r6) {
        this.f۳۶۸۲h = r6 != null ? new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", r6.f۳۶۶۶a)) : null;
        if (r6 == null || r6.f۳۶۶۷b.length() <= 0) {
            return;
        }
        Authenticator.setDefault(new C۰۲۵۷b1(r6));
        this.f۳۶۸۴j = true;
    }

    public final Object a(p۰۴۱l2.c cVar) throws Throwable {
        p۰۰۲a2.b bVarU = X.d.u();
        String str = this.f۳۶۸۳i;
        if (str != null) {
            bVarU.add(str);
        }
        for (String str2 : AbstractC۰۲۶۳d1.f۳۶۸۸a) {
            if (!bVarU.contains(str2)) {
                bVarU.add(str2);
            }
        }
        ListIterator listIterator = X.d.m(bVarU).listIterator(0);
        Throwable th = null;
        do {
            R.v vVar = (R.v) listIterator;
            if (!vVar.hasNext()) {
                if (th == null) {
                    throw new IOException("Registration API unreachable");
                }
                throw th;
            }
            String str3 = (String) vVar.next();
            try {
                Object objI = cVar.i(str3);
                this.f۳۶۸۳i = str3;
                return objI;
            } catch (Throwable th2) {
                th = th2;
            }
        } while (AbstractC۰۲۶۳d1.c(th));
        throw th;
    }

    public final HttpURLConnection b(String str) {
        p۰۴۵m2.j.f(str, "url");
        Proxy proxy = this.f۳۶۸۲h;
        URLConnection uRLConnectionOpenConnection = proxy == null ? new URL(str).openConnection() : new URL(str).openConnection(proxy);
        p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f۳۶۸۴j) {
            Authenticator.setDefault(null);
            this.f۳۶۸۴j = false;
        }
    }
}
