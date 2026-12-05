package I;

import H.AbstractC۰۱۷۶a0;
import H.AbstractC۰۱۷۸b0;
import H.AbstractC۰۲۱۰s;
import H.C۰۱۷۹c;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.P;
import H.X0;
import java.util.ArrayList;

/* JADX INFO: renamed from: I.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۴۵b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۲۰۷q f۳۳۵۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C۰۲۴۴a f۳۳۵۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۳۳۵۷c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۳۳۶۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۳۳۶۱g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۳۳۶۶l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P f۳۳۵۸d = new P();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۳۳۵۹e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X0 f۳۳۶۲h = new X0(0, false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۳۳۶۳i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۳۶۴j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۳۳۶۵k = -1;

    public C۰۲۴۵b(C۰۲۰۷q r3, C۰۲۴۴a r4) {
        this.f۳۳۵۵a = r3;
        this.f۳۳۵۶b = r4;
    }

    public final void a(ArrayList arrayList, P.c cVar) {
        C۰۲۴۴a r3 = this.f۳۳۵۶b;
        r3.getClass();
        if (!arrayList.isEmpty()) {
            C۰۲۵۰g r4 = C۰۲۵۰g.f۳۳۷۲c;
            H h3 = r3.f۳۳۵۴j;
            h3.J0(r4);
            p۰۰۰a.a.i0(h3, 1, arrayList);
            p۰۰۰a.a.i0(h3, 0, cVar);
            int i3 = h3.f۳۳۵۲p;
            int i4 = r4.f۳۳۴۴a;
            int iC0 = H.C0(h3, i4);
            int i5 = r4.f۳۳۴۵b;
            if (i3 == iC0 && h3.f۳۳۵۳q == H.C0(h3, i5)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                if (((1 << i7) & h3.f۳۳۵۲p) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(r4.b(i7));
                    i6++;
                }
            }
            String string = sb.toString();
            StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                if (((1 << i9) & h3.f۳۳۵۳q) != 0) {
                    if (i6 > 0) {
                        sbM.append(", ");
                    }
                    sbM.append(r4.c(i9));
                    i8++;
                }
            }
            String string2 = sbM.toString();
            p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(r4);
            sb2.append(". Not all arguments were provided. Missing ");
            A.k.r(sb2, i6, " int arguments (", string, ") and ");
            A.k.u(sb2, i8, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void b(AbstractC۰۱۷۶a0 r10, AbstractC۰۲۱۰s r11, AbstractC۰۱۷۸b0 r12, AbstractC۰۱۷۸b0 r13) {
        C۰۲۴۴a r3 = this.f۳۳۵۶b;
        r3.getClass();
        C۰۲۵۱h r4 = C۰۲۵۱h.f۳۳۷۳c;
        H h3 = r3.f۳۳۵۴j;
        h3.J0(r4);
        p۰۰۰a.a.i0(h3, 0, r10);
        p۰۰۰a.a.i0(h3, 1, r11);
        p۰۰۰a.a.i0(h3, 3, r13);
        p۰۰۰a.a.i0(h3, 2, r12);
        int i3 = h3.f۳۳۵۲p;
        int i4 = r4.f۳۳۴۴a;
        int iC0 = H.C0(h3, i4);
        int i5 = r4.f۳۳۴۵b;
        if (i3 == iC0 && h3.f۳۳۵۳q == H.C0(h3, i5)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            if (((1 << i7) & h3.f۳۳۵۲p) != 0) {
                if (i6 > 0) {
                    sb.append(", ");
                }
                sb.append(r4.b(i7));
                i6++;
            }
        }
        String string = sb.toString();
        StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
        int i8 = 0;
        for (int i9 = 0; i9 < i5; i9++) {
            if (((1 << i9) & h3.f۳۳۵۳q) != 0) {
                if (i6 > 0) {
                    sbM.append(", ");
                }
                sbM.append(r4.c(i9));
                i8++;
            }
        }
        String string2 = sbM.toString();
        p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(r4);
        sb2.append(". Not all arguments were provided. Missing ");
        A.k.r(sb2, i6, " int arguments (", string, ") and ");
        A.k.u(sb2, i8, " object arguments (", string2, ").");
        throw null;
    }

    public final void c(P.c cVar, C۰۱۷۹c r13) {
        f();
        C۰۲۴۴a r3 = this.f۳۳۵۶b;
        r3.getClass();
        j jVar = j.f۳۳۷۵c;
        H h3 = r3.f۳۳۵۴j;
        h3.J0(jVar);
        p۰۰۰a.a.i0(h3, 0, cVar);
        p۰۰۰a.a.i0(h3, 1, r13);
        int i3 = h3.f۳۳۵۲p;
        int i4 = jVar.f۳۳۴۴a;
        int iC0 = H.C0(h3, i4);
        int i5 = jVar.f۳۳۴۵b;
        if (i3 == iC0 && h3.f۳۳۵۳q == H.C0(h3, i5)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            if (((1 << i7) & h3.f۳۳۵۲p) != 0) {
                if (i6 > 0) {
                    sb.append(", ");
                }
                sb.append(jVar.b(i7));
                i6++;
            }
        }
        String string = sb.toString();
        StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
        int i8 = 0;
        for (int i9 = 0; i9 < i5; i9++) {
            if (((1 << i9) & h3.f۳۳۵۳q) != 0) {
                if (i6 > 0) {
                    sbM.append(", ");
                }
                sbM.append(jVar.c(i9));
                i8++;
            }
        }
        String string2 = sbM.toString();
        p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(jVar);
        sb2.append(". Not all arguments were provided. Missing ");
        A.k.r(sb2, i6, " int arguments (", string, ") and ");
        A.k.u(sb2, i8, " object arguments (", string2, ").");
        throw null;
    }

    public final void d(C۰۲۴۴a r12, P.c cVar) {
        C۰۲۴۴a r3 = this.f۳۳۵۶b;
        r3.getClass();
        if (r12.f۳۳۵۴j.G0()) {
            C۰۲۴۹f r4 = C۰۲۴۹f.f۳۳۷۱c;
            H h3 = r3.f۳۳۵۴j;
            h3.J0(r4);
            p۰۰۰a.a.i0(h3, 0, r12);
            p۰۰۰a.a.i0(h3, 1, cVar);
            int i3 = h3.f۳۳۵۲p;
            int i4 = r4.f۳۳۴۴a;
            int iC0 = H.C0(h3, i4);
            int i5 = r4.f۳۳۴۵b;
            if (i3 == iC0 && h3.f۳۳۵۳q == H.C0(h3, i5)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                if (((1 << i7) & h3.f۳۳۵۲p) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(r4.b(i7));
                    i6++;
                }
            }
            String string = sb.toString();
            StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                if (((1 << i9) & h3.f۳۳۵۳q) != 0) {
                    if (i6 > 0) {
                        sbM.append(", ");
                    }
                    sbM.append(r4.c(i9));
                    i8++;
                }
            }
            String string2 = sbM.toString();
            p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(r4);
            sb2.append(". Not all arguments were provided. Missing ");
            A.k.r(sb2, i6, " int arguments (", string, ") and ");
            A.k.u(sb2, i8, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void e() {
        g();
        X0 x3 = this.f۳۳۶۲h;
        if (!(!x3.f۲۷۲۸h.isEmpty())) {
            this.f۳۳۶۱g++;
        } else {
            ArrayList arrayList = x3.f۲۷۲۸h;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void f() {
        C۰۲۴۵b r3 = this;
        int i3 = r3.f۳۳۶۱g;
        int i4 = 0;
        if (i3 > 0) {
            C۰۲۴۴a r13 = r3.f۳۳۵۶b;
            r13.getClass();
            E e3 = E.f۳۳۴۲c;
            H h3 = r13.f۳۳۵۴j;
            h3.J0(e3);
            p۰۰۰a.a.h0(h3, 0, i3);
            int i5 = h3.f۳۳۵۲p;
            int i6 = e3.f۳۳۴۴a;
            int iC0 = H.C0(h3, i6);
            int i7 = e3.f۳۳۴۵b;
            if (i5 != iC0 || h3.f۳۳۵۳q != H.C0(h3, i7)) {
                StringBuilder sb = new StringBuilder();
                int i8 = 0;
                while (i8 < i6) {
                    int i9 = i6;
                    if (((1 << i8) & h3.f۳۳۵۲p) != 0) {
                        if (i4 > 0) {
                            sb.append(", ");
                        }
                        sb.append(e3.b(i8));
                        i4++;
                    }
                    i8++;
                    i6 = i9;
                }
                String string = sb.toString();
                StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
                int i10 = 0;
                int i11 = 0;
                while (i11 < i7) {
                    int i12 = i7;
                    if (((1 << i11) & h3.f۳۳۵۳q) != 0) {
                        if (i4 > 0) {
                            sbM.append(", ");
                        }
                        sbM.append(e3.c(i11));
                        i10++;
                    }
                    i11++;
                    i7 = i12;
                }
                String string2 = sbM.toString();
                p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(e3);
                sb2.append(". Not all arguments were provided. Missing ");
                A.k.r(sb2, i4, " int arguments (", string, ") and ");
                A.k.u(sb2, i10, " object arguments (", string2, ").");
                throw null;
            }
            r3.f۳۳۶۱g = 0;
        } else {
            r3 = this;
        }
        X0 x3 = r3.f۳۳۶۲h;
        if (!x3.f۲۷۲۸h.isEmpty()) {
            C۰۲۴۴a r4 = r3.f۳۳۵۶b;
            ArrayList arrayList = x3.f۲۷۲۸h;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i13 = 0; i13 < size; i13++) {
                objArr[i13] = arrayList.get(i13);
            }
            r4.getClass();
            if (!(size == 0)) {
                k kVar = k.f۳۳۷۶c;
                H h4 = r4.f۳۳۵۴j;
                h4.J0(kVar);
                p۰۰۰a.a.i0(h4, 0, objArr);
                int i14 = h4.f۳۳۵۲p;
                int i15 = kVar.f۳۳۴۴a;
                int iC1 = H.C0(h4, i15);
                int i16 = kVar.f۳۳۴۵b;
                if (i14 != iC1 || h4.f۳۳۵۳q != H.C0(h4, i16)) {
                    StringBuilder sb3 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i15; i18++) {
                        if (((1 << i18) & h4.f۳۳۵۲p) != 0) {
                            if (i17 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(kVar.b(i18));
                            i17++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbM2 = A.k.m(string3, "StringBuilder().apply(builderAction).toString()");
                    int i19 = 0;
                    int i20 = 0;
                    while (i19 < i16) {
                        int i21 = i16;
                        if (((1 << i19) & h4.f۳۳۵۳q) != 0) {
                            if (i17 > 0) {
                                sbM2.append(", ");
                            }
                            sbM2.append(kVar.c(i19));
                            i20++;
                        }
                        i19++;
                        i16 = i21;
                    }
                    String string4 = sbM2.toString();
                    p۰۴۵m2.j.e(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(kVar);
                    sb4.append(". Not all arguments were provided. Missing ");
                    A.k.r(sb4, i17, " int arguments (", string3, ") and ");
                    A.k.u(sb4, i20, " object arguments (", string4, ").");
                    throw null;
                }
            }
            arrayList.clear();
        }
    }

    public final void g() {
        int i3 = this.f۳۳۶۶l;
        if (i3 > 0) {
            int i4 = this.f۳۳۶۳i;
            if (i4 >= 0) {
                f();
                C۰۲۴۴a r15 = this.f۳۳۵۶b;
                r15.getClass();
                x xVar = x.f۳۳۹۳c;
                H h3 = r15.f۳۳۵۴j;
                h3.J0(xVar);
                p۰۰۰a.a.h0(h3, 0, i4);
                p۰۰۰a.a.h0(h3, 1, i3);
                int i5 = h3.f۳۳۵۲p;
                int i6 = xVar.f۳۳۴۴a;
                int iC0 = H.C0(h3, i6);
                int i7 = xVar.f۳۳۴۵b;
                if (i5 != iC0 || h3.f۳۳۵۳q != H.C0(h3, i7)) {
                    StringBuilder sb = new StringBuilder();
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < i6) {
                        int i10 = i6;
                        if (((1 << i8) & h3.f۳۳۵۲p) != 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(xVar.b(i8));
                            i9++;
                        }
                        i8++;
                        i6 = i10;
                    }
                    String string = sb.toString();
                    StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < i7) {
                        int i13 = i7;
                        if (((1 << i12) & h3.f۳۳۵۳q) != 0) {
                            if (i9 > 0) {
                                sbM.append(", ");
                            }
                            sbM.append(xVar.c(i12));
                            i11++;
                        }
                        i12++;
                        i7 = i13;
                    }
                    String string2 = sbM.toString();
                    p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(xVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    A.k.r(sb2, i9, " int arguments (", string, ") and ");
                    A.k.u(sb2, i11, " object arguments (", string2, ").");
                    throw null;
                }
                this.f۳۳۶۳i = -1;
            } else {
                int i14 = this.f۳۳۶۵k;
                int i15 = this.f۳۳۶۴j;
                f();
                C۰۲۴۴a r13 = this.f۳۳۵۶b;
                r13.getClass();
                u uVar = u.f۳۳۹۰c;
                H h4 = r13.f۳۳۵۴j;
                h4.J0(uVar);
                p۰۰۰a.a.h0(h4, 1, i14);
                p۰۰۰a.a.h0(h4, 0, i15);
                p۰۰۰a.a.h0(h4, 2, i3);
                int i16 = h4.f۳۳۵۲p;
                int i17 = uVar.f۳۳۴۴a;
                int iC1 = H.C0(h4, i17);
                int i18 = uVar.f۳۳۴۵b;
                if (i16 != iC1 || h4.f۳۳۵۳q != H.C0(h4, i18)) {
                    int i19 = 0;
                    StringBuilder sb3 = new StringBuilder();
                    for (int i20 = 0; i20 < i17; i20++) {
                        if (((1 << i20) & h4.f۳۳۵۲p) != 0) {
                            if (i19 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(uVar.b(i20));
                            i19++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbM2 = A.k.m(string3, "StringBuilder().apply(builderAction).toString()");
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < i18) {
                        int i23 = i18;
                        if (((1 << i21) & h4.f۳۳۵۳q) != 0) {
                            if (i19 > 0) {
                                sbM2.append(", ");
                            }
                            sbM2.append(uVar.c(i21));
                            i22++;
                        }
                        i21++;
                        i18 = i23;
                    }
                    String string4 = sbM2.toString();
                    p۰۴۵m2.j.e(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(uVar);
                    sb4.append(". Not all arguments were provided. Missing ");
                    A.k.r(sb4, i19, " int arguments (", string3, ") and ");
                    A.k.u(sb4, i22, " object arguments (", string4, ").");
                    throw null;
                }
                this.f۳۳۶۴j = -1;
                this.f۳۳۶۵k = -1;
            }
            this.f۳۳۶۶l = 0;
        }
    }

    public final void h(boolean z3) {
        C۰۲۰۷q r3 = this.f۳۳۵۵a;
        int i3 = z3 ? r3.f۲۸۰۰F.f۲۶۱۲i : r3.f۲۸۰۰F.f۲۶۱۰g;
        int i4 = i3 - this.f۳۳۶۰f;
        if (!(i4 >= 0)) {
            C۰۱۸۱d.y("Tried to seek backward");
            throw null;
        }
        if (i4 > 0) {
            C۰۲۴۴a r4 = this.f۳۳۵۶b;
            r4.getClass();
            C۰۲۴۷d r5 = C۰۲۴۷d.f۳۳۶۹c;
            H h3 = r4.f۳۳۵۴j;
            h3.J0(r5);
            p۰۰۰a.a.h0(h3, 0, i4);
            int i5 = h3.f۳۳۵۲p;
            int i6 = r5.f۳۳۴۴a;
            int iC0 = H.C0(h3, i6);
            int i7 = r5.f۳۳۴۵b;
            if (i5 == iC0 && h3.f۳۳۵۳q == H.C0(h3, i7)) {
                this.f۳۳۶۰f = i3;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i8 = 0;
            for (int i9 = 0; i9 < i6; i9++) {
                if (((1 << i9) & h3.f۳۳۵۲p) != 0) {
                    if (i8 > 0) {
                        sb.append(", ");
                    }
                    sb.append(r5.b(i9));
                    i8++;
                }
            }
            String string = sb.toString();
            StringBuilder sbM = A.k.m(string, "StringBuilder().apply(builderAction).toString()");
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                if (((1 << i11) & h3.f۳۳۵۳q) != 0) {
                    if (i8 > 0) {
                        sbM.append(", ");
                    }
                    sbM.append(r5.c(i11));
                    i10++;
                }
            }
            String string2 = sbM.toString();
            p۰۴۵m2.j.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(r5);
            sb2.append(". Not all arguments were provided. Missing ");
            A.k.r(sb2, i8, " int arguments (", string, ") and ");
            A.k.u(sb2, i10, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void i(int i3, int i4) {
        if (i4 > 0) {
            if (!(i3 >= 0)) {
                C۰۱۸۱d.y("Invalid remove index " + i3);
                throw null;
            }
            if (this.f۳۳۶۳i == i3) {
                this.f۳۳۶۶l += i4;
                return;
            }
            g();
            this.f۳۳۶۳i = i3;
            this.f۳۳۶۶l = i4;
        }
    }
}
