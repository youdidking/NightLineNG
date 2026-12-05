package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface CommandServerHandler {
    int connectSSHAgent();

    SystemProxyStatus getSystemProxyStatus();

    void serviceReload();

    void serviceStop();

    void setSystemProxyEnabled(boolean z3);

    void triggerNativeCrash();

    void writeDebugMessage(String str);
}
