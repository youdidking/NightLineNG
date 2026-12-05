package p۰۰۱a0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import p۰۰۴b0.c;
import p۰۰۴b0.d;

/* JADX INFO: renamed from: a0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۴۵۵l {
    public static final c a(Bitmap bitmap) {
        c cVarB;
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null && (cVarB = z.b(colorSpace)) != null) {
            return cVarB;
        }
        float[] fArr = d.f۷۷۱۹a;
        return d.f۷۷۲۱c;
    }

    public static final Bitmap b(int i3, int i4, int i5, boolean z3, c cVar) {
        return Bitmap.createBitmap((DisplayMetrics) null, i3, i4, K.D(i5), z3, z.a(cVar));
    }
}
