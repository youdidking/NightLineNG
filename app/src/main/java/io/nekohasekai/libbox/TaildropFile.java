package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class TaildropFile implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public TaildropFile() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TaildropFile)) {
            return false;
        }
        TaildropFile taildropFile = (TaildropFile) obj;
        String name = getName();
        String name2 = taildropFile.getName();
        if (name == null) {
            if (name2 != null) {
                return false;
            }
        } else if (!name.equals(name2)) {
            return false;
        }
        if (getSize() != taildropFile.getSize()) {
            return false;
        }
        String senderName = getSenderName();
        String senderName2 = taildropFile.getSenderName();
        if (senderName == null) {
            if (senderName2 != null) {
                return false;
            }
        } else if (!senderName.equals(senderName2)) {
            return false;
        }
        return getModifiedAt() == taildropFile.getModifiedAt();
    }

    public final native long getModifiedAt();

    public final native String getName();

    public final native String getSenderName();

    public final native long getSize();

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getName(), Long.valueOf(getSize()), getSenderName(), Long.valueOf(getModifiedAt())});
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public final native void setModifiedAt(long j3);

    public final native void setName(String str);

    public final native void setSenderName(String str);

    public final native void setSize(long j3);

    public String toString() {
        return "TaildropFile{Name:" + getName() + ",Size:" + getSize() + ",SenderName:" + getSenderName() + ",ModifiedAt:" + getModifiedAt() + ",}";
    }

    public TaildropFile(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
