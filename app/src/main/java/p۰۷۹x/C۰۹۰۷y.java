package p۰۷۹x;

import B.Z;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۵۴p.Z0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: x.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۰۷y extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۱۲۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C f۱۲۱۲۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Z f۱۲۱۳۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۰۷y(C c3, Z z3, d dVar) {
        super(2, dVar);
        this.f۱۲۱۲۹i = c3;
        this.f۱۲۱۳۰j = z3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۹۰۷y(this.f۱۲۱۲۹i, this.f۱۲۱۳۰j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۹۰۷y) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۱۲۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۸۹۴k r5 = new C۰۸۹۴k(this.f۱۲۱۳۰j, 1);
            this.f۱۲۱۲۸h = 1;
            if (Z0.d(this.f۱۲۱۲۹i, r5, this) == aVar) {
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
