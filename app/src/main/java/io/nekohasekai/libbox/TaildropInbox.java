package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class TaildropInbox implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public TaildropInbox() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TaildropInbox)) {
            return false;
        }
        String endpointTag = getEndpointTag();
        String endpointTag2 = ((TaildropInbox) obj).getEndpointTag();
        if (endpointTag == null) {
            return endpointTag2 == null;
        }
        return endpointTag.equals(endpointTag2);
    }

    public native TaildropFileIterator files();

    public final native String getEndpointTag();

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getEndpointTag()});
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public native TaildropReceivingFileIterator receiving();

    public final native void setEndpointTag(String str);

    public String toString() {
        return "TaildropInbox{EndpointTag:" + getEndpointTag() + ",}";
    }

    public TaildropInbox(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
