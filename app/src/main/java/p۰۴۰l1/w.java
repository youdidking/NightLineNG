package p۰۴۰l1;

import V2.d;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f۸۹۲۴a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f۸۹۲۵b;

    public w(Spannable spannable) {
        this.f۸۹۲۵b = spannable;
    }

    public final void a() {
        Spannable spannable = this.f۸۹۲۵b;
        if (!this.f۸۹۲۴a) {
            if ((Build.VERSION.SDK_INT < 28 ? new d(21) : new v(21)).e(spannable)) {
                this.f۸۹۲۵b = new SpannableString(spannable);
            }
        }
        this.f۸۹۲۴a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i3) {
        return this.f۸۹۲۵b.charAt(i3);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f۸۹۲۵b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f۸۹۲۵b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f۸۹۲۵b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f۸۹۲۵b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f۸۹۲۵b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i3, int i4, Class cls) {
        return this.f۸۹۲۵b.getSpans(i3, i4, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f۸۹۲۵b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i3, int i4, Class cls) {
        return this.f۸۹۲۵b.nextSpanTransition(i3, i4, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f۸۹۲۵b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i3, int i4, int i5) {
        a();
        this.f۸۹۲۵b.setSpan(obj, i3, i4, i5);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i3, int i4) {
        return this.f۸۹۲۵b.subSequence(i3, i4);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f۸۹۲۵b.toString();
    }
}
