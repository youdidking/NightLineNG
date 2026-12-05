package p۰۶۵t0;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q1 f۱۱۳۲۱a = new q1();

    public final void a(C۰۸۴۵t r3) {
        ViewParent parent = r3.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(r3, r3);
        }
    }
}
