package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface CommandClientHandler {
    void clearLogs();

    void connected();

    void disconnected(String str);

    void initializeClashMode(StringIterator stringIterator, String str);

    void setDefaultLogLevel(int i3);

    void updateClashMode(String str);

    void writeConnectionEvents(ConnectionEvents connectionEvents);

    void writeGroups(OutboundGroupIterator outboundGroupIterator);

    void writeLogs(LogIterator logIterator);

    void writeOutbounds(OutboundGroupItemIterator outboundGroupItemIterator);

    void writeStatus(StatusMessage statusMessage);
}
