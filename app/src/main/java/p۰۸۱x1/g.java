package p۰۸۱x1;

import android.view.View;
import com.youdidking.nightlineng.R;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class g extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f۱۲۱۵۰j = new g(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g f۱۲۱۵۱k = new g(1, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۱۵۲i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i3, int i4) {
        super(i3);
        this.f۱۲۱۵۲i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        View view = (View) obj;
        switch (this.f۱۲۱۵۲i) {
            case 0:
                j.f(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                j.f(view, "view");
                Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof f) {
                    return (f) tag;
                }
                return null;
        }
    }
}
