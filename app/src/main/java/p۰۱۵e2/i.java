package p۰۱۵e2;

import c2.d;
import p۰۴۵m2.g;
import p۰۴۵m2.j;
import p۰۴۵m2.v;
import p۰۴۵m2.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends c implements g {
    private final int arity;

    public i(int i3, d dVar) {
        super(dVar);
        this.arity = i3;
    }

    @Override // p۰۴۵m2.g
    public int getArity() {
        return this.arity;
    }

    @Override // p۰۱۵e2.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        v.f۹۳۱۳a.getClass();
        String strA = w.a(this);
        j.e(strA, "renderLambdaToString(...)");
        return strA;
    }
}
