package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: loaded from: classes.dex */
public final class M extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۳۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۳۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(P p3, d dVar) {
        super(2, dVar);
        this.f۸۳۳۴j = p3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        M m3 = new M(this.f۸۳۳۴j, dVar);
        m3.f۸۳۳۳i = obj;
        return m3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M) create((S) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۳۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            S s3 = (S) this.f۸۳۳۳i;
            this.f۸۳۳۲h = 1;
            if (P.c(this.f۸۳۳۴j, s3, this) == aVar) {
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
