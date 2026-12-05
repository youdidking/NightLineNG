package com.youdidking.nightlineng;

import B.r;
import E1.m;
import E1.n;
import E1.o;
import E1.p;
import G0.C۰۱۷۲l;
import I1.C1;
import I1.C۰۲۹۰m1;
import I1.C۰۲۹۱n;
import I1.E;
import I1.J1;
import I1.L;
import M1.w;
import Y0.d;
import Y1.i;
import Z1.H;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.J;
import java.util.Set;
import p۰۰۳b.q;
import p۰۰۳b.s;
import p۰۰۳b.t;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۵t0.C۰۸۲۵i0;
import p۰۹۰z2.G;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends m {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Set f۷۹۲۱H = H.X("vless", "vmess", "trojan", "ss", "hysteria2", "tuic", "wireguard", "anytls", "ssh", "socks");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final C۰۱۷۲l f۷۹۲۲F = i(new p۰۱۶f.a(1), new n(this));

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C۰۱۷۲l f۷۹۲۳G = i(new p۰۱۶f.a(0), new r(6));

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        j.f(context, "newBase");
        super.attachBaseContext(H1.m.b(context));
    }

    public final void k(Intent intent) {
        Uri data;
        Object objS;
        if (j.a(intent != null ? intent.getAction() : null, "android.intent.action.VIEW") && (data = intent.getData()) != null && Z1.n.b0(f۷۹۲۱H, data.getScheme())) {
            try {
                String string = data.toString();
                j.e(string, "toString(...)");
                objS = C1.N(string);
            } catch (Throwable th) {
                objS = d.s(th);
            }
            C۰۲۹۰m1 r3 = (C۰۲۹۰m1) (objS instanceof i ? null : objS);
            if (r3 == null) {
                L.f۳۵۲۶a.b("IMPORT", "Deep link could not be parsed");
                G g3 = w.f۴۵۶۲a;
                String string2 = getString(R.string.import_failed);
                j.e(string2, "getString(...)");
                w.c(string2);
                return;
            }
            c cVar = E.f۳۴۳۵a;
            E.a(r3);
            L.f۳۵۲۶a.b("IMPORT", "Deep link imported: " + r3.f۳۷۹۳c);
            G g4 = w.f۴۵۶۲a;
            String string3 = getString(R.string.import_result, 1);
            j.e(string3, "getString(...)");
            w.d(string3);
        }
    }

    @Override // E1.m, p۰۰۳b.l, T0.d, android.app.Activity
    public final void onCreate(Bundle bundle) {
        d pVar;
        super.onCreate(bundle);
        c cVar = E.f۳۴۳۵a;
        int i3 = 0;
        E.f۳۴۳۵a = new o(i3, this);
        C۰۲۹۱n.f۳۸۴۱d = new p(i3, this);
        int i4 = p۰۰۳b.n.f۷۶۹۲a;
        p۰۰۳b.G g3 = p۰۰۳b.G.f۷۶۳۷j;
        p۰۰۳b.H h3 = new p۰۰۳b.H(0, 0, g3);
        p۰۰۳b.H h4 = new p۰۰۳b.H(p۰۰۳b.n.f۷۶۹۲a, p۰۰۳b.n.f۷۶۹۳b, g3);
        View decorView = getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        j.e(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) g3.i(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        j.e(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) g3.i(resources2)).booleanValue();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            pVar = new t();
        } else if (i5 >= 29) {
            pVar = new s();
        } else if (i5 >= 28) {
            pVar = new q();
        } else {
            pVar = i5 >= 26 ? new p۰۰۳b.p() : new p۰۰۳b.o();
        }
        Window window = getWindow();
        j.e(window, "window");
        pVar.P(h3, h4, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        j.e(window2, "window");
        pVar.j(window2);
        P.a aVar = E1.d.f۱۸۴۴a;
        ViewGroup.LayoutParams layoutParams = c.d.f۷۸۷۴a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        C۰۸۲۵i0 r3 = childAt instanceof C۰۸۲۵i0 ? (C۰۸۲۵i0) childAt : null;
        if (r3 != null) {
            r3.setParentCompositionContext(null);
            r3.setContent(aVar);
        } else {
            C۰۸۲۵i0 r4 = new C۰۸۲۵i0(this);
            r4.setParentCompositionContext(null);
            r4.setContent(aVar);
            View decorView2 = getWindow().getDecorView();
            if (J.g(decorView2) == null) {
                J.k(decorView2, this);
            }
            if (J.h(decorView2) == null) {
                J.l(decorView2, this);
            }
            if (p۰۶۹u0.a.e(decorView2) == null) {
                p۰۶۹u0.a.h(decorView2, this);
            }
            setContentView(r4, c.d.f۷۸۷۴a);
        }
        k(getIntent());
    }

    @Override // E1.m, android.app.Activity
    public final void onDestroy() {
        c cVar = E.f۳۴۳۵a;
        E.f۳۴۳۵a = null;
        C۰۲۹۱n r3 = C۰۲۹۱n.f۳۸۳۸a;
        C۰۲۹۱n.f۳۸۴۱d = null;
        super.onDestroy();
    }

    @Override // p۰۰۳b.l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        j.f(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        k(intent);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        J1.a(this);
    }
}
