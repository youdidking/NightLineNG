package p۰۵۴p;

import Y1.n;
import Z.c;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class S extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۷۴۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۵۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ U f۹۷۵۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۹۷۵۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(U u3, long j3, d dVar) {
        super(2, dVar);
        this.f۹۷۵۱j = u3;
        this.f۹۷۵۲k = j3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        S s3 = new S(this.f۹۷۵۱j, this.f۹۷۵۲k, dVar);
        s3.f۹۷۵۰i = obj;
        return s3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((S) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۴۹h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r7 = (InterfaceC۰۸۸۲y) this.f۹۷۵۰i;
            f fVar = this.f۹۷۵۱j.f۹۷۶۵H;
            c cVar = new c(this.f۹۷۵۲k);
            this.f۹۷۴۹h = 1;
            if (fVar.f(r7, cVar, this) == aVar) {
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
