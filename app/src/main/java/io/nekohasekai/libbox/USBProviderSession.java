package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class USBProviderSession implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public USBProviderSession() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public native void attachDevice(USBDeviceDescriptor uSBDeviceDescriptor);

    public native void close();

    public native void detachDevice(String str);

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof USBProviderSession)) {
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

    public native void sendURBResponse(USBURBResponse uSBURBResponse);

    public String toString() {
        return "USBProviderSession{}";
    }

    public USBProviderSession(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
