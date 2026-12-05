package p۰۳۳j1;

import B.C۰۰۱۸o;
import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۰s;
import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۲u;
import androidx.datastore.preferences.protobuf.C۰۴۷۱i;
import androidx.datastore.preferences.protobuf.C۰۴۷۵m;
import androidx.datastore.preferences.protobuf.C۰۴۸۱t;
import androidx.datastore.preferences.protobuf.C۰۴۸۶y;
import androidx.datastore.preferences.protobuf.I;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.W;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.g0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC۰۴۸۲u {
    private static final e DEFAULT_INSTANCE;
    private static volatile S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private I preferences_ = I.f۷۲۸۴i;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        AbstractC۰۴۸۲u.m(e.class, eVar);
    }

    public static I o(e eVar) {
        I i3 = eVar.preferences_;
        if (!i3.f۷۲۸۵h) {
            eVar.preferences_ = i3.b();
        }
        return eVar.preferences_;
    }

    public static c q() {
        return (c) ((AbstractC۰۴۸۰s) DEFAULT_INSTANCE.f(5));
    }

    public static e r(InputStream inputStream) {
        e eVar = DEFAULT_INSTANCE;
        C۰۴۷۱i r3 = new C۰۴۷۱i(inputStream);
        C۰۴۷۵m r4 = C۰۴۷۵m.a();
        AbstractC۰۴۸۲u r5 = eVar.l();
        try {
            U u3 = U.f۷۳۱۰c;
            u3.getClass();
            X xA = u3.a(r5.getClass());
            C۰۰۱۸o r6 = (C۰۰۱۸o) r3.f۷۰۰۴k;
            if (r6 == null) {
                r6 = new C۰۰۱۸o(r3);
            }
            xA.b(r5, r6, r4);
            xA.h(r5);
            if (AbstractC۰۴۸۲u.i(r5, true)) {
                return (e) r5;
            }
            throw new C۰۴۸۶y(new g0().getMessage());
        } catch (g0 e3) {
            throw new C۰۴۸۶y(e3.getMessage());
        } catch (C۰۴۸۶y e4) {
            if (e4.f۷۴۱۶h) {
                throw new C۰۴۸۶y(e4.getMessage(), e4);
            }
            throw e4;
        } catch (IOException e5) {
            if (e5.getCause() instanceof C۰۴۸۶y) {
                throw ((C۰۴۸۶y) e5.getCause());
            }
            throw new C۰۴۸۶y(e5.getMessage(), e5);
        } catch (RuntimeException e6) {
            if (e6.getCause() instanceof C۰۴۸۶y) {
                throw ((C۰۴۸۶y) e6.getCause());
            }
            throw e6;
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
                return new W(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", d.f۸۶۷۴a});
            case 3:
                return new e();
            case 4:
                return new c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                S s3 = PARSER;
                if (s3 == null) {
                    synchronized (e.class) {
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

    public final Map p() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
