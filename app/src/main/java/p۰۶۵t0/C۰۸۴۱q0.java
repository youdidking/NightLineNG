package p۰۶۵t0;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.youdidking.nightlineng.R;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.r;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: t0.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۸۴۱q0 extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۱۱۳۲۰h;

    public C۰۸۴۱q0(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void a(r rVar, View view, long j3) {
        super.drawChild(AbstractC۰۴۴۷d.a(rVar), view, j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            j.d(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((V0) childAt).f۱۱۱۷۰o) {
                this.f۱۱۳۲۰h = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f۱۱۳۲۰h = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f۱۱۳۲۰h) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
    }
}
