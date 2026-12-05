package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: p.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۱۵z0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۹۸۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۹۸۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A0 f۹۹۹۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۹۹۹۱k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۱۵z0(A0 a1, e eVar, d dVar) {
        super(2, dVar);
        this.f۹۹۹۰j = a1;
        this.f۹۹۹۱k = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۷۱۵z0 r3 = new C۰۷۱۵z0(this.f۹۹۹۰j, this.f۹۹۹۱k, dVar);
        r3.f۹۹۸۹i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۷۱۵z0) create((InterfaceC۰۶۶۸b0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۹۸۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۶۶۸b0 r4 = (InterfaceC۰۶۶۸b0) this.f۹۹۸۹i;
            A0 a1 = this.f۹۹۹۰j;
            a1.f۹۶۳۴h = r4;
            C۰۷۱۱x0 r5 = a1.f۹۶۳۵i;
            this.f۹۹۸۸h = 1;
            if (this.f۹۹۹۱k.invoke(r5, this) == aVar) {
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
