package E;

import F.C۰۱۵۵s;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class A0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۹۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D1 f۸۹۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۸۹۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(D1 d3, float f3, c2.d dVar) {
        super(2, dVar);
        this.f۸۹۱i = d3;
        this.f۸۹۲j = f3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new A0(this.f۸۹۱i, this.f۸۹۲j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۸۹۰h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۸۹۰h = 1;
            C۰۱۵۵s r7 = this.f۸۹۱i.f۹۲۲c;
            Object value = r7.f۲۰۴۲g.getValue();
            float fG = r7.g();
            float f3 = this.f۸۹۲j;
            Object objC = r7.c(fG, f3, value);
            if (!((Boolean) r7.f۲۰۳۹d.i(objC)).booleanValue() ? (objB = androidx.compose.material3.internal.a.b(r7, value, f3, this)) != aVar : (objB = androidx.compose.material3.internal.a.b(r7, objC, f3, this)) != aVar) {
                objB = nVar;
            }
            if (objB != aVar) {
                objB = nVar;
            }
            if (objB == aVar) {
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
