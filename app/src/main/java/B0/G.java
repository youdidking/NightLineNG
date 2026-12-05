package B0;

import E.C۰۰۶۵b0;
import android.graphics.RectF;
import android.text.Layout;
import java.text.BreakIterator;
import java.util.ArrayList;
import p۰۰۱a0.C۰۴۵۳j;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f۴۲۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f۴۲۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۴۲۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۴۲۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۴۳۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f۴۳۱f;

    public G(F f3, n nVar, long j3) {
        this.f۴۲۶a = f3;
        this.f۴۲۷b = nVar;
        this.f۴۲۸c = j3;
        ArrayList arrayList = nVar.f۴۹۳h;
        float fD = 0.0f;
        this.f۴۲۹d = arrayList.isEmpty() ? 0.0f : ((q) arrayList.get(0)).f۵۰۲a.f۴۴۸d.d(0);
        ArrayList arrayList2 = nVar.f۴۹۳h;
        if (!arrayList2.isEmpty()) {
            q qVar = (q) Z1.n.l0(arrayList2);
            C0.G g3 = qVar.f۵۰۲a.f۴۴۸d;
            fD = g3.d(g3.f۶۷۶g - 1) + qVar.f۵۰۷f;
        }
        this.f۴۳۰e = fD;
        this.f۴۳۱f = nVar.f۴۹۲g;
    }

    public final M0.h a(int i3) {
        n nVar = this.f۴۲۷b;
        nVar.j(i3);
        int length = ((C۰۰۳۴f) nVar.f۴۸۶a.f۴۹۸c).f۴۶۳a.length();
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(i3 == length ? Z1.o.R(arrayList) : p۰۵۳o2.a.S(arrayList, i3));
        return qVar.f۵۰۲a.f۴۴۸d.f۶۷۵f.isRtlCharAt(qVar.b(i3)) ? M0.h.f۴۴۹۰i : M0.h.f۴۴۸۹h;
    }

    public final Z.d b(int i3) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        n nVar = this.f۴۲۷b;
        nVar.i(i3);
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.S(arrayList, i3));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        int iB = qVar.b(i3);
        CharSequence charSequence = r3.f۴۴۹e;
        if (iB < 0 || iB >= charSequence.length()) {
            StringBuilder sbL = A.k.l(iB, "offset(", ") is out of bounds [0,");
            sbL.append(charSequence.length());
            sbL.append(')');
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        C0.G g3 = r3.f۴۴۸d;
        Layout layout = g3.f۶۷۵f;
        int lineForOffset = layout.getLineForOffset(iB);
        float fG = g3.g(lineForOffset);
        float fE = g3.e(lineForOffset);
        boolean z3 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iB);
        if (!z3 || zIsRtlCharAt) {
            if (z3 && zIsRtlCharAt) {
                fH = g3.i(iB, false);
                fH2 = g3.i(iB + 1, true);
            } else if (zIsRtlCharAt) {
                fH = g3.h(iB, false);
                fH2 = g3.h(iB + 1, true);
            } else {
                fI = g3.i(iB, false);
                fI2 = g3.i(iB + 1, true);
            }
            float f3 = fH;
            fI = fH2;
            fI2 = f3;
        } else {
            fI = g3.h(iB, false);
            fI2 = g3.h(iB + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        float f4 = rectF.left;
        float f5 = rectF.top;
        float f6 = rectF.right;
        float f7 = rectF.bottom;
        long jG = X.d.g(0.0f, qVar.f۵۰۷f);
        return new Z.d(Z.c.d(jG) + f4, Z.c.e(jG) + f5, Z.c.d(jG) + f6, Z.c.e(jG) + f7);
    }

    public final Z.d c(int i3) {
        n nVar = this.f۴۲۷b;
        nVar.j(i3);
        int length = ((C۰۰۳۴f) nVar.f۴۸۶a.f۴۹۸c).f۴۶۳a.length();
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(i3 == length ? Z1.o.R(arrayList) : p۰۵۳o2.a.S(arrayList, i3));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        int iB = qVar.b(i3);
        CharSequence charSequence = r3.f۴۴۹e;
        if (iB < 0 || iB > charSequence.length()) {
            StringBuilder sbL = A.k.l(iB, "offset(", ") is out of bounds [0,");
            sbL.append(charSequence.length());
            sbL.append(']');
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        C0.G g3 = r3.f۴۴۸d;
        float fH = g3.h(iB, false);
        int lineForOffset = g3.f۶۷۵f.getLineForOffset(iB);
        float fG = g3.g(lineForOffset);
        float fE = g3.e(lineForOffset);
        long jG = X.d.g(0.0f, qVar.f۵۰۷f);
        return new Z.d(Z.c.d(jG) + fH, Z.c.e(jG) + fG, Z.c.d(jG) + fH, Z.c.e(jG) + fE);
    }

    public final int d(int i3, boolean z3) {
        int iF;
        n nVar = this.f۴۲۷b;
        nVar.k(i3);
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.T(i3, arrayList));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        int i4 = i3 - qVar.f۵۰۵d;
        C0.G g3 = r3.f۴۴۸d;
        if (z3) {
            Layout layout = g3.f۶۷۵f;
            if (layout.getEllipsisStart(i4) == 0) {
                p pVarC = g3.c();
                Layout layout2 = (Layout) pVarC.f۴۹۸c;
                iF = pVarC.i(layout2.getLineEnd(i4), layout2.getLineStart(i4));
            } else {
                iF = layout.getEllipsisStart(i4) + layout.getLineStart(i4);
            }
        } else {
            iF = g3.f(i4);
        }
        return iF + qVar.f۵۰۳b;
    }

    public final int e(int i3) {
        int iS;
        n nVar = this.f۴۲۷b;
        int length = ((C۰۰۳۴f) nVar.f۴۸۶a.f۴۹۸c).f۴۶۳a.length();
        ArrayList arrayList = nVar.f۴۹۳h;
        if (i3 >= length) {
            iS = Z1.o.R(arrayList);
        } else {
            iS = i3 < 0 ? 0 : p۰۵۳o2.a.S(arrayList, i3);
        }
        q qVar = (q) arrayList.get(iS);
        return qVar.f۵۰۲a.f۴۴۸d.f۶۷۵f.getLineForOffset(qVar.b(i3)) + qVar.f۵۰۵d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g3 = (G) obj;
        return p۰۴۵m2.j.a(this.f۴۲۶a, g3.f۴۲۶a) && p۰۴۵m2.j.a(this.f۴۲۷b, g3.f۴۲۷b) && N0.j.a(this.f۴۲۸c, g3.f۴۲۸c) && this.f۴۲۹d == g3.f۴۲۹d && this.f۴۳۰e == g3.f۴۳۰e && p۰۴۵m2.j.a(this.f۴۳۱f, g3.f۴۳۱f);
    }

    public final float f(int i3) {
        n nVar = this.f۴۲۷b;
        nVar.k(i3);
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.T(i3, arrayList));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        int i4 = i3 - qVar.f۵۰۵d;
        C0.G g3 = r3.f۴۴۸d;
        return g3.f۶۷۵f.getLineLeft(i4) + (i4 == g3.f۶۷۶g + (-1) ? g3.f۶۷۹j : 0.0f);
    }

    public final float g(int i3) {
        n nVar = this.f۴۲۷b;
        nVar.k(i3);
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.T(i3, arrayList));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        int i4 = i3 - qVar.f۵۰۵d;
        C0.G g3 = r3.f۴۴۸d;
        return g3.f۶۷۵f.getLineRight(i4) + (i4 == g3.f۶۷۶g + (-1) ? g3.f۶۸۰k : 0.0f);
    }

    public final int h(int i3) {
        n nVar = this.f۴۲۷b;
        nVar.k(i3);
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.T(i3, arrayList));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        return r3.f۴۴۸d.f۶۷۵f.getLineStart(i3 - qVar.f۵۰۵d) + qVar.f۵۰۳b;
    }

    public final int hashCode() {
        return this.f۴۳۱f.hashCode() + p۰۳۸l.H.a(this.f۴۳۰e, p۰۳۸l.H.a(this.f۴۲۹d, p۰۳۸l.H.b((this.f۴۲۷b.hashCode() + (this.f۴۲۶a.hashCode() * 31)) * 31, 31, this.f۴۲۸c), 31), 31);
    }

    public final M0.h i(int i3) {
        n nVar = this.f۴۲۷b;
        nVar.j(i3);
        int length = ((C۰۰۳۴f) nVar.f۴۸۶a.f۴۹۸c).f۴۶۳a.length();
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(i3 == length ? Z1.o.R(arrayList) : p۰۵۳o2.a.S(arrayList, i3));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        int iB = qVar.b(i3);
        C0.G g3 = r3.f۴۴۸d;
        return g3.f۶۷۵f.getParagraphDirection(g3.f۶۷۵f.getLineForOffset(iB)) == 1 ? M0.h.f۴۴۸۹h : M0.h.f۴۴۹۰i;
    }

    public final C۰۴۵۳j j(int i3, int i4) {
        n nVar = this.f۴۲۷b;
        p pVar = nVar.f۴۸۶a;
        if (i3 >= 0 && i3 <= i4 && i4 <= ((C۰۰۳۴f) pVar.f۴۹۸c).f۴۶۳a.length()) {
            if (i3 == i4) {
                return p۰۰۱a0.K.h();
            }
            C۰۴۵۳j r3 = p۰۰۱a0.K.h();
            p۰۵۳o2.a.V(nVar.f۴۹۳h, p۰۳۶k0.c.u(i3, i4), new C۰۰۶۵b0(r3, i3, i4, 4));
            return r3;
        }
        throw new IllegalArgumentException(("Start(" + i3 + ") or End(" + i4 + ") is out of range [0.." + ((C۰۰۳۴f) pVar.f۴۹۸c).f۴۶۳a.length() + "), or start > end!").toString());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    public final long k(int i3) {
        int iPreceding;
        int iFollowing;
        int iFollowing2;
        n nVar = this.f۴۲۷b;
        nVar.j(i3);
        int length = ((C۰۰۳۴f) nVar.f۴۸۶a.f۴۹۸c).f۴۶۳a.length();
        ArrayList arrayList = nVar.f۴۹۳h;
        q qVar = (q) arrayList.get(i3 == length ? Z1.o.R(arrayList) : p۰۵۳o2.a.S(arrayList, i3));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        int iB = qVar.b(i3);
        D0.f fVarJ = r3.f۴۴۸d.j();
        fVarJ.a(iB);
        BreakIterator breakIterator = (BreakIterator) fVarJ.f۸۳۳e;
        if (fVarJ.f(breakIterator.preceding(iB))) {
            fVarJ.a(iB);
            iPreceding = iB;
            while (iPreceding != -1 && (!fVarJ.f(iPreceding) || fVarJ.d(iPreceding))) {
                fVarJ.a(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            fVarJ.a(iB);
            if (fVarJ.e(iB)) {
                if (!breakIterator.isBoundary(iB) || fVarJ.c(iB)) {
                    iPreceding = breakIterator.preceding(iB);
                } else {
                    iPreceding = iB;
                }
            } else if (fVarJ.c(iB)) {
                iPreceding = breakIterator.preceding(iB);
            } else {
                iPreceding = -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iB;
        }
        fVarJ.a(iB);
        if (fVarJ.d(breakIterator.following(iB))) {
            fVarJ.a(iB);
            iFollowing = iB;
            while (iFollowing != -1 && (fVarJ.f(iFollowing) || !fVarJ.d(iFollowing))) {
                fVarJ.a(iFollowing);
                iFollowing = breakIterator.following(iFollowing);
            }
        } else {
            fVarJ.a(iB);
            if (fVarJ.c(iB)) {
                if (breakIterator.isBoundary(iB) && !fVarJ.e(iB)) {
                    iFollowing2 = iB;
                }
                iFollowing = iFollowing2;
            } else if (!fVarJ.e(iB)) {
                iFollowing = -1;
            }
            iFollowing2 = breakIterator.following(iB);
            iFollowing = iFollowing2;
        }
        if (iFollowing != -1) {
            iB = iFollowing;
        }
        return qVar.a(p۰۳۶k0.c.u(iPreceding, iB), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f۴۲۶a + ", multiParagraph=" + this.f۴۲۷b + ", size=" + ((Object) N0.j.d(this.f۴۲۸c)) + ", firstBaseline=" + this.f۴۲۹d + ", lastBaseline=" + this.f۴۳۰e + ", placeholderRects=" + this.f۴۳۱f + ')';
    }
}
