package L0;

import A.h;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.H;
import H.X;
import J0.j;
import Z.f;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p۰۰۱a0.C۰۴۶۰q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۴۶۰q f۴۴۰۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۴۴۰۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۱۹۸l0 f۴۴۰۴c = C۰۱۸۱d.O(new f(9205357640488583168L), X.f۲۷۲۶m);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f۴۴۰۵d = C۰۱۸۱d.F(new h(12, this));

    public b(C۰۴۶۰q r3, float f3) {
        this.f۴۴۰۲a = r3;
        this.f۴۴۰۳b = f3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        j.c(textPaint, this.f۴۴۰۳b);
        textPaint.setShader((Shader) this.f۴۴۰۵d.getValue());
    }
}
