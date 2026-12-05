package com.youdidking.nightlineng.engine.mihomo;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URL;
import p۰۴۱l2.c;
import p۰۴۱l2.g;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class ClashCore {
    public static final int $stable = 0;
    public static final ClashCore INSTANCE = new ClashCore();

    static {
        System.loadLibrary("clashjni");
    }

    private ClashCore() {
    }

    private final native void invokeAction(String str, InvokeInterface invokeInterface);

    /* JADX INFO: Access modifiers changed from: private */
    public final InetSocketAddress parseInetSocketAddress(String str) {
        URL url = new URL("https://" + str);
        return new InetSocketAddress(InetAddress.getByName(url.getHost()), url.getPort());
    }

    private final native void quickSetup(String str, String str2, InvokeInterface invokeInterface);

    private final native void setEventListener(InvokeInterface invokeInterface);

    private final native void startTun(int i3, TunInterface tunInterface, String str, String str2, String str3);

    public final void callSetEventListener(final c cVar) {
        if (cVar == null) {
            setEventListener(null);
        } else {
            setEventListener(new InvokeInterface() { // from class: com.youdidking.nightlineng.engine.mihomo.ClashCore.callSetEventListener.1
                @Override // com.youdidking.nightlineng.engine.mihomo.InvokeInterface
                public void onResult(String str) {
                    cVar.i(str);
                }
            });
        }
    }

    public final native void forceGC();

    public final native String getTotalTraffic(boolean z3);

    public final native String getTraffic(boolean z3);

    public final void invokeAction(String str, final c cVar) {
        j.f(str, "data");
        j.f(cVar, "cb");
        invokeAction(str, new InvokeInterface() { // from class: com.youdidking.nightlineng.engine.mihomo.ClashCore.invokeAction.1
            @Override // com.youdidking.nightlineng.engine.mihomo.InvokeInterface
            public void onResult(String str2) {
                cVar.i(str2);
            }
        });
    }

    public final void quickSetup(String str, String str2, final c cVar) {
        j.f(str, "initParamsString");
        j.f(str2, "setupParamsString");
        j.f(cVar, "cb");
        quickSetup(str, str2, new InvokeInterface() { // from class: com.youdidking.nightlineng.engine.mihomo.ClashCore.quickSetup.1
            @Override // com.youdidking.nightlineng.engine.mihomo.InvokeInterface
            public void onResult(String str3) {
                cVar.i(str3);
            }
        });
    }

    public final void startTun(int i3, final c cVar, final g gVar, String str, String str2, String str3) {
        j.f(cVar, "protect");
        j.f(gVar, "resolverProcess");
        j.f(str, "stack");
        j.f(str2, "address");
        j.f(str3, "dns");
        startTun(i3, new TunInterface() { // from class: com.youdidking.nightlineng.engine.mihomo.ClashCore.startTun.1
            @Override // com.youdidking.nightlineng.engine.mihomo.TunInterface
            public void protect(int i4) {
                cVar.i(Integer.valueOf(i4));
            }

            @Override // com.youdidking.nightlineng.engine.mihomo.TunInterface
            public String resolverProcess(int i4, String str4, String str5, int i5) {
                j.f(str4, "source");
                j.f(str5, "target");
                g gVar2 = gVar;
                Integer numValueOf = Integer.valueOf(i4);
                ClashCore clashCore = ClashCore.INSTANCE;
                return (String) gVar2.e(numValueOf, clashCore.parseInetSocketAddress(str4), clashCore.parseInetSocketAddress(str5), Integer.valueOf(i5));
            }
        }, str, str2, str3);
    }

    public final native void stopTun();

    public final native void suspended(boolean z3);

    public final native void updateDNS(String str);
}
