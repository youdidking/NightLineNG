package M1;

import p۰۹۰z2.G;
import p۰۹۰z2.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f۴۵۶۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G f۴۵۶۳b;

    static {
        G gB = H.b(0, 4, 0, 5);
        f۴۵۶۲a = gB;
        f۴۵۶۳b = gB;
    }

    public static void a(String str, v vVar) {
        if (!p۰۷۱u2.g.H(str)) {
            f۴۵۶۲a.d(new u(str, vVar));
        }
    }

    public static void b(String str) {
        p۰۴۵m2.j.f(str, "message");
        a(str, v.f۴۵۵۸h);
    }

    public static void c(String str) {
        p۰۴۵m2.j.f(str, "message");
        a(str, v.f۴۵۶۰j);
    }

    public static void d(String str) {
        p۰۴۵m2.j.f(str, "message");
        a(str, v.f۴۵۵۹i);
    }
}
