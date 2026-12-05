package R;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends C۰۴۳۴c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C۰۴۳۴c f۶۲۸۹o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۶۲۹۰p;

    public d(int i3, l lVar, p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2, C۰۴۳۴c r5) {
        super(i3, lVar, cVar, cVar2);
        this.f۶۲۸۹o = r5;
        r5.k();
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void c() {
        if (this.f۶۲۹۷c) {
            return;
        }
        super.c();
        if (this.f۶۲۹۰p) {
            return;
        }
        this.f۶۲۹۰p = true;
        this.f۶۲۸۹o.l();
    }

    @Override // R.C۰۴۳۴c
    public final s v() {
        C۰۴۳۴c r3 = this.f۶۲۸۹o;
        if (r3.f۶۲۸۸m || r3.f۶۲۹۷c) {
            return new h();
        }
        p۰۳۱j.B b3 = this.f۶۲۸۳h;
        int i3 = this.f۶۲۹۶b;
        HashMap mapC = b3 != null ? n.c(r3, this, r3.e()) : null;
        Object obj = n.f۶۳۲۰b;
        synchronized (obj) {
            try {
                n.d(this);
                if (b3 == null || b3.f۸۵۴۸d == 0) {
                    a();
                } else {
                    s sVarY = y(this.f۶۲۸۹o.d(), mapC, this.f۶۲۸۹o.e());
                    if (!sVarY.equals(i.f۶۲۹۹b)) {
                        return sVarY;
                    }
                    p۰۳۱j.B bW = this.f۶۲۸۹o.w();
                    if (bW != null) {
                        bW.i(b3);
                    } else {
                        this.f۶۲۸۹o.A(b3);
                        this.f۶۲۸۳h = null;
                    }
                }
                if (this.f۶۲۸۹o.d() < i3) {
                    this.f۶۲۸۹o.u();
                }
                C۰۴۳۴c r4 = this.f۶۲۸۹o;
                r4.r(r4.e().c(i3).b(this.f۶۲۸۵j));
                this.f۶۲۸۹o.z(i3);
                C۰۴۳۴c r5 = this.f۶۲۸۹o;
                int i4 = this.f۶۲۹۸d;
                this.f۶۲۹۸d = -1;
                if (i4 >= 0) {
                    int[] iArr = r5.f۶۲۸۶k;
                    p۰۴۵m2.j.f(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i4;
                    r5.f۶۲۸۶k = iArrCopyOf;
                } else {
                    r5.getClass();
                }
                C۰۴۳۴c r6 = this.f۶۲۸۹o;
                l lVar = this.f۶۲۸۵j;
                r6.getClass();
                synchronized (obj) {
                    r6.f۶۲۸۵j = r6.f۶۲۸۵j.i(lVar);
                    C۰۴۳۴c r7 = this.f۶۲۸۹o;
                    int[] iArr2 = this.f۶۲۸۶k;
                    r7.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = r7.f۶۲۸۶k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            p۰۴۵m2.j.c(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        r7.f۶۲۸۶k = iArr2;
                    }
                }
                this.f۶۲۸۸m = true;
                if (!this.f۶۲۹۰p) {
                    this.f۶۲۹۰p = true;
                    this.f۶۲۸۹o.l();
                }
                return i.f۶۲۹۹b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
