package p۰۶۵t0;

import B.X;
import E.C0;
import T.p;
import W.a;
import W.c;
import W.d;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import p۰۳۱j.C۰۵۸۶a;
import p۰۳۱j.C۰۵۹۱f;
import p۰۳۳j1.i;
import p۰۴۵m2.q;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;
import p۰۶۲s0.q0;

/* JADX INFO: renamed from: t0.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC۰۸۳۹p0 implements View.OnDragListener, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۱۱۳۱۱a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۵۹۱f f۱۱۳۱۲b = new C۰۵۹۱f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DragAndDropModifierOnDragListener$modifier$1 f۱۱۳۱۳c = new U() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.f۷۲۵۲b.f۱۱۳۱۱a.hashCode();
        }

        @Override // p۰۶۲s0.U
        public final p l() {
            return this.f۷۲۵۲b.f۱۱۳۱۱a;
        }

        @Override // p۰۶۲s0.U
        public final /* bridge */ /* synthetic */ void m(p pVar) {
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        X x3 = new X(dragEvent);
        int action = dragEvent.getAction();
        q0 q0Var = q0.f۱۰۷۱۷h;
        d dVar = this.f۱۱۳۱۱a;
        switch (action) {
            case 1:
                dVar.getClass();
                q qVar = new q();
                c cVar = new c(x3, dVar, qVar);
                if (cVar.i(dVar) == q0Var) {
                    AbstractC۰۷۷۲g.x(dVar, cVar);
                }
                boolean z3 = qVar.f۹۳۰۸h;
                C۰۵۹۱f r6 = this.f۱۱۳۱۲b;
                r6.getClass();
                C۰۵۸۶a r3 = new C۰۵۸۶a(r6);
                while (r3.hasNext()) {
                    ((d) r3.next()).M0(x3);
                }
                return z3;
            case 2:
                dVar.L0(x3);
                return false;
            case 3:
                return dVar.I0(x3);
            case 4:
                dVar.getClass();
                C0 c3 = new C0(12, x3);
                if (c3.i(dVar) != q0Var) {
                    return false;
                }
                AbstractC۰۷۷۲g.x(dVar, c3);
                return false;
            case 5:
                dVar.J0(x3);
                return false;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                dVar.K0(x3);
                return false;
            default:
                return false;
        }
    }
}
