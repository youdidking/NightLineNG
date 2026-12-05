package p۰۶۵t0;

import H.AbstractC۰۲۱۰s;
import H.C۰۲۱۶v;
import P.a;
import R.n;
import android.view.View;
import android.view.ViewGroup;
import com.youdidking.nightlineng.R;
import p۰۴۵m2.j;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۲s0.t0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۸۶y2.b;
import p۰۸۶y2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f۱۱۳۲۸a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
    public static final p1 a(AbstractC۰۸۰۸a r6, AbstractC۰۲۱۰s r7, a aVar) {
        C۰۸۴۵t r3;
        C۰۲۱۶v r4;
        p1 p1Var;
        if (AbstractC۰۸۴۴s0.f۱۱۳۳۲a.compareAndSet(false, true)) {
            b bVarA = i.a(1, 0, 6);
            AbstractC۰۸۸۳z.r(AbstractC۰۸۸۳z.a((c2.i) X.f۱۱۱۷۹t.getValue()), null, 0, new C۰۸۴۲r0(bVarA, null), 3);
            C۰۷۶۶a r5 = new C۰۷۶۶a(8, bVarA);
            synchronized (n.f۶۳۲۰b) {
                n.f۶۳۲۶h = Z1.n.r0(n.f۶۳۲۶h, r5);
            }
            n.a();
        }
        if (r6.getChildCount() > 0) {
            View childAt = r6.getChildAt(0);
            if (childAt instanceof C۰۸۴۵t) {
                r3 = (C۰۸۴۵t) childAt;
            }
            if (r3 == null) {
                r3 = new C۰۸۴۵t(r6.getContext(), r7.h());
                r6.addView(r3.getView(), f۱۱۳۲۸a);
            }
            r4 = new C۰۲۱۶v(r7, new t0(r3.getRoot()));
            Object tag = r3.getView().getTag(R.id.wrapped_composition_tag);
            p1Var = tag instanceof p1 ? (p1) tag : null;
            if (p1Var == null) {
                p1Var = new p1(r3, r4);
                r3.getView().setTag(R.id.wrapped_composition_tag, p1Var);
            }
            p1Var.c(aVar);
            if (!j.a(r3.getCoroutineContext(), r7.h())) {
                r3.setCoroutineContext(r7.h());
            }
            return p1Var;
        }
        r6.removeAllViews();
        r3 = null;
        if (r3 == null) {
            r3 = new C۰۸۴۵t(r6.getContext(), r7.h());
            r6.addView(r3.getView(), f۱۱۳۲۸a);
        }
        r4 = new C۰۲۱۶v(r7, new t0(r3.getRoot()));
        Object tag2 = r3.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof p1) {
        }
        if (p1Var == null) {
            p1Var = new p1(r3, r4);
            r3.getView().setTag(R.id.wrapped_composition_tag, p1Var);
        }
        p1Var.c(aVar);
        if (!j.a(r3.getCoroutineContext(), r7.h())) {
            r3.setCoroutineContext(r7.h());
        }
        return p1Var;
    }
}
