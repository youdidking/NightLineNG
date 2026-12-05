package p۰۶۵t0;

import H.A0;
import H.B0;
import H.C۰۱۸۱d;
import H.C۰۲۲۳y0;
import Y1.n;
import android.view.View;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.u;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;
import p۰۷۸w2.n0;
import p۰۹۰z2.T;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۲۳۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۲۳۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۱۱۲۴۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ B0 f۱۱۲۴۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۵۰۶t f۱۱۲۴۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i1 f۱۱۲۴۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f۱۱۲۴۴n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(u uVar, B0 b3, InterfaceC۰۵۰۶t r3, i1 i1Var, View view, d dVar) {
        super(2, dVar);
        this.f۱۱۲۴۰j = uVar;
        this.f۱۱۲۴۱k = b3;
        this.f۱۱۲۴۲l = r3;
        this.f۱۱۲۴۳m = i1Var;
        this.f۱۱۲۴۴n = view;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        h1 h1Var = new h1(this.f۱۱۲۴۰j, this.f۱۱۲۴۱k, this.f۱۱۲۴۲l, this.f۱۱۲۴۳m, this.f۱۱۲۴۴n, dVar);
        h1Var.f۱۱۲۳۹i = obj;
        return h1Var;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h1) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        X x3;
        n0 n0VarR;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۲۳۸h;
        n nVar = n.f۶۷۷۲a;
        i1 i1Var = this.f۱۱۲۴۳m;
        InterfaceC۰۵۰۶t r5 = this.f۱۱۲۴۲l;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x3 = (X) this.f۱۱۲۳۹i;
            try {
                Y0.d.T(obj);
                if (x3 != null) {
                    x3.b(null);
                }
                r5.e().f(i1Var);
                return nVar;
            } catch (Throwable th) {
                th = th;
                if (x3 != null) {
                    x3.b(null);
                }
                r5.e().f(i1Var);
                throw th;
            }
        }
        Y0.d.T(obj);
        InterfaceC۰۸۸۲y r12 = (InterfaceC۰۸۸۲y) this.f۱۱۲۳۹i;
        try {
            C۰۸۵۸z0 r3 = (C۰۸۵۸z0) this.f۱۱۲۴۰j.f۹۳۱۲h;
            if (r3 != null) {
                T tA = l1.a(this.f۱۱۲۴۴n.getContext().getApplicationContext());
                r3.f۱۱۴۵۱h.i(((Number) tA.getValue()).floatValue());
                n0VarR = AbstractC۰۸۸۳z.r(r12, null, 0, new g1(tA, r3, null), 3);
            } else {
                n0VarR = null;
            }
            try {
                B0 b3 = this.f۱۱۲۴۱k;
                this.f۱۱۲۳۹i = n0VarR;
                this.f۱۱۲۳۸h = 1;
                b3.getClass();
                Object objZ = AbstractC۰۸۸۳z.z(b3.f۲۵۶۲a, new C۰۲۲۳y0(b3, new A0(b3, null), C۰۱۸۱d.I(getContext()), null), this);
                if (objZ != aVar) {
                    objZ = nVar;
                }
                if (objZ != aVar) {
                    objZ = nVar;
                }
                if (objZ == aVar) {
                    return aVar;
                }
                x3 = n0VarR;
                if (x3 != null) {
                    x3.b(null);
                }
                r5.e().f(i1Var);
                return nVar;
            } catch (Throwable th2) {
                x3 = n0VarR;
                th = th2;
                if (x3 != null) {
                    x3.b(null);
                }
                r5.e().f(i1Var);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            x3 = null;
        }
    }
}
