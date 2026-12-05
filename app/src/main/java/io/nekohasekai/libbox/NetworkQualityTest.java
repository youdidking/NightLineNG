package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkQualityTest implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public NetworkQualityTest() {
        int i__NewNetworkQualityTest = __NewNetworkQualityTest();
        this.refnum = i__NewNetworkQualityTest;
        Seq.trackGoRef(i__NewNetworkQualityTest, this);
    }

    private static native int __NewNetworkQualityTest();

    public native void cancel();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof NetworkQualityTest)) {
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

    public native void start(String str, boolean z3, int i3, boolean z4, NetworkQualityTestHandler networkQualityTestHandler);

    public String toString() {
        return "NetworkQualityTest{}";
    }

    public NetworkQualityTest(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
