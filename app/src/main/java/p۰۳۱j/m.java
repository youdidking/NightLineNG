package p۰۳۱j;

import java.util.ConcurrentModificationException;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f۸۵۹۰a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f۸۵۹۱b = new Object[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f۸۵۹۲c = new Object();

    public static final void a(I i3) {
        int i4 = i3.f۸۵۶۱k;
        int[] iArr = i3.f۸۵۵۹i;
        Object[] objArr = i3.f۸۵۶۰j;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (obj != f۸۵۹۲c) {
                if (i6 != i5) {
                    iArr[i5] = iArr[i6];
                    objArr[i5] = obj;
                    objArr[i6] = null;
                }
                i5++;
            }
        }
        i3.f۸۵۵۸h = false;
        i3.f۸۵۶۱k = i5;
    }

    public static final void b(C۰۵۹۱f r3, int i3) {
        j.f(r3, "<this>");
        r3.f۸۵۷۸h = new int[i3];
        r3.f۸۵۷۹i = new Object[i3];
    }

    public static final int c(C۰۵۹۱f r4, Object obj, int i3) {
        j.f(r4, "<this>");
        int i4 = r4.f۸۵۸۰j;
        if (i4 == 0) {
            return -1;
        }
        try {
            int iA = a.a(r4.f۸۵۷۸h, r4.f۸۵۸۰j, i3);
            if (iA < 0 || j.a(obj, r4.f۸۵۷۹i[iA])) {
                return iA;
            }
            int i5 = iA + 1;
            while (i5 < i4 && r4.f۸۵۷۸h[i5] == i3) {
                if (j.a(obj, r4.f۸۵۷۹i[i5])) {
                    return i5;
                }
                i5++;
            }
            for (int i6 = iA - 1; i6 >= 0 && r4.f۸۵۷۸h[i6] == i3; i6--) {
                if (j.a(obj, r4.f۸۵۷۹i[i6])) {
                    return i6;
                }
            }
            return ~i5;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
