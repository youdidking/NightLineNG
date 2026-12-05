package p۰۵۴p;

import G0.C۰۱۷۲l;
import N0.o;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: p.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۱۳y0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f۹۹۸۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۹۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ long f۹۹۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A0 f۹۹۸۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۱۳y0(A0 a1, d dVar) {
        super(2, dVar);
        this.f۹۹۸۶k = a1;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۷۱۳y0 r3 = new C۰۷۱۳y0(this.f۹۹۸۶k, dVar);
        r3.f۹۹۸۵j = ((o) obj).f۴۶۱۵a;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        long j3 = ((o) obj).f۴۶۱۵a;
        C۰۷۱۳y0 r4 = new C۰۷۱۳y0(this.f۹۹۸۶k, (d) obj2);
        r4.f۹۹۸۵j = j3;
        return r4.invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        long j3;
        Object objF;
        Object objB;
        long j4;
        long j5;
        Object objE;
        long j6;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۹۸۴i;
        A0 a1 = this.f۹۹۸۶k;
        if (i3 != 0) {
            if (i3 == 1) {
                j3 = this.f۹۹۸۵j;
                Y0.d.T(obj);
                objF = obj;
            } else if (i3 == 2) {
                j4 = this.f۹۹۸۳h;
                j3 = this.f۹۹۸۵j;
                Y0.d.T(obj);
                objB = obj;
                j5 = ((o) objB).f۴۶۱۵a;
                C۰۱۷۲l r3 = a1.f۹۶۳۲f;
                long jD = o.d(j4, j5);
                this.f۹۹۸۵j = j3;
                this.f۹۹۸۳h = j5;
                this.f۹۹۸۴i = 3;
                objE = r3.e(jD, j5, this);
                if (objE == aVar) {
                    return aVar;
                }
                j6 = j3;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j7 = this.f۹۹۸۳h;
                j6 = this.f۹۹۸۵j;
                Y0.d.T(obj);
                j5 = j7;
                objE = obj;
            }
            return new o(o.d(j6, o.d(j5, ((o) objE).f۴۶۱۵a)));
        }
        Y0.d.T(obj);
        j3 = this.f۹۹۸۵j;
        C۰۱۷۲l r4 = a1.f۹۶۳۲f;
        this.f۹۹۸۵j = j3;
        this.f۹۹۸۴i = 1;
        objF = r4.f(j3, this);
        if (objF == aVar) {
            return aVar;
        }
        long jD2 = o.d(j3, ((o) objF).f۴۶۱۵a);
        this.f۹۹۸۵j = j3;
        this.f۹۹۸۳h = jD2;
        this.f۹۹۸۴i = 2;
        objB = a1.b(jD2, this);
        if (objB == aVar) {
            return aVar;
        }
        j4 = jD2;
        j5 = ((o) objB).f۴۶۱۵a;
        C۰۱۷۲l r5 = a1.f۹۶۳۲f;
        long jD3 = o.d(j4, j5);
        this.f۹۹۸۵j = j3;
        this.f۹۹۸۳h = j5;
        this.f۹۹۸۴i = 3;
        objE = r5.e(jD3, j5, this);
        if (objE == aVar) {
            return aVar;
        }
        j6 = j3;
        return new o(o.d(j6, o.d(j5, ((o) objE).f۴۶۱۵a)));
    }
}
