package p۰۷۸w2;

import Z1.l;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class P extends AbstractC۰۸۷۸u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f۱۱۶۹۱m = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f۱۱۶۹۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۱۱۶۹۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f۱۱۶۹۴l;

    public final void U(boolean z3) {
        long j3 = this.f۱۱۶۹۲j - (z3 ? 4294967296L : 1L);
        this.f۱۱۶۹۲j = j3;
        if (j3 <= 0 && this.f۱۱۶۹۳k) {
            c0();
        }
    }

    public final void V(E e3) {
        l lVar = this.f۱۱۶۹۴l;
        if (lVar == null) {
            lVar = new l();
            this.f۱۱۶۹۴l = lVar;
        }
        lVar.i(e3);
    }

    public abstract Thread W();

    public final void X(boolean z3) {
        this.f۱۱۶۹۲j = (z3 ? 4294967296L : 1L) + this.f۱۱۶۹۲j;
        if (z3) {
            return;
        }
        this.f۱۱۶۹۳k = true;
    }

    public final boolean Y() {
        return this.f۱۱۶۹۲j >= 4294967296L;
    }

    public abstract long Z();

    public final boolean a0() throws IllegalAccessException, InvocationTargetException {
        l lVar = this.f۱۱۶۹۴l;
        if (lVar == null) {
            return false;
        }
        E e3 = (E) (lVar.isEmpty() ? null : lVar.r());
        if (e3 == null) {
            return false;
        }
        e3.run();
        return true;
    }

    public void b0(long j3, M m3) {
        A.f۱۱۶۷۱q.g0(j3, m3);
    }

    public abstract void c0();
}
