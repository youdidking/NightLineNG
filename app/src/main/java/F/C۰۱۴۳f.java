package F;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: F.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۴۳f extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۹۹۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۹۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۹۹۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۱۹۹۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۴۳f(p۰۴۱l2.e eVar, Object obj, InterfaceC۰۸۸۲y r3, c2.d dVar) {
        super(2, dVar);
        this.f۱۹۹۴i = eVar;
        this.f۱۹۹۵j = obj;
        this.f۱۹۹۶k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۱۴۳f(this.f۱۹۹۴i, this.f۱۹۹۵j, this.f۱۹۹۶k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۱۴۳f) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۹۹۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۱۹۹۳h = 1;
            if (this.f۱۹۹۴i.invoke(this.f۱۹۹۵j, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        AbstractC۰۸۸۳z.c(this.f۱۹۹۶k, new C۰۱۴۰c());
        return Y1.n.f۶۷۷۲a;
    }
}
