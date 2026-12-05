package p۰۴۶n;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۵q.h;
import p۰۵۵q.l;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: n.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۰a extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۳۸۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f۹۳۸۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f۹۳۹۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۰a(l lVar, h hVar, d dVar) {
        super(2, dVar);
        this.f۹۳۸۹i = lVar;
        this.f۹۳۹۰j = hVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۴۰a(this.f۹۳۸۹i, this.f۹۳۹۰j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۴۰a) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۳۸۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۹۳۸۸h = 1;
            if (this.f۹۳۸۹i.b(this.f۹۳۹۰j, this) == aVar) {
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
