package p۰۴۳m0;

import Z1.o;
import java.util.List;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.u;
import p۰۶۲s0.q0;
import p۰۶۲s0.r0;
import p۰۶۴t.J;
import p۰۶۴t.y;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p۰۴۵m2.k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۲۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۹۲۴۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(u uVar, int i3) {
        super(1);
        this.f۹۲۴۲i = i3;
        this.f۹۲۴۳j = uVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۹۲۴۲i) {
            case 0:
                l lVar = (l) obj;
                u uVar = this.f۹۲۴۳j;
                Object obj2 = uVar.f۹۳۱۲h;
                if ((obj2 == null && lVar.f۹۲۴۶w) || (obj2 != null && lVar.f۹۲۴۵v && lVar.f۹۲۴۶w)) {
                    uVar.f۹۳۱۲h = lVar;
                }
                return Boolean.TRUE;
            case 1:
                l lVar2 = (l) obj;
                q0 q0Var = q0.f۱۰۷۱۷h;
                if (!lVar2.f۹۲۴۶w) {
                    return q0Var;
                }
                this.f۹۲۴۳j.f۹۳۱۲h = lVar2;
                return lVar2.f۹۲۴۵v ? q0.f۱۰۷۱۸i : q0Var;
            case 2:
                l lVar3 = (l) obj;
                if (lVar3.f۹۲۴۵v && lVar3.f۹۲۴۶w) {
                    this.f۹۲۴۳j.f۹۳۱۲h = lVar3;
                }
                return Boolean.TRUE;
            default:
                r0 r0Var = (r0) obj;
                j.d(r0Var, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                y yVar = ((J) r0Var).f۱۰۹۳۳u;
                u uVar2 = this.f۹۲۴۳j;
                List listT = (List) uVar2.f۹۳۱۲h;
                if (listT != null) {
                    listT.add(yVar);
                } else {
                    listT = o.T(yVar);
                }
                uVar2.f۹۳۱۲h = listT;
                return q0.f۱۰۷۱۸i;
        }
    }
}
