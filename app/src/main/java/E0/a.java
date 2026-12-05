package E0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۰۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۱۸۰۹b;

    public /* synthetic */ a(float f3, int i3) {
        this.f۱۸۰۸a = i3;
        this.f۱۸۰۹b = f3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f۱۸۰۸a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f۱۸۰۹b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f۱۸۰۹b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f۱۸۰۸a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f۱۸۰۹b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f۱۸۰۹b);
                break;
        }
    }
}
