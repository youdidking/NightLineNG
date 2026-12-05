package Q0;

import E.C۰۰۹۵l0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.X;
import android.content.Context;
import android.view.View;
import android.view.Window;
import p۰۶۵t0.AbstractC۰۸۰۸a;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC۰۸۰۸a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Window f۶۲۲۴p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C۰۱۹۸l0 f۶۲۲۵q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f۶۲۲۶r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f۶۲۲۷s;

    public r(Context context, Window window) {
        super(context);
        this.f۶۲۲۴p = window;
        this.f۶۲۲۵q = C۰۱۸۱d.O(p.f۶۲۲۲a, X.f۲۷۲۶m);
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final void a(int i3, C۰۲۰۷q r4) {
        int i4;
        r4.b0(1735448596);
        if ((i3 & 6) == 0) {
            i4 = (r4.i(this) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r4.F()) {
            r4.U();
        } else {
            ((p۰۴۱l2.e) this.f۶۲۲۵q.getValue()).invoke(r4, 0);
        }
        C۰۲۱۵u0 r5 = r4.v();
        if (r5 != null) {
            r5.f۲۸۶۳d = new C۰۰۹۵l0(i3, 1, this);
        }
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final void f(boolean z3, int i3, int i4, int i5, int i6) {
        View childAt;
        super.f(z3, i3, i4, i5, i6);
        if (this.f۶۲۲۶r || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.f۶۲۲۴p.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final void g(int i3, int i4) {
        if (this.f۶۲۲۶r) {
            super.g(i3, i4);
            return;
        }
        super.g(View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f۶۲۲۷s;
    }
}
