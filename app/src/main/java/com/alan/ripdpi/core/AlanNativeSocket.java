package com.alan.ripdpi.core;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class AlanNativeSocket {
    public static final int $stable;
    public static final AlanNativeSocket INSTANCE = new AlanNativeSocket();
    private static volatile boolean loaded;

    static {
        ensureLoaded();
        $stable = 8;
    }

    private AlanNativeSocket() {
    }

    public static final synchronized boolean ensureLoaded() {
        boolean z3 = true;
        if (loaded) {
            return true;
        }
        try {
            System.loadLibrary("alan-oob");
            loaded = true;
        } catch (Throwable unused) {
            z3 = false;
        }
        return z3;
    }

    private static final native int nativeSendOob(int i3, byte[] bArr, int i4, int i5, byte b3);

    private static final native void nativeTuneTcpSocket(int i3, int i4);

    private static final native boolean nativeWaitReadable(int i3, int i4);

    public static final int sendOob(int i3, byte[] bArr, int i4, int i5, byte b3) {
        j.f(bArr, "chunk");
        if (!ensureLoaded() || i3 < 0) {
            return -1;
        }
        try {
            return nativeSendOob(i3, bArr, i4, i5, b3);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static final void tuneTcpSocket(int i3, int i4) {
        if (!ensureLoaded() || i3 < 0) {
            return;
        }
        try {
            nativeTuneTcpSocket(i3, i4);
        } catch (Throwable unused) {
        }
    }

    public static final boolean waitReadable(int i3, int i4) {
        if (!ensureLoaded() || i3 < 0) {
            return false;
        }
        try {
            return nativeWaitReadable(i3, i4);
        } catch (Throwable unused) {
            return false;
        }
    }
}
