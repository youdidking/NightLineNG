package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۶n.G;

/* JADX INFO: renamed from: p.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۸۶k0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۸۹۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۸۹۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f۹۸۹۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A0 f۹۸۹۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۸۶k0(L l3, A0 a1, d dVar) {
        super(2, dVar);
        this.f۹۸۹۴j = l3;
        this.f۹۸۹۵k = a1;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۸۶k0 r3 = new C۰۶۸۶k0((L) this.f۹۸۹۴j, this.f۹۸۹۵k, dVar);
        r3.f۹۸۹۳i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۸۶k0) create((C۰۷۱۱x0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۸۹۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            G g3 = new G((C۰۷۱۱x0) this.f۹۸۹۳i, 4, this.f۹۸۹۵k);
            this.f۹۸۹۲h = 1;
            if (this.f۹۸۹۴j.invoke(g3, this) == aVar) {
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
