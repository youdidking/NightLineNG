package p۰۵۴p;

import A2.y;
import E.C۰۱۰۳o;
import I1.Q;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۴۶n.G;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class H extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۶۸۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۶۸۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ N f۹۶۸۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(N n3, d dVar) {
        super(2, dVar);
        this.f۹۶۸۲j = n3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        H h3 = new H(this.f۹۶۸۲j, dVar);
        h3.f۹۶۸۱i = obj;
        return h3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H) create((C) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۶۸۰h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C c3 = (C) this.f۹۶۸۱i;
            Q q3 = new Q();
            N n3 = this.f۹۶۸۲j;
            F f3 = new F(n3, c3, new y(12, n3), new G(q3, 2, n3), new G(n3, 0), new G(n3, 1), new C۰۱۰۳o(q3, 7, n3), null);
            this.f۹۶۸۰h = 1;
            if (AbstractC۰۸۸۳z.e(f3, this) == aVar) {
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
