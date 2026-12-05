package G1;

import B0.J;
import E.i2;
import G0.F;
import G0.s;
import G0.z;
import Z1.m;
import com.youdidking.nightlineng.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f۲۵۱۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f۲۵۱۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J f۲۵۱۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J f۲۵۱۷d;

    static {
        z zVar = z.f۲۴۶۶l;
        F f3 = p۰۳۶k0.c.f(R.font.vazirmatn_regular, zVar);
        F f4 = p۰۳۶k0.c.f(R.font.vazirmatn_medium, z.f۲۴۶۷m);
        z zVar2 = z.f۲۴۶۸n;
        f۲۵۱۴a = new s(m.V(new F[]{f3, f4, p۰۳۶k0.c.f(R.font.vazirmatn_bold, zVar2), p۰۳۶k0.c.f(R.font.vazirmatn_extrabold, z.f۲۴۶۹o)}));
        f۲۵۱۵b = new s(m.V(new F[]{p۰۳۶k0.c.f(R.font.rye_regular, zVar)}));
        s sVar = new s(m.V(new F[]{p۰۳۶k0.c.f(R.font.jetbrains_mono_regular, zVar), p۰۳۶k0.c.f(R.font.jetbrains_mono_bold, zVar2)}));
        f۲۵۱۶c = new J(0L, p۰۳۶k0.c.h0(13), zVar, sVar, 0L, 0, p۰۳۶k0.c.h0(19), 16646105);
        f۲۵۱۷d = new J(0L, p۰۳۶k0.c.h0(13), zVar2, sVar, 0L, 0, p۰۳۶k0.c.h0(19), 16646105);
        a(false);
    }

    public static final i2 a(boolean z3) {
        s sVar = z3 ? f۲۵۱۴a : f۲۵۱۵b;
        z zVar = z3 ? z.f۲۴۶۹o : z.f۲۴۶۶l;
        z zVar2 = z3 ? z.f۲۴۶۹o : z.f۲۴۶۶l;
        J j3 = new J(0L, p۰۳۶k0.c.h0(z3 ? 36 : 42), zVar, sVar, 0L, 0, p۰۳۶k0.c.h0(50), 16646105);
        J j4 = new J(0L, z3 ? p۰۳۶k0.c.h0(26) : p۰۳۶k0.c.h0(30), zVar, sVar, 0L, 0, p۰۳۶k0.c.h0(38), 16646105);
        s sVar2 = sVar;
        J j5 = new J(0L, z3 ? p۰۳۶k0.c.h0(22) : p۰۳۶k0.c.h0(26), zVar, sVar2, 0L, 0, p۰۳۶k0.c.h0(34), 16646105);
        J j6 = new J(0L, p۰۳۶k0.c.h0(28), zVar2, sVar2, 0L, 0, p۰۳۶k0.c.h0(38), 16646105);
        J j7 = new J(0L, p۰۳۶k0.c.h0(24), zVar2, sVar2, 0L, 0, p۰۳۶k0.c.h0(34), 16646105);
        J j8 = new J(0L, p۰۳۶k0.c.h0(20), zVar2, sVar2, 0L, 0, p۰۳۶k0.c.h0(29), 16646105);
        z zVar3 = z.f۲۴۶۸n;
        long jH0 = p۰۳۶k0.c.h0(20);
        long jH1 = p۰۳۶k0.c.h0(28);
        s sVar3 = f۲۵۱۴a;
        J j9 = new J(0L, jH0, zVar3, sVar3, 0L, 0, jH1, 16646105);
        J j10 = new J(0L, p۰۳۶k0.c.h0(16), zVar3, sVar3, 0L, 0, p۰۳۶k0.c.h0(24), 16646105);
        J j11 = new J(0L, p۰۳۶k0.c.h0(14), zVar3, sVar3, 0L, 0, p۰۳۶k0.c.h0(21), 16646105);
        z zVar4 = z.f۲۴۶۶l;
        return new i2(j3, j4, j5, j6, j7, j8, j9, j10, j11, new J(0L, p۰۳۶k0.c.h0(15), zVar4, sVar3, 0L, 0, p۰۳۶k0.c.h0(24), 16646105), new J(0L, p۰۳۶k0.c.h0(14), zVar4, sVar3, 0L, 0, p۰۳۶k0.c.h0(22), 16646105), new J(0L, p۰۳۶k0.c.g0(12.5d), zVar4, sVar3, 0L, 0, p۰۳۶k0.c.h0(19), 16646105), new J(0L, p۰۳۶k0.c.h0(13), zVar3, sVar3, 0L, 0, p۰۳۶k0.c.h0(18), 16646105), new J(0L, p۰۳۶k0.c.h0(12), zVar3, sVar3, 0L, 0, p۰۳۶k0.c.h0(17), 16646105), new J(0L, p۰۳۶k0.c.h0(11), zVar3, sVar3, 0L, 0, p۰۳۶k0.c.h0(15), 16646105));
    }
}
