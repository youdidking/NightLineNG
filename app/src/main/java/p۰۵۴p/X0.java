package p۰۵۴p;

import X.k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۴۳m0.C;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class X0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۷۹۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۹۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C f۹۸۰۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f۹۸۰۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f۹۸۰۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۹۸۰۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f۹۸۰۴n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(C c3, f fVar, c cVar, c cVar2, c cVar3, d dVar) {
        super(2, dVar);
        this.f۹۸۰۰j = c3;
        this.f۹۸۰۱k = fVar;
        this.f۹۸۰۲l = cVar;
        this.f۹۸۰۳m = cVar2;
        this.f۹۸۰۴n = cVar3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        X0 x3 = new X0(this.f۹۸۰۰j, this.f۹۸۰۱k, this.f۹۸۰۲l, this.f۹۸۰۳m, this.f۹۸۰۴n, dVar);
        x3.f۹۷۹۹i = obj;
        return x3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((X0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۹۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r4 = (InterfaceC۰۸۸۲y) this.f۹۷۹۹i;
            C c3 = this.f۹۸۰۰j;
            C۰۶۶۶a0 r9 = new C۰۶۶۶a0(c3);
            W0 w3 = new W0(r4, this.f۹۸۰۱k, this.f۹۸۰۲l, this.f۹۸۰۳m, this.f۹۸۰۴n, r9, null);
            this.f۹۷۹۸h = 1;
            if (k.m(c3, w3, this) == aVar) {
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
