package C0;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.text.Bidi;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f۶۴۵a = new w();

    public static final Rect a(TextPaint textPaint, CharSequence charSequence, int i3, int i4) {
        int i5 = i3;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i5 - 1, i4, MetricAffectingSpan.class) != i4) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i5 < i4) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i5, i4, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i5, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        v.a(textPaint2, charSequence, i5, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i5, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i5 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            v.a(textPaint, charSequence, i5, i4, rect3);
        } else {
            textPaint.getTextBounds(charSequence.toString(), i5, i4, rect3);
        }
        return rect3;
    }

    public static final float b(int i3, int i4, float[] fArr) {
        return fArr[((i3 - i4) * 2) + 1];
    }

    public static final int c(Layout layout, int i3, boolean z3) {
        if (i3 <= 0) {
            return 0;
        }
        if (i3 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i3);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i3 && lineEnd != i3) {
            return lineForOffset;
        }
        if (lineStart == i3) {
            return z3 ? lineForOffset - 1 : lineForOffset;
        }
        return z3 ? lineForOffset : lineForOffset + 1;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0262 A[EDGE_INSN: B:143:0x0262->B:170:0x02bc BREAK  A[LOOP:5: B:153:0x027e->B:204:0x027e]] */
    public static final int d(G g3, Layout layout, B0.p pVar, int i3, RectF rectF, D0.e eVar, A2.y yVar, boolean z3) {
        s[] sVarArr;
        int i4;
        s[] sVarArr2;
        int i5;
        int i6;
        int iJ;
        int i7;
        int i8;
        Bidi bidiCreateLineBidi;
        boolean z4;
        float fA;
        float fA2;
        int lineTop = layout.getLineTop(i3);
        int lineBottom = layout.getLineBottom(i3);
        int lineStart = layout.getLineStart(i3);
        int lineEnd = layout.getLineEnd(i3);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i9 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i9];
        Layout layout2 = g3.f۶۷۵f;
        int lineStart2 = layout2.getLineStart(i3);
        int iF = g3.f(i3);
        if (i9 < (iF - lineStart2) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2".toString());
        }
        q qVar = new q(g3);
        boolean z5 = false;
        boolean z6 = layout2.getParagraphDirection(i3) == 1;
        int i10 = 0;
        while (lineStart2 < iF) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z6 && !zIsRtlCharAt) {
                fA = qVar.a(lineStart2, z5, z5, true);
                fA2 = qVar.a(lineStart2 + 1, true, true, true);
                z4 = z6;
            } else if (z6 && zIsRtlCharAt) {
                z4 = z6;
                fA2 = qVar.a(lineStart2, false, false, false);
                fA = qVar.a(lineStart2 + 1, true, true, false);
            } else {
                z4 = z6;
                if (zIsRtlCharAt) {
                    float fA3 = qVar.a(lineStart2, false, false, true);
                    fA = qVar.a(lineStart2 + 1, true, true, true);
                    fA2 = fA3;
                } else {
                    fA = qVar.a(lineStart2, false, false, false);
                    fA2 = qVar.a(lineStart2 + 1, true, true, false);
                }
            }
            fArr[i10] = fA;
            fArr[i10 + 1] = fA2;
            i10 += 2;
            lineStart2++;
            z6 = z4;
            z5 = false;
        }
        Layout layout3 = (Layout) pVar.f۴۹۸c;
        int lineStart3 = layout3.getLineStart(i3);
        int lineEnd2 = layout3.getLineEnd(i3);
        int iG = pVar.g(lineStart3, false);
        int iH = pVar.h(iG);
        int i11 = lineStart3 - iH;
        int i12 = lineEnd2 - iH;
        Bidi bidiD = pVar.d(iG);
        if (bidiD == null || (bidiCreateLineBidi = bidiD.createLineBidi(i11, i12)) == null) {
            sVarArr = new s[]{new s(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            sVarArr = new s[runCount];
            int i13 = 0;
            while (i13 < runCount) {
                int i14 = runCount;
                sVarArr[i13] = new s(bidiCreateLineBidi.getRunStart(i13) + lineStart3, bidiCreateLineBidi.getRunLimit(i13) + lineStart3, bidiCreateLineBidi.getRunLevel(i13) % 2 == 1);
                i13++;
                runCount = i14;
            }
        }
        p۰۶۰r2.b dVar = z3 ? new p۰۶۰r2.d(0, sVarArr.length - 1, 1) : new p۰۶۰r2.b(sVarArr.length - 1, 0, -1);
        int i15 = dVar.f۱۰۳۰۱h;
        int i16 = dVar.f۱۰۳۰۲i;
        int i17 = dVar.f۱۰۳۰۳j;
        if ((i17 <= 0 || i15 > i16) && (i17 >= 0 || i16 > i15)) {
            return -1;
        }
        while (true) {
            s sVar = sVarArr[i15];
            boolean z7 = sVar.f۷۰۶c;
            int iM = sVar.f۷۰۴a;
            int iN = sVar.f۷۰۵b;
            float f3 = z7 ? fArr[((iN - 1) - lineStart) * 2] : fArr[(iM - lineStart) * 2];
            float fB = z7 ? b(iM, lineStart, fArr) : b(iN - 1, lineStart, fArr);
            boolean z8 = sVar.f۷۰۶c;
            if (z3) {
                float f4 = rectF.left;
                if (fB >= f4) {
                    sVarArr2 = sVarArr;
                    float f5 = rectF.right;
                    if (f3 <= f5) {
                        if ((z8 || f4 > f3) && (!z8 || f5 < fB)) {
                            int i18 = iM;
                            i7 = iN;
                            while (true) {
                                i4 = i17;
                                if (i7 - i18 <= 1) {
                                    break;
                                }
                                int i19 = (i7 + i18) / 2;
                                float f6 = fArr[(i19 - lineStart) * 2];
                                if ((z8 || f6 <= rectF.left) && (!z8 || f6 >= rectF.right)) {
                                    i18 = i19;
                                } else {
                                    i7 = i19;
                                }
                                i17 = i4;
                            }
                            if (!z8) {
                                i7 = i18;
                            }
                        } else {
                            i4 = i17;
                            i7 = iM;
                        }
                        int iJ2 = eVar.j(i7);
                        if (iJ2 != -1 && (i8 = eVar.i(iJ2)) < iN) {
                            if (i8 >= iM) {
                                iM = i8;
                            }
                            if (iJ2 > iN) {
                                iJ2 = iN;
                            }
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int iJ3 = iJ2;
                            while (true) {
                                rectF2.left = z8 ? fArr[((iJ3 - 1) - lineStart) * 2] : fArr[(iM - lineStart) * 2];
                                rectF2.right = z8 ? b(iM, lineStart, fArr) : b(iJ3 - 1, lineStart, fArr);
                                if (((Boolean) yVar.invoke(rectF2, rectF)).booleanValue()) {
                                    break;
                                }
                                iM = eVar.m(iM);
                                if (iM != -1 && iM < iN) {
                                    iJ3 = eVar.j(iM);
                                    if (iJ3 > iN) {
                                        iJ3 = iN;
                                    }
                                }
                            }
                        }
                    } else {
                        i4 = i17;
                    }
                } else {
                    i4 = i17;
                    sVarArr2 = sVarArr;
                }
                iM = -1;
                break;
            } else {
                i4 = i17;
                sVarArr2 = sVarArr;
                float f7 = rectF.left;
                if (fB < f7) {
                    i5 = -1;
                    break;
                }
                float f8 = rectF.right;
                if (f3 <= f8) {
                    if ((z8 || f8 < fB) && (!z8 || f7 > f3)) {
                        int i20 = iM;
                        int i21 = iN;
                        while (i21 - i20 > 1) {
                            int i22 = (i21 + i20) / 2;
                            float f9 = fArr[(i22 - lineStart) * 2];
                            int i23 = i21;
                            if ((z8 || f9 <= rectF.right) && (!z8 || f9 >= rectF.left)) {
                                i21 = i23;
                                i20 = i22;
                            } else {
                                i21 = i22;
                            }
                        }
                        i6 = z8 ? i21 : i20;
                    } else {
                        i6 = iN - 1;
                    }
                    int i24 = eVar.i(i6 + 1);
                    if (i24 == -1 || (iJ = eVar.j(i24)) <= iM) {
                        i5 = -1;
                        break;
                    }
                    if (i24 < iM) {
                        i24 = iM;
                    }
                    if (iJ <= iN) {
                        iN = iJ;
                    }
                    RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int i25 = i24;
                    while (true) {
                        rectF3.left = z8 ? fArr[((iN - 1) - lineStart) * 2] : fArr[(i25 - lineStart) * 2];
                        if (!z8) {
                            i25 = iN - 1;
                        }
                        rectF3.right = b(i25, lineStart, fArr);
                        if (((Boolean) yVar.invoke(rectF3, rectF)).booleanValue()) {
                            i5 = iN;
                            break;
                        }
                        iN = eVar.n(iN);
                        if (iN == -1 || iN <= iM) {
                            i5 = -1;
                            break;
                        }
                        i25 = eVar.i(iN);
                        if (i25 < iM) {
                            i25 = iM;
                        }
                    }
                } else {
                    i5 = -1;
                    break;
                }
                iM = i5;
            }
            if (iM >= 0) {
                return iM;
            }
            if (i15 == i16) {
                return -1;
            }
            i15 += i4;
            sVarArr = sVarArr2;
            i17 = i4;
        }
    }

    public static final boolean e(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}
