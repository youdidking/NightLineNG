package H0;

import G0.C۰۱۷۲l;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import p۰۰۱a0.K;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۶۵t0.M;

/* JADX INFO: renamed from: H0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۳۰e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۴۳m0.v f۲۹۶۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۷۲l f۲۹۶۱b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۲۹۶۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۲۹۶۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۲۹۶۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۲۹۶۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۲۹۶۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۲۹۶۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public A f۲۹۶۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B0.G f۲۹۷۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t f۲۹۷۱l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Z.d f۲۹۷۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Z.d f۲۹۷۴o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۲۹۶۲c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p۰۴۱l2.c f۲۹۷۲m = C۰۲۲۹d.f۲۹۵۴k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f۲۹۷۵p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f۲۹۷۶q = p۰۰۱a0.E.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Matrix f۲۹۷۷r = new Matrix();

    public C۰۲۳۰e(p۰۴۳m0.v vVar, C۰۱۷۲l r3) {
        this.f۲۹۶۰a = vVar;
        this.f۲۹۶۱b = r3;
    }

    public final void a() {
        M0.h hVar;
        C۰۱۷۲l r3 = this.f۲۹۶۱b;
        if (((InputMethodManager) ((Y1.d) r3.f۲۴۴۲c).getValue()).isActive((View) r3.f۲۴۴۱b)) {
            p۰۴۱l2.c cVar = this.f۲۹۷۲m;
            float[] fArr = this.f۲۹۷۶q;
            cVar.i(new p۰۰۱a0.E(fArr));
            C۰۸۴۵t r4 = (C۰۸۴۵t) this.f۲۹۶۰a;
            r4.C();
            p۰۰۱a0.E.g(fArr, r4.f۱۱۳۵۸S);
            float fD = Z.c.d(r4.f۱۱۳۶۲W);
            float fE = Z.c.e(r4.f۱۱۳۶۲W);
            float[] fArr2 = r4.f۱۱۳۵۷R;
            p۰۰۱a0.E.d(fArr2);
            p۰۰۱a0.E.h(fArr2, fD, fE, 0.0f);
            M.y(fArr, fArr2);
            Matrix matrix = this.f۲۹۷۷r;
            K.w(matrix, fArr);
            A a3 = this.f۲۹۶۹j;
            p۰۴۵m2.j.c(a3);
            t tVar = this.f۲۹۷۱l;
            p۰۴۵m2.j.c(tVar);
            B0.G g3 = this.f۲۹۷۰k;
            p۰۴۵m2.j.c(g3);
            Z.d dVar = this.f۲۹۷۳n;
            p۰۴۵m2.j.c(dVar);
            Z.d dVar2 = this.f۲۹۷۴o;
            p۰۴۵m2.j.c(dVar2);
            boolean z3 = this.f۲۹۶۵f;
            boolean z4 = this.f۲۹۶۶g;
            boolean z5 = this.f۲۹۶۷h;
            boolean z6 = this.f۲۹۶۸i;
            CursorAnchorInfo.Builder builder = this.f۲۹۷۵p;
            builder.reset();
            builder.setMatrix(matrix);
            long j3 = a3.f۲۹۲۰b;
            int iE = B0.I.e(j3);
            builder.setSelectionRange(iE, B0.I.d(j3));
            M0.h hVar2 = M0.h.f۴۴۹۰i;
            if (!z3 || iE < 0) {
                hVar = hVar2;
            } else {
                int iC = tVar.c(iE);
                Z.d dVarC = g3.c(iC);
                float fR = X.k.r(dVarC.f۶۷۹۶a, 0.0f, (int) (g3.f۴۲۸c >> 32));
                boolean zJ = p۰۵۳o2.a.J(dVar, fR, dVarC.f۶۷۹۷b);
                boolean zJ2 = p۰۵۳o2.a.J(dVar, fR, dVarC.f۶۷۹۹d);
                boolean z7 = g3.a(iC) == hVar2;
                int i3 = (zJ || zJ2) ? 1 : 0;
                if (!zJ || !zJ2) {
                    i3 |= 2;
                }
                int i4 = z7 ? i3 | 4 : i3;
                float f3 = dVarC.f۶۷۹۷b;
                float f4 = dVarC.f۶۷۹۹d;
                hVar = hVar2;
                builder.setInsertionMarkerLocation(fR, f3, f4, f4, i4);
            }
            if (z4) {
                B0.I i5 = a3.f۲۹۲۱c;
                int iE2 = i5 != null ? B0.I.e(i5.f۴۳۸a) : -1;
                int iD = i5 != null ? B0.I.d(i5.f۴۳۸a) : -1;
                if (iE2 >= 0 && iE2 < iD) {
                    builder.setComposingText(iE2, a3.f۲۹۱۹a.f۴۶۳a.subSequence(iE2, iD));
                    int iC2 = tVar.c(iE2);
                    int iC3 = tVar.c(iD);
                    float[] fArr3 = new float[(iC3 - iC2) * 4];
                    g3.f۴۲۷b.a(p۰۳۶k0.c.u(iC2, iC3), fArr3);
                    while (iE2 < iD) {
                        int iC4 = tVar.c(iE2);
                        int i6 = (iC4 - iC2) * 4;
                        float f5 = fArr3[i6];
                        float f6 = fArr3[i6 + 1];
                        int i7 = iD;
                        float f7 = fArr3[i6 + 2];
                        float f8 = fArr3[i6 + 3];
                        int i8 = iC2;
                        int i9 = (dVar.f۶۷۹۸c <= f5 || f7 <= dVar.f۶۷۹۶a || dVar.f۶۷۹۹d <= f6 || f8 <= dVar.f۶۷۹۷b) ? 0 : 1;
                        if (!p۰۵۳o2.a.J(dVar, f5, f6) || !p۰۵۳o2.a.J(dVar, f7, f8)) {
                            i9 |= 2;
                        }
                        if (g3.a(iC4) == hVar) {
                            i9 |= 4;
                        }
                        builder.addCharacterBounds(iE2, f5, f6, f7, f8, i9);
                        iE2++;
                        iD = i7;
                        iC2 = i8;
                        fArr3 = fArr3;
                    }
                }
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33 && z5) {
                AbstractC۰۲۲۷b.a(builder, dVar2);
            }
            if (i10 >= 34 && z6) {
                AbstractC۰۲۲۸c.a(builder, g3, dVar);
            }
            ((InputMethodManager) ((Y1.d) r3.f۲۴۴۲c).getValue()).updateCursorAnchorInfo((View) r3.f۲۴۴۱b, builder.build());
            this.f۲۹۶۴e = false;
        }
    }
}
