package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface BridgeSession {
    void close();

    int fileDescriptor();

    boolean inet6Active();

    String name();

    void setEgress(String str);
}
