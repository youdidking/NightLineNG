package R;

import H.C۰۱۸۵f;

/* JADX INFO: loaded from: classes.dex */
public abstract class x implements w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۱۸۵f f۶۳۶۵h = new C۰۱۸۵f(0);

    public final boolean e(int i3) {
        return (i3 & this.f۶۳۶۵h.get()) != 0;
    }

    public final void f(int i3) {
        C۰۱۸۵f r3;
        int i4;
        do {
            r3 = this.f۶۳۶۵h;
            i4 = r3.get();
            if ((i4 & i3) != 0) {
                return;
            }
        } while (!r3.compareAndSet(i4, i4 | i3));
    }
}
