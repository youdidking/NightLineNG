package hev.htproxy;

/* JADX INFO: loaded from: classes.dex */
public final class TProxyService {
    private static volatile String lastLoadError = "";
    private static volatile boolean loaded = false;

    private TProxyService() {
    }

    public static native long[] TProxyGetStats();

    public static native boolean TProxyIsRunning();

    public static native boolean TProxyStartService(String str, int i3);

    public static native boolean TProxyStopService();

    public static synchronized String ensureLoaded() {
        try {
            if (loaded) {
                return null;
            }
            try {
                System.loadLibrary("hev-socks5-tunnel");
                loaded = true;
                lastLoadError = "";
                return null;
            } catch (Throwable th) {
                th = th;
                if (th.getCause() != null) {
                    th = th.getCause();
                }
                StringBuilder sb = new StringBuilder();
                sb.append(th.getClass().getSimpleName());
                sb.append(": ");
                sb.append(th.getMessage() != null ? th.getMessage() : "native load failed");
                lastLoadError = sb.toString();
                return lastLoadError;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean isRunning() {
        try {
            return TProxyIsRunning();
        } catch (Throwable unused) {
            return true;
        }
    }
}
