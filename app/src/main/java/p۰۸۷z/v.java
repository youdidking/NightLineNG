package p۰۸۷z;

import B0.G;
import B0.I;
import H0.A;
import H0.t;
import M0.h;
import X.k;
import Z.d;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import p۰۰۱a0.E;
import p۰۰۱a0.K;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۹u0.a;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f۱۲۳۱۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f۱۲۳۱۵b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۱۲۳۱۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۱۲۳۱۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۲۳۱۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۱۲۳۲۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۱۲۳۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۱۲۳۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public A f۱۲۳۲۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public G f۱۲۳۲۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t f۱۲۳۲۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f۱۲۳۲۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f۱۲۳۲۷n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۱۲۳۱۶c = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f۱۲۳۲۸o = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float[] f۱۲۳۲۹p = E.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Matrix f۱۲۳۳۰q = new Matrix();

    public v(C۰۹۱۱c r3, s sVar) {
        this.f۱۲۳۱۴a = r3;
        this.f۱۲۳۱۵b = sVar;
    }

    public final void a() {
        h hVar;
        s sVar = this.f۱۲۳۱۵b;
        if (sVar.A().isActive((View) sVar.f۱۲۳۰۵i)) {
            float[] fArr = this.f۱۲۳۲۹p;
            E.d(fArr);
            this.f۱۲۳۱۴a.i(new E(fArr));
            d dVar = this.f۱۲۳۲۷n;
            j.c(dVar);
            float f3 = -dVar.f۶۷۹۶a;
            d dVar2 = this.f۱۲۳۲۷n;
            j.c(dVar2);
            E.h(fArr, f3, -dVar2.f۶۷۹۷b, 0.0f);
            Matrix matrix = this.f۱۲۳۳۰q;
            K.w(matrix, fArr);
            A a3 = this.f۱۲۳۲۳j;
            j.c(a3);
            t tVar = this.f۱۲۳۲۵l;
            j.c(tVar);
            G g3 = this.f۱۲۳۲۴k;
            j.c(g3);
            d dVar3 = this.f۱۲۳۲۶m;
            j.c(dVar3);
            d dVar4 = this.f۱۲۳۲۷n;
            j.c(dVar4);
            boolean z3 = this.f۱۲۳۱۹f;
            boolean z4 = this.f۱۲۳۲۰g;
            boolean z5 = this.f۱۲۳۲۱h;
            boolean z6 = this.f۱۲۳۲۲i;
            CursorAnchorInfo.Builder builder = this.f۱۲۳۲۸o;
            builder.reset();
            builder.setMatrix(matrix);
            long j3 = a3.f۲۹۲۰b;
            int iE = I.e(j3);
            builder.setSelectionRange(iE, I.d(j3));
            h hVar2 = h.f۴۴۹۰i;
            if (!z3 || iE < 0) {
                hVar = hVar2;
            } else {
                int iC = tVar.c(iE);
                d dVarC = g3.c(iC);
                float fR = k.r(dVarC.f۶۷۹۶a, 0.0f, (int) (g3.f۴۲۸c >> 32));
                boolean zC = a.c(dVar3, fR, dVarC.f۶۷۹۷b);
                boolean zC2 = a.c(dVar3, fR, dVarC.f۶۷۹۹d);
                boolean z7 = g3.a(iC) == hVar2;
                int i3 = (zC || zC2) ? 1 : 0;
                if (!zC || !zC2) {
                    i3 |= 2;
                }
                int i4 = z7 ? i3 | 4 : i3;
                float f4 = dVarC.f۶۷۹۷b;
                float f5 = dVarC.f۶۷۹۹d;
                hVar = hVar2;
                builder.setInsertionMarkerLocation(fR, f4, f5, f5, i4);
            }
            if (z4) {
                I i5 = a3.f۲۹۲۱c;
                int iE2 = i5 != null ? I.e(i5.f۴۳۸a) : -1;
                int iD = i5 != null ? I.d(i5.f۴۳۸a) : -1;
                if (iE2 >= 0 && iE2 < iD) {
                    builder.setComposingText(iE2, a3.f۲۹۱۹a.f۴۶۳a.subSequence(iE2, iD));
                    int iC2 = tVar.c(iE2);
                    int iC3 = tVar.c(iD);
                    float[] fArr2 = new float[(iC3 - iC2) * 4];
                    g3.f۴۲۷b.a(p۰۳۶k0.c.u(iC2, iC3), fArr2);
                    while (iE2 < iD) {
                        int iC4 = tVar.c(iE2);
                        int i6 = (iC4 - iC2) * 4;
                        float f6 = fArr2[i6];
                        float f7 = fArr2[i6 + 1];
                        int i7 = iC2;
                        float f8 = fArr2[i6 + 2];
                        float f9 = fArr2[i6 + 3];
                        int i8 = iD;
                        int i9 = (dVar3.f۶۷۹۸c <= f6 || f8 <= dVar3.f۶۷۹۶a || dVar3.f۶۷۹۹d <= f7 || f9 <= dVar3.f۶۷۹۷b) ? 0 : 1;
                        if (!a.c(dVar3, f6, f7) || !a.c(dVar3, f8, f9)) {
                            i9 |= 2;
                        }
                        if (g3.a(iC4) == hVar) {
                            i9 |= 4;
                        }
                        builder.addCharacterBounds(iE2, f6, f7, f8, f9, i9);
                        iE2++;
                        iC2 = i7;
                        iD = i8;
                    }
                }
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33 && z5) {
                i.a(builder, dVar4);
            }
            if (i10 >= 34 && z6) {
                j.a(builder, g3, dVar3);
            }
            sVar.A().updateCursorAnchorInfo((View) sVar.f۱۲۳۰۵i, builder.build());
            this.f۱۲۳۱۸e = false;
        }
    }
}
