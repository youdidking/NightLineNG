package H1;

import p۰۲۲g1.InterfaceC۰۵۶۹i;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: renamed from: H1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۳۹d extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۱۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۵۶۹i f۳۱۵۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۳۹d(InterfaceC۰۵۶۹i r3, c2.d dVar) {
        super(2, dVar);
        this.f۳۱۵۸i = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۲۳۹d(this.f۳۱۵۸i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۳۹d) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۱۵۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۹۱۶e r4 = this.f۳۱۵۸i.a();
            this.f۳۱۵۷h = 1;
            obj = p۰۹۰z2.H.j(r4, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return obj;
    }
}
