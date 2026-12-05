package p۰۲۲g1;

import Y1.g;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Throwable f۸۲۸۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۲۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f۸۲۸۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(P p3, d dVar) {
        super(1, dVar);
        this.f۸۲۸۹j = p3;
    }

    @Override // p۰۱۵e2.a
    public final d create(d dVar) {
        return new B(this.f۸۲۸۹j, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((B) create((d) obj)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        a0 t3;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۲۸۸i;
        P p3 = this.f۸۲۸۹j;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                this.f۸۲۸۸i = 1;
                obj = P.e(p3, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = this.f۸۲۸۷h;
                    Y0.d.T(obj);
                    t3 = new T(((Number) obj).intValue(), th);
                    return new g(t3, Boolean.TRUE);
                }
                Y0.d.T(obj);
            }
            t3 = (a0) obj;
        } catch (Throwable th2) {
            Z zF = p3.f();
            this.f۸۲۸۷h = th2;
            this.f۸۲۸۸i = 2;
            Integer numA = zF.a();
            if (numA == aVar) {
                return aVar;
            }
            th = th2;
            obj = numA;
        }
        return new g(t3, Boolean.TRUE);
    }
}
