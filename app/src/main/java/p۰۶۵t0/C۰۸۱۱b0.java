package p۰۶۵t0;

import Y0.d;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Iterator;
import p۰۳۸l.H;
import p۰۶۲s0.E;

/* JADX INFO: renamed from: t0.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۱۱b0 extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f۱۱۲۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f۱۱۲۰۸i;

    public C۰۸۱۱b0(Context context) {
        super(context);
        setClipChildren(false);
        this.f۱۱۲۰۷h = new HashMap();
        this.f۱۱۲۰۸i = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<Object, E> getHolderToLayoutNode() {
        return this.f۱۱۲۰۷h;
    }

    public final HashMap<E, Object> getLayoutNodeToHolder() {
        return this.f۱۱۲۰۸i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        Iterator it = this.f۱۱۲۰۷h.keySet().iterator();
        if (it.hasNext()) {
            H.h(it.next());
            throw null;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        if (!(View.MeasureSpec.getMode(i3) == 1073741824)) {
            d.Q("widthMeasureSpec should be EXACTLY");
            throw null;
        }
        if (!(View.MeasureSpec.getMode(i4) == 1073741824)) {
            d.Q("heightMeasureSpec should be EXACTLY");
            throw null;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i3), View.MeasureSpec.getSize(i4));
        Iterator it = this.f۱۱۲۰۷h.keySet().iterator();
        if (it.hasNext()) {
            H.h(it.next());
            throw null;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            E e3 = (E) this.f۱۱۲۰۷h.get(childAt);
            if (childAt.isLayoutRequested() && e3 != null) {
                E.U(e3, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }
}
