package p۰۵۴p;

import N0.o;
import c2.d;
import p۰۳۹l0.a;

/* JADX INFO: renamed from: p.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۸۴j0 implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0 f۹۸۸۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۹۸۸۲i;

    public C۰۶۸۴j0(A0 a1, boolean z3) {
        this.f۹۸۸۱h = a1;
        this.f۹۸۸۲i = z3;
    }

    @Override // p۰۳۹l0.a
    public final long K(long j3, long j4, int i3) {
        if (!this.f۹۸۸۲i) {
            return 0L;
        }
        A0 a1 = this.f۹۸۸۱h;
        if (a1.f۹۶۲۷a.d()) {
            return 0L;
        }
        return a1.g(a1.c(a1.f۹۶۲۷a.b(a1.c(a1.f(j4)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p۰۳۹l0.a
    public final Object v(long j3, long j4, d dVar) throws Throwable {
        C۰۶۸۲i0 r3;
        long jD;
        if (dVar instanceof C۰۶۸۲i0) {
            r3 = (C۰۶۸۲i0) dVar;
            int i3 = r3.f۹۸۷۵k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۹۸۷۵k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۶۸۲i0(this, dVar);
            }
        } else {
            r3 = new C۰۶۸۲i0(this, dVar);
        }
        Object objB = r3.f۹۸۷۳i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۹۸۷۵k;
        if (i4 == 0) {
            Y0.d.T(objB);
            if (this.f۹۸۸۲i) {
                r3.f۹۸۷۲h = j4;
                r3.f۹۸۷۵k = 1;
                objB = this.f۹۸۸۱h.b(j4, r3);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                jD = 0;
            }
            return new o(jD);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j4 = r3.f۹۸۷۲h;
        Y0.d.T(objB);
        jD = o.d(j4, ((o) objB).f۴۶۱۵a);
        return new o(jD);
    }
}
