package E;

import H.C۰۲۰۷q;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: E.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۱۳۴y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H.Z0 f۱۷۹۹a = new H.Z0(C۰۱۱۴s.f۱۶۸۹s);

    public static final p۰۰۱a0.O a(int i3, C۰۲۰۷q r4) {
        p۰۷۵w.d dVar;
        C۰۱۳۱x1 r5 = (C۰۱۳۱x1) r4.l(f۱۷۹۹a);
        switch (AbstractC۰۶۲۱j.c(i3)) {
            case 0:
                return r5.f۱۷۹۳e;
            case 1:
                dVar = r5.f۱۷۹۳e;
                break;
            case 2:
                return r5.f۱۷۸۹a;
            case 3:
                dVar = r5.f۱۷۸۹a;
                break;
            case 4:
                return p۰۷۵w.e.f۱۱۶۴۳a;
            case 5:
                return r5.f۱۷۹۲d;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۷۵w.d dVar2 = r5.f۱۷۹۲d;
                float f3 = (float) 0.0d;
                return p۰۷۵w.d.a(dVar2, new p۰۷۵w.b(f3), null, new p۰۷۵w.b(f3), 6);
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                dVar = r5.f۱۷۹۲d;
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                return r5.f۱۷۹۱c;
            case 9:
                return p۰۰۱a0.K.f۶۸۹۷a;
            case 10:
                return r5.f۱۷۹۰b;
            default:
                throw new B1.c();
        }
        return b(dVar);
    }

    public static final p۰۷۵w.d b(p۰۷۵w.d dVar) {
        float f3 = (float) 0.0d;
        return p۰۷۵w.d.a(dVar, null, new p۰۷۵w.b(f3), new p۰۷۵w.b(f3), 3);
    }
}
