package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface OpenConnectStatusHandler {
    void onError(String str);

    void onStatusUpdate(OpenConnectStatusUpdate openConnectStatusUpdate);
}
