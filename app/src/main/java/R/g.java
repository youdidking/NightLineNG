package R;

import G0.C۰۱۷۲l;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f۶۲۹۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۶۲۹۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۶۲۹۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۶۲۹۸d;

    public g(int i3, l lVar) {
        int iA;
        this.f۶۲۹۵a = lVar;
        this.f۶۲۹۶b = i3;
        if (i3 != 0) {
            l lVarE = e();
            C۰۱۷۲l r3 = n.f۶۳۱۹a;
            int[] iArr = lVarE.f۶۳۱۵k;
            if (iArr != null) {
                i3 = iArr[0];
            } else {
                long j3 = lVarE.f۶۳۱۳i;
                int i4 = lVarE.f۶۳۱۴j;
                if (j3 != 0) {
                    i3 = Long.numberOfTrailingZeros(j3) + i4;
                } else {
                    j3 = lVarE.f۶۳۱۲h;
                    if (j3 != 0) {
                        i4 += 64;
                        i3 = Long.numberOfTrailingZeros(j3) + i4;
                    }
                }
            }
            synchronized (n.f۶۳۲۰b) {
                iA = n.f۶۳۲۳e.a(i3);
            }
        } else {
            iA = -1;
        }
        this.f۶۲۹۸d = iA;
    }

    public static void p(g gVar) {
        n.f۶۳۱۹a.v(gVar);
    }

    public final void a() {
        synchronized (n.f۶۳۲۰b) {
            b();
            o();
        }
    }

    public void b() {
        n.f۶۳۲۱c = n.f۶۳۲۱c.c(d());
    }

    public abstract void c();

    public int d() {
        return this.f۶۲۹۶b;
    }

    public l e() {
        return this.f۶۲۹۵a;
    }

    public abstract p۰۴۱l2.c f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract p۰۴۱l2.c i();

    public final g j() {
        C۰۱۷۲l r3 = n.f۶۳۱۹a;
        g gVar = (g) r3.g();
        r3.v(this);
        return gVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(w wVar);

    public void o() {
        int i3 = this.f۶۲۹۸d;
        if (i3 >= 0) {
            n.u(i3);
            this.f۶۲۹۸d = -1;
        }
    }

    public void q(int i3) {
        this.f۶۲۹۶b = i3;
    }

    public void r(l lVar) {
        this.f۶۲۹۵a = lVar;
    }

    public void s(int i3) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot".toString());
    }

    public abstract g t(p۰۴۱l2.c cVar);
}
