package libv2ray;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class CoreController implements Seq.Proxy {
    private final int refnum;

    static {
        Libv2ray.touch();
    }

    public CoreController(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }

    private static native int __NewCoreController(CoreCallbackHandler coreCallbackHandler);

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CoreController)) {
            return false;
        }
        CoreController coreController = (CoreController) obj;
        CoreCallbackHandler callbackHandler = getCallbackHandler();
        CoreCallbackHandler callbackHandler2 = coreController.getCallbackHandler();
        if (callbackHandler == null) {
            if (callbackHandler2 != null) {
                return false;
            }
        } else if (!callbackHandler.equals(callbackHandler2)) {
            return false;
        }
        return getIsRunning() == coreController.getIsRunning();
    }

    public final native CoreCallbackHandler getCallbackHandler();

    public final native boolean getIsRunning();

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getCallbackHandler(), Boolean.valueOf(getIsRunning())});
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public native long measureDelay(String str);

    public native String queryAllOutboundTrafficStats();

    public native void registerProcessFinder(ProcessFinder processFinder);

    public final native void setCallbackHandler(CoreCallbackHandler coreCallbackHandler);

    public final native void setIsRunning(boolean z3);

    public native void startLoop(String str, int i3);

    public native void stopLoop();

    public String toString() {
        return "CoreController{CallbackHandler:" + getCallbackHandler() + ",IsRunning:" + getIsRunning() + ",}";
    }

    public CoreController(CoreCallbackHandler coreCallbackHandler) {
        int i__NewCoreController = __NewCoreController(coreCallbackHandler);
        this.refnum = i__NewCoreController;
        Seq.trackGoRef(i__NewCoreController, this);
    }
}
