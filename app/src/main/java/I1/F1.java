package I1;

import C0.AbstractC۰۰۵۲h;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.youdidking.nightlineng.MainActivity;
import com.youdidking.nightlineng.R;
import java.util.Arrays;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class F1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC۰۳۲۴z0 f۳۴۶۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f۳۴۶۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC۰۸۸۲y f۳۴۶۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Notification.Builder f۳۴۶۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f۳۴۶۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile String f۳۴۶۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p۰۷۸w2.n0 f۳۴۷۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۷۸w2.n0 f۳۴۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f۳۴۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f۳۴۷۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f۳۴۷۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۳۴۷۵l;

    public F1(AbstractC۰۳۲۴z0 r3, K k2, B2.e eVar) {
        p۰۴۵m2.j.f(r3, "service");
        p۰۴۵m2.j.f(k2, "engine");
        p۰۴۵m2.j.f(eVar, "scope");
        this.f۳۴۶۴a = r3;
        this.f۳۴۶۵b = k2;
        this.f۳۴۶۶c = eVar;
    }

    public static String b(long j3) {
        if (j3 >= 1000000000) {
            return String.format("%.2f GB", Arrays.copyOf(new Object[]{Double.valueOf(j3 / 1.0E9d)}, 1));
        }
        if (j3 >= 1000000) {
            return String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j3 / 1000000.0d)}, 1));
        }
        if (j3 >= 1000) {
            return String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(j3 / 1000.0d)}, 1));
        }
        return j3 + " B";
    }

    public static String c(double d3) {
        if (d3 >= 1.0E9d) {
            return String.format("%.2f GB", Arrays.copyOf(new Object[]{Double.valueOf(d3 / 1.0E9d)}, 1));
        }
        if (d3 >= 1000000.0d) {
            return String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d3 / 1000000.0d)}, 1));
        }
        if (d3 >= 1000.0d) {
            return String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(d3 / 1000.0d)}, 1));
        }
        return ((long) d3) + " B";
    }

    public final Notification.Builder a(String str) {
        int i3 = Build.VERSION.SDK_INT;
        AbstractC۰۳۲۴z0 r3 = this.f۳۴۶۴a;
        if (i3 >= 26) {
            AbstractC۰۰۵۲h.k();
            B2.e eVar = H1.m.f۳۱۸۱a;
            NotificationChannel notificationChannelC = AbstractC۰۰۵۲h.c(H1.m.b(r3).getString(R.string.notif_channel_vpn));
            notificationChannelC.setLockscreenVisibility(0);
            NotificationManager notificationManager = (NotificationManager) r3.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelC);
            }
        }
        B2.e eVar2 = H1.m.f۳۱۸۱a;
        Context contextB = H1.m.b(r3);
        AbstractC۰۳۲۴z0 r4 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
        Class clsL = C1.l(this.f۳۴۶۵b);
        PendingIntent activity = PendingIntent.getActivity(r3, 0, new Intent(r3, (Class<?>) MainActivity.class), 201326592);
        PendingIntent service = PendingIntent.getService(r3, 1, new Intent(r3, (Class<?>) clsL).setAction("com.youdidking.nightlineng.action.STOP"), 201326592);
        PendingIntent service2 = PendingIntent.getService(r3, 2, new Intent(r3, (Class<?>) clsL).setAction("com.youdidking.nightlineng.action.RESTART"), 201326592);
        if (p۰۷۱u2.g.H(str)) {
            str = contextB.getString(R.string.app_name);
            p۰۴۵m2.j.e(str, "getString(...)");
        }
        Notification.Builder builderAddAction = (i3 >= 26 ? AbstractC۰۰۵۲h.b(r3) : new Notification.Builder(r3)).setSmallIcon(R.drawable.nl_ic_notification).setContentTitle(str).setContentIntent(activity).setOngoing(true).setShowWhen(false).addAction(R.drawable.nl_ic_power, contextB.getString(R.string.disconnect_press), service).addAction(R.drawable.nl_ic_refresh, contextB.getString(R.string.notif_action_restart), service2);
        p۰۴۵m2.j.e(builderAddAction, "addAction(...)");
        return builderAddAction;
    }

    public final void d() {
        this.f۳۴۶۸e = false;
        p۰۷۸w2.n0 n0Var = this.f۳۴۷۱h;
        if (n0Var != null) {
            n0Var.b(null);
        }
        this.f۳۴۷۱h = null;
        try {
            this.f۳۴۶۴a.stopForeground(1);
        } catch (Throwable th) {
            Y0.d.s(th);
        }
    }

    public final void e(D d3, double d4, double d5) {
        int i3;
        Notification notificationBuild;
        String string;
        Notification.Builder builder = this.f۳۴۶۷d;
        if (builder == null) {
            return;
        }
        B2.e eVar = H1.m.f۳۱۸۱a;
        Context contextB = H1.m.b(this.f۳۴۶۴a);
        if (d3 instanceof A) {
            builder.setContentTitle(((A) d3).f۳۴۰۱a);
            String str = this.f۳۴۶۹f;
            if (str == null) {
                string = contextB.getString(R.string.connecting);
                p۰۴۵m2.j.e(string, "getString(...)");
            } else {
                string = str;
            }
            builder.setContentText(string);
            if (str != null) {
                string = str + "\n" + contextB.getString(R.string.connecting);
            }
            builder.setStyle(new Notification.BigTextStyle().bigText(string));
            i3 = -8431088;
        } else if (d3 instanceof C۰۳۲۳z) {
            builder.setContentTitle(((C۰۳۲۳z) d3).f۳۹۷۵a);
            String str2 = "↓ " + c(d5) + "/s · ↑ " + c(d4) + "/s";
            builder.setContentText(str2);
            Y1.g gVar = (Y1.g) E.f۳۴۴۲h.getValue();
            long jLongValue = ((Number) gVar.f۶۷۶۱h).longValue();
            long jLongValue2 = ((Number) gVar.f۶۷۶۲i).longValue();
            builder.setStyle(new Notification.BigTextStyle().bigText(contextB.getString(R.string.status_connected) + "\n" + str2 + "\n" + contextB.getString(R.string.session_traffic) + ": ↓ " + b(jLongValue2) + " · ↑ " + b(jLongValue)));
            i3 = -12951757;
        } else if (!(d3 instanceof C)) {
            if (!(d3 instanceof B)) {
                throw new B1.c();
            }
            return;
        } else {
            C c3 = (C) d3;
            builder.setContentText(c3.f۳۴۱۴a);
            builder.setStyle(new Notification.BigTextStyle().bigText(c3.f۳۴۱۴a));
            i3 = -6537935;
        }
        builder.setColor(i3);
        if (this.f۳۴۶۸e) {
            Notification.Builder builder2 = this.f۳۴۶۷d;
            if (builder2 == null || (notificationBuild = builder2.build()) == null) {
                notificationBuild = null;
            } else {
                notificationBuild.flags |= 8;
            }
            if (notificationBuild == null) {
                return;
            }
            try {
                NotificationManager notificationManager = (NotificationManager) this.f۳۴۶۴a.getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.notify(1001, notificationBuild);
                }
            } catch (Throwable th) {
                Y0.d.s(th);
            }
        }
    }

    public final void f() {
        Y1.g gVar = (Y1.g) E.f۳۴۴۲h.getValue();
        long jLongValue = ((Number) gVar.f۶۷۶۱h).longValue();
        long jLongValue2 = ((Number) gVar.f۶۷۶۲i).longValue();
        this.f۳۴۷۲i = jLongValue;
        this.f۳۴۷۳j = jLongValue2;
        this.f۳۴۷۴k = System.currentTimeMillis();
        this.f۳۴۷۵l = false;
    }

    public final void g() {
        p۰۷۸w2.n0 n0Var = this.f۳۴۷۰g;
        InterfaceC۰۸۸۲y r3 = this.f۳۴۶۶c;
        if (n0Var == null || !n0Var.a()) {
            this.f۳۴۷۰g = AbstractC۰۸۸۳z.r(r3, null, 0, new D1(this, null), 3);
        }
        p۰۷۸w2.n0 n0Var2 = this.f۳۴۷۱h;
        if (n0Var2 == null || !n0Var2.a()) {
            this.f۳۴۷۱h = AbstractC۰۸۸۳z.r(r3, null, 0, new E1(this, null), 3);
        }
    }
}
