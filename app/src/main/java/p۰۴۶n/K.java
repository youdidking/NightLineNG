package p۰۴۶n;

import B.e0;
import T.p;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۷l;
import p۰۶۲s0.d0;
import p۰۶۴t.u;

/* JADX INFO: loaded from: classes.dex */
public final class K extends p implements InterfaceC۰۷۷۷l, d0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u f۹۳۴۹u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۹۳۵۰v;

    @Override // T.p
    public final void C0() {
        u uVar = this.f۹۳۴۹u;
        if (uVar != null) {
            uVar.c();
        }
        this.f۹۳۴۹u = null;
    }

    @Override // p۰۶۲s0.d0
    public final void q0() {
        p۰۴۵m2.u uVar = new p۰۴۵m2.u();
        AbstractC۰۷۷۲g.q(this, new e0(uVar, 8, this));
        u uVar2 = (u) uVar.f۹۳۱۲h;
        if (this.f۹۳۵۰v) {
            u uVar3 = this.f۹۳۴۹u;
            if (uVar3 != null) {
                uVar3.c();
            }
            if (uVar2 != null) {
                uVar2.b();
            } else {
                uVar2 = null;
            }
            this.f۹۳۴۹u = uVar2;
        }
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }
}
