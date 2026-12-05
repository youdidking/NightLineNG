package p۰۴۶n;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۵q.j;
import p۰۵۵q.l;
import p۰۷۸w2.H;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class F extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۳۳۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f۹۳۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f۹۳۳۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H f۹۳۳۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(l lVar, j jVar, H h3, d dVar) {
        super(2, dVar);
        this.f۹۳۳۵i = lVar;
        this.f۹۳۳۶j = jVar;
        this.f۹۳۳۷k = h3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new F(this.f۹۳۳۵i, this.f۹۳۳۶j, this.f۹۳۳۷k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((F) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۳۳۴h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۹۳۳۴h = 1;
            if (this.f۹۳۳۵i.b(this.f۹۳۳۶j, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        H h3 = this.f۹۳۳۷k;
        if (h3 != null) {
            h3.b();
        }
        return n.f۶۷۷۲a;
    }
}
