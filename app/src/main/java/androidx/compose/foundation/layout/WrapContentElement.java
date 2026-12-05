package androidx.compose.foundation.layout;

import T.p;
import p۰۳۸l.H;
import p۰۴۱l2.e;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۵۸r.f0;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class WrapContentElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۷۱۱۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۷۱۱۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f۷۱۲۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f۷۱۲۱e;

    public WrapContentElement(int i3, boolean z3, e eVar, Object obj) {
        this.f۷۱۱۸b = i3;
        this.f۷۱۱۹c = z3;
        this.f۷۱۲۰d = eVar;
        this.f۷۱۲۱e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f۷۱۱۸b == wrapContentElement.f۷۱۱۸b && this.f۷۱۱۹c == wrapContentElement.f۷۱۱۹c && j.a(this.f۷۱۲۱e, wrapContentElement.f۷۱۲۱e);
    }

    public final int hashCode() {
        return this.f۷۱۲۱e.hashCode() + H.c(AbstractC۰۶۲۱j.c(this.f۷۱۱۸b) * 31, 31, this.f۷۱۱۹c);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        f0 f0Var = new f0();
        f0Var.f۱۰۲۳۶u = this.f۷۱۱۸b;
        f0Var.f۱۰۲۳۷v = this.f۷۱۱۹c;
        f0Var.f۱۰۲۳۸w = this.f۷۱۲۰d;
        return f0Var;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        f0 f0Var = (f0) pVar;
        f0Var.f۱۰۲۳۶u = this.f۷۱۱۸b;
        f0Var.f۱۰۲۳۷v = this.f۷۱۱۹c;
        f0Var.f۱۰۲۳۸w = this.f۷۱۲۰d;
    }
}
