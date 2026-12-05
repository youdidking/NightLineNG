package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class TailscaleSSHSession implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public TailscaleSSHSession() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public native void close();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TailscaleSSHSession)) {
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

    public native void sendInput(byte[] bArr);

    public native void sendResize(int i3, int i4, int i5, int i6);

    public String toString() {
        return "TailscaleSSHSession{}";
    }

    public TailscaleSSHSession(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
