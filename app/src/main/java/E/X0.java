package E;

import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class X0 implements p۰۵۶q0.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۱۱۸۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۱۸۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۸۹c;

    public X0(p۰۴۱l2.a aVar, P.a aVar2, boolean z3) {
        this.f۱۱۸۷a = aVar;
        this.f۱۱۸۸b = aVar2;
        this.f۱۱۸۹c = z3;
    }

    @Override // p۰۵۶q0.H
    public final p۰۵۶q0.I c(p۰۵۶q0.J j3, List list, long j4) {
        Object obj;
        p۰۵۶q0.P pA;
        p۰۵۶q0.P pA2;
        X0 x3 = this;
        float fFloatValue = ((Number) x3.f۱۱۸۷a.invoke()).floatValue();
        long jA = N0.a.a(j4, 0, 0, 0, 0, 10);
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            p۰۵۶q0.G g3 = (p۰۵۶q0.G) list.get(i3);
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a(g3), "icon")) {
                p۰۵۶q0.P pA3 = g3.a(jA);
                float f3 = 2;
                int iL = j3.l(AbstractC۰۰۶۳a1.f۱۲۵۳d * f3) + pA3.f۱۰۰۴۴h;
                int iR0 = p۰۵۳o2.a.r0(iL * fFloatValue);
                int iL2 = j3.l(AbstractC۰۰۶۳a1.f۱۲۵۴e * f3) + pA3.f۱۰۰۴۵i;
                int size2 = list.size();
                int i4 = 0;
                while (i4 < size2) {
                    p۰۵۶q0.G g4 = (p۰۵۶q0.G) list.get(i4);
                    int i5 = size2;
                    if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a(g4), "indicatorRipple")) {
                        float f4 = fFloatValue;
                        if (!(iL >= 0 && iL2 >= 0)) {
                            p۰۳۶k0.c.z0("width(" + iL + ") and height(" + iL2 + ") must be >= 0");
                            throw null;
                        }
                        float f5 = f3;
                        p۰۵۶q0.P pA4 = g4.a(p۰۳۶k0.c.S(iL, iL, iL2, iL2));
                        int size3 = list.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size3) {
                                obj = null;
                                break;
                            }
                            Object obj2 = list.get(i6);
                            int i7 = size3;
                            obj = obj2;
                            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj2), "indicator")) {
                                break;
                            }
                            i6++;
                            size3 = i7;
                        }
                        p۰۵۶q0.G g5 = (p۰۵۶q0.G) obj;
                        if (g5 == null) {
                            pA = null;
                        } else {
                            if (iR0 < 0 || iL2 < 0) {
                                p۰۳۶k0.c.z0("width(" + iR0 + ") and height(" + iL2 + ") must be >= 0");
                                throw null;
                            }
                            pA = g5.a(p۰۳۶k0.c.S(iR0, iR0, iL2, iL2));
                        }
                        p۰۴۱l2.e eVar = x3.f۱۱۸۸b;
                        if (eVar != null) {
                            int size4 = list.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size4) {
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                                p۰۵۶q0.G g6 = (p۰۵۶q0.G) list.get(i8);
                                if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a(g6), "label")) {
                                    pA2 = g6.a(jA);
                                    break;
                                }
                                i8++;
                            }
                        } else {
                            pA2 = null;
                        }
                        Z1.x xVar = Z1.x.f۶۸۷۸h;
                        if (eVar == null) {
                            int iH = N0.a.h(j4);
                            int iQ = p۰۳۶k0.c.Q(j3.l(AbstractC۰۰۶۳a1.f۱۲۵۰a), j4);
                            return j3.v0(iH, iQ, xVar, new Y0(pA, pA3, (iH - pA3.f۱۰۰۴۴h) / 2, (iQ - pA3.f۱۰۰۴۵i) / 2, pA4, (iH - pA4.f۱۰۰۴۴h) / 2, (iQ - pA4.f۱۰۰۴۵i) / 2, iH, iQ));
                        }
                        p۰۴۵m2.j.c(pA2);
                        float f6 = pA3.f۱۰۰۴۵i;
                        float f7 = AbstractC۰۰۶۳a1.f۱۲۵۴e;
                        float fO = j3.O(f7) + f6;
                        float f8 = AbstractC۰۰۶۳a1.f۱۲۵۲c;
                        float fO2 = j3.O(f8) + fO + pA2.f۱۰۰۴۵i;
                        float fO3 = X.k.o((N0.a.i(j4) - fO2) / f5, j3.O(f7));
                        float f9 = (fO3 * f5) + fO2;
                        boolean z3 = x3.f۱۱۸۹c;
                        float f10 = (1 - f4) * ((z3 ? fO3 : (f9 - pA3.f۱۰۰۴۵i) / f5) - fO3);
                        float fO4 = j3.O(f8) + j3.O(f7) + pA3.f۱۰۰۴۵i + fO3;
                        int iH2 = N0.a.h(j4);
                        return j3.v0(iH2, p۰۵۳o2.a.r0(f9), xVar, new Z0(pA, z3, f4, pA2, (iH2 - pA2.f۱۰۰۴۴h) / 2, fO4, f10, pA3, (iH2 - pA3.f۱۰۰۴۴h) / 2, fO3, pA4, (iH2 - pA4.f۱۰۰۴۴h) / 2, fO3 - j3.O(f7), iH2, j3));
                    }
                    i4++;
                    x3 = this;
                    size2 = i5;
                    fFloatValue = fFloatValue;
                    f3 = f3;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i3++;
            x3 = this;
            fFloatValue = fFloatValue;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
