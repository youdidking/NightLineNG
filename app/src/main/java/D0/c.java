package D0;

import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p۰۳۶k0.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f۸۲۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextPaint f۸۲۷k;

    public c(CharSequence charSequence, TextPaint textPaint) {
        this.f۸۲۶j = charSequence;
        this.f۸۲۷k = textPaint;
    }

    @Override // p۰۳۶k0.c
    public final int n0(int i3) {
        CharSequence charSequence = this.f۸۲۶j;
        return this.f۸۲۷k.getTextRunCursor(charSequence, 0, charSequence.length(), false, i3, 0);
    }

    @Override // p۰۳۶k0.c
    public final int w0(int i3) {
        CharSequence charSequence = this.f۸۲۶j;
        return this.f۸۲۷k.getTextRunCursor(charSequence, 0, charSequence.length(), false, i3, 2);
    }
}
