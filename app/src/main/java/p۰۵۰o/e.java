package p۰۵۰o;

import E.C0;
import X.k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.h;
import p۰۴۱l2.c;
import p۰۴۳m0.A;
import p۰۴۳m0.i;
import p۰۴۳m0.r;
import p۰۵۴p.Z0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۵۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۵۶۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f۹۵۶۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(C0 c3, d dVar) {
        super(dVar);
        this.f۹۵۶۸k = c3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        e eVar = new e((C0) this.f۹۵۶۸k, dVar);
        eVar.f۹۵۶۷j = obj;
        return eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        A a3;
        r rVar;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۵۶۶i;
        if (i3 != 0) {
            if (i3 == 1) {
                a3 = (A) this.f۹۵۶۷j;
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            rVar = (r) obj;
            if (rVar != null) {
                rVar.a();
            }
            return n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        a3 = (A) this.f۹۵۶۷j;
        this.f۹۵۶۷j = a3;
        this.f۹۵۶۶i = 1;
        obj = k.h(a3, this);
        if (obj == aVar) {
            return aVar;
        }
        r rVar2 = (r) obj;
        rVar2.a();
        this.f۹۵۶۸k.i(new Z.c(rVar2.f۹۲۵۳c));
        this.f۹۵۶۷j = null;
        this.f۹۵۶۶i = 2;
        obj = Z0.e(a3, i.f۹۲۳۹i, this);
        if (obj == aVar) {
            return aVar;
        }
        rVar = (r) obj;
        if (rVar != null) {
            rVar.a();
        }
        return n.f۶۷۷۲a;
    }
}
