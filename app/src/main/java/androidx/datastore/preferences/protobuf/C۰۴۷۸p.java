package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۷۸p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f۷۳۹۲c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f۷۳۹۳a = new Z(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۷۳۹۴b;

    static {
        new C۰۴۷۸p(0);
    }

    public C۰۴۷۸p() {
    }

    public static void b(C۰۴۷۳k r3, y0 y0Var, int i3, Object obj) throws IOException {
        if (y0Var == y0.f۷۴۱۸k) {
            r3.b0(i3, 3);
            ((AbstractC۰۴۶۳a) obj).c(r3);
            r3.b0(i3, 4);
            return;
        }
        r3.b0(i3, y0Var.f۷۴۲۲i);
        switch (y0Var.ordinal()) {
            case 0:
                r3.U(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                r3.S(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                r3.f0(((Long) obj).longValue());
                return;
            case 3:
                r3.f0(((Long) obj).longValue());
                return;
            case 4:
                r3.W(((Integer) obj).intValue());
                return;
            case 5:
                r3.U(((Long) obj).longValue());
                return;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                r3.S(((Integer) obj).intValue());
                return;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                r3.L(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof C۰۴۶۹g)) {
                    r3.a0((String) obj);
                    return;
                }
                break;
            case 9:
                ((AbstractC۰۴۶۳a) obj).c(r3);
                return;
            case 10:
                r3.Y((AbstractC۰۴۶۳a) obj);
                return;
            case 11:
                if (!(obj instanceof C۰۴۶۹g)) {
                    byte[] bArr = (byte[]) obj;
                    r3.O(bArr.length, bArr);
                    return;
                }
                break;
            case 12:
                r3.d0(((Integer) obj).intValue());
                return;
            case 13:
                r3.W(((Integer) obj).intValue());
                return;
            case 14:
                r3.S(((Integer) obj).intValue());
                return;
            case 15:
                r3.U(((Long) obj).longValue());
                return;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                r3.d0((iIntValue >> 31) ^ (iIntValue << 1));
                return;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                r3.f0((jLongValue >> 63) ^ (jLongValue << 1));
                return;
            default:
                return;
        }
        r3.Q((C۰۴۶۹g) obj);
    }

    public final void a() {
        Z z3;
        if (this.f۷۳۹۴b) {
            return;
        }
        int i3 = 0;
        while (true) {
            z3 = this.f۷۳۹۳a;
            if (i3 >= z3.f۷۳۲۶i.size()) {
                break;
            }
            Map.Entry entryC = z3.c(i3);
            if (entryC.getValue() instanceof AbstractC۰۴۸۲u) {
                AbstractC۰۴۸۲u r3 = (AbstractC۰۴۸۲u) entryC.getValue();
                r3.getClass();
                U u3 = U.f۷۳۱۰c;
                u3.getClass();
                u3.a(r3.getClass()).h(r3);
                r3.k();
            }
            i3++;
        }
        if (!z3.f۷۳۲۸k) {
            if (z3.f۷۳۲۶i.size() > 0) {
                p۰۳۸l.H.h(z3.c(0).getKey());
                throw null;
            }
            Iterator it = z3.d().iterator();
            if (it.hasNext()) {
                p۰۳۸l.H.h(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        if (!z3.f۷۳۲۸k) {
            z3.f۷۳۲۷j = z3.f۷۳۲۷j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(z3.f۷۳۲۷j);
            z3.f۷۳۳۰m = z3.f۷۳۳۰m.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(z3.f۷۳۳۰m);
            z3.f۷۳۲۸k = true;
        }
        this.f۷۳۹۴b = true;
    }

    public final Object clone() {
        C۰۴۷۸p r3 = new C۰۴۷۸p();
        Z z3 = this.f۷۳۹۳a;
        if (z3.f۷۳۲۶i.size() > 0) {
            Map.Entry entryC = z3.c(0);
            p۰۳۸l.H.h(entryC.getKey());
            entryC.getValue();
            throw null;
        }
        Iterator it = z3.d().iterator();
        if (!it.hasNext()) {
            return r3;
        }
        Map.Entry entry = (Map.Entry) it.next();
        p۰۳۸l.H.h(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C۰۴۷۸p) {
            return this.f۷۳۹۳a.equals(((C۰۴۷۸p) obj).f۷۳۹۳a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۷۳۹۳a.hashCode();
    }

    public C۰۴۷۸p(int i3) {
        a();
        a();
    }
}
