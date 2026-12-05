package p۰۵۰o;

import E.C0;
import X.k;
import Y1.n;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۵۶۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۵۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f۹۵۶۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar, c2.d dVar) {
        super(2, dVar);
        this.f۹۵۶۵j = nVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        d dVar2 = new d(this.f۹۵۶۵j, dVar);
        dVar2.f۹۵۶۴i = obj;
        return dVar2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((C) obj, (c2.d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۵۶۳h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            C c3 = (C) this.f۹۵۶۴i;
            C0 c4 = new C0(26, this.f۹۵۶۵j);
            this.f۹۵۶۳h = 1;
            Object objM = k.m(c3, new e(c4, null), this);
            if (objM != aVar) {
                objM = nVar;
            }
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
