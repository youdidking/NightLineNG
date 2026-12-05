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
public final class J0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۷۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۰۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C f۹۷۰۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f۹۷۰۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f۹۷۰۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۷۰۵m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(C c3, f fVar, c cVar, C۰۶۶۶a0 r4, d dVar) {
        super(2, dVar);
        this.f۹۷۰۲j = c3;
        this.f۹۷۰۳k = fVar;
        this.f۹۷۰۴l = cVar;
        this.f۹۷۰۵m = r4;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        J0 j3 = new J0(this.f۹۷۰۲j, this.f۹۷۰۳k, this.f۹۷۰۴l, this.f۹۷۰۵m, dVar);
        j3.f۹۷۰۱i = obj;
        return j3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۰۰h;
        if (i3 == 0) {
            Y0.d.T(obj);
            I0 i4 = new I0((InterfaceC۰۸۸۲y) this.f۹۷۰۱i, this.f۹۷۰۳k, this.f۹۷۰۴l, this.f۹۷۰۵m, null);
            this.f۹۷۰۰h = 1;
            if (k.m(this.f۹۷۰۲j, i4, this) == aVar) {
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
