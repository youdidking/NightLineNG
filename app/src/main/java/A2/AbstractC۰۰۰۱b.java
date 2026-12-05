package A2;

import java.util.Arrays;

/* JADX INFO: renamed from: A2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۰۱b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AbstractC۰۰۰۳d[] f۱۰۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۰۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B f۱۰۸k;

    public final AbstractC۰۰۰۳d a() {
        AbstractC۰۰۰۳d r3;
        B b3;
        synchronized (this) {
            try {
                AbstractC۰۰۰۳d[] r4 = this.f۱۰۵h;
                if (r4 == null) {
                    r4 = f();
                    this.f۱۰۵h = r4;
                } else if (this.f۱۰۶i >= r4.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(r4, r4.length * 2);
                    p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
                    this.f۱۰۵h = (AbstractC۰۰۰۳d[]) objArrCopyOf;
                    r4 = (AbstractC۰۰۰۳d[]) objArrCopyOf;
                }
                int i3 = this.f۱۰۷j;
                do {
                    r3 = r4[i3];
                    if (r3 == null) {
                        r3 = e();
                        r4[i3] = r3;
                    }
                    i3++;
                    if (i3 >= r4.length) {
                        i3 = 0;
                    }
                } while (!r3.a(this));
                this.f۱۰۷j = i3;
                this.f۱۰۶i++;
                b3 = this.f۱۰۸k;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (b3 != null) {
            b3.x(1);
        }
        return r3;
    }

    public abstract AbstractC۰۰۰۳d e();

    public abstract AbstractC۰۰۰۳d[] f();

    public final void g(AbstractC۰۰۰۳d r7) {
        B b3;
        int i3;
        c2.d[] dVarArrB;
        synchronized (this) {
            try {
                int i4 = this.f۱۰۶i - 1;
                this.f۱۰۶i = i4;
                b3 = this.f۱۰۸k;
                if (i4 == 0) {
                    this.f۱۰۷j = 0;
                }
                p۰۴۵m2.j.d(r7, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                dVarArrB = r7.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (c2.d dVar : dVarArrB) {
            if (dVar != null) {
                dVar.resumeWith(Y1.n.f۶۷۷۲a);
            }
        }
        if (b3 != null) {
            b3.x(-1);
        }
    }

    public final B i() {
        B b3;
        synchronized (this) {
            b3 = this.f۱۰۸k;
            if (b3 == null) {
                int i3 = this.f۱۰۶i;
                b3 = new B(1, Integer.MAX_VALUE, 2);
                b3.d(Integer.valueOf(i3));
                this.f۱۰۸k = b3;
            }
        }
        return b3;
    }
}
