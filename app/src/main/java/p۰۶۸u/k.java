package p۰۶۸u;

import B.e0;
import B0.E;
import B0.G;
import B0.I;
import B0.n;
import H.C۰۲۰۷q;
import T.p;
import Z.d;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.room.u;
import java.util.Arrays;
import p۰۱۱d2.a;
import p۰۳۶k0.c;
import p۰۵۶q0.r;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.b0;
import p۰۶۵t0.T0;
import p۰۷۹x.O;
import p۰۷۹x.n0;
import p۰۸۸z0.j;
import p۰۸۸z0.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final long a(O o3, d dVar, d dVar2, int i3) {
        long jF = f(o3, dVar, i3);
        if (!I.b(jF)) {
            long jF2 = f(o3, dVar2, i3);
            if (!I.b(jF2)) {
                int i4 = (int) (jF >> 32);
                int i5 = (int) (jF2 & 4294967295L);
                return c.u(Math.min(i4, i4), Math.max(i5, i5));
            }
        }
        return I.f۴۳۶b;
    }

    public static final boolean b(G g3, int i3) {
        int iE = g3.e(i3);
        if (i3 == g3.h(iE) || i3 == g3.d(iE, false)) {
            if (g3.i(i3) == g3.a(i3)) {
                return false;
            }
        } else if (g3.a(i3) == g3.a(i3 - 1)) {
            return false;
        }
        return true;
    }

    public static void c(StringBuilder sb, Object obj, p۰۴۱l2.c cVar) {
        CharSequence charSequenceValueOf;
        if (cVar == null) {
            if (!(obj == null ? true : obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    sb.append(((Character) obj).charValue());
                    return;
                }
                charSequenceValueOf = String.valueOf(obj);
            }
            sb.append(charSequenceValueOf);
        }
        obj = cVar.i(obj);
        charSequenceValueOf = (CharSequence) obj;
        sb.append(charSequenceValueOf);
    }

    public static final int d(n nVar, long j3, T0 t3) {
        float fC = t3 != null ? t3.c() : 0.0f;
        int iC = nVar.c(Z.c.e(j3));
        if (Z.c.e(j3) < nVar.d(iC) - fC || Z.c.e(j3) > nVar.b(iC) + fC || Z.c.d(j3) < (-fC) || Z.c.d(j3) > nVar.f۴۸۹d + fC) {
            return -1;
        }
        return iC;
    }

    public static final Object e(j jVar, t tVar) {
        Object obj = jVar.f۱۲۳۸۹h.get(tVar);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static final long f(O o3, d dVar, int i3) {
        G g3;
        n0 n0VarD = o3.d();
        n nVar = (n0VarD == null || (g3 = n0VarD.f۱۲۰۳۳a) == null) ? null : g3.f۴۲۷b;
        r rVarC = o3.c();
        return (nVar == null || rVarC == null) ? I.f۴۳۶b : nVar.f(dVar.i(rVarC.m(0L)), i3, E.f۴۱۵b);
    }

    public static final boolean g(int i3) {
        int type = Character.getType(i3);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean h(int i3) {
        return Character.isWhitespace(i3) || i3 == 160;
    }

    public static final boolean i(int i3) {
        int type;
        return (!h(i3) || (type = Character.getType(i3)) == 14 || type == 13 || i3 == 10) ? false : true;
    }

    public static final Cursor j(u uVar, p۰۸۵y1.d dVar) {
        p۰۴۵m2.j.f(uVar, "db");
        p۰۴۵m2.j.f(dVar, "sqLiteQuery");
        return uVar.query(dVar, (CancellationSignal) null);
    }

    public static final Object k(InterfaceC۰۷۷۸m r4, d dVar, c2.d dVar2) {
        a aVar;
        Object objA;
        boolean z3 = ((p) r4).f۶۴۷۰h.f۶۴۸۲t;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (!z3) {
            return nVar;
        }
        b0 b0VarS = AbstractC۰۷۷۲g.s(r4);
        if (((p) r4).f۶۴۷۰h.f۶۴۸۲t) {
            a jVar = (a) AbstractC۰۷۷۲g.j(r4, i.f۱۱۵۵۷w);
            if (jVar == null) {
                jVar = new j(r4);
            }
            aVar = jVar;
        } else {
            aVar = null;
        }
        return (aVar != null && (objA = aVar.A(b0VarS, new e0(dVar, 15, b0VarS), dVar2)) == a.f۸۰۵۰h) ? objA : nVar;
    }

    public static final String l(int i3, C۰۲۰۷q r3) {
        r3.l(AndroidCompositionLocals_androidKt.f۷۲۴۶a);
        return ((Context) r3.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b)).getResources().getString(i3);
    }

    public static final String m(int i3, Object[] objArr, C۰۲۰۷q r3) {
        r3.l(AndroidCompositionLocals_androidKt.f۷۲۴۶a);
        return ((Context) r3.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b)).getResources().getString(i3, Arrays.copyOf(objArr, objArr.length));
    }
}
