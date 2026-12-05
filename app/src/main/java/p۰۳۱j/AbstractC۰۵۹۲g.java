package p۰۳۱j;

import Z1.m;

/* JADX INFO: renamed from: j.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۵۹۲g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f۸۵۸۱a;

    static {
        long[] jArr = E.f۸۵۵۲a;
        int iD = E.d(0);
        int iMax = iD > 0 ? Math.max(7, E.c(iD)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        int i3 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j3)) | j3;
        float[] fArr = new float[iMax];
        f۸۵۸۱a = new float[0];
    }
}
