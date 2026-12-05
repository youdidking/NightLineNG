package p۰۶۵t0;

import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.youdidking.nightlineng.R;
import java.util.Iterator;
import p۰۰۵b1.C۰۵۴۳v;
import p۰۴۵m2.j;
import p۰۶۷t2.h;
import p۰۷۸w2.X;

/* JADX INFO: renamed from: t0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC۰۸۵۱w implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۴۳۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۴۳۷i;

    public /* synthetic */ ViewOnAttachStateChangeListenerC۰۸۵۱w(int i3, Object obj) {
        this.f۱۱۴۳۶h = i3;
        this.f۱۱۴۳۷i = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f۱۱۴۳۶h) {
            case 0:
                E e3 = (E) this.f۱۱۴۳۷i;
                AccessibilityManager accessibilityManager = e3.f۱۱۰۴۶g;
                accessibilityManager.addAccessibilityStateChangeListener(e3.f۱۱۰۴۸i);
                accessibilityManager.addTouchExplorationStateChangeListener(e3.f۱۱۰۴۹j);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z3;
        switch (this.f۱۱۴۳۶h) {
            case 0:
                E e3 = (E) this.f۱۱۴۳۷i;
                e3.f۱۱۰۵۱l.removeCallbacks(e3.f۱۱۰۴۰K);
                AccessibilityManager accessibilityManager = e3.f۱۱۰۴۶g;
                accessibilityManager.removeAccessibilityStateChangeListener(e3.f۱۱۰۴۸i);
                accessibilityManager.removeTouchExplorationStateChangeListener(e3.f۱۱۰۴۹j);
                break;
            case 1:
                AbstractC۰۸۰۸a r6 = (AbstractC۰۸۰۸a) this.f۱۱۴۳۷i;
                j.f(r6, "<this>");
                Iterator it = h.n(r6.getParent(), C۰۵۴۳v.f۷۸۵۵p).iterator();
                while (true) {
                    z3 = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            j.f(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z3 = true;
                            }
                        }
                    }
                }
                if (!z3) {
                    r6.d();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((X) this.f۱۱۴۳۷i).b(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
