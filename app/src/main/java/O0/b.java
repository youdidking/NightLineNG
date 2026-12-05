package O0;

import p۰۳۱j.I;
import p۰۳۱j.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f۴۷۰۸a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile I f۴۷۰۹b = new I(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object[] f۴۷۱۰c;

    static {
        Object[] objArr = new Object[0];
        f۴۷۱۰c = objArr;
        synchronized (objArr) {
            f۴۷۰۹b.e((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f۴۷۰۹b.e((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f۴۷۰۹b.e((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f۴۷۰۹b.e((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f۴۷۰۹b.e((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f۴۷۰۹b.d(0) / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static a a(float f3) {
        float fD;
        a cVar;
        c cVar2;
        if (f3 < 1.03f) {
            return null;
        }
        int i3 = (int) (f3 * 100.0f);
        a aVar = (a) f۴۷۰۹b.c(i3);
        if (aVar != null) {
            return aVar;
        }
        I i4 = f۴۷۰۹b;
        if (i4.f۸۵۵۸h) {
            m.a(i4);
        }
        int iA = p۰۳۵k.a.a(i4.f۸۵۵۹i, i4.f۸۵۶۱k, i3);
        if (iA >= 0) {
            return (a) f۴۷۰۹b.g(iA);
        }
        int i5 = -(iA + 1);
        int i6 = i5 - 1;
        if (i5 >= f۴۷۰۹b.f()) {
            cVar2 = new c(new float[]{1.0f}, new float[]{f3});
        } else {
            float[] fArr = f۴۷۰۸a;
            if (i6 < 0) {
                cVar = new c(fArr, fArr);
                fD = 1.0f;
            } else {
                fD = f۴۷۰۹b.d(i6) / 100.0f;
                cVar = (a) f۴۷۰۹b.g(i6);
            }
            float fD2 = f۴۷۰۹b.d(i5) / 100.0f;
            float fMax = (Math.max(0.0f, Math.min(1.0f, fD == fD2 ? 0.0f : (f3 - fD) / (fD2 - fD))) * 1.0f) + 0.0f;
            a aVar2 = (a) f۴۷۰۹b.g(i5);
            float[] fArr2 = new float[9];
            for (int i7 = 0; i7 < 9; i7++) {
                float f4 = fArr[i7];
                float fB = cVar.b(f4);
                fArr2[i7] = ((aVar2.b(f4) - fB) * fMax) + fB;
            }
            cVar2 = new c(fArr, fArr2);
        }
        b(f3, cVar2);
        return cVar2;
    }

    public static void b(float f3, c cVar) {
        synchronized (f۴۷۱۰c) {
            I iClone = f۴۷۰۹b.clone();
            iClone.e((int) (f3 * 100.0f), cVar);
            f۴۷۰۹b = iClone;
        }
    }
}
