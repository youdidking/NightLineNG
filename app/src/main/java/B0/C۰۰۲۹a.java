package B0;

import C0.C۰۰۴۷c;
import Z1.C۰۴۳۷c;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.N;

/* JADX INFO: renamed from: B0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۲۹a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J0.d f۴۴۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۴۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۴۴۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0.G f۴۴۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f۴۴۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f۴۵۰f;

    /* JADX WARN: Code duplicated, block: B:102:0x01be  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    public C۰۰۲۹a(J0.d dVar, int i3, boolean z3, long j3) {
        int i4;
        int i5;
        L0.b[] bVarArr;
        List list;
        Z.d dVar2;
        float fH;
        this.f۴۴۵a = dVar;
        this.f۴۴۶b = i3;
        this.f۴۴۷c = j3;
        if (N0.a.i(j3) != 0 || N0.a.j(j3) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        if (i3 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0".toString());
        }
        J j4 = dVar.f۴۰۳۱b;
        CharSequence charSequence = dVar.f۴۰۳۷h;
        CharSequence charSequence2 = charSequence;
        if (z3) {
            charSequence2 = charSequence;
            if (!N0.m.a(j4.f۴۴۰a.f۴۰۱h, p۰۳۶k0.c.h0(0))) {
                charSequence2 = charSequence;
                if (!N0.m.a(j4.f۴۴۰a.f۴۰۱h, N0.m.f۴۶۱۲c)) {
                    t tVar = j4.f۴۴۱b;
                    charSequence2 = charSequence;
                    if (!M0.i.a(tVar.f۵۱۲a, Integer.MIN_VALUE)) {
                        int i6 = tVar.f۵۱۲a;
                        charSequence2 = charSequence;
                        if (!M0.i.a(i6, 5)) {
                            charSequence2 = charSequence;
                            if (!M0.i.a(i6, 4)) {
                                int length = charSequence.length();
                                charSequence2 = charSequence;
                                if (length != 0) {
                                    Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                                    spannableString.setSpan(new E0.c(), spannableString.length() - 1, spannableString.length() - 1, 33);
                                    charSequence2 = spannableString;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.f۴۴۹e = charSequence2;
        int i7 = j4.f۴۴۱b.f۵۱۲a;
        int i8 = M0.i.a(i7, 1) ? 3 : M0.i.a(i7, 2) ? 4 : M0.i.a(i7, 3) ? 2 : (!M0.i.a(i7, 5) && M0.i.a(i7, 6)) ? 1 : 0;
        t tVar2 = j4.f۴۴۱b;
        boolean zA = M0.i.a(tVar2.f۵۱۲a, 4);
        int i9 = M0.d.a(tVar2.f۵۱۹h, 2) ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i10 = tVar2.f۵۱۸g;
        int i11 = i10 & 255;
        if (p۰۵۳o2.a.P(i11, 1)) {
            i4 = 0;
        } else if (p۰۵۳o2.a.P(i11, 2)) {
            i4 = 1;
        } else if (p۰۵۳o2.a.P(i11, 3)) {
            i4 = 2;
        } else {
            i4 = 0;
        }
        int i12 = (i10 >> 8) & 255;
        if (p۰۰۰a.a.U(i12, 1)) {
            i5 = 0;
        } else if (p۰۰۰a.a.U(i12, 2)) {
            i5 = 1;
        } else if (p۰۰۰a.a.U(i12, 3)) {
            i5 = 2;
        } else if (p۰۰۰a.a.U(i12, 4)) {
            i5 = 3;
        } else {
            i5 = 0;
        }
        int i13 = (i10 >> 16) & 255;
        int i14 = (i13 != 1 && i13 == 2) ? 1 : 0;
        TextUtils.TruncateAt truncateAt = z3 ? TextUtils.TruncateAt.END : null;
        C0.G gA = a(i8, zA ? 1 : 0, truncateAt, i3, i9, i4, i5, i14);
        if (z3 && gA.a() > N0.a.g(j3) && i3 > 1) {
            int iG = N0.a.g(j3);
            int i15 = 0;
            while (true) {
                int i16 = gA.f۶۷۶g;
                if (i15 >= i16) {
                    i15 = i16;
                    break;
                } else if (gA.e(i15) > iG) {
                    break;
                } else {
                    i15++;
                }
            }
            if (i15 >= 0 && i15 != this.f۴۴۶b) {
                gA = a(i8, zA ? 1 : 0, truncateAt, i15 < 1 ? 1 : i15, i9, i4, i5, i14);
            }
        }
        this.f۴۴۸d = gA;
        J0.e eVar = this.f۴۴۵a.f۴۰۳۶g;
        C c3 = j4.f۴۴۰a;
        eVar.c(c3.f۳۹۴a.c(), X.d.h(d(), b()), c3.f۳۹۴a.a());
        C0.G g3 = this.f۴۴۸d;
        if (g3.f۶۷۵f.getText() instanceof Spanned) {
            Layout layout = g3.f۶۷۵f;
            CharSequence text = layout.getText();
            p۰۴۵m2.j.d(text, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(-1, spanned.length(), L0.b.class) != spanned.length()) {
                CharSequence text2 = layout.getText();
                p۰۴۵m2.j.d(text2, "null cannot be cast to non-null type android.text.Spanned");
                bVarArr = (L0.b[]) ((Spanned) text2).getSpans(0, layout.getText().length(), L0.b.class);
            } else {
                bVarArr = null;
            }
        } else {
            bVarArr = null;
        }
        if (bVarArr != null) {
            C۰۴۳۷c r3 = p۰۴۵m2.j.h(bVarArr);
            while (r3.hasNext()) {
                ((L0.b) r3.next()).f۴۴۰۴c.setValue(new Z.f(X.d.h(d(), b())));
            }
        }
        CharSequence charSequence3 = this.f۴۴۹e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence3;
            Object[] spans = spanned2.getSpans(0, charSequence3.length(), E0.i.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                E0.i iVar = (E0.i) obj;
                int spanStart = spanned2.getSpanStart(iVar);
                int spanEnd = spanned2.getSpanEnd(iVar);
                int lineForOffset = this.f۴۴۸d.f۶۷۵f.getLineForOffset(spanStart);
                boolean z4 = lineForOffset >= this.f۴۴۶b;
                boolean z5 = this.f۴۴۸d.f۶۷۵f.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f۴۴۸d.f۶۷۵f.getEllipsisStart(lineForOffset);
                boolean z6 = spanEnd > this.f۴۴۸d.f(lineForOffset);
                if (z5 || z6 || z4) {
                    dVar2 = null;
                } else {
                    int iOrdinal = (this.f۴۴۸d.f۶۷۵f.isRtlCharAt(spanStart) ? M0.h.f۴۴۹۰i : M0.h.f۴۴۸۹h).ordinal();
                    if (iOrdinal == 0) {
                        fH = this.f۴۴۸d.h(spanStart, false);
                    } else {
                        if (iOrdinal != 1) {
                            throw new B1.c();
                        }
                        fH = this.f۴۴۸d.h(spanStart, false) - iVar.c();
                    }
                    float fC = iVar.c() + fH;
                    float fD = this.f۴۴۸d.d(lineForOffset) - iVar.b();
                    dVar2 = new Z.d(fH, fD, fC, iVar.b() + fD);
                }
                arrayList.add(dVar2);
            }
            list = arrayList;
        } else {
            list = Z1.w.f۶۸۷۷h;
        }
        this.f۴۵۰f = list;
    }

    public final C0.G a(int i3, int i4, TextUtils.TruncateAt truncateAt, int i5, int i6, int i7, int i8, int i9) {
        v vVar;
        float fD = d();
        J0.d dVar = this.f۴۴۵a;
        J0.e eVar = dVar.f۴۰۳۶g;
        J0.a aVar = J0.b.f۴۰۲۷a;
        x xVar = dVar.f۴۰۳۱b.f۴۴۲c;
        return new C0.G(this.f۴۴۹e, fD, eVar, i3, truncateAt, dVar.f۴۰۴۱l, (xVar == null || (vVar = xVar.f۵۲۸b) == null) ? false : vVar.f۵۲۴a, i5, i7, i8, i9, i6, i4, dVar.f۴۰۳۸i);
    }

    public final float b() {
        return this.f۴۴۸d.a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    public final long c(Z.d dVar, int i3, B.r rVar) {
        D0.e cVar;
        int i4;
        char c3;
        int[] iArrA;
        RectF rectFB = p۰۰۱a0.K.B(dVar);
        int i5 = (!(i3 == 0) && i3 == 1) ? 1 : 0;
        A2.y yVar = new A2.y(1, rVar);
        int i6 = Build.VERSION.SDK_INT;
        C0.G g3 = this.f۴۴۸d;
        if (i6 >= 34) {
            g3.getClass();
            iArrA = C۰۰۴۷c.f۶۹۰a.a(g3, rectFB, i5, yVar);
            c3 = 1;
        } else {
            p pVarC = g3.c();
            Layout layout = g3.f۶۷۵f;
            if (i5 == 1) {
                cVar = new p۰۸۷z.s(layout.getText(), 2, g3.j());
            } else {
                CharSequence text = layout.getText();
                cVar = i6 >= 29 ? new D0.c(text, g3.f۶۷۰a) : new D0.d(text);
            }
            D0.e eVar = cVar;
            int lineForVertical = layout.getLineForVertical((int) rectFB.top);
            if (rectFB.top <= g3.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < g3.f۶۷۶g) {
                int i7 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFB.bottom);
                if (lineForVertical2 != 0 || rectFB.bottom >= g3.g(0)) {
                    int iD = C0.B.d(g3, layout, pVarC, i7, rectFB, eVar, yVar, true);
                    while (true) {
                        i4 = i7;
                        if (iD != -1 || i4 >= lineForVertical2) {
                            break;
                        }
                        i7 = i4 + 1;
                        iD = C0.B.d(g3, layout, pVarC, i7, rectFB, eVar, yVar, true);
                    }
                    if (iD == -1) {
                        c3 = 1;
                        iArrA = null;
                    } else {
                        int i8 = i4;
                        int i9 = iD;
                        int iD2 = C0.B.d(g3, layout, pVarC, lineForVertical2, rectFB, eVar, yVar, false);
                        int i10 = lineForVertical2;
                        while (iD2 == -1) {
                            int i11 = i8;
                            if (i11 >= i10) {
                                break;
                            }
                            int i12 = i10 - 1;
                            iD2 = C0.B.d(g3, layout, pVarC, i12, rectFB, eVar, yVar, false);
                            i8 = i11;
                            i10 = i12;
                        }
                        if (iD2 == -1) {
                            iArrA = null;
                            c3 = 1;
                        } else {
                            c3 = 1;
                            iArrA = new int[]{eVar.i(i9 + 1), eVar.j(iD2 - 1)};
                        }
                    }
                } else {
                    c3 = 1;
                    iArrA = null;
                }
            } else {
                c3 = 1;
                iArrA = null;
            }
        }
        return iArrA == null ? I.f۴۳۶b : p۰۳۶k0.c.u(iArrA[0], iArrA[c3]);
    }

    public final float d() {
        return N0.a.h(this.f۴۴۷c);
    }

    public final void e(p۰۰۱a0.r rVar) {
        Canvas canvasA = AbstractC۰۴۴۷d.a(rVar);
        C0.G g3 = this.f۴۴۸d;
        if (g3.f۶۷۳d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, d(), b());
        }
        if (canvasA.getClipBounds(g3.f۶۸۵p)) {
            int i3 = g3.f۶۷۷h;
            if (i3 != 0) {
                canvasA.translate(0.0f, i3);
            }
            C0.F f3 = C0.H.f۶۸۷a;
            f3.f۶۶۹a = canvasA;
            g3.f۶۷۵f.draw(f3);
            if (i3 != 0) {
                canvasA.translate(0.0f, (-1) * i3);
            }
        }
        if (g3.f۶۷۳d) {
            canvasA.restore();
        }
    }

    public final void f(p۰۰۱a0.r rVar, long j3, N n3, M0.j jVar, p۰۰۷c0.e eVar, int i3) {
        J0.d dVar = this.f۴۴۵a;
        J0.e eVar2 = dVar.f۴۰۳۶g;
        int i4 = eVar2.f۴۰۴۴c;
        eVar2.d(j3);
        eVar2.f(n3);
        eVar2.g(jVar);
        eVar2.e(eVar);
        eVar2.b(i3);
        e(rVar);
        dVar.f۴۰۳۶g.b(i4);
    }

    public final void g(p۰۰۱a0.r rVar, AbstractC۰۴۵۹p r7, float f3, N n3, M0.j jVar, p۰۰۷c0.e eVar, int i3) {
        J0.d dVar = this.f۴۴۵a;
        J0.e eVar2 = dVar.f۴۰۳۶g;
        int i4 = eVar2.f۴۰۴۴c;
        eVar2.c(r7, X.d.h(d(), b()), f3);
        eVar2.f(n3);
        eVar2.g(jVar);
        eVar2.e(eVar);
        eVar2.b(i3);
        e(rVar);
        dVar.f۴۰۳۶g.b(i4);
    }
}
