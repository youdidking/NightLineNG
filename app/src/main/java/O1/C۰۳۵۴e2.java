package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.Set;

/* JADX INFO: renamed from: O1.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۵۴e2 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۴۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۵۴۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۵۴۲۴j;

    public /* synthetic */ C۰۳۵۴e2(int i3, Object obj, boolean z3) {
        this.f۵۴۲۲h = i3;
        this.f۵۴۲۳i = z3;
        this.f۵۴۲۴j = obj;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۵۴۲۲h) {
            case 0:
                H1.o oVar = (H1.o) obj;
                p۰۴۵m2.j.f(oVar, "s");
                boolean z3 = this.f۵۴۲۳i;
                S s3 = (S) this.f۵۴۲۴j;
                Set set = oVar.f۳۱۹۲F;
                return H1.o.a(oVar, false, false, null, null, null, null, 0L, 0, 0, 0, null, null, 0L, null, null, null, false, 0, 0L, 0, null, false, 0, null, null, null, false, 0, false, false, 0, z3 ? Z1.H.V(set, s3.f۵۱۶۶a) : Z1.H.W(set, s3.f۵۱۶۶a), null, null, false, false, false, 0, 0, false, 0, 0, null, false, false, false, false, null, 0, false, false, false, 0, null, false, false, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, Integer.MAX_VALUE, -1, 16383);
            case 1:
                H1.o oVar2 = (H1.o) obj;
                p۰۴۵m2.j.f(oVar2, "s");
                boolean z4 = this.f۵۴۲۳i;
                S s4 = (S) this.f۵۴۲۴j;
                Set set2 = oVar2.f۳۱۹۲F;
                return H1.o.a(oVar2, false, false, null, null, null, null, 0L, 0, 0, 0, null, null, 0L, null, null, null, false, 0, 0L, 0, null, false, 0, null, null, null, false, 0, false, false, 0, z4 ? Z1.H.W(set2, s4.f۵۱۶۶a) : Z1.H.V(set2, s4.f۵۱۶۶a), null, null, false, false, false, 0, 0, false, 0, 0, null, false, false, false, false, null, 0, false, false, false, 0, null, false, false, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, Integer.MAX_VALUE, -1, 16383);
            default:
                p۰۴۵m2.j.f((N0.b) obj, "$this$offset");
                return new N0.h(p۰۵۳o2.a.j(0, this.f۵۴۲۳i ? p۰۵۳o2.a.r0(p۰۳۶k0.c.v((InterfaceC۰۱۸۲d0) this.f۵۴۲۴j)) : 0));
        }
    }
}
