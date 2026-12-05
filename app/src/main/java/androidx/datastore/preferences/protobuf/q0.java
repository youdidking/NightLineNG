package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f۷۴۰۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f۷۴۰۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f۷۴۰۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f۷۴۰۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f۷۴۰۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f۷۴۰۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f۷۴۰۷g;

    static {
        Unsafe unsafeM = m();
        f۷۴۰۱a = unsafeM;
        f۷۴۰۲b = AbstractC۰۴۶۵c.f۷۳۳۲a;
        boolean zF = f(Long.TYPE);
        boolean zF2 = f(Integer.TYPE);
        p0 o0Var = null;
        if (unsafeM != null) {
            if (!AbstractC۰۴۶۵c.a()) {
                o0Var = new o0(unsafeM);
            } else if (zF) {
                o0Var = new n0(unsafeM, 1);
            } else if (zF2) {
                o0Var = new n0(unsafeM, 0);
            }
        }
        f۷۴۰۳c = o0Var;
        f۷۴۰۴d = o0Var == null ? false : o0Var.s();
        f۷۴۰۵e = o0Var == null ? false : o0Var.r();
        f۷۴۰۶f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field fieldE = e();
        if (fieldE != null && o0Var != null) {
            o0Var.j(fieldE);
        }
        f۷۴۰۷g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(q0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f۷۴۰۱a.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    public static int c(Class cls) {
        if (f۷۴۰۵e) {
            return f۷۴۰۳c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f۷۴۰۵e) {
            f۷۴۰۳c.b(cls);
        }
    }

    public static Field e() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC۰۴۶۵c.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean f(Class cls) {
        if (!AbstractC۰۴۶۵c.a()) {
            return false;
        }
        try {
            Class cls2 = f۷۴۰۲b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(byte[] bArr, long j3) {
        return f۷۴۰۳c.d(f۷۴۰۶f + j3, bArr);
    }

    public static byte h(long j3, Object obj) {
        return (byte) ((f۷۴۰۳c.g((-4) & j3, obj) >>> ((int) (((~j3) & 3) << 3))) & 255);
    }

    public static byte i(long j3, Object obj) {
        return (byte) ((f۷۴۰۳c.g((-4) & j3, obj) >>> ((int) ((j3 & 3) << 3))) & 255);
    }

    public static int j(long j3, Object obj) {
        return f۷۴۰۳c.g(j3, obj);
    }

    public static long k(long j3, Object obj) {
        return f۷۴۰۳c.h(j3, obj);
    }

    public static Object l(long j3, Object obj) {
        return f۷۴۰۳c.i(j3, obj);
    }

    public static Unsafe m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new m0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void n(byte[] bArr, long j3, byte b3) {
        f۷۴۰۳c.l(bArr, f۷۴۰۶f + j3, b3);
    }

    public static void o(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int iG = f۷۴۰۳c.g(j4, obj);
        int i3 = ((~((int) j3)) & 3) << 3;
        q(((255 & b3) << i3) | (iG & (~(255 << i3))), j4, obj);
    }

    public static void p(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        q(((255 & b3) << i3) | (f۷۴۰۳c.g(j4, obj) & (~(255 << i3))), j4, obj);
    }

    public static void q(int i3, long j3, Object obj) {
        f۷۴۰۳c.o(i3, j3, obj);
    }

    public static void r(Object obj, long j3, long j4) {
        f۷۴۰۳c.p(obj, j3, j4);
    }

    public static void s(long j3, Object obj, Object obj2) {
        f۷۴۰۳c.q(j3, obj, obj2);
    }
}
