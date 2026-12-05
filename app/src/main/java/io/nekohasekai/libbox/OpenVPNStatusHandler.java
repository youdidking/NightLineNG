package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface OpenVPNStatusHandler {
    void onError(String str);

    void onStatusUpdate(OpenVPNStatusUpdate openVPNStatusUpdate);
}
