package p۰۴۰l1;

import B1.c;
import X.k;
import Y0.d;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۷n0.a;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۸۸۹۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۸۸۹۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۸۸۹۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۸۹۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f۸۸۹۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f۸۸۹۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f۸۸۹۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۸۹۰۰h;

    public p() {
        int i3;
        this.f۸۸۹۳a = false;
        this.f۸۸۹۴b = 1;
        int iC = AbstractC۰۶۲۱j.c(1);
        if (iC == 0) {
            i3 = 3;
        } else {
            if (iC != 1) {
                throw new c();
            }
            i3 = 2;
        }
        this.f۸۸۹۵c = i3;
        this.f۸۸۹۷e = new a[20];
        this.f۸۸۹۸f = new float[20];
        this.f۸۸۹۹g = new float[20];
        this.f۸۹۰۰h = new float[3];
    }

    public void a(float f3, long j3) {
        int i3 = (this.f۸۸۹۶d + 1) % 20;
        this.f۸۸۹۶d = i3;
        a[] aVarArr = (a[]) this.f۸۸۹۷e;
        a aVar = aVarArr[i3];
        if (aVar != null) {
            aVar.f۹۵۴۴a = j3;
            aVar.f۹۵۴۵b = f3;
        } else {
            a aVar2 = new a();
            aVar2.f۹۵۴۴a = j3;
            aVar2.f۹۵۴۵b = f3;
            aVarArr[i3] = aVar2;
        }
    }

    public float b(float f3) {
        int i3;
        float[] fArr;
        float[] fArr2;
        boolean z3;
        float f4;
        float fSignum;
        float f5 = 0.0f;
        if (f3 <= 0.0f) {
            d.R("maximumVelocity should be a positive value. You specified=" + f3);
            throw null;
        }
        int i4 = this.f۸۸۹۶d;
        a[] aVarArr = (a[]) this.f۸۸۹۷e;
        a aVar = aVarArr[i4];
        if (aVar == null) {
            f4 = 0.0f;
        } else {
            int i5 = 0;
            a aVar2 = aVar;
            do {
                a aVar3 = aVarArr[i4];
                boolean z4 = this.f۸۸۹۳a;
                i3 = this.f۸۸۹۴b;
                fArr = (float[]) this.f۸۸۹۸f;
                fArr2 = (float[]) this.f۸۸۹۹g;
                if (aVar3 == null) {
                    z3 = z4;
                    break;
                }
                long j3 = aVar.f۹۵۴۴a;
                int i6 = i4;
                long j4 = aVar3.f۹۵۴۴a;
                float f6 = j3 - j4;
                z3 = z4;
                float fAbs = Math.abs(j4 - aVar2.f۹۵۴۴a);
                aVar2 = (i3 == 1 || z3) ? aVar3 : aVar;
                if (f6 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i5] = aVar3.f۹۵۴۵b;
                fArr2[i5] = -f6;
                i4 = (i6 == 0 ? 20 : i6) - 1;
                i5++;
            } while (i5 < 20);
            if (i5 >= this.f۸۸۹۵c) {
                int iC = AbstractC۰۶۲۱j.c(i3);
                if (iC == 0) {
                    try {
                        float[] fArr3 = (float[]) this.f۸۹۰۰h;
                        d.H(fArr2, fArr, i5, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = 0.0f;
                    }
                } else {
                    if (iC != 1) {
                        throw new c();
                    }
                    int i7 = i5 - 1;
                    float f7 = fArr2[i7];
                    int i8 = i7;
                    float fAbs2 = 0.0f;
                    while (i8 > 0) {
                        int i9 = i8 - 1;
                        float f8 = fArr2[i9];
                        if (f7 != f8) {
                            float f9 = (z3 ? -fArr[i9] : fArr[i8] - fArr[i9]) / (f7 - f8);
                            fAbs2 += Math.abs(f9) * (f9 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i8 == i7) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i8--;
                        f7 = f8;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                }
                f5 = fSignum * 1000;
            } else {
                f5 = 0.0f;
            }
            f4 = 0.0f;
        }
        if (f5 == f4 || Float.isNaN(f5)) {
            return f4;
        }
        return f5 > f4 ? k.p(f5, f3) : k.o(f5, -f3);
    }

    public void c() {
        this.f۸۸۹۴b = 1;
        this.f۸۸۹۸f = (s) this.f۸۸۹۷e;
        this.f۸۸۹۶d = 0;
    }

    public boolean d() {
        int[] iArr;
        p۰۴۴m1.a aVarC = ((s) this.f۸۸۹۸f).f۸۹۱۴b.c();
        int iA = aVarC.a(6);
        if ((iA == 0 || ((ByteBuffer) aVarC.f۷۰۰۴k).get(iA + aVarC.f۷۰۰۱h) == 0) && this.f۸۸۹۵c != 65039) {
            return this.f۸۸۹۳a && ((iArr = (int[]) this.f۸۹۰۰h) == null || Arrays.binarySearch(iArr, ((s) this.f۸۸۹۸f).f۸۹۱۴b.a(0)) < 0);
        }
        return true;
    }

    public p(s sVar, boolean z3, int[] iArr) {
        this.f۸۸۹۴b = 1;
        this.f۸۸۹۷e = sVar;
        this.f۸۸۹۸f = sVar;
        this.f۸۸۹۳a = z3;
        this.f۸۹۰۰h = iArr;
    }
}
