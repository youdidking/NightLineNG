package A2;

import p۰۹۰z2.G;
import p۰۹۰z2.T;

/* JADX INFO: loaded from: classes.dex */
public final class B extends G implements T {
    @Override // p۰۹۰z2.T
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f۱۲۴۹۳o;
            p۰۴۵m2.j.c(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f۱۲۴۹۴p + ((long) ((int) ((q() + ((long) this.f۱۲۴۹۶r)) - this.f۱۲۴۹۴p)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void x(int i3) {
        synchronized (this) {
            Object[] objArr = this.f۱۲۴۹۳o;
            p۰۴۵m2.j.c(objArr);
            d(Integer.valueOf(((Number) objArr[((int) ((this.f۱۲۴۹۴p + ((long) ((int) ((q() + ((long) this.f۱۲۴۹۶r)) - this.f۱۲۴۹۴p)))) - 1)) & (objArr.length - 1)]).intValue() + i3));
        }
    }
}
