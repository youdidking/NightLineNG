package p۰۸۷z;

import B1.c;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۶۵t0.E0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class t extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۳۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f۱۲۳۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f۱۲۳۰۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, e eVar, d dVar) {
        super(2, dVar);
        this.f۱۲۳۰۸i = uVar;
        this.f۱۲۳۰۹j = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new t(this.f۱۲۳۰۸i, (e) this.f۱۲۳۰۹j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((t) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۳۰۷h;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            throw new c();
        }
        Y0.d.T(obj);
        this.f۱۲۳۰۷h = 1;
        E0.a(this.f۱۲۳۰۸i, (e) this.f۱۲۳۰۹j, this);
        return aVar;
    }
}
