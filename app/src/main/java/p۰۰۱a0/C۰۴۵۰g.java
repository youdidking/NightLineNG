package p۰۰۱a0;

import android.graphics.Bitmap;
import android.os.Build;

/* JADX INFO: renamed from: a0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۵۰g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f۶۹۵۶a;

    public C۰۴۵۰g(Bitmap bitmap) {
        this.f۶۹۵۶a = bitmap;
    }

    public final int a() {
        Bitmap.Config config = this.f۶۹۵۶a.getConfig();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config != Bitmap.Config.ARGB_4444) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26 && config == Bitmap.Config.RGBA_F16) {
                return 3;
            }
            if (i3 >= 26 && config == Bitmap.Config.HARDWARE) {
                return 4;
            }
        }
        return 0;
    }
}
