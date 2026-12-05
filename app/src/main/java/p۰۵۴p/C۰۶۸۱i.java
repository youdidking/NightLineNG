package p۰۵۴p;

import B2.q;
import E.C۰۱۳۶z0;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.X;

/* JADX INFO: renamed from: p.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۸۱i extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۸۶۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۸۶۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ d1 f۹۸۶۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۶۸۵k f۹۸۶۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۷۱d f۹۸۷۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ X f۹۸۷۱m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۸۱i(d1 d1Var, C۰۶۸۵k r3, InterfaceC۰۶۷۱d r4, X x3, d dVar) {
        super(2, dVar);
        this.f۹۸۶۸j = d1Var;
        this.f۹۸۶۹k = r3;
        this.f۹۸۷۰l = r4;
        this.f۹۸۷۱m = x3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۸۱i r6 = new C۰۶۸۱i(this.f۹۸۶۸j, this.f۹۸۶۹k, this.f۹۸۷۰l, this.f۹۸۷۱m, dVar);
        r6.f۹۸۶۷i = obj;
        return r6;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۸۱i) create((C۰۷۱۱x0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۸۶۶h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۷۱۱x0 r9 = (C۰۷۱۱x0) this.f۹۸۶۷i;
            C۰۶۸۵k r3 = this.f۹۸۶۹k;
            InterfaceC۰۶۷۱d r4 = this.f۹۸۷۰l;
            float fI0 = C۰۶۸۵k.I0(r3, r4);
            d1 d1Var = this.f۹۸۶۸j;
            d1Var.f۹۸۴۷e = fI0;
            q qVar = new q(r3, this.f۹۸۷۱m, r9, 12);
            C۰۱۳۶z0 r10 = new C۰۱۳۶z0(r3, d1Var, r4, 4);
            this.f۹۸۶۶h = 1;
            if (d1Var.a(qVar, r10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return n.f۶۷۷۲a;
    }
}
