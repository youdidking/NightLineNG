package p۰۸۴y0;

import B2.e;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import J.d;
import X.k;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import c2.i;
import java.util.Comparator;
import java.util.function.Consumer;
import p۰۰۱a0.K;
import p۰۴۱l2.c;
import p۰۵۳o2.a;
import p۰۵۶q0.V;
import p۰۶۲s0.b0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۸۸z0.n;
import p۰۸۸z0.o;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۲۲۰۹a = C۰۱۸۱d.O(Boolean.FALSE, X.f۲۷۲۶m);

    public final void a(View view, o oVar, i iVar, Consumer<ScrollCaptureTarget> consumer) {
        d dVar = new d(new l[16]);
        p۰۶۷t2.i.j(oVar.a(), 0, new j(dVar));
        final c[] cVarArr = {d.f۱۲۱۸۹k, d.f۱۲۱۹۰l};
        dVar.q(new Comparator() { // from class: b2.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                for (c cVar : cVarArr) {
                    int iV = k.v((Comparable) cVar.i(obj), (Comparable) cVar.i(obj2));
                    if (iV != 0) {
                        return iV;
                    }
                }
                return 0;
            }
        });
        l lVar = (l) (dVar.l() ? null : dVar.f۴۰۱۳h[dVar.f۴۰۱۵j - 1]);
        if (lVar == null) {
            return;
        }
        e eVarA = AbstractC۰۸۸۳z.a(iVar);
        n nVar = lVar.f۱۲۲۱۰a;
        N0.i iVar2 = lVar.f۱۲۲۱۲c;
        f fVar = new f(nVar, iVar2, eVarA, this);
        b0 b0Var = (b0) lVar.f۱۲۲۱۳d;
        Z.d dVarY = V.g(b0Var).Y(b0Var, true);
        long j3 = a.j(iVar2.f۴۶۰۲a, iVar2.f۴۶۰۳b);
        ScrollCaptureTarget scrollCaptureTargetC = C0.n.c(view, new Rect(Math.round(dVarY.f۶۷۹۶a), Math.round(dVarY.f۶۷۹۷b), Math.round(dVarY.f۶۷۹۸c), Math.round(dVarY.f۶۷۹۹d)), new Point((int) (j3 >> 32), (int) (j3 & 4294967295L)), fVar);
        scrollCaptureTargetC.setScrollBounds(K.z(iVar2));
        consumer.accept(scrollCaptureTargetC);
    }
}
