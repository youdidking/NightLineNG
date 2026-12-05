package p۰۶۴t;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۶n.Z;
import p۰۶۱s.v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class C extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۰۹۰۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۹۰۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۹۰۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d3, int i3, d dVar) {
        super(2, dVar);
        this.f۱۰۹۰۳i = d3;
        this.f۱۰۹۰۴j = i3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C(this.f۱۰۹۰۳i, this.f۱۰۹۰۴j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۰۹۰۲h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            p۰۶۱s.d dVar = this.f۱۰۹۰۳i.f۱۰۹۰۸v;
            this.f۱۰۹۰۲h = 1;
            dVar.getClass();
            s sVar = v.f۱۰۴۳۶w;
            v vVar = dVar.f۱۰۳۲۶a;
            vVar.getClass();
            Object objE = vVar.e(Z.f۹۳۸۵h, new p۰۶۱s.s(vVar, this.f۱۰۹۰۴j, 0, null), this);
            if (objE != aVar) {
                objE = nVar;
            }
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
