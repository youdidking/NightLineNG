package H;

import java.util.ArrayList;
import java.util.Iterator;
import p۰۴۲m.InterfaceC۰۶۲۹s;

/* JADX INFO: loaded from: classes.dex */
public final class X0 implements InterfaceC۰۶۲۹s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f۲۷۲۸h;

    public X0(float f3, float f4, p۰۴۲m.r rVar) {
        p۰۶۰r2.d dVarP = X.k.P(0, rVar.b());
        ArrayList arrayList = new ArrayList(Z1.p.W(dVarP));
        Iterator it = dVarP.iterator();
        while (((p۰۶۰r2.c) it).f۱۰۳۰۶j) {
            arrayList.add(new p۰۴۲m.B(f3, f4, rVar.a(((Z1.C) it).a())));
        }
        this.f۲۷۲۸h = arrayList;
    }

    public void a(float f3, float f4) {
        this.f۲۷۲۸h.add(new p۰۲۱g0.m(f3, f4));
    }

    public Object b() {
        ArrayList arrayList = this.f۲۷۲۸h;
        return arrayList.remove(arrayList.size() - 1);
    }

    public void c(Object obj) {
        this.f۲۷۲۸h.add(obj);
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۹s
    public p۰۴۲m.A get(int i3) {
        return (p۰۴۲m.B) this.f۲۷۲۸h.get(i3);
    }

    public X0(int i3) {
        this.f۲۷۲۸h = new ArrayList(i3);
    }

    public X0(int i3, boolean z3) {
        switch (i3) {
            case 2:
                this.f۲۷۲۸h = new ArrayList(32);
                break;
            default:
                this.f۲۷۲۸h = new ArrayList();
                break;
        }
    }
}
