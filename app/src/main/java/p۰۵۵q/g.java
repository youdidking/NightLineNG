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
public final class g extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۰۰۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f۱۰۰۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۱۰۰۰۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, InterfaceC۰۱۸۲d0 r3, d dVar) {
        super(2, dVar);
        this.f۱۰۰۰۴i = kVar;
        this.f۱۰۰۰۵j = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new g(this.f۱۰۰۰۴i, this.f۱۰۰۰۵j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۰۰۰۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            ArrayList arrayList = new ArrayList();
            InterfaceC۰۹۱۶e r3 = this.f۱۰۰۰۴i.a();
            f fVar = new f(arrayList, this.f۱۰۰۰۵j, 0);
            this.f۱۰۰۰۳h = 1;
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
