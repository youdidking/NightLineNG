package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface ShellSession {
    void close();

    int masterFD();

    void resize(int i3, int i4);

    void signal(int i3);

    int waitExit();
}
