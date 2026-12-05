package p۰۵۴p;

import N0.o;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.t;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: p.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۰۹w0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A0 f۹۹۶۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t f۹۹۶۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f۹۹۶۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۹۹۶۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f۹۹۶۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ A0 f۹۹۶۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ t f۹۹۷۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f۹۹۷۱o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۰۹w0(A0 a1, t tVar, long j3, d dVar) {
        super(2, dVar);
        this.f۹۹۶۹m = a1;
        this.f۹۹۷۰n = tVar;
        this.f۹۹۷۱o = j3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۷۰۹w0 r6 = new C۰۷۰۹w0(this.f۹۹۶۹m, this.f۹۹۷۰n, this.f۹۹۷۱o, dVar);
        r6.f۹۹۶۸l = obj;
        return r6;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۷۰۹w0) create((C۰۷۱۱x0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        A0 a1;
        t tVar;
        long j3;
        A0 a3;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۹۶۷k;
        X x3 = X.f۹۷۹۶i;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۷۱۱x0 r12 = (C۰۷۱۱x0) this.f۹۹۶۸l;
            a1 = this.f۹۹۶۹m;
            C۰۷۰۷v0 r3 = new C۰۷۰۷v0(a1, r12);
            C۰۶۸۹m r13 = a1.f۹۶۲۹c;
            tVar = this.f۹۹۷۰n;
            long j4 = tVar.f۹۳۱۱h;
            X x4 = a1.f۹۶۳۰d;
            long j5 = this.f۹۹۷۱o;
            float fC = a1.c(x4 == x3 ? o.b(j5) : o.c(j5));
            this.f۹۹۶۸l = a1;
            this.f۹۹۶۴h = a1;
            this.f۹۹۶۵i = tVar;
            this.f۹۹۶۶j = j4;
            this.f۹۹۶۷k = 1;
            r13.getClass();
            obj = AbstractC۰۸۸۳z.z(r13.f۹۹۰۶b, new C۰۶۸۷l(fC, r13, r3, null), this);
            if (obj == aVar) {
                return aVar;
            }
            j3 = j4;
            a3 = a1;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = this.f۹۹۶۶j;
            tVar = this.f۹۹۶۵i;
            a1 = this.f۹۹۶۴h;
            a3 = (A0) this.f۹۹۶۸l;
            Y0.d.T(obj);
        }
        float fC2 = a3.c(((Number) obj).floatValue());
        tVar.f۹۳۱۱h = a1.f۹۶۳۰d == x3 ? o.a(fC2, 0.0f, 2, j3) : o.a(0.0f, fC2, 1, j3);
        return n.f۶۷۷۲a;
    }
}
