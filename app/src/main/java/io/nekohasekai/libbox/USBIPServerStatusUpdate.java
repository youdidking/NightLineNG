package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class USBIPServerStatusUpdate implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public USBIPServerStatusUpdate() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof USBIPServerStatusUpdate)) {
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

    public native USBIPServerStatusIterator servers();

    public String toString() {
        return "USBIPServerStatusUpdate{}";
    }

    public USBIPServerStatusUpdate(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
