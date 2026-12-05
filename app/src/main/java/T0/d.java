package T0;

import X.k;
import android.app.ActionBar;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.E;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.J;
import com.youdidking.nightlineng.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p۰۰۵b1.AbstractC۰۵۴۰s;
import p۰۰۵b1.r;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends Activity implements InterfaceC۰۵۰۶t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۵۰۸v f۶۴۹۲h = new C۰۵۰۸v(this);

    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zBooleanValue;
        j.f(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        if (k.x(decorView, keyEvent)) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return super.dispatchKeyEvent(keyEvent);
        }
        onUserInteraction();
        Window window = getWindow();
        boolean z3 = false;
        if (window.hasFeature(8)) {
            ActionBar actionBar = getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!k.f۶۶۷۵a) {
                    try {
                        k.f۶۶۷۶b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused) {
                    }
                    k.f۶۶۷۵a = true;
                }
                Method method = k.f۶۶۷۶b;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(actionBar, keyEvent);
                        if (objInvoke == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window.getDecorView();
        int i3 = AbstractC۰۵۴۰s.f۷۸۵۳a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = r.f۷۸۴۹d;
            r rVar = (r) decorView2.getTag(R.id.tag_unhandled_key_event_manager);
            if (rVar == null) {
                rVar = new r();
                rVar.f۷۸۵۰a = null;
                rVar.f۷۸۵۱b = null;
                rVar.f۷۸۵۲c = null;
                decorView2.setTag(R.id.tag_unhandled_key_event_manager, rVar);
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = rVar.f۷۸۵۰a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = r.f۷۸۴۹d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        try {
                            if (rVar.f۷۸۵۰a == null) {
                                rVar.f۷۸۵۰a = new WeakHashMap();
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                ArrayList arrayList3 = r.f۷۸۴۹d;
                                View view = (View) ((WeakReference) arrayList3.get(size)).get();
                                if (view == null) {
                                    arrayList3.remove(size);
                                } else {
                                    rVar.f۷۸۵۰a.put(view, Boolean.TRUE);
                                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        rVar.f۷۸۵۰a.put((View) parent, Boolean.TRUE);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            View viewA = rVar.a(decorView2);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (rVar.f۷۸۵۱b == null) {
                        rVar.f۷۸۵۱b = new SparseArray();
                    }
                    rVar.f۷۸۵۱b.put(keyCode, new WeakReference(viewA));
                }
            }
            if (viewA != null) {
                z3 = true;
            }
        }
        if (z3) {
            return true;
        }
        return keyEvent.dispatch(this, decorView2 != null ? decorView2.getKeyDispatcherState() : null, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        j.f(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        if (k.x(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i3 = E.f۷۴۵۵i;
        J.j(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        j.f(bundle, "outState");
        this.f۶۴۹۲h.g(EnumC۰۵۰۲o.f۷۵۰۸j);
        super.onSaveInstanceState(bundle);
    }
}
