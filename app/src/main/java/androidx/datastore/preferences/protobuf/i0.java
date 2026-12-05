package androidx.datastore.preferences.protobuf;

import B.C۰۰۱۸o;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public static h0 a(Object obj) {
        AbstractC۰۴۸۲u r5 = (AbstractC۰۴۸۲u) obj;
        h0 h0Var = r5.unknownFields;
        if (h0Var != h0.f۷۳۶۲f) {
            return h0Var;
        }
        h0 h0Var2 = new h0(0, new int[8], new Object[8], true);
        r5.unknownFields = h0Var2;
        return h0Var2;
    }

    public static void b(Object obj) {
        ((AbstractC۰۴۸۲u) obj).unknownFields.f۷۳۶۷e = false;
    }

    public static boolean c(Object obj, C۰۰۱۸o r9) throws C۰۴۸۶y {
        int i3 = r9.f۳۲۷b;
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) r9.f۳۳۰e;
        if (i5 == 0) {
            r9.A(0);
            ((h0) obj).c(i4 << 3, Long.valueOf(eVar.q()));
            return true;
        }
        if (i5 == 1) {
            r9.A(1);
            ((h0) obj).c((i4 << 3) | 1, Long.valueOf(eVar.n()));
            return true;
        }
        if (i5 == 2) {
            ((h0) obj).c((i4 << 3) | 2, r9.i());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw C۰۴۸۶y.b();
            }
            r9.A(5);
            ((h0) obj).c((i4 << 3) | 5, Integer.valueOf(eVar.m()));
            return true;
        }
        h0 h0Var = new h0(0, new int[8], new Object[8], true);
        int i6 = i4 << 3;
        int i7 = i6 | 4;
        while (r9.c() != Integer.MAX_VALUE && c(h0Var, r9)) {
        }
        if (i7 != r9.f۳۲۷b) {
            throw new C۰۴۸۶y("Protocol message end-group tag did not match expected tag.");
        }
        h0Var.f۷۳۶۷e = false;
        ((h0) obj).c(i6 | 3, h0Var);
        return true;
    }
}
