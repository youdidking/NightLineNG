package p۰۰۱a0;

import B1.c;
import Z.a;
import Z.d;
import Z.e;
import android.graphics.Path;
import android.graphics.RectF;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public interface J {
    static void a(J j3, d dVar) {
        Path.Direction direction;
        C۰۴۵۳j r4 = (C۰۴۵۳j) j3;
        float f3 = dVar.f۶۷۹۶a;
        if (!Float.isNaN(f3)) {
            float f4 = dVar.f۶۷۹۷b;
            if (!Float.isNaN(f4)) {
                float f5 = dVar.f۶۷۹۸c;
                if (!Float.isNaN(f5)) {
                    float f6 = dVar.f۶۷۹۹d;
                    if (!Float.isNaN(f6)) {
                        if (r4.f۶۹۶۴b == null) {
                            r4.f۶۹۶۴b = new RectF();
                        }
                        RectF rectF = r4.f۶۹۶۴b;
                        j.c(rectF);
                        rectF.set(f3, f4, f5, f6);
                        RectF rectF2 = r4.f۶۹۶۴b;
                        j.c(rectF2);
                        int iC = AbstractC۰۶۲۱j.c(1);
                        if (iC == 0) {
                            direction = Path.Direction.CCW;
                        } else {
                            if (iC != 1) {
                                throw new c();
                            }
                            direction = Path.Direction.CW;
                        }
                        r4.f۶۹۶۳a.addRect(rectF2, direction);
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    static void b(J j3, e eVar) {
        Path.Direction direction;
        C۰۴۵۳j r6 = (C۰۴۵۳j) j3;
        if (r6.f۶۹۶۴b == null) {
            r6.f۶۹۶۴b = new RectF();
        }
        RectF rectF = r6.f۶۹۶۴b;
        j.c(rectF);
        rectF.set(eVar.f۶۸۰۰a, eVar.f۶۸۰۱b, eVar.f۶۸۰۲c, eVar.f۶۸۰۳d);
        if (r6.f۶۹۶۵c == null) {
            r6.f۶۹۶۵c = new float[8];
        }
        float[] fArr = r6.f۶۹۶۵c;
        j.c(fArr);
        long j4 = eVar.f۶۸۰۴e;
        fArr[0] = a.b(j4);
        fArr[1] = a.c(j4);
        long j5 = eVar.f۶۸۰۵f;
        fArr[2] = a.b(j5);
        fArr[3] = a.c(j5);
        long j6 = eVar.f۶۸۰۶g;
        fArr[4] = a.b(j6);
        fArr[5] = a.c(j6);
        long j7 = eVar.f۶۸۰۷h;
        fArr[6] = a.b(j7);
        fArr[7] = a.c(j7);
        RectF rectF2 = r6.f۶۹۶۴b;
        j.c(rectF2);
        float[] fArr2 = r6.f۶۹۶۵c;
        j.c(fArr2);
        int iC = AbstractC۰۶۲۱j.c(1);
        if (iC == 0) {
            direction = Path.Direction.CCW;
        } else {
            if (iC != 1) {
                throw new c();
            }
            direction = Path.Direction.CW;
        }
        r6.f۶۹۶۳a.addRoundRect(rectF2, fArr2, direction);
    }
}
