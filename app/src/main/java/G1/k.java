package G1;

import E.AbstractC۰۱۱۷t;
import E.Q;
import E.r;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.Z0;
import p۰۰۱a0.K;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f۲۵۰۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f۲۵۰۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f۲۵۰۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f۲۵۰۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f۲۵۱۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f۲۵۱۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f۲۵۱۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Z0 f۲۵۱۳h;

    static {
        long jD = K.d(4280623903L);
        long jD2 = K.d(4293517257L);
        long jD3 = K.d(4289039200L);
        f۲۵۰۶a = jD3;
        long jD4 = K.d(4292002725L);
        long jD5 = K.d(4285611314L);
        f۲۵۰۷b = jD5;
        long jD6 = K.d(4288304968L);
        f۲۵۰۸c = jD6;
        long jD7 = K.d(4286019691L);
        long jD8 = K.d(4279966231L);
        long jD9 = K.d(4293912274L);
        long jD10 = K.d(4281084453L);
        long jD11 = K.d(4284374098L);
        long jD12 = K.d(4289306504L);
        d dVar = f.f۲۴۹۳a;
        f۲۵۰۹d = AbstractC۰۱۱۷t.e(jD, jD2, jD3, jD, jD5, jD2, jD2, jD, jD9, jD, jD4, jD11, dVar.f۲۴۸۶c, dVar.f۲۴۸۷d, jD, jD7, -214427236);
        d dVar2 = f.f۲۴۹۴b;
        long j3 = dVar2.f۲۴۸۶c;
        long j4 = G.a.f۲۱۶۳i;
        long j5 = G.a.f۲۱۶۰f;
        long j6 = G.a.f۲۱۵۷c;
        long j7 = G.a.f۲۱۶۵k;
        long j8 = G.a.f۲۱۶۱g;
        long j9 = G.a.f۲۱۷۳s;
        long j10 = G.a.f۲۱۶۲h;
        long j11 = G.a.f۲۱۵۸d;
        long j12 = G.a.f۲۱۵۶b;
        long j13 = G.a.f۲۱۵۵a;
        long j14 = G.a.f۲۱۵۹e;
        long j15 = G.a.f۲۱۶۴j;
        long j16 = G.a.f۲۱۶۶l;
        long j17 = G.a.f۲۱۶۷m;
        long j18 = G.a.f۲۱۶۸n;
        long j19 = G.a.f۲۱۶۹o;
        long j20 = G.a.f۲۱۷۰p;
        long j21 = G.a.f۲۱۷۱q;
        f۲۵۱۰e = new r(jD3, jD8, j4, j5, j6, jD3, jD8, j7, j8, jD6, jD2, j9, j10, jD8, jD2, jD, jD2, jD10, jD12, jD3, j11, j12, j3, dVar2.f۲۴۸۷d, j13, j14, jD3, jD7, j15, j16, G.a.f۲۱۷۲r, j17, j18, j19, j20, j21);
        f۲۵۱۱f = jD5;
        f۲۵۱۲g = jD3;
        f۲۵۱۳h = new Z0(h.f۲۵۰۱h);
    }

    public static final void a(boolean z3, boolean z4, P.a aVar, C۰۲۰۷q r10, int i3) {
        int i4;
        r10.b0(1984091763);
        if ((i3 & 6) == 0) {
            i4 = (r10.h(z3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r10.h(z4) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r10.i(aVar) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r10.F()) {
            r10.U();
        } else {
            Q.a(z3 ? f۲۵۱۰e : f۲۵۰۹d, null, l.a(z4), P.b.c(-1188360929, new j(z3, aVar), r10), r10, 3072);
        }
        C۰۲۱۵u0 r11 = r10.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new g(z3, z4, aVar, i3, 0);
        }
    }
}
