package androidx.lifecycle;

import android.view.View;
import com.youdidking.nightlineng.R;

/* JADX INFO: loaded from: classes.dex */
public final class W extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final W f۷۴۸۹j = new W(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final W f۷۴۹۰k = new W(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final W f۷۴۹۱l = new W(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final W f۷۴۹۲m = new W(1, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۴۹۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W(int i3, int i4) {
        super(i3);
        this.f۷۴۹۳i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        View view = (View) obj;
        switch (this.f۷۴۹۳i) {
            case 0:
                p۰۴۵m2.j.f(view, "currentView");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                p۰۴۵m2.j.f(view, "viewParent");
                Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC۰۵۰۶t) {
                    return (InterfaceC۰۵۰۶t) tag;
                }
                return null;
            case 2:
                p۰۴۵m2.j.f(view, "view");
                Object parent2 = view.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                p۰۴۵m2.j.f(view, "view");
                Object tag2 = view.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof V) {
                    return (V) tag2;
                }
                return null;
        }
    }
}
