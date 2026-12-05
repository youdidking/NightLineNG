package p۰۷۹x;

import B0.C۰۰۳۴f;
import B0.I;
import G0.C۰۱۷۲l;
import H.C۰۲۱۵u0;
import H.C۰۲۱۶v;
import H0.A;
import H0.C۰۲۲۶a;
import H0.C۰۲۳۱f;
import H0.G;
import H0.l;
import Y.g;
import Y1.n;
import Z1.o;
import androidx.compose.ui.focus.b;
import java.util.List;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۵۶q0.r;
import p۰۶۵t0.C۰۸۳۱l0;
import p۰۶۵t0.P0;

/* JADX INFO: renamed from: x.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۰۰q extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۸۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O f۱۲۰۸۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۹۰۰q(O o3, int i3) {
        super(1);
        this.f۱۲۰۸۰i = i3;
        this.f۱۲۰۸۱j = o3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        c cVar;
        n nVar;
        P0 p0;
        boolean z3 = false;
        n nVar2 = null;
        n nVar3 = n.f۶۷۷۲a;
        O o3 = this.f۱۲۰۸۱j;
        switch (this.f۱۲۰۸۰i) {
            case 0:
                r rVar = (r) obj;
                n0 n0VarD = o3.d();
                if (n0VarD != null) {
                    n0VarD.f۱۲۰۳۵c = rVar;
                }
                return nVar3;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                o3.f۱۱۸۳۲q.setValue(bool);
                return nVar3;
            case 2:
                List list = (List) obj;
                if (o3.d() != null) {
                    n0 n0VarD2 = o3.d();
                    j.c(n0VarD2);
                    list.add(n0VarD2.f۱۲۰۳۳a);
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 3:
                C۰۰۳۴f r12 = (C۰۰۳۴f) obj;
                G g3 = o3.f۱۱۸۲۰e;
                C۰۹۰۰q r8 = o3.f۱۱۸۳۵t;
                if (g3 != null) {
                    A aR = o3.f۱۱۸۱۹d.r(o.S(new C۰۲۳۱f(), new C۰۲۲۶a(r12, 1)));
                    g3.a(null, aR);
                    r8.i(aR);
                    nVar2 = nVar3;
                }
                if (nVar2 == null) {
                    String str = r12.f۴۶۳a;
                    int length = str.length();
                    r8.i(new A(str, p۰۳۶k0.c.u(length, length), 4));
                }
                return Boolean.TRUE;
            case 4:
                int i3 = ((l) obj).f۲۹۸۷a;
                C۰۱۷۲l r6 = o3.f۱۱۸۳۳r;
                r6.getClass();
                if (l.a(i3, 7)) {
                    cVar = r6.l().f۱۱۸۰۳a;
                } else if (l.a(i3, 2)) {
                    cVar = r6.l().f۱۱۸۰۴b;
                } else if (l.a(i3, 6)) {
                    cVar = r6.l().f۱۱۸۰۵c;
                } else if (l.a(i3, 5)) {
                    cVar = r6.l().f۱۱۸۰۶d;
                } else if (l.a(i3, 3)) {
                    cVar = r6.l().f۱۱۸۰۷e;
                } else if (l.a(i3, 4)) {
                    cVar = r6.l().f۱۱۸۰۸f;
                } else {
                    if (!(l.a(i3, 1) ? true : l.a(i3, 0))) {
                        throw new IllegalStateException("invalid ImeAction".toString());
                    }
                    cVar = null;
                }
                if (cVar != null) {
                    cVar.i(r6);
                    nVar = nVar3;
                } else {
                    nVar = null;
                }
                if (nVar == null) {
                    if (l.a(i3, 6)) {
                        g gVar = (g) r6.f۲۴۴۳d;
                        if (gVar == null) {
                            j.j("focusManager");
                            throw null;
                        }
                        ((b) gVar).d(1);
                    } else if (l.a(i3, 5)) {
                        g gVar2 = (g) r6.f۲۴۴۳d;
                        if (gVar2 == null) {
                            j.j("focusManager");
                            throw null;
                        }
                        ((b) gVar2).d(2);
                    } else if (l.a(i3, 7) && (p0 = (P0) r6.f۲۴۴۱b) != null) {
                        ((C۰۸۳۱l0) p0).a();
                    }
                }
                return nVar3;
            default:
                A a3 = (A) obj;
                String str2 = a3.f۲۹۱۹a.f۴۶۳a;
                C۰۰۳۴f r3 = o3.f۱۱۸۲۵j;
                if (!j.a(str2, r3 != null ? r3.f۴۶۳a : null)) {
                    o3.f۱۱۸۲۶k.setValue(E.f۱۱۷۸۷h);
                }
                long j3 = I.f۴۳۶b;
                o3.g(j3);
                o3.f(j3);
                o3.f۱۱۸۳۴s.i(a3);
                C۰۲۱۵u0 r13 = o3.f۱۱۸۱۷b;
                C۰۲۱۶v r4 = r13.f۲۸۶۱b;
                if (r4 != null) {
                    r4.q(r13, null);
                }
                return nVar3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۰۰q(O o3, p۰۸۸z0.j jVar) {
        super(1);
        this.f۱۲۰۸۰i = 3;
        this.f۱۲۰۸۱j = o3;
    }
}
