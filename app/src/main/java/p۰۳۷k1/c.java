package p۰۳۷k1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۷۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۸۷۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f۸۷۲۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, d dVar) {
        super(2, dVar);
        this.f۸۷۲۳j = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        c cVar = new c(this.f۸۷۲۳j, dVar);
        cVar.f۸۷۲۲i = obj;
        return cVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((b) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۷۲۱h;
        if (i3 == 0) {
            Y0.d.T(obj);
            b bVar = (b) this.f۸۷۲۲i;
            this.f۸۷۲۱h = 1;
            obj = this.f۸۷۲۳j.invoke(bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        b bVar2 = (b) obj;
        j.d(bVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        bVar2.f۸۷۲۰b.f۸۴۹۸a.set(true);
        return bVar2;
    }
}
