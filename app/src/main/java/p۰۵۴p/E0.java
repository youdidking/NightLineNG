package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۶۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۶۶۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(C۰۶۶۶a0 r3, d dVar) {
        super(2, dVar);
        this.f۹۶۶۳i = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new E0(this.f۹۶۶۳i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۶۶۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۹۶۶۲h = 1;
            if (this.f۹۶۶۳i.a(this) == aVar) {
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
