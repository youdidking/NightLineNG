package C0;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f۷۰۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f۷۰۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۷۰۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f۷۱۰d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f۷۱۱e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f۷۱۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۷۱۳g;

    public t(CharSequence charSequence, TextPaint textPaint, int i3) {
        this.f۷۰۷a = charSequence;
        this.f۷۰۸b = textPaint;
        this.f۷۰۹c = i3;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f۷۱۳g) {
            TextDirectionHeuristic textDirectionHeuristicA = H.a(this.f۷۰۹c);
            int i3 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f۷۰۷a;
            TextPaint textPaint = this.f۷۰۸b;
            this.f۷۱۲f = i3 >= 33 ? AbstractC۰۰۴۹e.b(charSequence, textPaint, textDirectionHeuristicA) : AbstractC۰۰۵۰f.b(charSequence, textPaint, textDirectionHeuristicA);
            this.f۷۱۳g = true;
        }
        return this.f۷۱۲f;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    public final float b() {
        if (!Float.isNaN(this.f۷۱۰d)) {
            return this.f۷۱۰d;
        }
        BoringLayout.Metrics metricsA = a();
        float fCeil = metricsA != null ? metricsA.width : -1;
        TextPaint textPaint = this.f۷۰۸b;
        CharSequence charSequence = this.f۷۰۷a;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint));
        }
        if (fCeil != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (B.e(spanned, E0.f.class) || B.e(spanned, E0.e.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f۷۱۰d = fCeil;
        return fCeil;
    }
}
