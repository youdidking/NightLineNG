package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface LogIterator {
    boolean hasNext();

    int len();

    LogEntry next();
}
