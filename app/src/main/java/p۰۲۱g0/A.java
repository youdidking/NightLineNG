package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class A extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۰۹۳c;

    public A(float f3) {
        super(3, false, false);
        this.f۸۰۹۳c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && Float.compare(this.f۸۰۹۳c, ((A) obj).f۸۰۹۳c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۰۹۳c);
    }

    public final String toString() {
        return k.i(new StringBuilder("VerticalTo(y="), this.f۸۰۹۳c, ')');
    }
}
