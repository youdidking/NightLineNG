package p۰۸۳y;

import X.k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۱۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۱۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f۱۲۱۶۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, d dVar) {
        super(2, dVar);
        this.f۱۲۱۶۷j = cVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        b bVar = new b(this.f۱۲۱۶۷j, dVar);
        bVar.f۱۲۱۶۶i = obj;
        return bVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((C) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۱۶۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C c3 = (C) this.f۱۲۱۶۶i;
            a aVar2 = new a(this.f۱۲۱۶۷j, null);
            this.f۱۲۱۶۵h = 1;
            if (k.m(c3, aVar2, this) == aVar) {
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
