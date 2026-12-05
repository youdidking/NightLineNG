package p۰۰۳b;

import android.content.res.Resources;
import android.view.View;
import com.youdidking.nightlineng.R;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class G extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G f۷۶۳۷j = new G(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final G f۷۶۳۸k = new G(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G f۷۶۳۹l = new G(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۶۴۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i3, int i4) {
        super(i3);
        this.f۷۶۴۰i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۷۶۴۰i) {
            case 0:
                Resources resources = (Resources) obj;
                j.f(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 1:
                View view = (View) obj;
                j.f(view, "it");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                j.f(view2, "it");
                Object tag = view2.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag instanceof F) {
                    return (F) tag;
                }
                return null;
        }
    }
}
