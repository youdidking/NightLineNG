package p۰۶۸u;

import Y1.n;
import android.graphics.Rect;
import android.view.View;
import c2.d;
import p۰۴۱l2.a;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.b0;

/* JADX INFO: loaded from: classes.dex */
public final class j implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۷۷۸m f۱۱۵۶۰h;

    public j(InterfaceC۰۷۷۸m r3) {
        this.f۱۱۵۶۰h = r3;
    }

    @Override // p۰۶۸u.a
    public final Object A(b0 b0Var, a aVar, d dVar) {
        View viewV = AbstractC۰۷۷۲g.v(this.f۱۱۵۶۰h);
        long jZ = b0Var.z(0L);
        Z.d dVar2 = (Z.d) aVar.invoke();
        Z.d dVarI = dVar2 != null ? dVar2.i(jZ) : null;
        if (dVarI != null) {
            viewV.requestRectangleOnScreen(new Rect((int) dVarI.f۶۷۹۶a, (int) dVarI.f۶۷۹۷b, (int) dVarI.f۶۷۹۸c, (int) dVarI.f۶۷۹۹d), false);
        }
        return n.f۶۷۷۲a;
    }
}
