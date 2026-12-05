package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class STUNTest implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public STUNTest() {
        int i__NewSTUNTest = __NewSTUNTest();
        this.refnum = i__NewSTUNTest;
        Seq.trackGoRef(i__NewSTUNTest, this);
    }

    private static native int __NewSTUNTest();

    public native void cancel();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof STUNTest)) {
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

    public native void start(String str, STUNTestHandler sTUNTestHandler);

    public String toString() {
        return "STUNTest{}";
    }

    public STUNTest(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
