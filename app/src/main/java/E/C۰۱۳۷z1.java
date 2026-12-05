package E;

import F.C۰۱۵۵s;
import H.C۰۱۹۰h0;

/* JADX INFO: renamed from: E.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۳۷z1 implements p۰۳۹l0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D1 f۱۸۰۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۱۸۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۵۴p.X f۱۸۰۷j;

    public C۰۱۳۷z1(D1 d3, p۰۴۱l2.c cVar) {
        p۰۵۴p.X x3 = p۰۵۴p.X.f۹۷۹۵h;
        this.f۱۸۰۵h = d3;
        this.f۱۸۰۶i = cVar;
        this.f۱۸۰۷j = x3;
    }

    @Override // p۰۳۹l0.a
    public final long K(long j3, long j4, int i3) {
        if (i3 != 1) {
            return 0L;
        }
        C۰۱۵۵s r3 = this.f۱۸۰۵h.f۹۲۲c;
        p۰۵۴p.X x3 = p۰۵۴p.X.f۹۷۹۶i;
        p۰۵۴p.X x4 = this.f۱۸۰۷j;
        float f3 = r3.f(x4 == x3 ? Z.c.d(j4) : Z.c.e(j4));
        C۰۱۹۰h0 r4 = r3.f۲۰۴۴i;
        float fH = Float.isNaN(r4.h()) ? 0.0f : r4.h();
        r4.i(f3);
        float f4 = f3 - fH;
        return X.d.g(x4 == x3 ? f4 : 0.0f, x4 == p۰۵۴p.X.f۹۷۹۵h ? f4 : 0.0f);
    }

    @Override // p۰۳۹l0.a
    public final long c0(int i3, long j3) {
        p۰۵۴p.X x3 = p۰۵۴p.X.f۹۷۹۶i;
        p۰۵۴p.X x4 = this.f۱۸۰۷j;
        float fD = x4 == x3 ? Z.c.d(j3) : Z.c.e(j3);
        if (fD >= 0.0f || i3 != 1) {
            return 0L;
        }
        C۰۱۵۵s r4 = this.f۱۸۰۵h.f۹۲۲c;
        float f3 = r4.f(fD);
        C۰۱۹۰h0 r5 = r4.f۲۰۴۴i;
        float fH = Float.isNaN(r5.h()) ? 0.0f : r5.h();
        r5.i(f3);
        float f4 = f3 - fH;
        return X.d.g(x4 == x3 ? f4 : 0.0f, x4 == p۰۵۴p.X.f۹۷۹۵h ? f4 : 0.0f);
    }

    @Override // p۰۳۹l0.a
    public final Object q(long j3, c2.d dVar) {
        float fB = this.f۱۸۰۷j == p۰۵۴p.X.f۹۷۹۶i ? N0.o.b(j3) : N0.o.c(j3);
        D1 d3 = this.f۱۸۰۵h;
        float fG = d3.f۹۲۲c.g();
        float fC = d3.f۹۲۲c.d().c();
        if (fB >= 0.0f || fG <= fC) {
            j3 = 0;
        } else {
            this.f۱۸۰۶i.i(new Float(fB));
        }
        return new N0.o(j3);
    }

    @Override // p۰۳۹l0.a
    public final Object v(long j3, long j4, c2.d dVar) {
        this.f۱۸۰۶i.i(new Float(this.f۱۸۰۷j == p۰۵۴p.X.f۹۷۹۶i ? N0.o.b(j4) : N0.o.c(j4)));
        return new N0.o(j4);
    }
}
