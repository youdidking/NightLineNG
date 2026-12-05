package Q0;

import E.C۰۱۰۱n0;
import android.content.Context;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.J;
import com.youdidking.nightlineng.R;
import java.util.UUID;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p۰۰۳b.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p۰۴۱l2.a f۶۲۲۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s f۶۲۲۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f۶۲۳۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final r f۶۲۳۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f۶۲۳۲o;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(p۰۴۱l2.a aVar, s sVar, View view, N0.k kVar, N0.b bVar, UUID uuid) {
        Context context = view.getContext();
        if (Build.VERSION.SDK_INT < 31) {
            sVar.getClass();
        }
        super(new ContextThemeWrapper(context, R.style.DialogWindowTheme));
        this.f۶۲۲۸k = aVar;
        this.f۶۲۲۹l = sVar;
        this.f۶۲۳۰m = view;
        float f3 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        this.f۶۲۳۲o = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        this.f۶۲۲۹l.getClass();
        Y0.d.L(window, true);
        r rVar = new r(getContext(), window);
        rVar.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        rVar.setClipChildren(false);
        rVar.setElevation(bVar.O(f3));
        rVar.setOutlineProvider(new C۰۱۰۱n0(1));
        this.f۶۲۳۱n = rVar;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            g(viewGroup);
        }
        setContentView(rVar);
        J.k(rVar, J.g(view));
        J.l(rVar, J.h(view));
        p۰۶۹u0.a.h(rVar, p۰۶۹u0.a.e(view));
        h(this.f۶۲۲۸k, this.f۶۲۲۹l, kVar);
        X.d.j(this.f۷۶۹۱j, this, new C۰۴۳۱a(this, 1));
    }

    public static final void g(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof r) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                g(viewGroup2);
            }
        }
    }

    public final void h(p۰۴۱l2.a aVar, s sVar, N0.k kVar) {
        Window window;
        Window window2;
        this.f۶۲۲۸k = aVar;
        this.f۶۲۲۹l = sVar;
        sVar.getClass();
        boolean zB = m.b(this.f۶۲۳۰m);
        int iC = AbstractC۰۶۲۱j.c(1);
        int i3 = 0;
        if (iC != 0) {
            if (iC == 1) {
                zB = true;
            } else {
                if (iC != 2) {
                    throw new B1.c();
                }
                zB = false;
            }
        }
        Window window3 = getWindow();
        p۰۴۵m2.j.c(window3);
        window3.setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal = kVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new B1.c();
            }
            i3 = 1;
        }
        r rVar = this.f۶۲۳۱n;
        rVar.setLayoutDirection(i3);
        if (!rVar.f۶۲۲۶r && (window2 = getWindow()) != null) {
            window2.setLayout(-2, -2);
        }
        rVar.f۶۲۲۶r = true;
        if (Build.VERSION.SDK_INT >= 31 || (window = getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(this.f۶۲۳۲o);
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.f۶۲۲۹l.getClass();
            this.f۶۲۲۸k.invoke();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
