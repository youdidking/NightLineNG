package E1;

import H1.x;
import I1.L;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class u extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۸۶۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۸۷۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ x f۱۸۷۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f۱۸۷۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, List list, c2.d dVar) {
        super(2, dVar);
        this.f۱۸۷۱j = xVar;
        this.f۱۸۷۲k = list;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        u uVar = new u(this.f۱۸۷۱j, this.f۱۸۷۲k, dVar);
        uVar.f۱۸۷۰i = obj;
        return uVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۸۶۹h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                x xVar = this.f۱۸۷۱j;
                List list = this.f۱۸۷۲k;
                this.f۱۸۶۹h = 1;
                if (xVar.b(list, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            objS = nVar;
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("Node save failed: ", thA.getMessage(), L.f۳۵۲۶a, "APP");
        }
        return nVar;
    }
}
