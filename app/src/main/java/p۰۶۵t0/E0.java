package p۰۶۵t0;

import B1.c;
import H.C۰۱۸۱d;
import H.Z0;
import c2.d;
import p۰۱۱d2.a;
import p۰۳۸l.H;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.h0;
import p۰۸۷z.e;
import p۰۸۷z.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z0 f۱۱۰۶۶a = new Z0(N.f۱۱۱۱۷L);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(u uVar, e eVar, d dVar) {
        C0 c3;
        if (dVar instanceof C0) {
            c3 = (C0) dVar;
            int i3 = c3.f۱۱۰۲۵i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3.f۱۱۰۲۵i = i3 - Integer.MIN_VALUE;
            } else {
                c3 = new C0(dVar);
            }
        } else {
            c3 = new C0(dVar);
        }
        Object obj = c3.f۱۱۰۲۴h;
        a aVar = a.f۸۰۵۰h;
        int i4 = c3.f۱۱۰۲۵i;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            throw new c();
        }
        Y0.d.T(obj);
        if (!uVar.f۶۴۷۰h.f۶۴۸۲t) {
            throw new IllegalArgumentException("establishTextInputSession called from an unattached node".toString());
        }
        h0 h0VarU = AbstractC۰۷۷۲g.u(uVar);
        P.e eVar2 = (P.e) AbstractC۰۷۷۲g.t(uVar).f۱۰۴۶۸A;
        eVar2.getClass();
        H.h(C۰۱۸۱d.P(eVar2, f۱۱۰۶۶a));
        c3.f۱۱۰۲۵i = 1;
        b(h0VarU, eVar, c3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(h0 h0Var, e eVar, d dVar) {
        D0 d3;
        if (dVar instanceof D0) {
            d3 = (D0) dVar;
            int i3 = d3.f۱۱۰۲۹i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d3.f۱۱۰۲۹i = i3 - Integer.MIN_VALUE;
            } else {
                d3 = new D0(dVar);
            }
        } else {
            d3 = new D0(dVar);
        }
        Object obj = d3.f۱۱۰۲۸h;
        a aVar = a.f۸۰۵۰h;
        int i4 = d3.f۱۱۰۲۹i;
        if (i4 == 0) {
            Y0.d.T(obj);
            d3.f۱۱۰۲۹i = 1;
            ((C۰۸۴۵t) h0Var).I(eVar, d3);
        } else {
            if (i4 == 1) {
                Y0.d.T(obj);
                throw new c();
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            throw new c();
        }
    }
}
