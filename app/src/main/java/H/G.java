package H;

import java.io.Serializable;
import p۰۵۶q0.InterfaceC۰۷۲۱f;
import p۰۵۸r.C۰۷۶۳x;

/* JADX INFO: loaded from: classes.dex */
public final class G extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۵۹۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۲۶۰۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۲۶۰۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۲۶۰۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۲۶۰۳m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(Object obj, Object obj2, int i3, Serializable serializable, int i4) {
        super(1);
        this.f۲۵۹۹i = i4;
        this.f۲۶۰۱k = obj;
        this.f۲۶۰۲l = obj2;
        this.f۲۶۰۰j = i3;
        this.f۲۶۰۳m = serializable;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۲۵۹۹i) {
            case 0:
                if (obj == ((H) this.f۲۶۰۱k)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself".toString());
                }
                if (obj instanceof R.w) {
                    int i3 = ((P.c) this.f۲۶۰۲l).f۶۱۱۸a - this.f۲۶۰۰j;
                    p۰۳۱j.v vVar = (p۰۳۱j.v) this.f۲۶۰۳m;
                    int iC = vVar.c(obj);
                    vVar.g(Math.min(i3, iC >= 0 ? vVar.f۸۶۳۶c[iC] : Integer.MAX_VALUE), obj);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                InterfaceC۰۷۲۱f r11 = (InterfaceC۰۷۲۱f) obj;
                boolean zI = Y.d.I((Y.s) this.f۲۶۰۱k, (Y.s) this.f۲۶۰۲l, this.f۲۶۰۰j, (B2.q) ((p۰۴۱l2.c) this.f۲۶۰۳m));
                Boolean boolValueOf = Boolean.valueOf(zI);
                if (zI || !r11.a()) {
                    return boolValueOf;
                }
                return null;
            case 2:
                InterfaceC۰۷۲۱f r12 = (InterfaceC۰۷۲۱f) obj;
                boolean zH = Y.d.H(this.f۲۶۰۰j, (B2.q) ((p۰۴۱l2.c) this.f۲۶۰۳m), (Y.s) this.f۲۶۰۱k, (Z.d) this.f۲۶۰۲l);
                Boolean boolValueOf2 = Boolean.valueOf(zH);
                if (zH || !r12.a()) {
                    return boolValueOf2;
                }
                return null;
            case 3:
                p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
                p۰۵۶q0.P[] pArr = (p۰۵۶q0.P[]) this.f۲۶۰۱k;
                int length = pArr.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    p۰۵۶q0.P p3 = pArr[i4];
                    int i6 = i5 + 1;
                    p۰۴۵m2.j.c(p3);
                    Object objQ = p3.q();
                    p۰۵۸r.Q q3 = objQ instanceof p۰۵۸r.Q ? (p۰۵۸r.Q) objQ : null;
                    p۰۵۸r.T t3 = (p۰۵۸r.T) this.f۲۶۰۲l;
                    t3.getClass();
                    C۰۷۶۳x r9 = q3 != null ? q3.f۱۰۱۶۸c : null;
                    int i7 = this.f۲۶۰۰j;
                    p۰۵۶q0.O.d(o3, p3, ((int[]) this.f۲۶۰۳m)[i5], r9 != null ? r9.a(i7 - p3.f۱۰۰۴۵i, N0.k.f۴۶۰۷h) : t3.f۱۰۱۷۱b.a(0, i7 - p3.f۱۰۰۴۵i));
                    i4++;
                    i5 = i6;
                }
                return Y1.n.f۶۷۷۲a;
            case 4:
                p۰۵۶q0.O o4 = (p۰۵۶q0.O) obj;
                p۰۷۹x.G g3 = (p۰۷۹x.G) this.f۲۶۰۲l;
                int i8 = g3.f۱۱۷۹۵c;
                p۰۷۹x.n0 n0Var = (p۰۷۹x.n0) g3.f۱۱۷۹۷e.invoke();
                B0.G g4 = n0Var != null ? n0Var.f۱۲۰۳۳a : null;
                boolean z3 = ((p۰۵۶q0.J) this.f۲۶۰۱k).getLayoutDirection() == N0.k.f۴۶۰۸i;
                p۰۵۶q0.P p4 = (p۰۵۶q0.P) this.f۲۶۰۳m;
                Z.d dVarH = p۰۷۹x.L.h((p۰۵۶q0.J) this.f۲۶۰۱k, i8, g3.f۱۱۷۹۶d, g4, z3, p4.f۱۰۰۴۴h);
                p۰۵۴p.X x3 = p۰۵۴p.X.f۹۷۹۶i;
                int i9 = p4.f۱۰۰۴۴h;
                p۰۷۹x.l0 l0Var = g3.f۱۱۷۹۴b;
                l0Var.b(x3, dVarH, this.f۲۶۰۰j, i9);
                p۰۵۶q0.O.f(o4, p4, Math.round(-l0Var.f۱۲۰۰۷a.h()), 0);
                return Y1.n.f۶۷۷۲a;
            default:
                p۰۵۶q0.O o5 = (p۰۵۶q0.O) obj;
                p۰۷۹x.q0 q0Var = (p۰۷۹x.q0) this.f۲۶۰۲l;
                int i10 = q0Var.f۱۲۰۸۳c;
                p۰۷۹x.n0 n0Var2 = (p۰۷۹x.n0) q0Var.f۱۲۰۸۵e.invoke();
                B0.G g5 = n0Var2 != null ? n0Var2.f۱۲۰۳۳a : null;
                p۰۵۶q0.P p5 = (p۰۵۶q0.P) this.f۲۶۰۳m;
                Z.d dVarH2 = p۰۷۹x.L.h((p۰۵۶q0.J) this.f۲۶۰۱k, i10, q0Var.f۱۲۰۸۴d, g5, false, p5.f۱۰۰۴۴h);
                p۰۵۴p.X x4 = p۰۵۴p.X.f۹۷۹۵h;
                int i11 = p5.f۱۰۰۴۵i;
                p۰۷۹x.l0 l0Var2 = q0Var.f۱۲۰۸۲b;
                l0Var2.b(x4, dVarH2, this.f۲۶۰۰j, i11);
                p۰۵۶q0.O.f(o5, p5, 0, Math.round(-l0Var2.f۱۲۰۰۷a.h()));
                return Y1.n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(Object obj, Object obj2, Object obj3, int i3, int i4) {
        super(1);
        this.f۲۵۹۹i = i4;
        this.f۲۶۰۱k = obj;
        this.f۲۶۰۲l = obj2;
        this.f۲۶۰۳m = obj3;
        this.f۲۶۰۰j = i3;
    }
}
