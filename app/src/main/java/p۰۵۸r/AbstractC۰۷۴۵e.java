package p۰۵۸r;

import A.k;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import T.a;
import T.q;
import W0.c;
import java.util.List;
import p۰۴۵m2.j;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: renamed from: r.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۷۴۵e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۷۴۴d f۱۰۲۲۳a = new C۰۷۴۴d(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۷۴۴d f۱۰۲۲۴b = new C۰۷۴۴d(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f۱۰۲۲۵c = 9;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f۱۰۲۲۶d = 6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f۱۰۲۲۷e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f۱۰۲۲۸f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f۱۰۲۲۹g = 15;

    public static final void a(C۰۲۰۷q r5, q qVar) {
        C۰۷۵۵o r3 = C۰۷۵۵o.f۱۰۲۵۵c;
        int i3 = r5.f۲۸۱۰P;
        q qVarD = a.d(r5, qVar);
        InterfaceC۰۲۰۶p0 r4 = r5.n();
        InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
        C۰۷۸۰o r6 = C۰۷۷۵j.f۱۰۶۹۵b;
        if (!(r5.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
            C۰۱۸۱d.J();
            throw null;
        }
        r5.d0();
        if (r5.f۲۸۰۹O) {
            r5.m(r6);
        } else {
            r5.m0();
        }
        C۰۱۸۱d.V(r5, r3, C۰۷۷۵j.f۱۰۶۹۸e);
        C۰۱۸۱d.V(r5, r4, C۰۷۷۵j.f۱۰۶۹۷d);
        C۰۱۸۱d.V(r5, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
        C۰۷۷۴i r7 = C۰۷۷۵j.f۱۰۶۹۹f;
        if (r5.f۲۸۰۹O || !j.a(r5.P(), Integer.valueOf(i3))) {
            k.p(i3, r5, i3, r7);
        }
        r5.r(true);
    }

    public static final Q b(G g3) {
        Object objQ = g3.q();
        if (objQ instanceof Q) {
            return (Q) objQ;
        }
        return null;
    }

    public static final float c(Q q3) {
        if (q3 != null) {
            return q3.f۱۰۱۶۶a;
        }
        return 0.0f;
    }

    public static I d(P p3, int i3, int i4, int i5, int i6, int i7, J j3, List list, P[] pArr, int i8) throws Throwable {
        int i9;
        int[] iArr;
        String str;
        float f3;
        String str2;
        String str3;
        String str4;
        long j4;
        int i10;
        int i11;
        P p4;
        int i12;
        int i13;
        int iS;
        int i14;
        long j5;
        boolean z3;
        int i15 = i8;
        long j6 = i7;
        int[] iArr2 = new int[i15];
        float f4 = 0.0f;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int iMin = 0;
        int i19 = 0;
        while (i16 < i15) {
            G g3 = (G) list.get(i16);
            float fC = c(b(g3));
            if (fC > 0.0f) {
                f4 += fC;
                i17++;
                j6 = j6;
            } else {
                int i20 = i5 - i18;
                P pA = pArr[i16];
                if (pA == null) {
                    pA = g3.a(p3.j(0, i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i20 < 0 ? 0 : i20, i6, false));
                } else {
                    j6 = j6;
                }
                P p5 = pA;
                int iH = p3.h(p5);
                int iF = p3.f(p5);
                iArr2[i16] = iH;
                int i21 = i20 - iH;
                if (i21 < 0) {
                    i21 = 0;
                }
                iMin = Math.min(i7, i21);
                i18 += iH + iMin;
                int iMax = Math.max(i19, iF);
                pArr[i16] = p5;
                i19 = iMax;
            }
            i16++;
            i15 = i8;
            j6 = j6;
        }
        long j7 = j6;
        int i22 = i19;
        if (i17 == 0) {
            i13 = i18 - iMin;
            i10 = i3;
            p4 = p3;
            i11 = i22;
            iArr = iArr2;
            i12 = 0;
            iS = 0;
        } else {
            int i23 = i5 != Integer.MAX_VALUE ? i5 : i3;
            long j8 = j7 * ((long) (i17 - 1));
            long j9 = ((long) (i23 - i18)) - j8;
            if (j9 < 0) {
                j9 = 0;
            }
            float f5 = j9 / f4;
            long jRound = j9;
            int i24 = 0;
            while (true) {
                i9 = i22;
                iArr = iArr2;
                str = "weightedSize ";
                f3 = f4;
                str2 = "weightChildrenCount ";
                str3 = "totalWeight ";
                str4 = "arrangementSpacingPx ";
                j4 = j9;
                if (i24 >= i8) {
                    break;
                }
                float fC2 = c(b((G) list.get(i24)));
                long j10 = j8;
                float f6 = f5 * fC2;
                try {
                    jRound -= (long) Math.round(f6);
                    i24++;
                    i22 = i9;
                    iArr2 = iArr;
                    f4 = f3;
                    j9 = j4;
                    j8 = j10;
                } catch (IllegalArgumentException e3) {
                    throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + i5 + "mainAxisMin " + i3 + "targetSpace " + i23 + "arrangementSpacingPx " + j7 + "weightChildrenCount " + i17 + "fixedSpace " + i18 + "arrangementSpacingTotal " + j10 + "remainingToTarget " + j4 + str3 + f3 + "weightUnitSpace " + f5 + "itemWeight " + fC2 + str + f6).initCause(e3);
                }
            }
            i10 = i3;
            long j11 = j8;
            long j12 = j7;
            String str5 = "weightUnitSpace ";
            long j13 = j4;
            String str6 = "remainingToTarget ";
            String str7 = "fixedSpace ";
            int i25 = i18;
            int i26 = 0;
            int i27 = 0;
            String str8 = "arrangementSpacingTotal ";
            i11 = i9;
            while (i26 < i8) {
                if (pArr[i26] == null) {
                    G g4 = (G) list.get(i26);
                    Q qB = b(g4);
                    int i28 = i17;
                    float fC3 = c(qB);
                    if (fC3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    String str9 = str2;
                    int iSignum = Long.signum(jRound);
                    long j14 = j12;
                    jRound -= (long) iSignum;
                    float f7 = f5 * fC3;
                    int iMax2 = Math.max(0, Math.round(f7) + iSignum);
                    if (qB != null) {
                        try {
                            z3 = qB.f۱۰۱۶۷b;
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            f5 = f5;
                            str4 = str4;
                            fC3 = fC3;
                            str6 = str6;
                            throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i5 + "mainAxisMin " + i10 + "targetSpace " + i23 + str4 + j14 + str9 + i28 + str7 + i25 + str8 + j11 + str6 + j13 + str3 + f3 + str5 + f5 + "weight " + fC3 + str + f7 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                        }
                    } else {
                        z3 = true;
                    }
                    try {
                        P pA2 = g4.a(p3.j((!z3 || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i6, true));
                        int iH2 = p3.h(pA2);
                        int iF2 = p3.f(pA2);
                        iArr[i26] = iH2;
                        i27 += iH2;
                        int iMax3 = Math.max(i11, iF2);
                        pArr[i26] = pA2;
                        i11 = iMax3;
                        i14 = i28;
                        str2 = str9;
                        j5 = j14;
                        str4 = str4;
                    } catch (IllegalArgumentException e5) {
                        e = e5;
                        throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i5 + "mainAxisMin " + i10 + "targetSpace " + i23 + str4 + j14 + str9 + i28 + str7 + i25 + str8 + j11 + str6 + j13 + str3 + f3 + str5 + f5 + "weight " + fC3 + str + f7 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                    }
                } else {
                    i14 = i17;
                    str6 = str6;
                    j5 = j12;
                }
                i26++;
                i17 = i14;
                j11 = j11;
                j13 = j13;
                str = str;
                str5 = str5;
                str3 = str3;
                str7 = str7;
                f3 = f3;
                j12 = j5;
                str6 = str6;
                i25 = i25;
                f5 = f5;
                str8 = str8;
            }
            p4 = p3;
            int i29 = i25;
            i12 = 0;
            i13 = i29;
            iS = X.k.s((int) (((long) i27) + j11), 0, i5 - i29);
        }
        int i30 = iS + i13;
        if (i30 < 0) {
            i30 = i12;
        }
        int iMax4 = Math.max(i30, i10);
        int iMax5 = Math.max(i11, Math.max(i4, i12));
        int[] iArr3 = new int[i8];
        for (int i31 = i12; i31 < i8; i31++) {
            iArr3[i31] = i12;
        }
        p4.e(iMax4, iArr, iArr3, j3);
        return p3.d(pArr, j3, iArr3, iMax4, iMax5);
    }

    public static final F e(c cVar) {
        return new F(cVar.f۶۶۲۴a, cVar.f۶۶۲۵b, cVar.f۶۶۲۶c, cVar.f۶۶۲۷d);
    }

    public static final void f(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}
