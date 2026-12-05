package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class PProfServer implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public PProfServer(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }

    private static native int __NewPProfServer(long j3);

    public native void close();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof PProfServer)) {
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

    public native void start();

    public String toString() {
        return "PProfServer{}";
    }

    public PProfServer(long j3) {
        int i__NewPProfServer = __NewPProfServer(j3);
        this.refnum = i__NewPProfServer;
        Seq.trackGoRef(i__NewPProfServer, this);
    }
}
