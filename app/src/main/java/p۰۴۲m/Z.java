package p۰۴۲m;

import H.Y0;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements Y0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f۹۰۳۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f۹۰۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f۹۰۴۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a0 f۹۰۴۲k;

    public Z(a0 a0Var, d0 d0Var, c cVar, c cVar2) {
        this.f۹۰۴۲k = a0Var;
        this.f۹۰۳۹h = d0Var;
        this.f۹۰۴۰i = cVar;
        this.f۹۰۴۱j = cVar2;
    }

    public final void b(b0 b0Var) {
        Object objI = this.f۹۰۴۱j.i(b0Var.c());
        boolean zG = this.f۹۰۴۲k.f۹۰۵۰c.g();
        d0 d0Var = this.f۹۰۳۹h;
        if (zG) {
            d0Var.f(this.f۹۰۴۱j.i(b0Var.b()), objI, (InterfaceC۰۶۳۶z) this.f۹۰۴۰i.i(b0Var));
        } else {
            d0Var.g(objI, (InterfaceC۰۶۳۶z) this.f۹۰۴۰i.i(b0Var));
        }
    }

    @Override // H.Y0
    public final Object getValue() {
        b(this.f۹۰۴۲k.f۹۰۵۰c.f());
        return this.f۹۰۳۹h.f۹۰۸۱o.getValue();
    }
}
