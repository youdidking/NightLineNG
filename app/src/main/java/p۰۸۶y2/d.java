package p۰۸۶y2;

import B2.AbstractC۰۰۴۱a;
import B2.x;
import p۰۴۱l2.c;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f۱۲۲۲۹a = new j(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f۱۲۲۳۰b = AbstractC۰۰۴۱a.j("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f۱۲۲۳۱c = AbstractC۰۰۴۱a.j("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f۱۲۲۳۲d = new x("BUFFERED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f۱۲۲۳۳e = new x("SHOULD_BUFFER", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f۱۲۲۳۴f = new x("S_RESUMING_BY_RCV", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f۱۲۲۳۵g = new x("RESUMING_BY_EB", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f۱۲۲۳۶h = new x("POISONED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f۱۲۲۳۷i = new x("DONE_RCV", 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f۱۲۲۳۸j = new x("INTERRUPTED_SEND", 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f۱۲۲۳۹k = new x("INTERRUPTED_RCV", 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x f۱۲۲۴۰l = new x("CHANNEL_CLOSED", 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x f۱۲۲۴۱m = new x("SUSPEND", 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final x f۱۲۲۴۲n = new x("SUSPEND_NO_WAITER", 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final x f۱۲۲۴۳o = new x("FAILED", 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final x f۱۲۲۴۴p = new x("NO_RECEIVE_RESULT", 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final x f۱۲۲۴۵q = new x("CLOSE_HANDLER_CLOSED", 0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x f۱۲۲۴۶r = new x("CLOSE_HANDLER_INVOKED", 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final x f۱۲۲۴۷s = new x("NO_CLOSE_CAUSE", 0);

    public static final boolean a(InterfaceC۰۸۶۴f r3, Object obj, c cVar) {
        x xVarH = r3.h(obj, cVar);
        if (xVarH == null) {
            return false;
        }
        r3.p(xVarH);
        return true;
    }
}
