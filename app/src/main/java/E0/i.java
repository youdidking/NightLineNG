package E0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public final class i extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint.FontMetricsInt f۱۸۲۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۱۸۲۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۱۸۳۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۱۸۳۱d;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f۱۸۲۸a;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        p۰۴۵m2.j.j("fontMetrics");
        throw null;
    }

    public final int b() {
        if (this.f۱۸۳۱d) {
            return this.f۱۸۳۰c;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
    }

    public final int c() {
        if (this.f۱۸۳۱d) {
            return this.f۱۸۲۹b;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        this.f۱۸۳۱d = true;
        paint.getTextSize();
        this.f۱۸۲۸a = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.".toString());
        }
        this.f۱۸۲۹b = (int) Math.ceil(0.0f);
        this.f۱۸۳۰c = (int) Math.ceil(0.0f);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            if (fontMetricsInt.ascent > (-b())) {
                fontMetricsInt.ascent = -b();
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return c();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f3, int i5, int i6, int i7, Paint paint) {
    }
}
