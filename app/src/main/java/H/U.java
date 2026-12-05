package H;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f۲۶۹۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۲۷۰۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۲۷۰۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f۲۷۰۲d;

    public U() {
        this.f۲۷۰۰b = new Object();
        this.f۲۷۰۱c = new ArrayList();
        this.f۲۷۰۲d = new ArrayList();
        this.f۲۶۹۹a = true;
    }

    public int[] a() {
        synchronized (this) {
            try {
                if (!this.f۲۶۹۹a) {
                    return null;
                }
                long[] jArr = (long[]) this.f۲۷۰۰b;
                int length = jArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    int i5 = i4 + 1;
                    int i6 = 1;
                    boolean z3 = jArr[i3] > 0;
                    boolean[] zArr = (boolean[]) this.f۲۷۰۱c;
                    if (z3 != zArr[i4]) {
                        int[] iArr = (int[]) this.f۲۷۰۲d;
                        if (!z3) {
                            i6 = 2;
                        }
                        iArr[i4] = i6;
                    } else {
                        ((int[]) this.f۲۷۰۲d)[i4] = 0;
                    }
                    zArr[i4] = z3;
                    i3++;
                    i4 = i5;
                }
                this.f۲۶۹۹a = false;
                return (int[]) ((int[]) this.f۲۷۰۲d).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public U(int i3) {
        this.f۲۷۰۰b = new long[i3];
        this.f۲۷۰۱c = new boolean[i3];
        this.f۲۷۰۲d = new int[i3];
    }
}
