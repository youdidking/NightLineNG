package p۰۵۴p;

import Y1.n;
import Z.c;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۴۳m0.r;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۷۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f۹۷۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۷۲۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ r f۹۷۲۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(f fVar, C۰۶۶۶a0 r3, r rVar, d dVar) {
        super(2, dVar);
        this.f۹۷۲۵i = fVar;
        this.f۹۷۲۶j = r3;
        this.f۹۷۲۷k = rVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new M0(this.f۹۷۲۵i, this.f۹۷۲۶j, this.f۹۷۲۷k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۲۴h;
        if (i3 == 0) {
            Y0.d.T(obj);
            c cVar = new c(this.f۹۷۲۷k.f۹۲۵۳c);
            this.f۹۷۲۴h = 1;
            if (this.f۹۷۲۵i.f(this.f۹۷۲۶j, cVar, this) == aVar) {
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
