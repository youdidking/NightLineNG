package H0;

import B.C۰۰۱۸o;
import B0.C۰۰۳۴f;

/* JADX INFO: renamed from: H0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۳۵j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D0.f f۲۹۸۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۲۹۸۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۲۹۸۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۲۹۸۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۲۹۸۶e;

    public C۰۲۳۵j(C۰۰۳۴f r3, long j3) {
        String str = r3.f۴۶۳a;
        D0.f fVar = new D0.f();
        fVar.f۸۳۲d = str;
        fVar.f۸۳۰b = -1;
        fVar.f۸۳۱c = -1;
        this.f۲۹۸۲a = fVar;
        this.f۲۹۸۳b = B0.I.e(j3);
        this.f۲۹۸۴c = B0.I.d(j3);
        this.f۲۹۸۵d = -1;
        this.f۲۹۸۶e = -1;
        int iE = B0.I.e(j3);
        int iD = B0.I.d(j3);
        String str2 = r3.f۴۶۳a;
        if (iE < 0 || iE > str2.length()) {
            StringBuilder sbL = A.k.l(iE, "start (", ") offset is outside of text region ");
            sbL.append(str2.length());
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (iD < 0 || iD > str2.length()) {
            StringBuilder sbL2 = A.k.l(iD, "end (", ") offset is outside of text region ");
            sbL2.append(str2.length());
            throw new IndexOutOfBoundsException(sbL2.toString());
        }
        if (iE > iD) {
            throw new IllegalArgumentException(p۰۳۸l.H.d(iE, "Do not set reversed range: ", " > ", iD));
        }
    }

    public final void a(int i3, int i4) {
        long jU = p۰۳۶k0.c.u(i3, i4);
        this.f۲۹۸۲a.g(i3, i4, "");
        long jM0 = p۰۰۰a.a.m0(p۰۳۶k0.c.u(this.f۲۹۸۳b, this.f۲۹۸۴c), jU);
        h(B0.I.e(jM0));
        g(B0.I.d(jM0));
        int i5 = this.f۲۹۸۵d;
        if (i5 != -1) {
            long jM1 = p۰۰۰a.a.m0(p۰۳۶k0.c.u(i5, this.f۲۹۸۶e), jU);
            if (B0.I.b(jM1)) {
                this.f۲۹۸۵d = -1;
                this.f۲۹۸۶e = -1;
            } else {
                this.f۲۹۸۵d = B0.I.e(jM1);
                this.f۲۹۸۶e = B0.I.d(jM1);
            }
        }
    }

    public final char b(int i3) {
        D0.f fVar = this.f۲۹۸۲a;
        C۰۰۱۸o r3 = (C۰۰۱۸o) fVar.f۸۳۳e;
        if (r3 == null || i3 < fVar.f۸۳۰b) {
            return ((String) fVar.f۸۳۲d).charAt(i3);
        }
        int iB = r3.f۳۲۷b - r3.b();
        int i4 = fVar.f۸۳۰b;
        if (i3 >= iB + i4) {
            return ((String) fVar.f۸۳۲d).charAt(i3 - ((iB - fVar.f۸۳۱c) + i4));
        }
        int i5 = i3 - i4;
        int i6 = r3.f۳۲۸c;
        return i5 < i6 ? ((char[]) r3.f۳۳۰e)[i5] : ((char[]) r3.f۳۳۰e)[(i5 - i6) + r3.f۳۲۹d];
    }

    public final B0.I c() {
        int i3 = this.f۲۹۸۵d;
        if (i3 != -1) {
            return new B0.I(p۰۳۶k0.c.u(i3, this.f۲۹۸۶e));
        }
        return null;
    }

    public final void d(int i3, int i4, String str) {
        D0.f fVar = this.f۲۹۸۲a;
        if (i3 < 0 || i3 > fVar.b()) {
            StringBuilder sbL = A.k.l(i3, "start (", ") offset is outside of text region ");
            sbL.append(fVar.b());
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (i4 < 0 || i4 > fVar.b()) {
            StringBuilder sbL2 = A.k.l(i4, "end (", ") offset is outside of text region ");
            sbL2.append(fVar.b());
            throw new IndexOutOfBoundsException(sbL2.toString());
        }
        if (i3 > i4) {
            throw new IllegalArgumentException(p۰۳۸l.H.d(i3, "Do not set reversed range: ", " > ", i4));
        }
        fVar.g(i3, i4, str);
        h(str.length() + i3);
        g(str.length() + i3);
        this.f۲۹۸۵d = -1;
        this.f۲۹۸۶e = -1;
    }

    public final void e(int i3, int i4) {
        D0.f fVar = this.f۲۹۸۲a;
        if (i3 < 0 || i3 > fVar.b()) {
            StringBuilder sbL = A.k.l(i3, "start (", ") offset is outside of text region ");
            sbL.append(fVar.b());
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (i4 < 0 || i4 > fVar.b()) {
            StringBuilder sbL2 = A.k.l(i4, "end (", ") offset is outside of text region ");
            sbL2.append(fVar.b());
            throw new IndexOutOfBoundsException(sbL2.toString());
        }
        if (i3 >= i4) {
            throw new IllegalArgumentException(p۰۳۸l.H.d(i3, "Do not set reversed or empty range: ", " > ", i4));
        }
        this.f۲۹۸۵d = i3;
        this.f۲۹۸۶e = i4;
    }

    public final void f(int i3, int i4) {
        D0.f fVar = this.f۲۹۸۲a;
        if (i3 < 0 || i3 > fVar.b()) {
            StringBuilder sbL = A.k.l(i3, "start (", ") offset is outside of text region ");
            sbL.append(fVar.b());
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (i4 < 0 || i4 > fVar.b()) {
            StringBuilder sbL2 = A.k.l(i4, "end (", ") offset is outside of text region ");
            sbL2.append(fVar.b());
            throw new IndexOutOfBoundsException(sbL2.toString());
        }
        if (i3 > i4) {
            throw new IllegalArgumentException(p۰۳۸l.H.d(i3, "Do not set reversed range: ", " > ", i4));
        }
        h(i3);
        g(i4);
    }

    public final void g(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.d(i3, "Cannot set selectionEnd to a negative value: ").toString());
        }
        this.f۲۹۸۴c = i3;
    }

    public final void h(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.d(i3, "Cannot set selectionStart to a negative value: ").toString());
        }
        this.f۲۹۸۳b = i3;
    }

    public final String toString() {
        return this.f۲۹۸۲a.toString();
    }
}
