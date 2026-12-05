package p۰۷۸w2;

import B2.u;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends u implements Runnable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f۱۱۷۵۱l;

    public r0(long j3, s0 s0Var) {
        super(s0Var, s0Var.getContext());
        this.f۱۱۷۵۱l = j3;
    }

    @Override // p۰۷۸w2.g0
    public final String W() {
        return super.W() + "(timeMillis=" + this.f۱۱۷۵۱l + ')';
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        AbstractC۰۸۸۳z.i(this.f۱۱۷۰۲j);
        u(new q0("Timed out waiting for " + this.f۱۱۷۵۱l + " ms", this));
    }
}
