package F2;

import G0.B;
import G0.z;
import I1.C۰۳۱۷w;
import J1.C;
import J1.E;
import J1.EnumC۰۳۲۶b;
import J1.EnumC۰۳۲۸d;
import J1.EnumC۰۳۳۲h;
import J1.F;
import J1.G;
import Z1.C۰۴۳۷c;
import android.graphics.Typeface;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۲۱۲۸a;

    public /* synthetic */ n(int i3) {
        this.f۲۱۲۸a = i3;
    }

    public static final boolean a(o oVar) {
        o oVar2 = G2.e.f۲۵۳۰c;
        return !p۰۷۱u2.n.o(oVar.b(), ".class", true);
    }

    public static final float b(float f3, float[] fArr, float[] fArr2) {
        float f4;
        float f5;
        float f6;
        float f7;
        float fMax;
        float fAbs = Math.abs(f3);
        float fSignum = Math.signum(f3);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            fMax = fSignum * fArr2[iBinarySearch];
        } else {
            int i3 = -(iBinarySearch + 1);
            int i4 = i3 - 1;
            if (i4 >= fArr.length - 1) {
                float f8 = fArr[fArr.length - 1];
                float f9 = fArr2[fArr.length - 1];
                if (f8 == 0.0f) {
                    return 0.0f;
                }
                return (f9 / f8) * f3;
            }
            if (i4 == -1) {
                float f10 = fArr[0];
                f6 = fArr2[0];
                f7 = f10;
                f5 = 0.0f;
                f4 = 0.0f;
            } else {
                float f11 = fArr[i4];
                float f12 = fArr[i3];
                f4 = fArr2[i4];
                f5 = f11;
                f6 = fArr2[i3];
                f7 = f12;
            }
            fMax = fSignum * (((f6 - f4) * Math.max(0.0f, Math.min(1.0f, f5 == f7 ? 0.0f : (fAbs - f5) / (f7 - f5)))) + f4);
        }
        return fMax;
    }

    public static Typeface c(String str, z zVar, int i3) {
        if (G0.v.a(i3, 0) && p۰۴۵m2.j.a(zVar, z.f۲۴۶۶l) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), zVar.f۲۴۷۰h, G0.v.a(i3, 1));
    }

    public static Typeface d(String str, z zVar, int i3) {
        if (G0.v.a(i3, 0) && p۰۴۵m2.j.a(zVar, z.f۲۴۶۶l) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iX = p۰۵۳o2.a.X(i3, zVar);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iX) : Typeface.create(str, iX);
    }

    public static EnumC۰۳۲۶b g(String str) {
        Object next;
        p۰۱۹f2.b bVar = EnumC۰۳۲۶b.f۴۱۲۲o;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((EnumC۰۳۲۶b) next).f۴۱۲۳h, str));
        EnumC۰۳۲۶b r4 = (EnumC۰۳۲۶b) next;
        return r4 == null ? EnumC۰۳۲۶b.f۴۱۱۷j : r4;
    }

    public static EnumC۰۳۲۸d h(String str) {
        Object next;
        p۰۱۹f2.b bVar = EnumC۰۳۲۸d.f۴۱۲۷B;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((EnumC۰۳۲۸d) next).f۴۱۳۰h, str));
        EnumC۰۳۲۸d r4 = (EnumC۰۳۲۸d) next;
        return r4 == null ? EnumC۰۳۲۸d.CHROME : r4;
    }

    public static EnumC۰۳۳۲h i(String str) {
        Object next;
        p۰۱۹f2.b bVar = EnumC۰۳۳۲h.f۴۱۵۷l;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((EnumC۰۳۳۲h) next).f۴۱۵۸h, str));
        EnumC۰۳۳۲h r4 = (EnumC۰۳۳۲h) next;
        return r4 == null ? EnumC۰۳۳۲h.f۴۱۵۵j : r4;
    }

    public static J1.q j(String str) {
        Object next;
        p۰۱۹f2.b bVar = J1.q.f۴۲۰۰l;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((J1.q) next).f۴۲۰۱h, str));
        J1.q qVar = (J1.q) next;
        return qVar == null ? J1.q.f۴۱۹۸j : qVar;
    }

    public static J1.x k(String str) {
        Object next;
        p۰۱۹f2.b bVar = J1.x.f۴۲۳۳q;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((J1.x) next).f۴۲۳۴h, str));
        J1.x xVar = (J1.x) next;
        return xVar == null ? J1.x.WIREGUARD : xVar;
    }

    public static J1.z l(String str) {
        Object next;
        p۰۱۹f2.b bVar = J1.z.f۴۲۴۴m;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((J1.z) next).f۴۲۴۵h, str));
        J1.z zVar = (J1.z) next;
        return zVar == null ? J1.z.f۴۲۴۱j : zVar;
    }

    public static C m(String str) {
        Object next;
        p۰۱۹f2.b bVar = C.f۴۰۶۸m;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((C) next).f۴۰۶۹h, str));
        C c3 = (C) next;
        if (c3 == null) {
            return p۰۴۵m2.j.a(str, "stealth") ? C.f۴۰۶۶k : C.f۴۰۶۵j;
        }
        return c3;
    }

    public static E n(String str) {
        Object next;
        p۰۱۹f2.b bVar = E.f۴۰۷۷n;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((E) next).f۴۰۷۸h, str));
        E e3 = (E) next;
        return e3 == null ? E.f۴۰۷۳j : e3;
    }

    public static F o(String str) {
        Object next;
        p۰۱۹f2.b bVar = F.f۴۰۸۲l;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((F) next).f۴۰۸۳h, str));
        F f3 = (F) next;
        return f3 == null ? F.f۴۰۸۰j : f3;
    }

    public static G p(String str) {
        Object next;
        p۰۱۹f2.b bVar = G.f۴۰۸۸m;
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((G) next).f۴۰۸۹h, str));
        G g3 = (G) next;
        return g3 == null ? G.f۴۰۸۵j : g3;
    }

    public static o q(String str, boolean z3) {
        p۰۴۵m2.j.f(str, "<this>");
        c cVar = G2.b.f۲۵۱۹a;
        a aVar = new a();
        aVar.L(str);
        return G2.b.d(aVar, z3);
    }

    public static o r(File file) {
        String str = o.f۲۱۲۹i;
        String string = file.toString();
        p۰۴۵m2.j.e(string, "toString()");
        return q(string, false);
    }

    public static String s(ArrayList arrayList) {
        p۰۱۹f2.b bVar = J1.y.f۴۲۳۸k;
        ArrayList arrayList2 = new ArrayList();
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        while (r3.hasNext()) {
            Object next = r3.next();
            if (arrayList.contains((J1.y) next)) {
                arrayList2.add(next);
            }
        }
        String strK0 = Z1.n.k0(arrayList2, ",", null, null, new C۰۳۱۷w(17), 30);
        if (strK0.length() == 0) {
            return null;
        }
        return strK0;
    }

    public static ArrayList t(String str) {
        if (str == null) {
            str = "";
        }
        List listD = new p۰۷۱u2.e("[,\\s]+").d(str, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        Set setC0 = Z1.n.C0(arrayList);
        p۰۱۹f2.b bVar = J1.y.f۴۲۳۸k;
        ArrayList arrayList2 = new ArrayList();
        bVar.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar);
        while (r3.hasNext()) {
            Object next = r3.next();
            if (setC0.contains(((J1.y) next).f۴۲۳۹h)) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public Typeface e(int i3, z zVar) {
        switch (this.f۲۱۲۸a) {
            case 1:
                return c(null, zVar, i3);
            default:
                return d(null, zVar, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    public Typeface f(B b3, z zVar, int i3) {
        String str;
        switch (this.f۲۱۲۸a) {
            case 1:
                b3.getClass();
                return c("sans-serif", zVar, i3);
            default:
                b3.getClass();
                int i4 = zVar.f۲۴۷۰h / 100;
                if (i4 >= 0 && i4 < 2) {
                    str = "sans-serif-thin";
                } else if (2 <= i4 && i4 < 4) {
                    str = "sans-serif-light";
                } else if (i4 == 4) {
                    str = "sans-serif";
                } else if (i4 == 5) {
                    str = "sans-serif-medium";
                } else if ((6 > i4 || i4 >= 8) && 8 <= i4 && i4 < 11) {
                    str = "sans-serif-black";
                } else {
                    str = "sans-serif";
                }
                Typeface typeface = null;
                if (str.length() != 0) {
                    Typeface typefaceD = d(str, zVar, i3);
                    if (!p۰۴۵m2.j.a(typefaceD, Typeface.create(Typeface.DEFAULT, p۰۵۳o2.a.X(i3, zVar))) && !p۰۴۵m2.j.a(typefaceD, d(null, zVar, i3))) {
                        typeface = typefaceD;
                    }
                }
                return typeface == null ? d("sans-serif", zVar, i3) : typeface;
        }
    }
}
