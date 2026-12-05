package io.nekohasekai.libbox;

import go.Seq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessInfo implements Seq.Proxy {
    public final int refnum;

    static {
        Libbox.touch();
    }

    public ProcessInfo() {
        int i__New = __New();
        this.refnum = i__New;
        Seq.trackGoRef(i__New, this);
    }

    private static native int __New();

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ProcessInfo)) {
            return false;
        }
        ProcessInfo processInfo = (ProcessInfo) obj;
        if (getProcessID() != processInfo.getProcessID() || getUserID() != processInfo.getUserID()) {
            return false;
        }
        String userName = getUserName();
        String userName2 = processInfo.getUserName();
        if (userName == null) {
            if (userName2 != null) {
                return false;
            }
        } else if (!userName.equals(userName2)) {
            return false;
        }
        String processPath = getProcessPath();
        String processPath2 = processInfo.getProcessPath();
        if (processPath == null) {
            return processPath2 == null;
        }
        return processPath.equals(processPath2);
    }

    public final native long getProcessID();

    public final native String getProcessPath();

    public final native int getUserID();

    public final native String getUserName();

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(getProcessID()), Integer.valueOf(getUserID()), getUserName(), getProcessPath()});
    }

    @Override // go.Seq.GoObject
    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    public native StringIterator packageNames();

    public final native void setProcessID(long j3);

    public final native void setProcessPath(String str);

    public final native void setUserID(int i3);

    public final native void setUserName(String str);

    public String toString() {
        return "ProcessInfo{ProcessID:" + getProcessID() + ",UserID:" + getUserID() + ",UserName:" + getUserName() + ",ProcessPath:" + getProcessPath() + ",}";
    }

    public ProcessInfo(int i3) {
        this.refnum = i3;
        Seq.trackGoRef(i3, this);
    }
}
