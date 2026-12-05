package C0;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f۶۷۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۶۷۱b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۶۷۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public D0.f f۶۷۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Layout f۶۷۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۶۷۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۶۷۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۶۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f۶۷۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f۶۸۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f۶۸۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint.FontMetricsInt f۶۸۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f۶۸۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final E0.h[] f۶۸۴o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public B0.p f۶۸۶q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۶۷۲c = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f۶۸۵p = new Rect();

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e2  */
    public G(CharSequence charSequence, float f3, TextPaint textPaint, int i3, TextUtils.TruncateAt truncateAt, int i4, boolean z3, int i5, int i6, int i7, int i8, int i9, int i10, t tVar) {
        Layout.Alignment alignment;
        boolean z4;
        w wVar;
        Layout layoutA;
        long j3;
        E0.h[] hVarArr;
        int i11;
        Paint.FontMetricsInt fontMetricsInt;
        boolean zA;
        BoringLayout boringLayoutA;
        this.f۶۷۰a = textPaint;
        this.f۶۷۱b = z3;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = H.a(i4);
        Layout.Alignment alignment2 = E.f۶۶۷a;
        if (i3 == 0) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i3 == 1) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i3 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i3 == 3) {
            alignment = E.f۶۶۷a;
        } else if (i3 != 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = E.f۶۶۸b;
        }
        Layout.Alignment alignment3 = alignment;
        boolean z5 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, E0.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = tVar.a();
            double d3 = f3;
            int iCeil = (int) Math.ceil(d3);
            w wVar2 = B.f۶۴۵a;
            if (metricsA == null || tVar.b() > f3 || z5) {
                z4 = true;
                this.f۶۸۱l = false;
                wVar = wVar2;
                layoutA = wVar.a(new D(charSequence, 0, charSequence.length(), textPaint, iCeil, textDirectionHeuristicA, alignment3, i5, truncateAt, (int) Math.ceil(d3), 1.0f, 0.0f, i10, z3, true, i6, i7, i8, i9, null, null));
            } else {
                this.f۶۸۱l = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width".toString());
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width".toString());
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    z4 = true;
                    boringLayoutA = AbstractC۰۰۴۹e.a(charSequence, textPaint, iCeil, alignment3, 1.0f, 0.0f, metricsA, z3, true, truncateAt, iCeil);
                } else {
                    z4 = true;
                    boringLayoutA = AbstractC۰۰۵۰f.a(charSequence, textPaint, iCeil, alignment3, 1.0f, 0.0f, metricsA, z3, truncateAt, iCeil);
                }
                layoutA = boringLayoutA;
                wVar = wVar2;
            }
            this.f۶۷۵f = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i5);
            this.f۶۷۶g = iMin;
            int i12 = iMin - 1;
            this.f۶۷۳d = iMin >= i5 && (layoutA.getEllipsisCount(i12) > 0 || layoutA.getLineEnd(i12) != charSequence.length());
            long j4 = H.f۶۸۸b;
            if (z3) {
                j3 = j4;
            } else {
                if (this.f۶۸۱l) {
                    zA = Build.VERSION.SDK_INT >= 33 ? AbstractC۰۰۴۹e.c((BoringLayout) layoutA) : false;
                } else {
                    StaticLayout staticLayout = (StaticLayout) layoutA;
                    int i13 = Build.VERSION.SDK_INT;
                    zA = i13 >= 33 ? A.a(staticLayout) : i13 >= 28 ? z4 : false;
                }
                if (zA) {
                    j3 = j4;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    Rect rectA = B.a(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    int i14 = rectA.top;
                    int topPadding = i14 < lineAscent ? lineAscent - i14 : layoutA.getTopPadding();
                    rectA = iMin != 1 ? B.a(paint, text, layoutA.getLineStart(i12), layoutA.getLineEnd(i12)) : rectA;
                    int lineDescent = layoutA.getLineDescent(i12);
                    int i15 = rectA.bottom;
                    int bottomPadding = i15 > lineDescent ? i15 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding == 0 && bottomPadding == 0) {
                        j3 = j4;
                    } else {
                        j3 = (((long) bottomPadding) & 4294967295L) | (((long) topPadding) << 32);
                    }
                }
            }
            if (layoutA.getText() instanceof Spanned) {
                CharSequence text2 = layoutA.getText();
                p۰۴۵m2.j.d(text2, "null cannot be cast to non-null type android.text.Spanned");
                if (B.e((Spanned) text2, E0.h.class) || layoutA.getText().length() <= 0) {
                    CharSequence text3 = layoutA.getText();
                    p۰۴۵m2.j.d(text3, "null cannot be cast to non-null type android.text.Spanned");
                    hVarArr = (E0.h[]) ((Spanned) text3).getSpans(0, layoutA.getText().length(), E0.h.class);
                } else {
                    hVarArr = null;
                }
            } else {
                hVarArr = null;
            }
            this.f۶۸۴o = hVarArr;
            if (hVarArr != null) {
                int iMax = 0;
                int iMax2 = 0;
                for (E0.h hVar : hVarArr) {
                    int i16 = hVar.f۱۸۲۶k;
                    iMax = i16 < 0 ? Math.max(iMax, Math.abs(i16)) : iMax;
                    int i17 = hVar.f۱۸۲۷l;
                    if (i17 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i17));
                    }
                }
                j4 = (iMax == 0 && iMax2 == 0) ? H.f۶۸۸b : (((long) iMax) << 32) | (((long) iMax2) & 4294967295L);
            }
            this.f۶۷۷h = Math.max((int) (j3 >> 32), (int) (j4 >> 32));
            this.f۶۷۸i = Math.max((int) (j3 & 4294967295L), (int) (j4 & 4294967295L));
            TextPaint textPaint2 = this.f۶۷۰a;
            E0.h[] hVarArr2 = this.f۶۸۴o;
            int i18 = this.f۶۷۶g - 1;
            Layout layout = this.f۶۷۵f;
            if (layout.getLineStart(i18) != layout.getLineEnd(i18) || hVarArr2 == null || hVarArr2.length == 0) {
                i11 = 0;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (hVarArr2.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                E0.h hVar2 = hVarArr2[0];
                spannableString.setSpan(new E0.h(hVar2.f۱۸۱۶a, spannableString.length(), (i18 == 0 || !hVar2.f۱۸۲۰e) ? hVar2.f۱۸۲۰e : false, hVar2.f۱۸۲۰e, hVar2.f۱۸۲۱f), 0, spannableString.length(), 33);
                i11 = 0;
                StaticLayout staticLayoutA = wVar.a(new D(spannableString, 0, spannableString.length(), textPaint2, Integer.MAX_VALUE, textDirectionHeuristicA, r.f۷۰۳a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 1.0f, 0.0f, 0, this.f۶۷۱b, this.f۶۷۲c, 0, 0, 0, 0, null, null));
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(0);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(0);
                fontMetricsInt.top = staticLayoutA.getLineTop(0);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(0);
            }
            this.f۶۸۳n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i12) - g(i12))) : i11;
            this.f۶۸۲m = fontMetricsInt;
            Layout layout2 = this.f۶۷۵f;
            this.f۶۷۹j = p۰۰۰a.a.X(layout2, i12, layout2.getPaint());
            Layout layout3 = this.f۶۷۵f;
            this.f۶۸۰k = p۰۰۰a.a.Y(layout3, i12, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z3 = this.f۶۷۳d;
        Layout layout = this.f۶۷۵f;
        return (z3 ? layout.getLineBottom(this.f۶۷۶g - 1) : layout.getHeight()) + this.f۶۷۷h + this.f۶۷۸i + this.f۶۸۳n;
    }

    public final float b(int i3) {
        if (i3 == this.f۶۷۶g - 1) {
            return this.f۶۷۹j + this.f۶۸۰k;
        }
        return 0.0f;
    }

    public final B0.p c() {
        B0.p pVar = this.f۶۸۶q;
        if (pVar != null) {
            p۰۴۵m2.j.c(pVar);
            return pVar;
        }
        B0.p pVar2 = new B0.p(this.f۶۷۵f);
        this.f۶۸۶q = pVar2;
        return pVar2;
    }

    public final float d(int i3) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f۶۷۷h + ((i3 != this.f۶۷۶g + (-1) || (fontMetricsInt = this.f۶۸۲m) == null) ? this.f۶۷۵f.getLineBaseline(i3) : g(i3) - fontMetricsInt.ascent);
    }

    public final float e(int i3) {
        Paint.FontMetricsInt fontMetricsInt;
        int i4 = this.f۶۷۶g;
        int i5 = i4 - 1;
        Layout layout = this.f۶۷۵f;
        if (i3 != i5 || (fontMetricsInt = this.f۶۸۲m) == null) {
            return this.f۶۷۷h + layout.getLineBottom(i3) + (i3 == i4 + (-1) ? this.f۶۷۸i : 0);
        }
        return layout.getLineBottom(i3 - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i3) {
        Layout layout = this.f۶۷۵f;
        return layout.getEllipsisStart(i3) == 0 ? layout.getLineEnd(i3) : layout.getText().length();
    }

    public final float g(int i3) {
        return this.f۶۷۵f.getLineTop(i3) + (i3 == 0 ? 0 : this.f۶۷۷h);
    }

    public final float h(int i3, boolean z3) {
        return b(this.f۶۷۵f.getLineForOffset(i3)) + c().f(i3, true, z3);
    }

    public final float i(int i3, boolean z3) {
        return b(this.f۶۷۵f.getLineForOffset(i3)) + c().f(i3, false, z3);
    }

    public final D0.f j() {
        D0.f fVar = this.f۶۷۴e;
        if (fVar != null) {
            return fVar;
        }
        Layout layout = this.f۶۷۵f;
        D0.f fVar2 = new D0.f(layout.getText(), layout.getText().length(), this.f۶۷۰a.getTextLocale());
        this.f۶۷۴e = fVar2;
        return fVar2;
    }
}
