package p۰۰۳b;

import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.r;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class B implements r, InterfaceC۰۵۱۷c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۵۰۸v f۷۶۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f۷۶۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C f۷۶۲۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D f۷۶۲۵k;

    public B(D d3, C۰۵۰۸v r3, v vVar) {
        j.f(vVar, "onBackPressedCallback");
        this.f۷۶۲۵k = d3;
        this.f۷۶۲۲h = r3;
        this.f۷۶۲۳i = vVar;
        r3.a(this);
    }

    @Override // p۰۰۳b.InterfaceC۰۵۱۷c
    public final void cancel() {
        this.f۷۶۲۲h.f(this);
        v vVar = this.f۷۶۲۳i;
        vVar.getClass();
        vVar.f۷۶۹۸b.remove(this);
        C c3 = this.f۷۶۲۴j;
        if (c3 != null) {
            c3.cancel();
        }
        this.f۷۶۲۴j = null;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r3, EnumC۰۵۰۱n r4) {
        if (r4 == EnumC۰۵۰۱n.ON_START) {
            this.f۷۶۲۴j = this.f۷۶۲۵k.b(this.f۷۶۲۳i);
            return;
        }
        if (r4 != EnumC۰۵۰۱n.ON_STOP) {
            if (r4 == EnumC۰۵۰۱n.ON_DESTROY) {
                cancel();
            }
        } else {
            C c3 = this.f۷۶۲۴j;
            if (c3 != null) {
                c3.cancel();
            }
        }
    }
}
