package C0;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: renamed from: C0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC۰۰۵۲h {
    public static /* synthetic */ Notification.Builder b(Context context) {
        return new Notification.Builder(context, "nl_vpn");
    }

    public static /* synthetic */ NotificationChannel c(String str) {
        return new NotificationChannel("nl_vpn", str, 2);
    }

    public static /* bridge */ /* synthetic */ AutofillManager d(Object obj) {
        return (AutofillManager) obj;
    }

    public static /* bridge */ /* synthetic */ AutofillValue e(Object obj) {
        return (AutofillValue) obj;
    }

    public static /* bridge */ /* synthetic */ Class f() {
        return AutofillManager.class;
    }

    public static /* synthetic */ void k() {
    }
}
