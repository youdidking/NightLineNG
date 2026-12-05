package p۰۴۶n;

import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۵q.l;
import p۰۵۵q.n;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: n.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۴e extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۴۲۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۱w f۹۴۲۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f۹۴۲۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۴e(C۰۶۶۱w r3, n nVar, d dVar) {
        super(2, dVar);
        this.f۹۴۲۴i = r3;
        this.f۹۴۲۵j = nVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۴۴e(this.f۹۴۲۴i, this.f۹۴۲۵j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۴۴e) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۴۲۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            l lVar = this.f۹۴۲۴i.f۹۵۳۳w;
            if (lVar != null) {
                this.f۹۴۲۳h = 1;
                if (lVar.b(this.f۹۴۲۵j, this) == aVar) {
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
