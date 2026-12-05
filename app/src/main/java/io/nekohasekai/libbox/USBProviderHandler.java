package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface USBProviderHandler {
    void onAbort(String str, int i3);

    void onError(String str, String str2);

    void onReady(String str, String str2);

    void onURBRequest(USBURBRequest uSBURBRequest);
}
