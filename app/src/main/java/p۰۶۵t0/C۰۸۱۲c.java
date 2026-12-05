package p۰۶۵t0;

import B0.G;
import M0.h;
import java.text.BreakIterator;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: t0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۱۲c extends AbstractC۰۸۱۰b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C۰۸۱۲c f۱۱۲۰۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C۰۸۱۲c f۱۱۲۱۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C۰۸۱۲c f۱۱۲۱۱g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۲۱۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f۱۱۲۱۳d;

    public /* synthetic */ C۰۸۱۲c(int i3) {
        this.f۱۱۲۱۲c = i3;
    }

    @Override // p۰۶۵t0.AbstractC۰۸۱۰b
    public final int[] a(int i3) {
        int iE;
        switch (this.f۱۱۲۱۲c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i3 >= length) {
                    return null;
                }
                if (i3 < 0) {
                    i3 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f۱۱۲۱۳d;
                    if (breakIterator == null) {
                        j.j("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i3)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f۱۱۲۱۳d;
                        if (breakIterator2 == null) {
                            j.j("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i3);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return b(i3, iFollowing);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f۱۱۲۱۳d;
                    if (breakIterator3 == null) {
                        j.j("impl");
                        throw null;
                    }
                    i3 = breakIterator3.following(i3);
                } while (i3 != -1);
                return null;
            case 1:
                if (c().length() <= 0 || i3 >= c().length()) {
                    return null;
                }
                if (i3 < 0) {
                    i3 = 0;
                }
                while (!h(i3) && (!h(i3) || (i3 != 0 && h(i3 - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f۱۱۲۱۳d;
                    if (breakIterator4 == null) {
                        j.j("impl");
                        throw null;
                    }
                    i3 = breakIterator4.following(i3);
                    if (i3 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f۱۱۲۱۳d;
                if (breakIterator5 == null) {
                    j.j("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i3);
                if (iFollowing2 == -1 || !g(iFollowing2)) {
                    return null;
                }
                return b(i3, iFollowing2);
            default:
                if (c().length() <= 0 || i3 >= c().length()) {
                    return null;
                }
                h hVar = h.f۴۴۹۰i;
                if (i3 < 0) {
                    G g3 = (G) this.f۱۱۲۱۳d;
                    if (g3 == null) {
                        j.j("layoutResult");
                        throw null;
                    }
                    iE = g3.e(0);
                } else {
                    G g4 = (G) this.f۱۱۲۱۳d;
                    if (g4 == null) {
                        j.j("layoutResult");
                        throw null;
                    }
                    int iE2 = g4.e(i3);
                    iE = e(iE2, hVar) == i3 ? iE2 : iE2 + 1;
                }
                G g5 = (G) this.f۱۱۲۱۳d;
                if (g5 == null) {
                    j.j("layoutResult");
                    throw null;
                }
                if (iE >= g5.f۴۲۷b.f۴۹۱f) {
                    return null;
                }
                return b(e(iE, hVar), e(iE, h.f۴۴۸۹h) + 1);
        }
    }

    @Override // p۰۶۵t0.AbstractC۰۸۱۰b
    public final int[] d(int i3) {
        int iE;
        switch (this.f۱۱۲۱۲c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i3 <= 0) {
                    return null;
                }
                if (i3 > length) {
                    i3 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f۱۱۲۱۳d;
                    if (breakIterator == null) {
                        j.j("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i3)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f۱۱۲۱۳d;
                        if (breakIterator2 == null) {
                            j.j("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i3);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return b(iPreceding, i3);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f۱۱۲۱۳d;
                    if (breakIterator3 == null) {
                        j.j("impl");
                        throw null;
                    }
                    i3 = breakIterator3.preceding(i3);
                } while (i3 != -1);
                return null;
            case 1:
                int length2 = c().length();
                if (length2 <= 0 || i3 <= 0) {
                    return null;
                }
                if (i3 > length2) {
                    i3 = length2;
                }
                while (i3 > 0 && !h(i3 - 1) && !g(i3)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f۱۱۲۱۳d;
                    if (breakIterator4 == null) {
                        j.j("impl");
                        throw null;
                    }
                    i3 = breakIterator4.preceding(i3);
                    if (i3 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f۱۱۲۱۳d;
                if (breakIterator5 == null) {
                    j.j("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i3);
                if (iPreceding2 == -1 || !h(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !h(iPreceding2 - 1)) {
                    return b(iPreceding2, i3);
                }
                return null;
            default:
                if (c().length() <= 0 || i3 <= 0) {
                    return null;
                }
                int length3 = c().length();
                h hVar = h.f۴۴۸۹h;
                if (i3 > length3) {
                    G g3 = (G) this.f۱۱۲۱۳d;
                    if (g3 == null) {
                        j.j("layoutResult");
                        throw null;
                    }
                    iE = g3.e(c().length());
                } else {
                    G g4 = (G) this.f۱۱۲۱۳d;
                    if (g4 == null) {
                        j.j("layoutResult");
                        throw null;
                    }
                    int iE2 = g4.e(i3);
                    iE = e(iE2, hVar) + 1 == i3 ? iE2 : iE2 - 1;
                }
                if (iE < 0) {
                    return null;
                }
                return b(e(iE, h.f۴۴۹۰i), e(iE, hVar) + 1);
        }
    }

    public int e(int i3, h hVar) {
        G g3 = (G) this.f۱۱۲۱۳d;
        if (g3 == null) {
            j.j("layoutResult");
            throw null;
        }
        int iH = g3.h(i3);
        G g4 = (G) this.f۱۱۲۱۳d;
        if (g4 == null) {
            j.j("layoutResult");
            throw null;
        }
        if (hVar != g4.i(iH)) {
            G g5 = (G) this.f۱۱۲۱۳d;
            if (g5 != null) {
                return g5.h(i3);
            }
            j.j("layoutResult");
            throw null;
        }
        G g6 = (G) this.f۱۱۲۱۳d;
        if (g6 != null) {
            return g6.d(i3, false) - 1;
        }
        j.j("layoutResult");
        throw null;
    }

    public void f(String str) {
        switch (this.f۱۱۲۱۲c) {
            case 0:
                this.f۱۱۲۰۵a = str;
                BreakIterator breakIterator = (BreakIterator) this.f۱۱۲۱۳d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    j.j("impl");
                    throw null;
                }
            default:
                this.f۱۱۲۰۵a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f۱۱۲۱۳d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    j.j("impl");
                    throw null;
                }
        }
    }

    public boolean g(int i3) {
        return i3 > 0 && h(i3 + (-1)) && (i3 == c().length() || !h(i3));
    }

    public boolean h(int i3) {
        if (i3 < 0 || i3 >= c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(c().codePointAt(i3));
    }
}
