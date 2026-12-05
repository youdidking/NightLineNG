package p۰۸۹z1;

import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۲۴۶۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Throwable f۱۲۴۶۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i3, Throwable th) {
        super(th);
        H.e(i3, "callbackName");
        this.f۱۲۴۶۰h = i3;
        this.f۱۲۴۶۱i = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f۱۲۴۶۱i;
    }
}
