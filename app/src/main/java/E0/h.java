package E0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۱۸۱۶a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۸۱۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۱۸۱۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۱۸۲۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۱۸۲۱f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۱۸۲۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۱۸۲۷l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۸۱۷b = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۱۸۲۲g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۸۲۳h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۸۲۴i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۸۲۵j = Integer.MIN_VALUE;

    public h(float f3, int i3, boolean z3, boolean z4, float f4) {
        this.f۱۸۱۶a = f3;
        this.f۱۸۱۸c = i3;
        this.f۱۸۱۹d = z3;
        this.f۱۸۲۰e = z4;
        this.f۱۸۲۱f = f4;
        if ((0.0f > f4 || f4 > 1.0f) && f4 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i3, int i4, int i5, int i6, Paint.FontMetricsInt fontMetricsInt) {
        int i7 = fontMetricsInt.descent;
        int i8 = fontMetricsInt.ascent;
        if (i7 - i8 <= 0) {
            return;
        }
        boolean z3 = i3 == this.f۱۸۱۷b;
        boolean z4 = i4 == this.f۱۸۱۸c;
        boolean z5 = this.f۱۸۲۰e;
        boolean z6 = this.f۱۸۱۹d;
        if (z3 && z4 && z6 && z5) {
            return;
        }
        if (this.f۱۸۲۲g == Integer.MIN_VALUE) {
            int i9 = i7 - i8;
            int iCeil = (int) Math.ceil(this.f۱۸۱۶a);
            int i10 = iCeil - i9;
            float fAbs = this.f۱۸۲۱f;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) Math.ceil(i10 <= 0 ? i10 * fAbs : (1.0f - fAbs) * i10);
            int i11 = fontMetricsInt.descent;
            int i12 = iCeil2 + i11;
            this.f۱۸۲۴i = i12;
            int i13 = i12 - iCeil;
            this.f۱۸۲۳h = i13;
            if (z6) {
                i13 = fontMetricsInt.ascent;
            }
            this.f۱۸۲۲g = i13;
            if (z5) {
                i12 = i11;
            }
            this.f۱۸۲۵j = i12;
            this.f۱۸۲۶k = fontMetricsInt.ascent - i13;
            this.f۱۸۲۷l = i12 - i11;
        }
        fontMetricsInt.ascent = z3 ? this.f۱۸۲۲g : this.f۱۸۲۳h;
        fontMetricsInt.descent = z4 ? this.f۱۸۲۵j : this.f۱۸۲۴i;
    }
}
