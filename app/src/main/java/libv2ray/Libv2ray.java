package libv2ray;

import go.Seq;

/* JADX INFO: loaded from: classes.dex */
public abstract class Libv2ray {

    public static final class proxyCoreCallbackHandler implements Seq.Proxy, CoreCallbackHandler {
        private final int refnum;

        public proxyCoreCallbackHandler(int i3) {
            this.refnum = i3;
            Seq.trackGoRef(i3, this);
        }

        @Override // go.Seq.GoObject
        public final int incRefnum() {
            Seq.incGoRef(this.refnum, this);
            return this.refnum;
        }

        @Override // libv2ray.CoreCallbackHandler
        public native long onEmitStatus(long j3, String str);

        @Override // libv2ray.CoreCallbackHandler
        public native long shutdown();

        @Override // libv2ray.CoreCallbackHandler
        public native long startup();
    }

    public static final class proxyProcessFinder implements Seq.Proxy, ProcessFinder {
        private final int refnum;

        public proxyProcessFinder(int i3) {
            this.refnum = i3;
            Seq.trackGoRef(i3, this);
        }

        @Override // libv2ray.ProcessFinder
        public native long findProcessByConnection(String str, String str2, long j3, String str3, long j4);

        @Override // go.Seq.GoObject
        public final int incRefnum() {
            Seq.incGoRef(this.refnum, this);
            return this.refnum;
        }
    }

    static {
        Seq.touch();
        _init();
    }

    private Libv2ray() {
    }

    private static native void _init();

    public static native String checkVersionX();

    public static native String fetchQuicCertSha256(String str);

    public static native String fetchTlsCertSha256(String str);

    public static native void initCoreEnv(String str, String str2);

    public static native long measureOutboundDelay(String str, String str2);

    public static native CoreController newCoreController(CoreCallbackHandler coreCallbackHandler);

    public static native void reconcileBrowserDialer(String str);

    public static void touch() {
    }
}
