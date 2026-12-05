package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface USBLocalProviderHandler {
    void onDeviceError(String str, String str2, String str3);

    void onLocalDevicesChanged();

    void onSessionError(String str, String str2);
}
