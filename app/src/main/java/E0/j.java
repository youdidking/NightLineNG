package E0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۸۳۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۱۸۳۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۱۸۳۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۱۸۳۵d;

    public j(int i3, float f3, float f4, float f5) {
        this.f۱۸۳۲a = i3;
        this.f۱۸۳۳b = f3;
        this.f۱۸۳۴c = f4;
        this.f۱۸۳۵d = f5;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f۱۸۳۵d, this.f۱۸۳۳b, this.f۱۸۳۴c, this.f۱۸۳۲a);
    }
}
