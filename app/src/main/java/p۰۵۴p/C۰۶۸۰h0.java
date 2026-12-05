package p۰۵۴p;

import E.V;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۵m2.r;

/* JADX INFO: renamed from: p.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۸۰h0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۸۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۸۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A0 f۹۸۶۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۹۸۶۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r f۹۸۶۵l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۸۰h0(A0 a1, long j3, r rVar, d dVar) {
        super(2, dVar);
        this.f۹۸۶۳j = a1;
        this.f۹۸۶۴k = j3;
        this.f۹۸۶۵l = rVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۸۰h0 r6 = new C۰۶۸۰h0(this.f۹۸۶۳j, this.f۹۸۶۴k, this.f۹۸۶۵l, dVar);
        r6.f۹۸۶۲i = obj;
        return r6;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۸۰h0) create((C۰۷۱۱x0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۸۶۱h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۷۱۱x0 r12 = (C۰۷۱۱x0) this.f۹۸۶۲i;
            A0 a1 = this.f۹۸۶۳j;
            float f3 = a1.f(this.f۹۸۶۴k);
            V v3 = new V(this.f۹۸۶۵l, a1, r12, 3);
            this.f۹۸۶۱h = 1;
            if (AbstractC۰۶۱۶e.b(0.0f, f3, 0.0f, AbstractC۰۶۱۶e.h(0.0f, null, 7), v3, this) == aVar) {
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
