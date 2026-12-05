package L0;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p۰۰۱a0.K;
import p۰۰۷c0.e;
import p۰۰۷c0.g;
import p۰۰۷c0.h;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f۴۴۰۱a;

    public a(e eVar) {
        this.f۴۴۰۱a = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            g gVar = g.f۷۸۸۶a;
            e eVar = this.f۴۴۰۱a;
            if (j.a(eVar, gVar)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (eVar instanceof h) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((h) eVar).f۷۸۸۷a);
                textPaint.setStrokeMiter(((h) eVar).f۷۸۸۸b);
                int i3 = ((h) eVar).f۷۸۹۰d;
                if (K.s(i3, 0)) {
                    join = Paint.Join.MITER;
                } else if (K.s(i3, 1)) {
                    join = Paint.Join.ROUND;
                } else if (K.s(i3, 2)) {
                    join = Paint.Join.BEVEL;
                } else {
                    join = Paint.Join.MITER;
                }
                textPaint.setStrokeJoin(join);
                int i4 = ((h) eVar).f۷۸۸۹c;
                if (K.r(i4, 0)) {
                    cap = Paint.Cap.BUTT;
                } else if (K.r(i4, 1)) {
                    cap = Paint.Cap.ROUND;
                } else if (K.r(i4, 2)) {
                    cap = Paint.Cap.SQUARE;
                } else {
                    cap = Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                ((h) eVar).getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
