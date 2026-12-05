package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface TaildropSendHandler {
    void onFileCompleted(int i3, long j3);

    void onFinish(String str);

    void onProgress(int i3, long j3);
}
