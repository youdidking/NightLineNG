package p۰۴۲m;

import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class Y implements InterfaceC۰۶۲۰i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f۹۰۳۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f۹۰۳۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۹۰۳۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f۹۰۳۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f۹۰۳۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f۹۰۳۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f۹۰۳۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f۹۰۳۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r f۹۰۳۸i;

    public Y(InterfaceC۰۶۲۳l r3, m0 m0Var, Object obj, Object obj2, r rVar) {
        this.f۹۰۳۰a = r3.a(m0Var);
        this.f۹۰۳۱b = m0Var;
        this.f۹۰۳۲c = obj2;
        this.f۹۰۳۳d = obj;
        this.f۹۰۳۴e = (r) m0Var.f۹۱۴۹a.i(obj);
        c cVar = m0Var.f۹۱۴۹a;
        this.f۹۰۳۵f = (r) cVar.i(obj2);
        this.f۹۰۳۶g = rVar != null ? AbstractC۰۶۱۶e.e(rVar) : ((r) cVar.i(obj)).c();
        this.f۹۰۳۷h = -1L;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final boolean a() {
        return this.f۹۰۳۰a.a();
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final Object b(long j3) {
        if (f(j3)) {
            return this.f۹۰۳۲c;
        }
        r rVarG = this.f۹۰۳۰a.g(j3, this.f۹۰۳۴e, this.f۹۰۳۵f, this.f۹۰۳۶g);
        int iB = rVarG.b();
        for (int i3 = 0; i3 < iB; i3++) {
            if (!(!Float.isNaN(rVarG.a(i3)))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + rVarG + ". Animation: " + this + ", playTimeNanos: " + j3);
            }
        }
        return this.f۹۰۳۱b.f۹۱۵۰b.i(rVarG);
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final long c() {
        if (this.f۹۰۳۷h < 0) {
            this.f۹۰۳۷h = this.f۹۰۳۰a.i(this.f۹۰۳۴e, this.f۹۰۳۵f, this.f۹۰۳۶g);
        }
        return this.f۹۰۳۷h;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final m0 d() {
        return this.f۹۰۳۱b;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final Object e() {
        return this.f۹۰۳۲c;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final r g(long j3) {
        if (!f(j3)) {
            return this.f۹۰۳۰a.e(j3, this.f۹۰۳۴e, this.f۹۰۳۵f, this.f۹۰۳۶g);
        }
        r rVar = this.f۹۰۳۸i;
        if (rVar != null) {
            return rVar;
        }
        r rVarJ = this.f۹۰۳۰a.j(this.f۹۰۳۴e, this.f۹۰۳۵f, this.f۹۰۳۶g);
        this.f۹۰۳۸i = rVarJ;
        return rVarJ;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f۹۰۳۳d + " -> " + this.f۹۰۳۲c + ",initial velocity: " + this.f۹۰۳۶g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.f۹۰۳۰a;
    }
}
