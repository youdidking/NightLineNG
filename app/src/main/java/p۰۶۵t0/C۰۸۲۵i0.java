package p۰۶۵t0;

import E.C۰۰۹۵l0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.X;
import android.content.Context;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: t0.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۲۵i0 extends AbstractC۰۸۰۸a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۱۲۴۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۱۱۲۴۷q;

    public C۰۸۲۵i0(Context context) {
        super(context, null, 0);
        this.f۱۱۲۴۶p = C۰۱۸۱d.O(null, X.f۲۷۲۶m);
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final void a(int i3, C۰۲۰۷q r5) {
        int i4;
        r5.b0(420213850);
        if ((i3 & 6) == 0) {
            i4 = (r5.i(this) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r5.F()) {
            r5.U();
        } else {
            e eVar = (e) this.f۱۱۲۴۶p.getValue();
            if (eVar == null) {
                r5.Z(358373017);
            } else {
                r5.Z(150107752);
                eVar.invoke(r5, 0);
            }
            r5.r(false);
        }
        C۰۲۱۵u0 r6 = r5.v();
        if (r6 != null) {
            r6.f۲۸۶۳d = new C۰۰۹۵l0(i3, 7, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C۰۸۲۵i0.class.getName();
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f۱۱۲۴۷q;
    }

    public final void setContent(e eVar) {
        this.f۱۱۲۴۷q = true;
        this.f۱۱۲۴۶p.setValue(eVar);
        if (isAttachedToWindow()) {
            c();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
