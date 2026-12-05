package H;

import android.os.Looper;

/* JADX INFO: renamed from: H.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۱۷۷b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f۲۷۳۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f۲۷۳۷b = 0;

    static {
        long id;
        X.k.E(C۰۱۷۵a.f۲۷۳۲j);
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        f۲۷۳۶a = id;
    }
}
