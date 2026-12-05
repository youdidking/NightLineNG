package p۰۰۵b1;

import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.youdidking.nightlineng.R;
import java.util.WeakHashMap;
import p۰۵۸r.C;

/* JADX INFO: renamed from: b1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۵۴۰s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f۷۸۵۳a = 0;

    static {
        new WeakHashMap();
    }

    public static void a(View view, C c3) {
        View.OnApplyWindowInsetsListener zVar = null;
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(c3 != null ? new B(c3) : null);
            return;
        }
        PathInterpolator pathInterpolator = A.f۷۷۹۰d;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (c3 == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, null);
            if (tag != null) {
                return;
            }
        } else {
            zVar = new z(view, c3);
            view.setTag(R.id.tag_window_insets_animation_callback, zVar);
            if (tag != null) {
                return;
            }
        }
        view.setOnApplyWindowInsetsListener(zVar);
    }
}
