package io.nekohasekai.libbox;

/* JADX INFO: loaded from: classes.dex */
public interface PlatformInterface {
    void autoDetectInterfaceControl(int i3);

    void cancelNotification(String str, int i3);

    void checkPlatformShell();

    void clearDNSCache();

    void closeDefaultInterfaceMonitor(InterfaceUpdateListener interfaceUpdateListener);

    void closeNeighborMonitor(NeighborUpdateListener neighborUpdateListener);

    BridgeSession createBridge(BridgeOptions bridgeOptions);

    ConnectionOwner findConnectionOwner(int i3, String str, int i4, String str2, int i5);

    NetworkInterfaceIterator getInterfaces();

    boolean includeAllNetworks();

    LocalDNSTransport localDNSTransport();

    String lookupSFTPServer();

    PlatformUser lookupUser(String str);

    ShellSession openShellSession(PlatformUser platformUser, String str, StringIterator stringIterator, String str2, int i3, int i4);

    int openTun(TunOptions tunOptions);

    String readSystemSSHHostKey();

    WIFIState readWIFIState();

    void registerMyInterface(String str);

    void sendNotification(Notification notification);

    void startDefaultInterfaceMonitor(InterfaceUpdateListener interfaceUpdateListener);

    void startNeighborMonitor(NeighborUpdateListener neighborUpdateListener);

    String tailscaleHostname();

    boolean underNetworkExtension();

    boolean usePlatformAutoDetectInterfaceControl();

    boolean usePlatformBridge();

    boolean usePlatformShell();
}
