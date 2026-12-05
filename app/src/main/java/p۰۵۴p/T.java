package p۰۵۴p;

import N0.o;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class T extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۷۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۵۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ U f۹۷۵۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۹۷۶۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(U u3, long j3, d dVar) {
        super(2, dVar);
        this.f۹۷۵۹j = u3;
        this.f۹۷۶۰k = j3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        T t3 = new T(this.f۹۷۵۹j, this.f۹۷۶۰k, dVar);
        t3.f۹۷۵۸i = obj;
        return t3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((T) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۵۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r8 = (InterfaceC۰۸۸۲y) this.f۹۷۵۸i;
            U u3 = this.f۹۷۵۹j;
            f fVar = u3.f۹۷۶۶I;
            boolean z3 = u3.f۹۷۶۷J;
            long jF = o.f(z3 ? -1.0f : 1.0f, this.f۹۷۶۰k);
            X x3 = u3.f۹۷۶۳F;
            O o3 = P.f۹۷۳۹a;
            Float f3 = new Float(x3 == X.f۹۷۹۵h ? o.c(jF) : o.b(jF));
            this.f۹۷۵۷h = 1;
            if (fVar.f(r8, f3, this) == aVar) {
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
