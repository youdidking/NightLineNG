package p۰۷۹x;

import E.S0;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۵۴p.C۰۶۶۶a0;
import p۰۵۴p.J0;
import p۰۵۴p.O;
import p۰۵۴p.Z0;
import p۰۵۵q.l;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۹۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۹۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۱۱۹۷۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۱۱۹۷۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l f۱۱۹۷۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۱۹۷۶m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, l lVar, InterfaceC۰۱۸۲d0 r4, d dVar) {
        super(2, dVar);
        this.f۱۱۹۷۳j = eVar;
        this.f۱۱۹۷۴k = r3;
        this.f۱۱۹۷۵l = lVar;
        this.f۱۱۹۷۶m = r4;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        g0 g0Var = new g0((B2.e) this.f۱۱۹۷۳j, this.f۱۱۹۷۴k, this.f۱۱۹۷۵l, (InterfaceC۰۱۸۲d0) this.f۱۱۹۷۶m, dVar);
        g0Var.f۱۱۹۷۲i = obj;
        return g0Var;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) create((C) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۹۷۱h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            C c3 = (C) this.f۱۱۹۷۲i;
            f0 f0Var = new f0((B2.e) this.f۱۱۹۷۳j, this.f۱۱۹۷۴k, this.f۱۱۹۷۵l, null);
            S0 s3 = new S0((InterfaceC۰۱۸۲d0) this.f۱۱۹۷۶m, 5);
            this.f۱۱۹۷۱h = 1;
            O o3 = Z0.f۹۸۱۷a;
            Object objE = AbstractC۰۸۸۳z.e(new J0(c3, f0Var, s3, new C۰۶۶۶a0(c3), null), this);
            if (objE != aVar) {
                objE = nVar;
            }
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
