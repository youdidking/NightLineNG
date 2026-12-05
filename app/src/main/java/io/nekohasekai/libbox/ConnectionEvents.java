package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectionEvents implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public ConnectionEvents() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof ConnectionEvents) && getReset() == ((ConnectionEvents) obj).getReset();
    }

    public final native boolean getReset();

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(getReset())});
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public native ConnectionEventIterator iterator();

    public final native void setReset(boolean z3);

    public String toString() {
        return "ConnectionEvents{Reset:" + getReset() + ",}";
    }

    public ConnectionEvents(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
