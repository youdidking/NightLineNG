package p۰۰۱a0;

import android.graphics.ColorSpace;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class w {
    public static /* synthetic */ ColorSpace.Rgb.TransferParameters e(double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        return new ColorSpace.Rgb.TransferParameters(d3, d4, d5, d6, d7, d8, d9);
    }

    public static /* synthetic */ ColorSpace.Rgb f(String str, float[] fArr, float[] fArr2, x xVar, x xVar2, float f3, float f4) {
        return new ColorSpace.Rgb(str, fArr, fArr2, xVar, xVar2, f3, f4);
    }

    public static /* synthetic */ ColorSpace.Rgb g(String str, float[] fArr, float[] fArr2, ColorSpace.Rgb.TransferParameters transferParameters) {
        return new ColorSpace.Rgb(str, fArr, fArr2, transferParameters);
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void t() {
    }
}
