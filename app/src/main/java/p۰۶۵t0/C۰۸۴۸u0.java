package p۰۶۵t0;

import G0.InterfaceC۰۱۷۴n;
import c2.h;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: t0.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۴۸u0 implements h, InterfaceC۰۱۷۴n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C۰۸۴۸u0 f۱۱۴۲۸h = new C۰۸۴۸u0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b1 f۱۱۴۲۹i = new b1();

    public static final boolean a() {
        Class cls = C۰۸۴۵t.f۱۱۳۳۴F0;
        try {
            if (C۰۸۴۵t.f۱۱۳۳۴F0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C۰۸۴۵t.f۱۱۳۳۴F0 = cls2;
                C۰۸۴۵t.f۱۱۳۳۵G0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C۰۸۴۵t.f۱۱۳۳۵G0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
