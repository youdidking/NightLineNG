package I1;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public abstract class J1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f۳۵۱۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p۰۸۷z.s f۳۵۱۲b = new p۰۸۷z.s(8);

    public static void a(Context context) {
        p۰۴۵m2.j.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
        E.f۳۴۴۷m = System.currentTimeMillis();
        Intent intent = new Intent("com.youdidking.nightlineng.bridge.QUERY").setPackage(applicationContext.getPackageName());
        p۰۴۵m2.j.e(intent, "setPackage(...)");
        applicationContext.sendBroadcast(intent);
    }
}
