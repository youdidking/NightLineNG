package D;

import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: D.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۵۵c extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۵۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f۷۵۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۰۵۶d f۷۵۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۵۵q.n f۷۵۳k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۵۵c(p pVar, C۰۰۵۶d r3, p۰۵۵q.n nVar, c2.d dVar) {
        super(2, dVar);
        this.f۷۵۱i = pVar;
        this.f۷۵۲j = r3;
        this.f۷۵۳k = nVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۰۵۵c(this.f۷۵۱i, this.f۷۵۲j, this.f۷۵۳k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۰۵۵c) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۵۰h;
        p۰۵۵q.n nVar = this.f۷۵۳k;
        C۰۰۵۶d r4 = this.f۷۵۲j;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                p pVar = this.f۷۵۱i;
                this.f۷۵۰h = 1;
                if (pVar.a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            r4.f۷۵۴E.g(nVar);
            AbstractC۰۷۷۲g.m(r4);
            return Y1.n.f۶۷۷۲a;
        } catch (Throwable th) {
            r4.f۷۵۴E.g(nVar);
            AbstractC۰۷۷۲g.m(r4);
            throw th;
        }
    }
}
