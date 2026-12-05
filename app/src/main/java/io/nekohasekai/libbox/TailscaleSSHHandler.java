package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface TailscaleSSHHandler {
    void onAuthBanner(String str);

    void onError(String str);

    void onExit(int i3, String str, String str2);

    void onOutput(byte[] bArr);

    void onReady();
}
