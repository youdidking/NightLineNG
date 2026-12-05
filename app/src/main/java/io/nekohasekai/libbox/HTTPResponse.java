package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface HTTPResponse {
    StringBox getContent();

    void writeTo(String str);

    void writeToWithProgress(String str, HTTPResponseWriteToProgressHandler hTTPResponseWriteToProgressHandler);
}
