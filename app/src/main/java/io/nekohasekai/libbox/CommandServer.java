package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class CommandServer implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public CommandServer(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }

    private static native int __NewCommandServer(CommandServerHandler commandServerHandler, PlatformInterface platformInterface);

    public native void cancelNotification(String str, int i3);

    public native void close();

    public native void closeService();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CommandServer)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[0]);
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public native boolean needFindProcess();

    public native boolean needWIFIState();

    public native HTTPClient newHTTPClient();

    public native void pause();

    public native void recordScreenState(boolean z3);

    public native void resetNetwork();

    public native void setError(String str);

    public native void start();

    public native void startOrReloadService(String str, OverrideOptions overrideOptions);

    public String toString() {
        return "CommandServer{}";
    }

    public native void updateWIFIState();

    public native void wake();

    public native void wakeNow();

    public native void writeMessage(int i3, String str);

    public CommandServer(CommandServerHandler commandServerHandler, PlatformInterface platformInterface) {
        int i__NewCommandServer = __NewCommandServer(commandServerHandler, platformInterface);
        this.refnum = i__NewCommandServer;
        Seq.trackGoRef(i__NewCommandServer, this);
    }
}
