package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Connections implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public Connections() {
        int i__NewConnections = __NewConnections();
        this.refnum = i__NewConnections;
        Seq.trackGoRef(i__NewConnections, this);
    }

    private static native int __NewConnections();

    public native void applyEvents(ConnectionEvents connectionEvents);

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Connections)) {
            return false;
        }
        return true;
    }

    public native void filterState(int i3);

    public int hashCode() {
        return Arrays.hashCode(new Object[0]);
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public native ConnectionIterator iterator();

    public native void sortByDate();

    public native void sortByTraffic();

    public native void sortByTrafficTotal();

    public String toString() {
        return "Connections{}";
    }

    public Connections(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
