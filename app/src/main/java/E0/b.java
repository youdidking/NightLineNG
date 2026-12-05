package E0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۱۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۱۸۱۱b;

    public /* synthetic */ b(int i3, Object obj) {
        this.f۱۸۱۰a = i3;
        this.f۱۸۱۱b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f۱۸۱۰a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f۱۸۱۱b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f۱۸۱۱b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f۱۸۱۰a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f۱۸۱۱b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f۱۸۱۱b);
                break;
        }
    }
}
