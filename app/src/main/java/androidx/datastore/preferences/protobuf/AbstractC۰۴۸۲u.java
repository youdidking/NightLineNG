package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۴۸۲u extends AbstractC۰۴۶۳a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC۰۴۸۲u> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected h0 unknownFields;

    public AbstractC۰۴۸۲u() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = h0.f۷۳۶۲f;
    }

    public static AbstractC۰۴۸۲u g(Class cls) {
        AbstractC۰۴۸۲u r3 = defaultInstanceMap.get(cls);
        if (r3 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                r3 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException("Class initialization cannot fail.", e3);
            }
        }
        if (r3 == null) {
            r3 = (AbstractC۰۴۸۲u) ((AbstractC۰۴۸۲u) q0.b(cls)).f(6);
            if (r3 == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, r3);
        }
        return r3;
    }

    public static Object h(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e3);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final boolean i(AbstractC۰۴۸۲u r3, boolean z3) {
        byte bByteValue = ((Byte) r3.f(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        U u3 = U.f۷۳۱۰c;
        u3.getClass();
        boolean zA = u3.a(r3.getClass()).a(r3);
        if (z3) {
            r3.f(2);
        }
        return zA;
    }

    public static void m(Class cls, AbstractC۰۴۸۲u r3) {
        r3.k();
        defaultInstanceMap.put(cls, r3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۳a
    public final int a() {
        return b(null);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۳a
    public final int b(X x3) {
        if (j()) {
            if (x3 == null) {
                U u3 = U.f۷۳۱۰c;
                u3.getClass();
                x3 = u3.a(getClass());
            }
            int iF = x3.f(this);
            if (iF >= 0) {
                return iF;
            }
            throw new IllegalStateException(A.k.d(iF, "serialized size must be non-negative, was "));
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (x3 == null) {
            U u4 = U.f۷۳۱۰c;
            u4.getClass();
            x3 = u4.a(getClass());
        }
        int iF2 = x3.f(this);
        n(iF2);
        return iF2;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۳a
    public final void c(C۰۴۷۳k r3) {
        U u3 = U.f۷۳۱۰c;
        u3.getClass();
        X xA = u3.a(getClass());
        G g3 = r3.f۷۳۷۹c;
        if (g3 == null) {
            g3 = new G(r3);
        }
        xA.d(this, g3);
    }

    public final void d() {
        this.memoizedHashCode = 0;
    }

    public final void e() {
        n(Integer.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        U u3 = U.f۷۳۱۰c;
        u3.getClass();
        return u3.a(getClass()).e(this, (AbstractC۰۴۸۲u) obj);
    }

    public abstract Object f(int i3);

    public final int hashCode() {
        if (j()) {
            U u3 = U.f۷۳۱۰c;
            u3.getClass();
            return u3.a(getClass()).i(this);
        }
        if (this.memoizedHashCode == 0) {
            U u4 = U.f۷۳۱۰c;
            u4.getClass();
            this.memoizedHashCode = u4.a(getClass()).i(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean j() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void k() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final AbstractC۰۴۸۲u l() {
        return (AbstractC۰۴۸۲u) f(4);
    }

    public final void n(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException(A.k.d(i3, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i3 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = M.f۷۲۸۸a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        M.c(this, sb, 0);
        return sb.toString();
    }
}
