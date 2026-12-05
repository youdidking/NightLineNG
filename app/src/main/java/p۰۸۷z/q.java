package p۰۸۷z;

import B.Z;
import B0.C۰۰۳۴f;
import B0.F;
import B0.G;
import B0.I;
import B0.n;
import C0.AbstractC۰۰۴۵a;
import H0.C۰۲۲۶a;
import H0.C۰۲۳۲g;
import H0.InterfaceC۰۲۳۴i;
import H0.z;
import X.d;
import android.graphics.PointF;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import p۰۰۱a0.K;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.s;
import p۰۵۶q0.r;
import p۰۶۵t0.T0;
import p۰۶۸u.k;
import p۰۷۱u2.e;
import p۰۷۹x.E;
import p۰۷۹x.O;
import p۰۷۹x.n0;
import p۰۸۴y0.g;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f۱۲۳۰۲a = new q();

    private final void C(O o3, SelectGesture selectGesture, Z z3) {
        if (z3 != null) {
            long jF = k.f(o3, K.E(selectGesture.getSelectionArea()), G(selectGesture.getGranularity()));
            O o4 = z3.f۲۳۷d;
            if (o4 != null) {
                o4.g(jF);
            }
            O o5 = z3.f۲۳۷d;
            if (o5 != null) {
                o5.f(I.f۴۳۶b);
            }
            if (I.b(jF)) {
                return;
            }
            z3.t(false);
            z3.r(E.f۱۱۷۸۷h);
        }
    }

    private final void D(C c3, SelectGesture selectGesture, B b3) {
        K.E(selectGesture.getSelectionArea());
        G(selectGesture.getGranularity());
        throw null;
    }

    private final void E(O o3, SelectRangeGesture selectRangeGesture, Z z3) {
        if (z3 != null) {
            long jA = k.a(o3, K.E(selectRangeGesture.getSelectionStartArea()), K.E(selectRangeGesture.getSelectionEndArea()), G(selectRangeGesture.getGranularity()));
            O o4 = z3.f۲۳۷d;
            if (o4 != null) {
                o4.g(jA);
            }
            O o5 = z3.f۲۳۷d;
            if (o5 != null) {
                o5.f(I.f۴۳۶b);
            }
            if (I.b(jA)) {
                return;
            }
            z3.t(false);
            z3.r(E.f۱۱۷۸۷h);
        }
    }

    private final void F(C c3, SelectRangeGesture selectRangeGesture, B b3) {
        K.E(selectRangeGesture.getSelectionStartArea());
        K.E(selectRangeGesture.getSelectionEndArea());
        G(selectRangeGesture.getGranularity());
        throw null;
    }

    private final int G(int i3) {
        return i3 != 1 ? 0 : 1;
    }

    private final int a(C c3, HandwritingGesture handwritingGesture) {
        throw null;
    }

    private final int b(HandwritingGesture handwritingGesture, c cVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        cVar.i(new C۰۲۲۶a(fallbackText, 1));
        return 5;
    }

    private final int c(O o3, DeleteGesture deleteGesture, C۰۰۳۴f r11, c cVar) {
        int iG = G(deleteGesture.getGranularity());
        long jF = k.f(o3, K.E(deleteGesture.getDeletionArea()), iG);
        if (I.b(jF)) {
            return f۱۲۳۰۲a.b(o.i(deleteGesture), cVar);
        }
        h(jF, r11, iG == 1, cVar);
        return 1;
    }

    private final int d(C c3, DeleteGesture deleteGesture, B b3) {
        G(deleteGesture.getGranularity());
        K.E(deleteGesture.getDeletionArea());
        throw null;
    }

    private final int e(O o3, DeleteRangeGesture deleteRangeGesture, C۰۰۳۴f r12, c cVar) {
        int iG = G(deleteRangeGesture.getGranularity());
        long jA = k.a(o3, K.E(deleteRangeGesture.getDeletionStartArea()), K.E(deleteRangeGesture.getDeletionEndArea()), iG);
        if (I.b(jA)) {
            return f۱۲۳۰۲a.b(o.i(deleteRangeGesture), cVar);
        }
        h(jA, r12, iG == 1, cVar);
        return 1;
    }

    private final int f(C c3, DeleteRangeGesture deleteRangeGesture, B b3) {
        G(deleteRangeGesture.getGranularity());
        K.E(deleteRangeGesture.getDeletionStartArea());
        K.E(deleteRangeGesture.getDeletionEndArea());
        throw null;
    }

    private final void g(C c3, long j3, boolean z3) {
        if (!z3) {
            throw null;
        }
        throw null;
    }

    private final void h(long j3, C۰۰۳۴f r10, boolean z3, c cVar) {
        if (z3) {
            int i3 = I.f۴۳۷c;
            int iCharCount = (int) (j3 >> 32);
            int iCharCount2 = (int) (j3 & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(r10, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < r10.length() ? Character.codePointAt(r10, iCharCount2) : 10;
            if (!k.i(iCodePointBefore) || (!k.h(iCodePointAt) && !k.g(iCodePointAt))) {
                if (k.i(iCodePointAt) && (k.h(iCodePointBefore) || k.g(iCodePointBefore))) {
                    do {
                        iCharCount2 += Character.charCount(iCodePointAt);
                        if (iCharCount2 == r10.length()) {
                            break;
                        } else {
                            iCodePointAt = Character.codePointAt(r10, iCharCount2);
                        }
                    } while (k.i(iCodePointAt));
                }
            } else {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(r10, iCharCount);
                    }
                } while (k.i(iCodePointBefore));
            }
            j3 = p۰۳۶k0.c.u(iCharCount, iCharCount2);
        }
        int i4 = (int) (4294967295L & j3);
        cVar.i(new r(new InterfaceC۰۲۳۴i[]{new z(i4, i4), new C۰۲۳۲g(I.c(j3), 0)}));
    }

    private final int k(O o3, InsertGesture insertGesture, T0 t3, c cVar) {
        n0 n0VarD;
        G g3;
        G g4;
        n nVar;
        r rVarC;
        long jM;
        int iD;
        if (t3 == null) {
            return b(o.i(insertGesture), cVar);
        }
        PointF insertionPoint = insertGesture.getInsertionPoint();
        long jG = d.g(insertionPoint.x, insertionPoint.y);
        n0 n0VarD2 = o3.d();
        int iE = (n0VarD2 == null || (g4 = n0VarD2.f۱۲۰۳۳a) == null || (nVar = g4.f۴۲۷b) == null || (rVarC = o3.c()) == null || (iD = k.d(nVar, (jM = rVarC.m(jG)), t3)) == -1) ? -1 : nVar.e(Z.c.a(jM, (nVar.b(iD) + nVar.d(iD)) / 2.0f, 1));
        if (iE == -1 || !((n0VarD = o3.d()) == null || (g3 = n0VarD.f۱۲۰۳۳a) == null || !k.b(g3, iE))) {
            return b(o.i(insertGesture), cVar);
        }
        m(iE, insertGesture.getTextToInsert(), cVar);
        return 1;
    }

    private final int l(C c3, InsertGesture insertGesture, B b3, T0 t3) {
        PointF insertionPoint = insertGesture.getInsertionPoint();
        d.g(insertionPoint.x, insertionPoint.y);
        throw null;
    }

    private final void m(int i3, String str, c cVar) {
        cVar.i(new r(new InterfaceC۰۲۳۴i[]{new z(i3, i3), new C۰۲۲۶a(str, 1)}));
    }

    private final int n(O o3, JoinOrSplitGesture joinOrSplitGesture, C۰۰۳۴f r13, T0 t3, c cVar) {
        n0 n0VarD;
        G g3;
        G g4;
        n nVar;
        r rVarC;
        long jM;
        int iD;
        if (t3 == null) {
            return b(o.i(joinOrSplitGesture), cVar);
        }
        PointF joinOrSplitPoint = joinOrSplitGesture.getJoinOrSplitPoint();
        long jG = d.g(joinOrSplitPoint.x, joinOrSplitPoint.y);
        n0 n0VarD2 = o3.d();
        int iE = (n0VarD2 == null || (g4 = n0VarD2.f۱۲۰۳۳a) == null || (nVar = g4.f۴۲۷b) == null || (rVarC = o3.c()) == null || (iD = k.d(nVar, (jM = rVarC.m(jG)), t3)) == -1) ? -1 : nVar.e(Z.c.a(jM, (nVar.b(iD) + nVar.d(iD)) / 2.0f, 1));
        if (iE == -1 || !((n0VarD = o3.d()) == null || (g3 = n0VarD.f۱۲۰۳۳a) == null || !k.b(g3, iE))) {
            return b(o.i(joinOrSplitGesture), cVar);
        }
        int iCharCount = iE;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(r13, iCharCount);
            if (!k.h(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (iE < r13.length()) {
            int iCodePointAt = Character.codePointAt(r13, iE);
            if (!k.h(iCodePointAt)) {
                break;
            }
            iE += Character.charCount(iCodePointAt);
        }
        long jU = p۰۳۶k0.c.u(iCharCount, iE);
        if (I.b(jU)) {
            m((int) (jU >> 32), " ", cVar);
        } else {
            h(jU, r13, false, cVar);
        }
        return 1;
    }

    private final int o(C c3, JoinOrSplitGesture joinOrSplitGesture, B b3, T0 t3) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    private final int p(O o3, RemoveSpaceGesture removeSpaceGesture, C۰۰۳۴f r18, T0 t3, c cVar) {
        long jF;
        int i3;
        n0 n0VarD = o3.d();
        G g3 = n0VarD != null ? n0VarD.f۱۲۰۳۳a : null;
        PointF startPoint = removeSpaceGesture.getStartPoint();
        long jG = d.g(startPoint.x, startPoint.y);
        PointF endPoint = removeSpaceGesture.getEndPoint();
        long jG2 = d.g(endPoint.x, endPoint.y);
        r rVarC = o3.c();
        if (g3 == null || rVarC == null) {
            jF = I.f۴۳۶b;
        } else {
            long jM = rVarC.m(jG);
            long jM2 = rVarC.m(jG2);
            n nVar = g3.f۴۲۷b;
            int iD = k.d(nVar, jM, t3);
            int iD2 = k.d(nVar, jM2, t3);
            if (iD != -1) {
                if (iD2 != -1) {
                    iD = Math.min(iD, iD2);
                }
                iD2 = iD;
            } else if (iD2 == -1) {
                jF = I.f۴۳۶b;
            }
            float fB = (nVar.b(iD2) + nVar.d(iD2)) / 2;
            jF = nVar.f(new Z.d(Math.min(Z.c.d(jM), Z.c.d(jM2)), fB - 0.1f, Math.max(Z.c.d(jM), Z.c.d(jM2)), fB + 0.1f), 0, B0.E.f۴۱۴a);
        }
        if (I.b(jF)) {
            return f۱۲۳۰۲a.b(o.i(removeSpaceGesture), cVar);
        }
        s sVar = new s();
        sVar.f۹۳۱۰h = -1;
        s sVar2 = new s();
        sVar2.f۹۳۱۰h = -1;
        String strC = new e("\\s+").c(r18.subSequence(I.e(jF), I.d(jF)).toString(), new p۰۴۶n.G(sVar, 22, sVar2));
        int i4 = sVar.f۹۳۱۰h;
        if (i4 == -1 || (i3 = sVar2.f۹۳۱۰h) == -1) {
            return b(o.i(removeSpaceGesture), cVar);
        }
        int i5 = (int) (jF >> 32);
        String strSubstring = strC.substring(i4, strC.length() - (I.c(jF) - sVar2.f۹۳۱۰h));
        j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        cVar.i(new r(new InterfaceC۰۲۳۴i[]{new z(i5 + i4, i5 + i3), new C۰۲۲۶a(strSubstring, 1)}));
        return 1;
    }

    private final int q(C c3, RemoveSpaceGesture removeSpaceGesture, B b3, T0 t3) {
        throw null;
    }

    private final int r(O o3, SelectGesture selectGesture, Z z3, c cVar) {
        long jF = k.f(o3, K.E(selectGesture.getSelectionArea()), G(selectGesture.getGranularity()));
        if (I.b(jF)) {
            return f۱۲۳۰۲a.b(o.i(selectGesture), cVar);
        }
        v(jF, z3, cVar);
        return 1;
    }

    private final int s(C c3, SelectGesture selectGesture, B b3) {
        K.E(selectGesture.getSelectionArea());
        G(selectGesture.getGranularity());
        throw null;
    }

    private final int t(O o3, SelectRangeGesture selectRangeGesture, Z z3, c cVar) {
        long jA = k.a(o3, K.E(selectRangeGesture.getSelectionStartArea()), K.E(selectRangeGesture.getSelectionEndArea()), G(selectRangeGesture.getGranularity()));
        if (I.b(jA)) {
            return f۱۲۳۰۲a.b(o.i(selectRangeGesture), cVar);
        }
        v(jA, z3, cVar);
        return 1;
    }

    private final int u(C c3, SelectRangeGesture selectRangeGesture, B b3) {
        K.E(selectRangeGesture.getSelectionStartArea());
        K.E(selectRangeGesture.getSelectionEndArea());
        G(selectRangeGesture.getGranularity());
        throw null;
    }

    private final void v(long j3, Z z3, c cVar) {
        int i3 = I.f۴۳۷c;
        cVar.i(new z((int) (j3 >> 32), (int) (j3 & 4294967295L)));
        if (z3 != null) {
            z3.h(true);
        }
    }

    private final void w(O o3, DeleteGesture deleteGesture, Z z3) {
        if (z3 != null) {
            long jF = k.f(o3, K.E(deleteGesture.getDeletionArea()), G(deleteGesture.getGranularity()));
            O o4 = z3.f۲۳۷d;
            if (o4 != null) {
                o4.f(jF);
            }
            O o5 = z3.f۲۳۷d;
            if (o5 != null) {
                o5.g(I.f۴۳۶b);
            }
            if (I.b(jF)) {
                return;
            }
            z3.t(false);
            z3.r(E.f۱۱۷۸۷h);
        }
    }

    private final void x(C c3, DeleteGesture deleteGesture, B b3) {
        K.E(deleteGesture.getDeletionArea());
        G(deleteGesture.getGranularity());
        throw null;
    }

    private final void y(O o3, DeleteRangeGesture deleteRangeGesture, Z z3) {
        if (z3 != null) {
            long jA = k.a(o3, K.E(deleteRangeGesture.getDeletionStartArea()), K.E(deleteRangeGesture.getDeletionEndArea()), G(deleteRangeGesture.getGranularity()));
            O o4 = z3.f۲۳۷d;
            if (o4 != null) {
                o4.f(jA);
            }
            O o5 = z3.f۲۳۷d;
            if (o5 != null) {
                o5.g(I.f۴۳۶b);
            }
            if (I.b(jA)) {
                return;
            }
            z3.t(false);
            z3.r(E.f۱۱۷۸۷h);
        }
    }

    private final void z(C c3, DeleteRangeGesture deleteRangeGesture, B b3) {
        K.E(deleteRangeGesture.getDeletionStartArea());
        K.E(deleteRangeGesture.getDeletionEndArea());
        G(deleteRangeGesture.getGranularity());
        throw null;
    }

    public final boolean A(O o3, PreviewableHandwritingGesture previewableHandwritingGesture, Z z3, CancellationSignal cancellationSignal) {
        G g3;
        F f3;
        C۰۰۳۴f r3 = o3.f۱۱۸۲۵j;
        if (r3 == null) {
            return false;
        }
        n0 n0VarD = o3.d();
        if (!r3.equals((n0VarD == null || (g3 = n0VarD.f۱۲۰۳۳a) == null || (f3 = g3.f۴۲۶a) == null) ? null : f3.f۴۱۶a)) {
            return false;
        }
        if (o.q(previewableHandwritingGesture)) {
            C(o3, o.k(previewableHandwritingGesture), z3);
        } else if (AbstractC۰۰۴۵a.q(previewableHandwritingGesture)) {
            w(o3, AbstractC۰۰۴۵a.g(previewableHandwritingGesture), z3);
        } else if (AbstractC۰۰۴۵a.v(previewableHandwritingGesture)) {
            E(o3, AbstractC۰۰۴۵a.k(previewableHandwritingGesture), z3);
        } else {
            if (!AbstractC۰۰۴۵a.x(previewableHandwritingGesture)) {
                return false;
            }
            y(o3, AbstractC۰۰۴۵a.h(previewableHandwritingGesture), z3);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new g(1, z3));
        return true;
    }

    public final boolean B(C c3, PreviewableHandwritingGesture previewableHandwritingGesture, B b3, CancellationSignal cancellationSignal) {
        if (o.q(previewableHandwritingGesture)) {
            D(c3, o.k(previewableHandwritingGesture), b3);
        } else if (AbstractC۰۰۴۵a.q(previewableHandwritingGesture)) {
            x(c3, AbstractC۰۰۴۵a.g(previewableHandwritingGesture), b3);
        } else if (AbstractC۰۰۴۵a.v(previewableHandwritingGesture)) {
            F(c3, AbstractC۰۰۴۵a.k(previewableHandwritingGesture), b3);
        } else {
            if (!AbstractC۰۰۴۵a.x(previewableHandwritingGesture)) {
                return false;
            }
            z(c3, AbstractC۰۰۴۵a.h(previewableHandwritingGesture), b3);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new p());
        return true;
    }

    public final int i(O o3, HandwritingGesture handwritingGesture, Z z3, T0 t3, c cVar) {
        G g3;
        F f3;
        C۰۰۳۴f r3 = o3.f۱۱۸۲۵j;
        if (r3 == null) {
            return 3;
        }
        n0 n0VarD = o3.d();
        if (!r3.equals((n0VarD == null || (g3 = n0VarD.f۱۲۰۳۳a) == null || (f3 = g3.f۴۲۶a) == null) ? null : f3.f۴۱۶a)) {
            return 3;
        }
        if (o.q(handwritingGesture)) {
            return r(o3, o.k(handwritingGesture), z3, cVar);
        }
        if (AbstractC۰۰۴۵a.q(handwritingGesture)) {
            return c(o3, AbstractC۰۰۴۵a.g(handwritingGesture), r3, cVar);
        }
        if (AbstractC۰۰۴۵a.v(handwritingGesture)) {
            return t(o3, AbstractC۰۰۴۵a.k(handwritingGesture), z3, cVar);
        }
        if (AbstractC۰۰۴۵a.x(handwritingGesture)) {
            return e(o3, AbstractC۰۰۴۵a.h(handwritingGesture), r3, cVar);
        }
        if (o.n(handwritingGesture)) {
            return n(o3, o.j(handwritingGesture), r3, t3, cVar);
        }
        if (AbstractC۰۰۴۵a.z(handwritingGesture)) {
            return k(o3, AbstractC۰۰۴۵a.i(handwritingGesture), t3, cVar);
        }
        if (AbstractC۰۰۴۵a.B(handwritingGesture)) {
            return p(o3, AbstractC۰۰۴۵a.j(handwritingGesture), r3, t3, cVar);
        }
        return 2;
    }

    public final int j(C c3, HandwritingGesture handwritingGesture, B b3, T0 t3) {
        if (o.q(handwritingGesture)) {
            return s(c3, o.k(handwritingGesture), b3);
        }
        if (AbstractC۰۰۴۵a.q(handwritingGesture)) {
            return d(c3, AbstractC۰۰۴۵a.g(handwritingGesture), b3);
        }
        if (AbstractC۰۰۴۵a.v(handwritingGesture)) {
            return u(c3, AbstractC۰۰۴۵a.k(handwritingGesture), b3);
        }
        if (AbstractC۰۰۴۵a.x(handwritingGesture)) {
            return f(c3, AbstractC۰۰۴۵a.h(handwritingGesture), b3);
        }
        if (o.n(handwritingGesture)) {
            return o(c3, o.j(handwritingGesture), b3, t3);
        }
        if (AbstractC۰۰۴۵a.z(handwritingGesture)) {
            return l(c3, AbstractC۰۰۴۵a.i(handwritingGesture), b3, t3);
        }
        if (AbstractC۰۰۴۵a.B(handwritingGesture)) {
            return q(c3, AbstractC۰۰۴۵a.j(handwritingGesture), b3, t3);
        }
        return 2;
    }
}
