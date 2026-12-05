package p۰۰۳b;

import Z1.l;
import p۰۴۱l2.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC۰۵۱۷c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f۷۶۲۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f۷۶۲۷i;

    public C(D d3, v vVar) {
        j.f(vVar, "onBackPressedCallback");
        this.f۷۶۲۷i = d3;
        this.f۷۶۲۶h = vVar;
    }

    @Override // p۰۰۳b.InterfaceC۰۵۱۷c
    public final void cancel() {
        D d3 = this.f۷۶۲۷i;
        l lVar = d3.f۷۶۲۹b;
        v vVar = this.f۷۶۲۶h;
        lVar.remove(vVar);
        if (j.a(d3.f۷۶۳۰c, vVar)) {
            vVar.getClass();
            d3.f۷۶۳۰c = null;
        }
        vVar.getClass();
        vVar.f۷۶۹۸b.remove(this);
        a aVar = vVar.f۷۶۹۹c;
        if (aVar != null) {
            aVar.invoke();
        }
        vVar.f۷۶۹۹c = null;
    }
}
