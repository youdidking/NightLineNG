package p۰۵۵q;

import H.InterfaceC۰۱۸۲d0;
import Y1.n;
import c2.d;
import java.util.ArrayList;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public final class q extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۰۰۱۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f۱۰۰۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۱۰۰۱۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(l lVar, InterfaceC۰۱۸۲d0 r3, d dVar) {
        super(2, dVar);
        this.f۱۰۰۱۲i = lVar;
        this.f۱۰۰۱۳j = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new q((l) this.f۱۰۰۱۲i, this.f۱۰۰۱۳j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۰۰۱۱h;
        if (i3 == 0) {
            Y0.d.T(obj);
            ArrayList arrayList = new ArrayList();
            InterfaceC۰۹۱۶e r3 = this.f۱۰۰۱۲i.a();
            f fVar = new f(arrayList, this.f۱۰۰۱۳j, 1);
            this.f۱۰۰۱۱h = 1;
            if (r3.k(fVar, this) == aVar) {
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
