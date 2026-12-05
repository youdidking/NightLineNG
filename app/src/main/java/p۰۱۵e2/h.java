package p۰۱۵e2;

import c2.d;
import p۰۴۵m2.g;
import p۰۴۵m2.j;
import p۰۴۵m2.v;
import p۰۴۵m2.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends g implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۸۰۷۸h;

    public h(d dVar) {
        super(dVar);
        this.f۸۰۷۸h = 2;
    }

    @Override // p۰۴۵m2.g
    public final int getArity() {
        return this.f۸۰۷۸h;
    }

    @Override // p۰۱۵e2.a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        v.f۹۳۱۳a.getClass();
        String strA = w.a(this);
        j.e(strA, "renderLambdaToString(...)");
        return strA;
    }
}
