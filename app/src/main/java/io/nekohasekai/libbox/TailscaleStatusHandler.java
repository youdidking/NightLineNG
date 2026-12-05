package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface TailscaleStatusHandler {
    void onError(String str);

    void onStatusUpdate(TailscaleStatusUpdate tailscaleStatusUpdate);
}
