package p۰۰۵b1;

import android.view.View;
import com.youdidking.nightlineng.R;
import java.util.Objects;
import p۰۱۰d1.a;
import p۰۳۱j.H;

/* JADX INFO: renamed from: b1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۵۳۷o {
    public static void a(View view, InterfaceC۰۵۳۹q r3) {
        H h3 = (H) view.getTag(R.id.tag_unhandled_key_listeners);
        if (h3 == null) {
            h3 = new H();
            view.setTag(R.id.tag_unhandled_key_listeners, h3);
        }
        Objects.requireNonNull(r3);
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new ViewOnUnhandledKeyEventListenerC۰۵۳۶n();
        h3.put(r3, onUnhandledKeyEventListener);
        view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, InterfaceC۰۵۳۹q r3) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        H h3 = (H) view.getTag(R.id.tag_unhandled_key_listeners);
        if (h3 == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) h3.get(r3)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i3) {
        return (T) view.requireViewById(i3);
    }

    public static void g(View view, boolean z3) {
        view.setAccessibilityHeading(z3);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, a aVar) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z3) {
        view.setScreenReaderFocusable(z3);
    }
}
