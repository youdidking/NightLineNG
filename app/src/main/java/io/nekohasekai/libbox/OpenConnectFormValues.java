package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class OpenConnectFormValues implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public OpenConnectFormValues() {
        int i__NewOpenConnectFormValues = __NewOpenConnectFormValues();
        this.refnum = i__NewOpenConnectFormValues;
        Seq.trackGoRef(i__NewOpenConnectFormValues, this);
    }

    private static native int __NewOpenConnectFormValues();

    public native void add(String str, String str2);

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof OpenConnectFormValues)) {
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

    public String toString() {
        return "OpenConnectFormValues{}";
    }

    public OpenConnectFormValues(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
