package p۰۶۵t0;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: t0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۲۰g implements InterfaceC۰۸۱۸f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityManager f۱۱۲۲۸a;

    public C۰۸۲۰g(Context context) {
        Object systemService = context.getSystemService("accessibility");
        j.d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f۱۱۲۲۸a = (AccessibilityManager) systemService;
    }
}
