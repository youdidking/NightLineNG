package p۰۶۵t0;

import B0.G;
import M0.h;
import p۰۴۵m2.j;
import p۰۸۸z0.n;

/* JADX INFO: renamed from: t0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۱۴d extends AbstractC۰۸۱۰b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C۰۸۱۴d f۱۱۲۱۸e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G f۱۱۲۱۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f۱۱۲۲۰d;

    @Override // p۰۶۵t0.AbstractC۰۸۱۰b
    public final int[] a(int i3) {
        int iC;
        if (c().length() <= 0 || i3 >= c().length()) {
            return null;
        }
        try {
            n nVar = this.f۱۱۲۲۰d;
            if (nVar == null) {
                j.j("node");
                throw null;
            }
            int iRound = Math.round(nVar.e().c());
            if (i3 <= 0) {
                i3 = 0;
            }
            G g3 = this.f۱۱۲۱۹c;
            if (g3 == null) {
                j.j("layoutResult");
                throw null;
            }
            int iE = g3.e(i3);
            G g4 = this.f۱۱۲۱۹c;
            if (g4 == null) {
                j.j("layoutResult");
                throw null;
            }
            float fD = g4.f۴۲۷b.d(iE) + iRound;
            G g5 = this.f۱۱۲۱۹c;
            if (g5 == null) {
                j.j("layoutResult");
                throw null;
            }
            B0.n nVar2 = g5.f۴۲۷b;
            if (fD < nVar2.d(nVar2.f۴۹۱f - 1)) {
                G g6 = this.f۱۱۲۱۹c;
                if (g6 == null) {
                    j.j("layoutResult");
                    throw null;
                }
                iC = g6.f۴۲۷b.c(fD);
            } else {
                G g7 = this.f۱۱۲۱۹c;
                if (g7 == null) {
                    j.j("layoutResult");
                    throw null;
                }
                iC = g7.f۴۲۷b.f۴۹۱f;
            }
            return b(i3, e(iC - 1, h.f۴۴۸۹h) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p۰۶۵t0.AbstractC۰۸۱۰b
    public final int[] d(int i3) {
        int iC;
        if (c().length() <= 0 || i3 <= 0) {
            return null;
        }
        try {
            n nVar = this.f۱۱۲۲۰d;
            if (nVar == null) {
                j.j("node");
                throw null;
            }
            int iRound = Math.round(nVar.e().c());
            int length = c().length();
            if (length <= i3) {
                i3 = length;
            }
            G g3 = this.f۱۱۲۱۹c;
            if (g3 == null) {
                j.j("layoutResult");
                throw null;
            }
            int iE = g3.e(i3);
            G g4 = this.f۱۱۲۱۹c;
            if (g4 == null) {
                j.j("layoutResult");
                throw null;
            }
            float fD = g4.f۴۲۷b.d(iE) - iRound;
            if (fD > 0.0f) {
                G g5 = this.f۱۱۲۱۹c;
                if (g5 == null) {
                    j.j("layoutResult");
                    throw null;
                }
                iC = g5.f۴۲۷b.c(fD);
            } else {
                iC = 0;
            }
            if (i3 == c().length() && iC < iE) {
                iC++;
            }
            return b(e(iC, h.f۴۴۹۰i), i3);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i3, h hVar) {
        G g3 = this.f۱۱۲۱۹c;
        if (g3 == null) {
            j.j("layoutResult");
            throw null;
        }
        int iH = g3.h(i3);
        G g4 = this.f۱۱۲۱۹c;
        if (g4 == null) {
            j.j("layoutResult");
            throw null;
        }
        if (hVar != g4.i(iH)) {
            G g5 = this.f۱۱۲۱۹c;
            if (g5 != null) {
                return g5.h(i3);
            }
            j.j("layoutResult");
            throw null;
        }
        G g6 = this.f۱۱۲۱۹c;
        if (g6 != null) {
            return g6.d(i3, false) - 1;
        }
        j.j("layoutResult");
        throw null;
    }
}
