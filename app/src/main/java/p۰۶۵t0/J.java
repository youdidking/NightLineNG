package p۰۶۵t0;

import android.view.PointerIcon;
import android.view.View;
import p۰۴۳m0.C۰۶۳۷a;
import p۰۴۳m0.n;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f۱۱۰۸۰a = new J();

    public final void a(View view, n nVar) {
        PointerIcon systemIcon = nVar instanceof C۰۶۳۷a ? PointerIcon.getSystemIcon(view.getContext(), ((C۰۶۳۷a) nVar).f۹۲۱۴b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (j.a(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
