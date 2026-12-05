package p۰۳۷k1;

import Y1.n;
import Z1.D;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۷۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۸۷۲۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f۸۷۲۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, d dVar) {
        super(2, dVar);
        this.f۸۷۲۷j = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        f fVar = new f(this.f۸۷۲۷j, dVar);
        fVar.f۸۷۲۶i = obj;
        return fVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((b) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۷۲۵h;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar = (b) this.f۸۷۲۶i;
            Y0.d.T(obj);
            return bVar;
        }
        Y0.d.T(obj);
        b bVar2 = new b(D.W(((b) this.f۸۷۲۶i).a()), false);
        this.f۸۷۲۶i = bVar2;
        this.f۸۷۲۵h = 1;
        return this.f۸۷۲۷j.invoke(bVar2, this) == aVar ? aVar : bVar2;
    }
}
