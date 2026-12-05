package C0;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f۶۴۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۶۴۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۶۴۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextPaint f۶۴۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۶۵۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextDirectionHeuristic f۶۵۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Layout.Alignment f۶۵۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۶۵۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextUtils.TruncateAt f۶۵۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۶۵۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f۶۵۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f۶۵۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f۶۵۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f۶۵۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f۶۶۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f۶۶۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f۶۶۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f۶۶۳r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f۶۶۴s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f۶۶۵t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f۶۶۶u;

    public D(CharSequence charSequence, int i3, int i4, TextPaint textPaint, int i5, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i6, TextUtils.TruncateAt truncateAt, int i7, float f3, float f4, int i8, boolean z3, boolean z4, int i9, int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        this.f۶۴۶a = charSequence;
        this.f۶۴۷b = i3;
        this.f۶۴۸c = i4;
        this.f۶۴۹d = textPaint;
        this.f۶۵۰e = i5;
        this.f۶۵۱f = textDirectionHeuristic;
        this.f۶۵۲g = alignment;
        this.f۶۵۳h = i6;
        this.f۶۵۴i = truncateAt;
        this.f۶۵۵j = i7;
        this.f۶۵۶k = f3;
        this.f۶۵۷l = f4;
        this.f۶۵۸m = i8;
        this.f۶۵۹n = z3;
        this.f۶۶۰o = z4;
        this.f۶۶۱p = i9;
        this.f۶۶۲q = i10;
        this.f۶۶۳r = i11;
        this.f۶۶۴s = i12;
        this.f۶۶۵t = iArr;
        this.f۶۶۶u = iArr2;
        if (i3 < 0 || i3 > i4) {
            throw new IllegalArgumentException("invalid start value".toString());
        }
        int length = charSequence.length();
        if (i4 < 0 || i4 > length) {
            throw new IllegalArgumentException("invalid end value".toString());
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("invalid maxLines value".toString());
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("invalid width value".toString());
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value".toString());
        }
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value".toString());
        }
    }
}
