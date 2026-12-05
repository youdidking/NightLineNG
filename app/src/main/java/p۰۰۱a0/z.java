package p۰۰۱a0;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import p۰۰۴b0.c;
import p۰۰۴b0.d;
import p۰۰۴b0.i;
import p۰۰۴b0.p;
import p۰۰۴b0.q;
import p۰۰۴b0.r;
import p۰۰۴b0.s;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    /* JADX WARN: Type inference failed for: r6v0, types: [a0.x] */
    /* JADX WARN: Type inference failed for: r7v0, types: [a0.x] */
    public static final ColorSpace a(c cVar) {
        ColorSpace.Rgb.TransferParameters transferParametersE;
        ColorSpace.Rgb rgbF;
        ColorSpace.Named named;
        if (j.a(cVar, d.f۷۷۲۱c)) {
            named = ColorSpace.Named.SRGB;
        } else if (j.a(cVar, d.f۷۷۳۳o)) {
            named = ColorSpace.Named.ACES;
        } else if (j.a(cVar, d.f۷۷۳۴p)) {
            named = ColorSpace.Named.ACESCG;
        } else if (j.a(cVar, d.f۷۷۳۱m)) {
            named = ColorSpace.Named.ADOBE_RGB;
        } else if (j.a(cVar, d.f۷۷۲۶h)) {
            named = ColorSpace.Named.BT2020;
        } else if (j.a(cVar, d.f۷۷۲۵g)) {
            named = ColorSpace.Named.BT709;
        } else if (j.a(cVar, d.f۷۷۳۶r)) {
            named = ColorSpace.Named.CIE_LAB;
        } else if (j.a(cVar, d.f۷۷۳۵q)) {
            named = ColorSpace.Named.CIE_XYZ;
        } else if (j.a(cVar, d.f۷۷۲۷i)) {
            named = ColorSpace.Named.DCI_P3;
        } else if (j.a(cVar, d.f۷۷۲۸j)) {
            named = ColorSpace.Named.DISPLAY_P3;
        } else if (j.a(cVar, d.f۷۷۲۳e)) {
            named = ColorSpace.Named.EXTENDED_SRGB;
        } else if (j.a(cVar, d.f۷۷۲۴f)) {
            named = ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        } else if (j.a(cVar, d.f۷۷۲۲d)) {
            named = ColorSpace.Named.LINEAR_SRGB;
        } else if (j.a(cVar, d.f۷۷۲۹k)) {
            named = ColorSpace.Named.NTSC_1953;
        } else if (j.a(cVar, d.f۷۷۳۲n)) {
            named = ColorSpace.Named.PRO_PHOTO_RGB;
        } else if (j.a(cVar, d.f۷۷۳۰l)) {
            named = ColorSpace.Named.SMPTE_C;
        } else {
            if (cVar instanceof q) {
                q qVar = (q) cVar;
                float[] fArrA = qVar.f۷۷۶۷d.a();
                r rVar = qVar.f۷۷۷۰g;
                if (rVar != null) {
                    w.l();
                    transferParametersE = w.e(rVar.f۷۷۸۲b, rVar.f۷۷۸۳c, rVar.f۷۷۸۴d, rVar.f۷۷۸۵e, rVar.f۷۷۸۶f, rVar.f۷۷۸۷g, rVar.f۷۷۸۱a);
                } else {
                    transferParametersE = null;
                }
                w.t();
                if (transferParametersE != null) {
                    rgbF = w.g(cVar.f۷۷۱۶a, qVar.f۷۷۷۱h, fArrA, transferParametersE);
                } else {
                    String str = cVar.f۷۷۱۶a;
                    final p pVar = qVar.f۷۷۷۵l;
                    final int i3 = 0;
                    ?? r6 = new DoubleUnaryOperator(pVar, i3) { // from class: a0.x

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f۶۹۸۵a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ p۰۴۱l2.c f۶۹۸۶b;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.f۶۹۸۵a = i3;
                            this.f۶۹۸۶b = (p۰۴۱l2.c) pVar;
                        }

                        @Override // java.util.function.DoubleUnaryOperator
                        public final double applyAsDouble(double d3) {
                            switch (this.f۶۹۸۵a) {
                                case 0:
                                    return ((Number) this.f۶۹۸۶b.i(Double.valueOf(d3))).doubleValue();
                                default:
                                    return ((Number) this.f۶۹۸۶b.i(Double.valueOf(d3))).doubleValue();
                            }
                        }
                    };
                    final p pVar2 = qVar.f۷۷۷۸o;
                    final int i4 = 1;
                    q qVar2 = (q) cVar;
                    rgbF = w.f(str, qVar.f۷۷۷۱h, fArrA, r6, new DoubleUnaryOperator(pVar2, i4) { // from class: a0.x

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f۶۹۸۵a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ p۰۴۱l2.c f۶۹۸۶b;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.f۶۹۸۵a = i4;
                            this.f۶۹۸۶b = (p۰۴۱l2.c) pVar2;
                        }

                        @Override // java.util.function.DoubleUnaryOperator
                        public final double applyAsDouble(double d3) {
                            switch (this.f۶۹۸۵a) {
                                case 0:
                                    return ((Number) this.f۶۹۸۶b.i(Double.valueOf(d3))).doubleValue();
                                default:
                                    return ((Number) this.f۶۹۸۶b.i(Double.valueOf(d3))).doubleValue();
                            }
                        }
                    }, qVar2.f۷۷۶۸e, qVar2.f۷۷۶۹f);
                }
                return U.d.j(rgbF);
            }
            named = ColorSpace.Named.SRGB;
        }
        return ColorSpace.get(named);
    }

    public static final c b(final ColorSpace colorSpace) {
        s sVar;
        int id = colorSpace.getId();
        if (id != ColorSpace.Named.SRGB.ordinal()) {
            if (id == ColorSpace.Named.ACES.ordinal()) {
                return d.f۷۷۳۳o;
            }
            if (id == ColorSpace.Named.ACESCG.ordinal()) {
                return d.f۷۷۳۴p;
            }
            if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
                return d.f۷۷۳۱m;
            }
            if (id == ColorSpace.Named.BT2020.ordinal()) {
                return d.f۷۷۲۶h;
            }
            if (id == ColorSpace.Named.BT709.ordinal()) {
                return d.f۷۷۲۵g;
            }
            if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
                return d.f۷۷۳۶r;
            }
            if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
                return d.f۷۷۳۵q;
            }
            if (id == ColorSpace.Named.DCI_P3.ordinal()) {
                return d.f۷۷۲۷i;
            }
            if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
                return d.f۷۷۲۸j;
            }
            if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
                return d.f۷۷۲۳e;
            }
            if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
                return d.f۷۷۲۴f;
            }
            if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
                return d.f۷۷۲۲d;
            }
            if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
                return d.f۷۷۲۹k;
            }
            if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
                return d.f۷۷۳۲n;
            }
            if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
                return d.f۷۷۳۰l;
            }
            if (U.d.s(colorSpace)) {
                ColorSpace.Rgb.TransferParameters transferParameters = U.d.h(colorSpace).getTransferParameters();
                if (U.d.h(colorSpace).getWhitePoint().length == 3) {
                    float f3 = U.d.h(colorSpace).getWhitePoint()[0];
                    float f4 = U.d.h(colorSpace).getWhitePoint()[1];
                    float f5 = f3 + f4 + U.d.h(colorSpace).getWhitePoint()[2];
                    sVar = new s(f3 / f5, f4 / f5);
                } else {
                    sVar = new s(U.d.h(colorSpace).getWhitePoint()[0], U.d.h(colorSpace).getWhitePoint()[1]);
                }
                s sVar2 = sVar;
                r rVar = transferParameters != null ? new r(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
                String name = U.d.h(colorSpace).getName();
                float[] primaries = U.d.h(colorSpace).getPrimaries();
                float[] transform = U.d.h(colorSpace).getTransform();
                final int i3 = 0;
                i iVar = new i() { // from class: a0.y
                    @Override // p۰۰۴b0.i
                    public final double d(double d3) {
                        switch (i3) {
                            case 0:
                                return U.d.h(colorSpace).getOetf().applyAsDouble(d3);
                            default:
                                return U.d.h(colorSpace).getEotf().applyAsDouble(d3);
                        }
                    }
                };
                final int i4 = 1;
                return new q(name, primaries, sVar2, transform, iVar, new i() { // from class: a0.y
                    @Override // p۰۰۴b0.i
                    public final double d(double d3) {
                        switch (i4) {
                            case 0:
                                return U.d.h(colorSpace).getOetf().applyAsDouble(d3);
                            default:
                                return U.d.h(colorSpace).getEotf().applyAsDouble(d3);
                        }
                    }
                }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), rVar, U.d.h(colorSpace).getId());
            }
        }
        return d.f۷۷۲۱c;
    }
}
