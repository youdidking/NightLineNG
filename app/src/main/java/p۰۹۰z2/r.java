package p۰۹۰z2;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۱l2.f;

/* JADX INFO: loaded from: classes.dex */
public final class r extends i implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۵۸۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ InterfaceC۰۹۱۷f f۱۲۵۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۵۸۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۱۲۵۹۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C۰۹۳۴x r3, d dVar) {
        super(3, dVar);
        this.f۱۲۵۹۰k = r3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        r rVar = new r((C۰۹۳۴x) this.f۱۲۵۹۰k, (d) obj3);
        rVar.f۱۲۵۸۸i = (InterfaceC۰۹۱۷f) obj;
        rVar.f۱۲۵۸۹j = obj2;
        return rVar.invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۹۱۷f r3;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۵۸۷h;
        if (i3 != 0) {
            if (i3 == 1) {
                r3 = this.f۱۲۵۸۸i;
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            return n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        r3 = this.f۱۲۵۸۸i;
        Object obj2 = this.f۱۲۵۸۹j;
        this.f۱۲۵۸۸i = r3;
        this.f۱۲۵۸۷h = 1;
        obj = this.f۱۲۵۹۰k.invoke(obj2, this);
        if (obj == aVar) {
            return aVar;
        }
        this.f۱۲۵۸۸i = null;
        this.f۱۲۵۸۷h = 2;
        if (r3.c(obj, this) == aVar) {
            return aVar;
        }
        return n.f۶۷۷۲a;
    }
}
