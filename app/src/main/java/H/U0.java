package H;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public final class U0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۷۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۷۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c2.i f۲۷۰۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۶e f۲۷۰۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(c2.i iVar, InterfaceC۰۹۱۶e r3, c2.d dVar) {
        super(2, dVar);
        this.f۲۷۰۵j = iVar;
        this.f۲۷۰۶k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        U0 u3 = new U0(this.f۲۷۰۵j, this.f۲۷۰۶k, dVar);
        u3.f۲۷۰۴i = obj;
        return u3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U0) create((C۰۲۰۸q0) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۷۰۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۲۰۸q0 r7 = (C۰۲۰۸q0) this.f۲۷۰۴i;
            c2.j jVar = c2.j.f۷۹۱۸h;
            c2.i iVar = this.f۲۷۰۵j;
            boolean zA = p۰۴۵m2.j.a(iVar, jVar);
            InterfaceC۰۹۱۶e r5 = this.f۲۷۰۶k;
            if (zA) {
                S0 s3 = new S0(r7, 0);
                this.f۲۷۰۳h = 1;
                if (r5.k(s3, this) == aVar) {
                    return aVar;
                }
            } else {
                T0 t3 = new T0(r5, r7, null);
                this.f۲۷۰۳h = 2;
                if (AbstractC۰۸۸۳z.z(iVar, t3, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
