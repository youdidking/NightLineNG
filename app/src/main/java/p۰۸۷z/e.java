package p۰۸۷z;

import Q0.f;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۶۵t0.T;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۲۸۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۲۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f۱۲۲۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f۱۲۲۸۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u f۱۲۲۸۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, f fVar2, u uVar, d dVar) {
        super(2, dVar);
        this.f۱۲۲۸۵j = fVar;
        this.f۱۲۲۸۶k = fVar2;
        this.f۱۲۲۸۷l = uVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        e eVar = new e((f) this.f۱۲۲۸۵j, this.f۱۲۲۸۶k, this.f۱۲۲۸۷l, dVar);
        eVar.f۱۲۲۸۴i = obj;
        return eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((e) create((T) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۲۸۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            d dVar = new d((T) this.f۱۲۲۸۴i, (f) this.f۱۲۲۸۵j, this.f۱۲۲۸۶k, this.f۱۲۲۸۷l, null);
            this.f۱۲۲۸۳h = 1;
            if (AbstractC۰۸۸۳z.e(dVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        throw new B1.c();
    }
}
