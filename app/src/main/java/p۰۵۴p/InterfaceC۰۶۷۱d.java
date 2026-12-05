package p۰۵۴p;

import p۰۴۲m.InterfaceC۰۶۲۳l;

/* JADX INFO: renamed from: p.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC۰۶۷۱d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۶۶۹c f۹۸۴۱a = C۰۶۶۹c.f۹۸۳۲a;

    default float a(float f3, float f4, float f5) {
        f۹۸۴۱a.getClass();
        float f6 = f4 + f3;
        if ((f3 >= 0.0f && f6 <= f5) || (f3 < 0.0f && f6 > f5)) {
            return 0.0f;
        }
        float f7 = f6 - f5;
        return Math.abs(f3) < Math.abs(f7) ? f3 : f7;
    }

    default InterfaceC۰۶۲۳l b() {
        f۹۸۴۱a.getClass();
        return C۰۶۶۹c.f۹۸۳۳b;
    }
}
