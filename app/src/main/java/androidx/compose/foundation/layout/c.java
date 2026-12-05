package androidx.compose.foundation.layout;

import A2.y;
import T.h;
import T.q;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FillElement f۷۱۲۳a = new FillElement(1.0f, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FillElement f۷۱۲۴b = new FillElement(1.0f, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FillElement f۷۱۲۵c = new FillElement(1.0f, 3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final WrapContentElement f۷۱۲۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WrapContentElement f۷۱۲۷e;

    static {
        h hVar = T.b.f۶۴۵۱r;
        f۷۱۲۶d = new WrapContentElement(1, false, new y(14, hVar), hVar);
        h hVar2 = T.b.f۶۴۵۰q;
        f۷۱۲۷e = new WrapContentElement(1, false, new y(14, hVar2), hVar2);
    }

    public static final q a(q qVar, float f3, float f4) {
        return qVar.j(new UnspecifiedConstraintsElement(f3, f4));
    }

    public static /* synthetic */ q b(q qVar, float f3, float f4, int i3) {
        if ((i3 & 1) != 0) {
            f3 = Float.NaN;
        }
        if ((i3 & 2) != 0) {
            f4 = Float.NaN;
        }
        return a(qVar, f3, f4);
    }

    public static final q c(q qVar, float f3) {
        return qVar.j(f3 == 1.0f ? f۷۱۲۳a : new FillElement(f3, 2));
    }

    public static final q e(q qVar, float f3) {
        return qVar.j(new SizeElement(0.0f, f3, 0.0f, f3, 5));
    }

    public static final q f(q qVar, float f3, float f4) {
        return qVar.j(new SizeElement(0.0f, f3, 0.0f, f4, 5));
    }

    public static /* synthetic */ q g(q qVar, float f3, float f4, int i3) {
        if ((i3 & 1) != 0) {
            f3 = Float.NaN;
        }
        if ((i3 & 2) != 0) {
            f4 = Float.NaN;
        }
        return f(qVar, f3, f4);
    }

    public static q h(q qVar, float f3, float f4, float f5, float f6, int i3) {
        return qVar.j(new SizeElement(f3, (i3 & 2) != 0 ? Float.NaN : f4, (i3 & 4) != 0 ? Float.NaN : f5, (i3 & 8) != 0 ? Float.NaN : f6, false));
    }

    public static final q i(q qVar, float f3) {
        return qVar.j(new SizeElement(f3, f3, f3, f3, true));
    }

    public static final q j(q qVar, float f3, float f4) {
        return qVar.j(new SizeElement(f3, f4, f3, f4, true));
    }

    public static final q k(q qVar, float f3, float f4, float f5, float f6) {
        return qVar.j(new SizeElement(f3, f4, f5, f6, true));
    }

    public static final q l(float f3) {
        return new SizeElement(f3, 0.0f, f3, 0.0f, 10);
    }

    public static q m(q qVar, float f3) {
        return qVar.j(new SizeElement(Float.NaN, 0.0f, f3, 0.0f, 10));
    }

    public static q n(q qVar) {
        WrapContentElement wrapContentElement;
        h hVar = T.b.f۶۴۵۱r;
        if (j.a(hVar, hVar)) {
            wrapContentElement = f۷۱۲۶d;
        } else {
            wrapContentElement = j.a(hVar, T.b.f۶۴۵۰q) ? f۷۱۲۷e : new WrapContentElement(1, false, new y(14, hVar), hVar);
        }
        return qVar.j(wrapContentElement);
    }
}
