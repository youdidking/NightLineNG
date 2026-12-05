package p۰۴۰l1;

import H2.e;
import X.d;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;
import p۰۴۴m1.a;

/* JADX INFO: loaded from: classes.dex */
public final class u extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f۸۹۲۰b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextPaint f۸۹۲۳e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f۸۹۱۹a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f۸۹۲۱c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f۸۹۲۲d = 1.0f;

    public u(t tVar) {
        d.n(tVar, "rasterizer cannot be null");
        this.f۸۹۲۰b = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f3, int i5, int i6, int i7, Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i3, i4, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f۸۹۲۳e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f۸۹۲۳e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint2);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint2 instanceof TextPaint) {
                    textPaint = (TextPaint) paint2;
                }
            } else if (paint2 instanceof TextPaint) {
                textPaint = (TextPaint) paint2;
            }
        } else if (paint2 instanceof TextPaint) {
            textPaint = (TextPaint) paint2;
        }
        if (textPaint != null && textPaint.bgColor != 0) {
            int color = textPaint.getColor();
            Paint.Style style = textPaint.getStyle();
            textPaint.setColor(textPaint.bgColor);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(f3, i5, f3 + this.f۸۹۲۱c, i7, textPaint);
            textPaint.setStyle(style);
            textPaint.setColor(color);
        }
        i.a().getClass();
        float f4 = i6;
        if (textPaint != null) {
            paint2 = textPaint;
        }
        t tVar = this.f۸۹۲۰b;
        e eVar = tVar.f۸۹۱۷b;
        Typeface typeface = (Typeface) eVar.f۳۳۳۷l;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) eVar.f۳۳۳۴i, tVar.f۸۹۱۶a * 2, 2, f3, f4, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f۸۹۱۹a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        t tVar = this.f۸۹۲۰b;
        a aVarC = tVar.c();
        int iA = aVarC.a(14);
        this.f۸۹۲۲d = fAbs / (iA != 0 ? ((ByteBuffer) aVarC.f۷۰۰۴k).getShort(iA + aVarC.f۷۰۰۱h) : (short) 0);
        a aVarC2 = tVar.c();
        int iA2 = aVarC2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) aVarC2.f۷۰۰۴k).getShort(iA2 + aVarC2.f۷۰۰۱h);
        }
        a aVarC3 = tVar.c();
        int iA3 = aVarC3.a(12);
        short s3 = (short) ((iA3 != 0 ? ((ByteBuffer) aVarC3.f۷۰۰۴k).getShort(iA3 + aVarC3.f۷۰۰۱h) : (short) 0) * this.f۸۹۲۲d);
        this.f۸۹۲۱c = s3;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s3;
    }
}
