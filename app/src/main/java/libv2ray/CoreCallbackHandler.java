package libv2ray;

/* JADX INFO: loaded from: classes.dex */
public interface CoreCallbackHandler {
    long onEmitStatus(long j3, String str);

    long shutdown();

    long startup();
}
