package p۰۰۴b0;

import java.util.Arrays;
import p۰۰۱a0.K;
import p۰۰۱a0.u;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f۷۷۴۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f۷۷۴۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f۷۷۴۲g;

    public f(q qVar, q qVar2, int i3) {
        float[] fArrH;
        super(qVar2, qVar, qVar2, null);
        this.f۷۷۴۰e = qVar;
        this.f۷۷۴۱f = qVar2;
        s sVar = qVar2.f۷۷۶۷d;
        s sVar2 = qVar.f۷۷۶۷d;
        boolean zD = j.d(sVar2, sVar);
        float[] fArrH2 = qVar.f۷۷۷۲i;
        float[] fArrG = qVar2.f۷۷۷۳j;
        if (zD) {
            fArrH = j.h(fArrG, fArrH2);
        } else {
            float[] fArrA = sVar2.a();
            s sVar3 = qVar2.f۷۷۶۷d;
            float[] fArrA2 = sVar3.a();
            s sVar4 = j.f۷۷۴۹b;
            boolean zD2 = j.d(sVar2, sVar4);
            float[] fArr = j.f۷۷۵۲e;
            float[] fArr2 = a.f۷۷۰۹b.f۷۷۱۰a;
            if (!zD2) {
                float[] fArrCopyOf = Arrays.copyOf(fArr, 3);
                j.e(fArrCopyOf, "copyOf(this, size)");
                fArrH2 = j.h(j.c(fArr2, fArrA, fArrCopyOf), fArrH2);
            }
            if (!j.d(sVar3, sVar4)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, 3);
                j.e(fArrCopyOf2, "copyOf(this, size)");
                fArrG = j.g(j.h(j.c(fArr2, fArrA2, fArrCopyOf2), qVar2.f۷۷۷۲i));
            }
            fArrH = j.h(fArrG, i3 == 3 ? j.i(new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]}, fArrH2) : fArrH2);
        }
        this.f۷۷۴۲g = fArrH;
    }

    @Override // p۰۰۴b0.g
    public final long a(long j3) {
        float fH = u.h(j3);
        float fG = u.g(j3);
        float fE = u.e(j3);
        float fD = u.d(j3);
        q qVar = this.f۷۷۴۰e;
        float fD2 = (float) qVar.f۷۷۷۹p.d(fH);
        m mVar = qVar.f۷۷۷۹p;
        float fD3 = (float) mVar.d(fG);
        float fD4 = (float) mVar.d(fE);
        float[] fArr = this.f۷۷۴۲g;
        float f3 = (fArr[6] * fD4) + (fArr[3] * fD3) + (fArr[0] * fD2);
        float f4 = (fArr[7] * fD4) + (fArr[4] * fD3) + (fArr[1] * fD2);
        float f5 = (fArr[8] * fD4) + (fArr[5] * fD3) + (fArr[2] * fD2);
        q qVar2 = this.f۷۷۴۱f;
        float fD5 = (float) qVar2.f۷۷۷۶m.d(f3);
        double d3 = f4;
        m mVar2 = qVar2.f۷۷۷۶m;
        return K.b(fD5, (float) mVar2.d(d3), (float) mVar2.d(f5), fD, qVar2);
    }
}
