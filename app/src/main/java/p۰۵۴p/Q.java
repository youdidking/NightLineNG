package p۰۵۴p;

import F.r;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۶n.G;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۷۴۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۴۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f۹۷۴۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ U f۹۷۴۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(L l3, U u3, d dVar) {
        super(2, dVar);
        this.f۹۷۴۴j = l3;
        this.f۹۷۴۵k = u3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        Q q3 = new Q((L) this.f۹۷۴۴j, this.f۹۷۴۵k, dVar);
        q3.f۹۷۴۳i = obj;
        return q3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q) create((r) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۴۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            G g3 = new G((r) this.f۹۷۴۳i, 3, this.f۹۷۴۵k);
            this.f۹۷۴۲h = 1;
            if (this.f۹۷۴۴j.invoke(g3, this) == aVar) {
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
