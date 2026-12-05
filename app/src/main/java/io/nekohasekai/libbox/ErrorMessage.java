package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ErrorMessage implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public ErrorMessage() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public native byte[] encode();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ErrorMessage)) {
            return false;
        }
        String message = getMessage();
        String message2 = ((ErrorMessage) obj).getMessage();
        if (message == null) {
            return message2 == null;
        }
        return message.equals(message2);
    }

    public final native String getMessage();

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getMessage()});
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public final native void setMessage(String str);

    public String toString() {
        return "ErrorMessage{Message:" + getMessage() + ",}";
    }

    public ErrorMessage(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
