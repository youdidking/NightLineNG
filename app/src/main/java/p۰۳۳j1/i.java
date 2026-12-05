package p۰۳۳j1;

import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۰s;
import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۲u;
import androidx.datastore.preferences.protobuf.C۰۴۶۹g;
import androidx.datastore.preferences.protobuf.C۰۴۸۱t;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.W;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractC۰۴۸۲u {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final i DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile S PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int bitField0_;
    private int valueCase_ = 0;
    private Object value_;

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        AbstractC۰۴۸۲u.m(i.class, iVar);
    }

    public static h G() {
        return (h) ((AbstractC۰۴۸۰s) DEFAULT_INSTANCE.f(5));
    }

    public static void o(i iVar, long j3) {
        iVar.valueCase_ = 4;
        iVar.value_ = Long.valueOf(j3);
    }

    public static void p(i iVar, String str) {
        iVar.getClass();
        str.getClass();
        iVar.valueCase_ = 5;
        iVar.value_ = str;
    }

    public static void q(i iVar, g gVar) {
        iVar.getClass();
        iVar.value_ = gVar;
        iVar.valueCase_ = 6;
    }

    public static void r(i iVar, double d3) {
        iVar.valueCase_ = 7;
        iVar.value_ = Double.valueOf(d3);
    }

    public static void s(i iVar, C۰۴۶۹g r3) {
        iVar.getClass();
        iVar.valueCase_ = 8;
        iVar.value_ = r3;
    }

    public static void t(i iVar, boolean z3) {
        iVar.valueCase_ = 1;
        iVar.value_ = Boolean.valueOf(z3);
    }

    public static void u(i iVar, float f3) {
        iVar.valueCase_ = 2;
        iVar.value_ = Float.valueOf(f3);
    }

    public static void v(i iVar, int i3) {
        iVar.valueCase_ = 3;
        iVar.value_ = Integer.valueOf(i3);
    }

    public static i y() {
        return DEFAULT_INSTANCE;
    }

    public final float A() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int B() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long C() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final String D() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final g E() {
        return this.valueCase_ == 6 ? (g) this.value_ : g.p();
    }

    public final int F() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                return 6;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return 7;
            case BYTES_FIELD_NUMBER /* 8 */:
                return 8;
            default:
                return 0;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۸۲u
    public final Object f(int i3) {
        switch (AbstractC۰۶۲۱j.c(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new W(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001်\u0000\u0002ဴ\u0000\u0003့\u0000\u0004ဵ\u0000\u0005ျ\u0000\u0006ြ\u0000\u0007ဳ\u0000\bွ\u0000", new Object[]{"value_", "valueCase_", "bitField0_", g.class});
            case 3:
                return new i();
            case 4:
                return new h(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                S s3 = PARSER;
                if (s3 == null) {
                    synchronized (i.class) {
                        try {
                            s3 = PARSER;
                            if (s3 == null) {
                                s3 = new C۰۴۸۱t();
                                PARSER = s3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return s3;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean w() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final C۰۴۶۹g x() {
        return this.valueCase_ == 8 ? (C۰۴۶۹g) this.value_ : C۰۴۶۹g.f۷۳۵۱j;
    }

    public final double z() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }
}
