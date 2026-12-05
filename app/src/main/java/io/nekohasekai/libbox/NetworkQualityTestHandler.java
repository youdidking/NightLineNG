package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface NetworkQualityTestHandler {
    void onError(String str);

    void onProgress(NetworkQualityProgress networkQualityProgress);

    void onResult(NetworkQualityResult networkQualityResult);
}
