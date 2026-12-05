package R0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f۶۳۷۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f۶۳۷۲c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f۶۳۷۳a;

    static {
        if (g.f۶۳۸۴d) {
            f۶۳۷۲c = null;
            f۶۳۷۱b = null;
        } else {
            f۶۳۷۲c = new a(false, null);
            f۶۳۷۱b = new a(true, null);
        }
    }

    public a(boolean z3, CancellationException cancellationException) {
        this.f۶۳۷۳a = cancellationException;
    }
}
