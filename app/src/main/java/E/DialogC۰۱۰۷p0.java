package E;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.youdidking.nightlineng.R;
import java.util.UUID;
import p۰۰۵b1.C۰۵۳۱i;
import p۰۴۲m.C۰۶۱۵d;

/* JADX INFO: renamed from: E.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC۰۱۰۷p0 extends p۰۰۳b.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p۰۴۱l2.a f۱۵۹۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public M0 f۱۶۰۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f۱۶۰۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C۰۰۹۸m0 f۱۶۰۲n;

    public DialogC۰۱۰۷p0(p۰۴۱l2.a aVar, M0 m3, View view, N0.k kVar, N0.b bVar, UUID uuid, C۰۶۱۵d r20, B2.e eVar, boolean z3) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme));
        this.f۱۵۹۹k = aVar;
        this.f۱۶۰۰l = m3;
        this.f۱۶۰۱m = view;
        float f3 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        Y0.d.L(window, false);
        C۰۰۹۸m0 r12 = new C۰۰۹۸m0(getContext(), this.f۱۶۰۰l.f۱۰۳۲a, this.f۱۵۹۹k, r20, eVar);
        r12.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        r12.setClipChildren(false);
        r12.setElevation(bVar.O(f3));
        r12.setOutlineProvider(new C۰۱۰۱n0(0));
        this.f۱۶۰۲n = r12;
        setContentView(r12);
        androidx.lifecycle.J.k(r12, androidx.lifecycle.J.g(view));
        androidx.lifecycle.J.l(r12, androidx.lifecycle.J.h(view));
        p۰۶۹u0.a.h(r12, p۰۶۹u0.a.e(view));
        g(this.f۱۵۹۹k, this.f۱۶۰۰l, kVar);
        View decorView = window.getDecorView();
        if (Build.VERSION.SDK_INT >= 30) {
            new C۰۵۳۱i(decorView).f۷۸۴۵i = decorView;
        }
        int i3 = Build.VERSION.SDK_INT;
        X.d w3 = i3 >= 30 ? new p۰۰۵b1.W(window) : i3 >= 26 ? new p۰۰۵b1.V(window) : new p۰۰۵b1.U(window);
        boolean z4 = !z3;
        w3.L(z4);
        w3.K(z4);
        X.d.j(this.f۷۶۹۱j, this, new C۰۱۰۴o0(this, 0));
    }

    public final void g(p۰۴۱l2.a aVar, M0 m3, N0.k kVar) {
        this.f۱۵۹۹k = aVar;
        this.f۱۶۰۰l = m3;
        m3.getClass();
        ViewGroup.LayoutParams layoutParams = this.f۱۶۰۱m.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i3 = 0;
        boolean z3 = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        Window window = getWindow();
        p۰۴۵m2.j.c(window);
        window.setFlags(z3 ? 8192 : -8193, 8192);
        int iOrdinal = kVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new B1.c();
            }
            i3 = 1;
        }
        this.f۱۶۰۲n.setLayoutDirection(i3);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.f۱۵۹۹k.invoke();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
