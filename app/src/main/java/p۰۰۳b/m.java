package p۰۰۳b;

import B.T;
import D.t;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.J;
import com.youdidking.nightlineng.R;
import p۰۴۵m2.j;
import p۰۶۹u0.a;
import p۰۸۱x1.e;
import p۰۸۱x1.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends Dialog implements InterfaceC۰۵۰۶t, F, f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۵۰۸v f۷۶۸۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final T f۷۶۹۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final D f۷۶۹۱j;

    public m(ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper, 0);
        this.f۷۶۹۰i = new T(this);
        this.f۷۶۹۱j = new D(new t(7, this));
    }

    public static void a(m mVar) {
        j.f(mVar, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        j.f(view, "view");
        f();
        super.addContentView(view, layoutParams);
    }

    @Override // p۰۰۳b.F
    public final D b() {
        return this.f۷۶۹۱j;
    }

    @Override // p۰۸۱x1.f
    public final e c() {
        return (e) this.f۷۶۹۰i.f۲۱۷d;
    }

    public final C۰۵۰۸v d() {
        C۰۵۰۸v r3 = this.f۷۶۸۹h;
        if (r3 != null) {
            return r3;
        }
        C۰۵۰۸v r4 = new C۰۵۰۸v(this);
        this.f۷۶۸۹h = r4;
        return r4;
    }

    @Override // androidx.lifecycle.InterfaceC۰۵۰۶t
    public final C۰۵۰۸v e() {
        return d();
    }

    public final void f() {
        Window window = getWindow();
        j.c(window);
        View decorView = window.getDecorView();
        j.e(decorView, "window!!.decorView");
        J.k(decorView, this);
        Window window2 = getWindow();
        j.c(window2);
        View decorView2 = window2.getDecorView();
        j.e(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        j.c(window3);
        View decorView3 = window3.getDecorView();
        j.e(decorView3, "window!!.decorView");
        a.h(decorView3, this);
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f۷۶۹۱j.d();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            j.e(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            D d3 = this.f۷۶۹۱j;
            d3.getClass();
            d3.f۷۶۳۲e = onBackInvokedDispatcher;
            d3.e(d3.f۷۶۳۴g);
        }
        this.f۷۶۹۰i.g(bundle);
        d().d(EnumC۰۵۰۱n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        j.e(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f۷۶۹۰i.h(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().d(EnumC۰۵۰۱n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        d().d(EnumC۰۵۰۱n.ON_DESTROY);
        this.f۷۶۸۹h = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i3) {
        f();
        super.setContentView(i3);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        j.f(view, "view");
        f();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        j.f(view, "view");
        f();
        super.setContentView(view, layoutParams);
    }
}
