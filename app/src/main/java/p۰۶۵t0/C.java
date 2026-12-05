package p۰۶۵t0;

import B.e0;
import Y1.n;
import android.view.accessibility.AccessibilityEvent;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class C extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۰۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E f۱۱۰۲۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(E e3, int i3) {
        super(1);
        this.f۱۱۰۲۲i = i3;
        this.f۱۱۰۲۳j = e3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۱۰۲۲i) {
            case 0:
                E e3 = this.f۱۱۰۲۳j;
                return Boolean.valueOf(e3.f۱۱۰۴۳d.getParent().requestSendAccessibilityEvent(e3.f۱۱۰۴۳d, (AccessibilityEvent) obj));
            default:
                M0 m3 = (M0) obj;
                E e4 = this.f۱۱۰۲۳j;
                e4.getClass();
                if (m3.f۱۱۱۰۲i.contains(m3)) {
                    e4.f۱۱۰۴۳d.getSnapshotObserver().a(m3, e4.f۱۱۰۴۲M, new e0(m3, 13, e4));
                }
                return n.f۶۷۷۲a;
        }
    }
}
