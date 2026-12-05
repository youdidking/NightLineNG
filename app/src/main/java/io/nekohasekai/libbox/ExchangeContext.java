package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeContext implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public ExchangeContext() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ExchangeContext)) {
            return false;
        }
        return true;
    }

    public native void errnoCode(int i3);

    public native void errorCode(int i3);

    public int hashCode() {
        return Arrays.hashCode(new Object[0]);
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public native void onCancel(Func func);

    public native void rawSuccess(byte[] bArr);

    public native void success(String str);

    public String toString() {
        return "ExchangeContext{}";
    }

    public ExchangeContext(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
