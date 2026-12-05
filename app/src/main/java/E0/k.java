package E0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class k extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۱۸۳۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۱۸۳۷b;

    public k(boolean z3, boolean z4) {
        this.f۱۸۳۶a = z3;
        this.f۱۸۳۷b = z4;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f۱۸۳۶a);
        textPaint.setStrikeThruText(this.f۱۸۳۷b);
    }
}
