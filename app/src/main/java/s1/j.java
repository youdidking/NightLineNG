package s1;

import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements androidx.lifecycle.r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۸۰۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۸۰۲i;

    public /* synthetic */ j(int i3, Object obj) {
        this.f۱۰۸۰۱h = i3;
        this.f۱۰۸۰۲i = obj;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r3, EnumC۰۵۰۱n r4) {
        boolean z3;
        switch (this.f۱۰۸۰۱h) {
            case 0:
                z zVar = (z) this.f۱۰۸۰۲i;
                p۰۴۵m2.j.f(zVar, "this$0");
                zVar.f۱۰۸۸۹r = r4.a();
                if (zVar.f۱۰۸۷۴c != null) {
                    for (h hVar : zVar.f۱۰۸۷۸g) {
                        hVar.getClass();
                        hVar.f۱۰۷۸۸k = r4.a();
                        hVar.i();
                    }
                }
                break;
            default:
                p۰۸۱x1.e eVar = (p۰۸۱x1.e) this.f۱۰۸۰۲i;
                p۰۴۵m2.j.f(eVar, "this$0");
                if (r4 != EnumC۰۵۰۱n.ON_START) {
                    z3 = r4 != EnumC۰۵۰۱n.ON_STOP;
                }
                eVar.f۱۲۱۴۹f = z3;
                break;
        }
    }
}
