package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.h;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۳m0.A;
import p۰۴۳m0.i;
import p۰۴۳m0.r;
import p۰۴۵m2.u;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class V0 extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۷۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۷۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۹۷۷۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f۹۷۷۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۹۷۷۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u f۹۷۷۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۷۷۸o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(InterfaceC۰۸۸۲y r3, c cVar, c cVar2, u uVar, C۰۶۶۶a0 r5, d dVar) {
        super(dVar);
        this.f۹۷۷۴k = r3;
        this.f۹۷۷۵l = cVar;
        this.f۹۷۷۶m = cVar2;
        this.f۹۷۷۷n = uVar;
        this.f۹۷۷۸o = r5;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        V0 v3 = new V0(this.f۹۷۷۴k, this.f۹۷۷۵l, this.f۹۷۷۶m, this.f۹۷۷۷n, this.f۹۷۷۸o, dVar);
        v3.f۹۷۷۳j = obj;
        return v3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((V0) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۷۲i;
        if (i3 == 0) {
            Y0.d.T(obj);
            A a3 = (A) this.f۹۷۷۳j;
            this.f۹۷۷۲i = 1;
            obj = Z0.e(a3, i.f۹۲۳۹i, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        r rVar = (r) obj;
        n nVar = n.f۶۷۷۲a;
        InterfaceC۰۸۸۲y r3 = this.f۹۷۷۴k;
        C۰۶۶۶a0 r5 = this.f۹۷۷۸o;
        if (rVar != null) {
            rVar.a();
            AbstractC۰۸۸۳z.r(r3, null, 0, new T0(r5, null), 3);
            this.f۹۷۷۵l.i(new Z.c(rVar.f۹۲۵۳c));
            return nVar;
        }
        AbstractC۰۸۸۳z.r(r3, null, 0, new U0(r5, null), 3);
        c cVar = this.f۹۷۷۶m;
        if (cVar == null) {
            return null;
        }
        cVar.i(new Z.c(((r) this.f۹۷۷۷n.f۹۳۱۲h).f۹۲۵۳c));
        return nVar;
    }
}
