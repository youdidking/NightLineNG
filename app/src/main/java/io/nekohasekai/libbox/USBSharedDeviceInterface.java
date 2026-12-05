package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class USBSharedDeviceInterface implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public USBSharedDeviceInterface() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof USBSharedDeviceInterface)) {
            return false;
        }
        USBSharedDeviceInterface uSBSharedDeviceInterface = (USBSharedDeviceInterface) obj;
        return getInterfaceClass() == uSBSharedDeviceInterface.getInterfaceClass() && getInterfaceSubClass() == uSBSharedDeviceInterface.getInterfaceSubClass() && getInterfaceProtocol() == uSBSharedDeviceInterface.getInterfaceProtocol();
    }

    public final native int getInterfaceClass();

    public final native int getInterfaceProtocol();

    public final native int getInterfaceSubClass();

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(getInterfaceClass()), Integer.valueOf(getInterfaceSubClass()), Integer.valueOf(getInterfaceProtocol())});
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public final native void setInterfaceClass(int i3);

    public final native void setInterfaceProtocol(int i3);

    public final native void setInterfaceSubClass(int i3);

    public String toString() {
        return "USBSharedDeviceInterface{InterfaceClass:" + getInterfaceClass() + ",InterfaceSubClass:" + getInterfaceSubClass() + ",InterfaceProtocol:" + getInterfaceProtocol() + ",}";
    }

    public USBSharedDeviceInterface(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
