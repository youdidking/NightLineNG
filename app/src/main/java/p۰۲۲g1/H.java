package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class H extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۳۱۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f۸۳۱۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۵۶۳c f۸۳۱۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(e eVar, C۰۵۶۳c r3, d dVar) {
        super(2, dVar);
        this.f۸۳۱۸i = eVar;
        this.f۸۳۱۹j = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new H(this.f۸۳۱۸i, this.f۸۳۱۹j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۱۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            Object obj2 = this.f۸۳۱۹j.f۸۳۸۵b;
            this.f۸۳۱۷h = 1;
            obj = this.f۸۳۱۸i.invoke(obj2, this);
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
