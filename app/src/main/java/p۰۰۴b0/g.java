package p۰۰۴b0;

import p۰۰۱a0.u;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f۷۷۴۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۷۴۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f۷۷۴۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f۷۷۴۶d;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(c cVar, c cVar2, int i3) {
        long j3 = cVar.f۷۷۱۷b;
        long j4 = b.f۷۷۱۱a;
        c cVarA = b.a(j3, j4) ? j.a(cVar) : cVar;
        c cVarA2 = b.a(cVar2.f۷۷۱۷b, j4) ? j.a(cVar2) : cVar2;
        float[] fArr = null;
        if (i3 == 3) {
            boolean zA = b.a(cVar.f۷۷۱۷b, j4);
            boolean zA2 = b.a(cVar2.f۷۷۱۷b, j4);
            if ((!zA || !zA2) && (zA || zA2)) {
                cVar = zA ? cVar : cVar2;
                float[] fArrA = j.f۷۷۵۲e;
                s sVar = ((q) cVar).f۷۷۶۷d;
                float[] fArrA2 = zA ? sVar.a() : fArrA;
                fArrA = zA2 ? sVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(cVar2, cVarA, cVarA2, fArr);
    }

    public long a(long j3) {
        float fH = u.h(j3);
        float fG = u.g(j3);
        float fE = u.e(j3);
        float fD = u.d(j3);
        c cVar = this.f۷۷۴۴b;
        long jD = cVar.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = cVar.e(fH, fG, fE);
        float[] fArr = this.f۷۷۴۶d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f3 = fIntBitsToFloat;
        float f4 = fIntBitsToFloat2;
        return this.f۷۷۴۵c.f(f3, f4, fE2, fD, this.f۷۷۴۳a);
    }

    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f۷۷۴۳a = cVar;
        this.f۷۷۴۴b = cVar2;
        this.f۷۷۴۵c = cVar3;
        this.f۷۷۴۶d = fArr;
    }
}
