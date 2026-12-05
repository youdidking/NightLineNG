package p۰۴۵m2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements g, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۹۳۰۵h;

    public k(int i3) {
        this.f۹۳۰۵h = i3;
    }

    @Override // p۰۴۵m2.g
    public final int getArity() {
        return this.f۹۳۰۵h;
    }

    public final String toString() {
        v.f۹۳۱۳a.getClass();
        String strA = w.a(this);
        j.e(strA, "renderLambdaToString(...)");
        return strA;
    }
}
