package p۰۴۶n;

import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۵q.l;
import p۰۵۵q.n;
import p۰۵۵q.o;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: n.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۵f extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۴۲۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۱w f۹۴۲۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f۹۴۳۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۵f(C۰۶۶۱w r3, n nVar, d dVar) {
        super(2, dVar);
        this.f۹۴۲۹i = r3;
        this.f۹۴۳۰j = nVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۴۵f(this.f۹۴۲۹i, this.f۹۴۳۰j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۴۵f) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۴۲۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            l lVar = this.f۹۴۲۹i.f۹۵۳۳w;
            if (lVar != null) {
                o oVar = new o(this.f۹۴۳۰j);
                this.f۹۴۲۸h = 1;
                if (lVar.b(oVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
