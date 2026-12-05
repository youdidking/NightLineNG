package p۰۴۶n;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۵q.l;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: n.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۱b extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۳۹۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f۹۳۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۵۵q.i f۹۳۹۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۱b(l lVar, p۰۵۵q.i iVar, d dVar) {
        super(2, dVar);
        this.f۹۳۹۴i = lVar;
        this.f۹۳۹۵j = iVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۴۱b(this.f۹۳۹۴i, this.f۹۳۹۵j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۴۱b) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۳۹۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۹۳۹۳h = 1;
            if (this.f۹۳۹۴i.b(this.f۹۳۹۵j, this) == aVar) {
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
