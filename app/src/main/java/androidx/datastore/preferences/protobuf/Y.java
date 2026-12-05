package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f۷۳۲۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f۷۳۲۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i0 f۷۳۲۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i0 f۷۳۲۳d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f۷۳۲۰a = cls;
        f۷۳۲۱b = A(false);
        f۷۳۲۲c = A(true);
        f۷۳۲۳d = new i0();
    }

    public static i0 A(boolean z3) {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (i0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z3));
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void B(i0 i0Var, Object obj, Object obj2) {
        i0Var.getClass();
        AbstractC۰۴۸۲u r7 = (AbstractC۰۴۸۲u) obj;
        h0 h0Var = r7.unknownFields;
        h0 h0Var2 = ((AbstractC۰۴۸۲u) obj2).unknownFields;
        h0 h0Var3 = h0.f۷۳۶۲f;
        if (!h0Var3.equals(h0Var2)) {
            if (h0Var3.equals(h0Var)) {
                int i3 = h0Var.f۷۳۶۳a + h0Var2.f۷۳۶۳a;
                int[] iArrCopyOf = Arrays.copyOf(h0Var.f۷۳۶۴b, i3);
                System.arraycopy(h0Var2.f۷۳۶۴b, 0, iArrCopyOf, h0Var.f۷۳۶۳a, h0Var2.f۷۳۶۳a);
                Object[] objArrCopyOf = Arrays.copyOf(h0Var.f۷۳۶۵c, i3);
                System.arraycopy(h0Var2.f۷۳۶۵c, 0, objArrCopyOf, h0Var.f۷۳۶۳a, h0Var2.f۷۳۶۳a);
                h0Var = new h0(i3, iArrCopyOf, objArrCopyOf, true);
            } else {
                h0Var.getClass();
                if (!h0Var2.equals(h0Var3)) {
                    if (!h0Var.f۷۳۶۷e) {
                        throw new UnsupportedOperationException();
                    }
                    int i4 = h0Var.f۷۳۶۳a + h0Var2.f۷۳۶۳a;
                    h0Var.a(i4);
                    System.arraycopy(h0Var2.f۷۳۶۴b, 0, h0Var.f۷۳۶۴b, h0Var.f۷۳۶۳a, h0Var2.f۷۳۶۳a);
                    System.arraycopy(h0Var2.f۷۳۶۵c, 0, h0Var.f۷۳۶۵c, h0Var.f۷۳۶۳a, h0Var2.f۷۳۶۳a);
                    h0Var.f۷۳۶۳a = i4;
                }
            }
        }
        r7.unknownFields = h0Var;
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void D(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r4 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r4.N(i3, ((Boolean) list.get(i4)).booleanValue());
                i4++;
            }
            return;
        }
        r4.b0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Boolean) list.get(i6)).getClass();
            Logger logger = C۰۴۷۳k.f۷۳۷۷h;
            i5++;
        }
        r4.d0(i5);
        while (i4 < list.size()) {
            r4.L(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
            i4++;
        }
    }

    public static void E(int i3, List list, G g3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        g3.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C۰۴۷۳k) g3.f۷۲۸۰a).P(i3, (C۰۴۶۹g) list.get(i4));
        }
    }

    public static void F(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r5 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                double dDoubleValue = ((Double) list.get(i4)).doubleValue();
                r5.getClass();
                r5.T(i3, Double.doubleToRawLongBits(dDoubleValue));
                i4++;
            }
            return;
        }
        r5.b0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Double) list.get(i6)).getClass();
            Logger logger = C۰۴۷۳k.f۷۳۷۷h;
            i5 += 8;
        }
        r5.d0(i5);
        while (i4 < list.size()) {
            r5.U(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
            i4++;
        }
    }

    public static void G(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r4 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r4.V(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        r4.b0(i3, 2);
        int iV = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iV += C۰۴۷۳k.v(((Integer) list.get(i5)).intValue());
        }
        r4.d0(iV);
        while (i4 < list.size()) {
            r4.W(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void H(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r4 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r4.R(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        r4.b0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C۰۴۷۳k.f۷۳۷۷h;
            i5 += 4;
        }
        r4.d0(i5);
        while (i4 < list.size()) {
            r4.S(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void I(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r5 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r5.T(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        r5.b0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C۰۴۷۳k.f۷۳۷۷h;
            i5 += 8;
        }
        r5.d0(i5);
        while (i4 < list.size()) {
            r5.U(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void J(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r4 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                float fFloatValue = ((Float) list.get(i4)).floatValue();
                r4.getClass();
                r4.R(i3, Float.floatToRawIntBits(fFloatValue));
                i4++;
            }
            return;
        }
        r4.b0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Float) list.get(i6)).getClass();
            Logger logger = C۰۴۷۳k.f۷۳۷۷h;
            i5 += 4;
        }
        r4.d0(i5);
        while (i4 < list.size()) {
            r4.S(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
            i4++;
        }
    }

    public static void K(int i3, List list, G g3, X x3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        g3.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            g3.h(i3, list.get(i4), x3);
        }
    }

    public static void L(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r4 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r4.V(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        r4.b0(i3, 2);
        int iV = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iV += C۰۴۷۳k.v(((Integer) list.get(i5)).intValue());
        }
        r4.d0(iV);
        while (i4 < list.size()) {
            r4.W(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void M(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r5 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r5.e0(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        r5.b0(i3, 2);
        int iH = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iH += C۰۴۷۳k.H(((Long) list.get(i5)).longValue());
        }
        r5.d0(iH);
        while (i4 < list.size()) {
            r5.f0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void N(int i3, List list, G g3, X x3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        g3.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            g3.k(i3, list.get(i4), x3);
        }
    }

    public static void O(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r4 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r4.R(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        r4.b0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C۰۴۷۳k.f۷۳۷۷h;
            i5 += 4;
        }
        r4.d0(i5);
        while (i4 < list.size()) {
            r4.S(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void P(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r5 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r5.T(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        r5.b0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C۰۴۷۳k.f۷۳۷۷h;
            i5 += 8;
        }
        r5.d0(i5);
        while (i4 < list.size()) {
            r5.U(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void Q(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r5 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                r5.c0(i3, (iIntValue >> 31) ^ (iIntValue << 1));
                i4++;
            }
            return;
        }
        r5.b0(i3, 2);
        int iF = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue2 = ((Integer) list.get(i5)).intValue();
            iF += C۰۴۷۳k.F((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        r5.d0(iF);
        while (i4 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i4)).intValue();
            r5.d0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i4++;
        }
    }

    public static void R(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r9 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                r9.e0(i3, (jLongValue >> 63) ^ (jLongValue << 1));
                i4++;
            }
            return;
        }
        r9.b0(i3, 2);
        int iH = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jLongValue2 = ((Long) list.get(i5)).longValue();
            iH += C۰۴۷۳k.H((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        r9.d0(iH);
        while (i4 < list.size()) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            r9.f0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i4++;
        }
    }

    public static void S(int i3, List list, G g3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        g3.getClass();
        boolean z3 = list instanceof B;
        C۰۴۷۳k r6 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r6.Z(i3, (String) list.get(i4));
                i4++;
            }
            return;
        }
        B b3 = (B) list;
        while (i4 < list.size()) {
            Object objD = b3.d(i4);
            if (objD instanceof String) {
                r6.Z(i3, (String) objD);
            } else {
                r6.P(i3, (C۰۴۶۹g) objD);
            }
            i4++;
        }
    }

    public static void T(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r4 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r4.c0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        r4.b0(i3, 2);
        int iF = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iF += C۰۴۷۳k.F(((Integer) list.get(i5)).intValue());
        }
        r4.d0(iF);
        while (i4 < list.size()) {
            r4.d0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void U(int i3, List list, G g3, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C۰۴۷۳k r5 = (C۰۴۷۳k) g3.f۷۲۸۰a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                r5.e0(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        r5.b0(i3, 2);
        int iH = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iH += C۰۴۷۳k.H(((Long) list.get(i5)).longValue());
        }
        r5.d0(iH);
        while (i4 < list.size()) {
            r5.f0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static int a(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C۰۴۷۳k.l(i3) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = C۰۴۷۳k.D(i3) * size;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iD += C۰۴۷۳k.n((C۰۴۶۹g) list.get(i4));
        }
        return iD;
    }

    public static int d(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C۰۴۷۳k.D(i3) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iV += C۰۴۷۳k.v(((Integer) list.get(i3)).intValue());
        }
        return iV;
    }

    public static int f(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C۰۴۷۳k.q(i3) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C۰۴۷۳k.r(i3) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i3, List list, X x3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iT += C۰۴۷۳k.t(i3, (AbstractC۰۴۶۳a) list.get(i4), x3);
        }
        return iT;
    }

    public static int k(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C۰۴۷۳k.D(i3) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iV += C۰۴۷۳k.v(((Integer) list.get(i3)).intValue());
        }
        return iV;
    }

    public static int m(int i3, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C۰۴۷۳k.D(i3) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iH += C۰۴۷۳k.H(((Long) list.get(i3)).longValue());
        }
        return iH;
    }

    public static int o(int i3, Object obj, X x3) {
        int iD = C۰۴۷۳k.D(i3);
        int iB = ((AbstractC۰۴۶۳a) obj).b(x3);
        return C۰۴۷۳k.F(iB) + iB + iD;
    }

    public static int p(int i3, List list, X x3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = C۰۴۷۳k.D(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            int iB = ((AbstractC۰۴۶۳a) list.get(i4)).b(x3);
            iD += C۰۴۷۳k.F(iB) + iB;
        }
        return iD;
    }

    public static int q(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C۰۴۷۳k.D(i3) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = ((Integer) list.get(i3)).intValue();
            iF += C۰۴۷۳k.F((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iF;
    }

    public static int s(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C۰۴۷۳k.D(i3) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long jLongValue = ((Long) list.get(i3)).longValue();
            iH += C۰۴۷۳k.H((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iH;
    }

    public static int u(int i3, List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int iD = C۰۴۷۳k.D(i3) * size;
        if (list instanceof B) {
            B b3 = (B) list;
            while (i4 < size) {
                Object objD = b3.d(i4);
                iD = (objD instanceof C۰۴۶۹g ? C۰۴۷۳k.n((C۰۴۶۹g) objD) : C۰۴۷۳k.C((String) objD)) + iD;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                iD = (obj instanceof C۰۴۶۹g ? C۰۴۷۳k.n((C۰۴۶۹g) obj) : C۰۴۷۳k.C((String) obj)) + iD;
                i4++;
            }
        }
        return iD;
    }

    public static int v(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C۰۴۷۳k.D(i3) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iF += C۰۴۷۳k.F(((Integer) list.get(i3)).intValue());
        }
        return iF;
    }

    public static int x(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C۰۴۷۳k.D(i3) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iH += C۰۴۷۳k.H(((Long) list.get(i3)).longValue());
        }
        return iH;
    }

    public static Object z(Object obj, int i3, List list, Object obj2, i0 i0Var) {
        return obj2;
    }
}
