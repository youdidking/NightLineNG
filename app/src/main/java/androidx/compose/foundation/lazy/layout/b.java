package androidx.compose.foundation.lazy.layout;

import B.H;
import E.C۰۱۰۳o;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.I;
import H.InterfaceC۰۱۸۲d0;
import H.X;
import H.Y0;
import T.q;
import Y1.n;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۴۲m.C۰۶۱۲a;
import p۰۴۵m2.k;
import p۰۵۶q0.V;
import p۰۵۶q0.Y;
import p۰۶۴t.RunnableC۰۷۹۹b;
import p۰۶۴t.y;
import p۰۶۴t.z;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y f۷۱۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f۷۱۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۷۱۴۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y0 f۷۱۴۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(y yVar, q qVar, e eVar, InterfaceC۰۱۸۲d0 r4) {
        super(3);
        this.f۷۱۴۴i = yVar;
        this.f۷۱۴۵j = qVar;
        this.f۷۱۴۶k = eVar;
        this.f۷۱۴۷l = r4;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        q qVarJ;
        Q.c cVar = (Q.c) obj;
        C۰۲۰۷q r13 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        Object objP = r13.P();
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (objP == x3) {
            objP = new p۰۶۴t.q(cVar, new H((InterfaceC۰۱۸۲d0) this.f۷۱۴۷l, 7));
            r13.j0(objP);
        }
        p۰۶۴t.q qVar = (p۰۶۴t.q) objP;
        Object objP2 = r13.P();
        if (objP2 == x3) {
            objP2 = new Y(new s(qVar));
            r13.j0(objP2);
        }
        Y y3 = (Y) objP2;
        y yVar = this.f۷۱۴۴i;
        if (yVar != null) {
            r13.Z(205264983);
            r13.Z(6622915);
            View view = (View) r13.l(AndroidCompositionLocals_androidKt.f۷۲۵۱f);
            boolean zG = r13.g(view);
            Object objP3 = r13.P();
            if (zG || objP3 == x3) {
                objP3 = new RunnableC۰۷۹۹b(view);
                r13.j0(objP3);
            }
            RunnableC۰۷۹۹b r5 = (RunnableC۰۷۹۹b) objP3;
            r13.r(false);
            Object[] objArr = {yVar, qVar, y3, r5};
            boolean zG2 = r13.g(yVar) | r13.i(qVar) | r13.i(y3) | r13.i(r5);
            Object objP4 = r13.P();
            if (zG2 || objP4 == x3) {
                C۰۶۱۲a r10 = new C۰۶۱۲a(yVar, qVar, y3, r5, 4);
                r13.j0(r10);
                objP4 = r10;
            }
            p۰۴۱l2.c cVar2 = (p۰۴۱l2.c) objP4;
            boolean zG3 = false;
            for (Object obj4 : Arrays.copyOf(objArr, 4)) {
                zG3 |= r13.g(obj4);
            }
            Object objP5 = r13.P();
            if (zG3 || objP5 == x3) {
                r13.j0(new I(cVar2));
            }
        } else {
            r13.Z(205858881);
        }
        r13.r(false);
        int i3 = z.f۱۰۹۹۵b;
        q qVar2 = this.f۷۱۴۵j;
        if (yVar != null && (qVarJ = qVar2.j(new TraversablePrefetchStateModifierElement(yVar))) != null) {
            qVar2 = qVarJ;
        }
        boolean zG4 = r13.g(qVar);
        e eVar = this.f۷۱۴۶k;
        boolean zG5 = zG4 | r13.g(eVar);
        Object objP6 = r13.P();
        if (zG5 || objP6 == x3) {
            objP6 = new C۰۱۰۳o(qVar, 10, eVar);
            r13.j0(objP6);
        }
        V.c(y3, qVar2, (e) objP6, r13, 8);
        return n.f۶۷۷۲a;
    }
}
