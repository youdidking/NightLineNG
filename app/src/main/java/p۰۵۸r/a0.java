package p۰۵۸r;

import R.C۰۴۳۳b;
import R.n;
import W0.c;
import android.os.Build;
import android.view.View;
import com.youdidking.nightlineng.R;
import java.util.WeakHashMap;
import p۰۰۵b1.AbstractC۰۵۲۶d;
import p۰۰۵b1.C۰۵۲۷e;
import p۰۰۵b1.T;
import p۰۳۱j.B;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final WeakHashMap f۱۰۱۹۱v = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۱۹۲a = C۰۷۴۴d.c(4, "captionBar");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۱۹۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۱۹۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۱۹۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۱۹۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۱۹۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۱۹۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۱۹۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۷۴۳c f۱۰۲۰۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Y f۱۰۲۰۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final W f۱۰۲۰۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Y f۱۰۲۰۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Y f۱۰۲۰۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Y f۱۰۲۰۵n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Y f۱۰۲۰۶o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Y f۱۰۲۰۷p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Y f۱۰۲۰۸q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Y f۱۰۲۰۹r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f۱۰۲۱۰s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f۱۰۲۱۱t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C f۱۰۲۱۲u;

    public a0(View view) {
        C۰۷۴۳c r3 = C۰۷۴۴d.c(128, "displayCutout");
        this.f۱۰۱۹۳b = r3;
        C۰۷۴۳c r4 = C۰۷۴۴d.c(8, "ime");
        this.f۱۰۱۹۴c = r4;
        C۰۷۴۳c r5 = C۰۷۴۴d.c(32, "mandatorySystemGestures");
        this.f۱۰۱۹۵d = r5;
        this.f۱۰۱۹۶e = C۰۷۴۴d.c(2, "navigationBars");
        this.f۱۰۱۹۷f = C۰۷۴۴d.c(1, "statusBars");
        C۰۷۴۳c r6 = C۰۷۴۴d.c(7, "systemBars");
        this.f۱۰۱۹۸g = r6;
        C۰۷۴۳c r10 = C۰۷۴۴d.c(16, "systemGestures");
        this.f۱۰۱۹۹h = r10;
        C۰۷۴۳c r11 = C۰۷۴۴d.c(64, "tappableElement");
        this.f۱۰۲۰۰i = r11;
        Y y3 = new Y(new F(0, 0, 0, 0), "waterfall");
        this.f۱۰۲۰۱j = y3;
        this.f۱۰۲۰۲k = new W(new W(r6, r4), r3);
        new W(new W(new W(r11, r5), r10), y3);
        this.f۱۰۲۰۳l = C۰۷۴۴d.d(4, "captionBarIgnoringVisibility");
        this.f۱۰۲۰۴m = C۰۷۴۴d.d(2, "navigationBarsIgnoringVisibility");
        this.f۱۰۲۰۵n = C۰۷۴۴d.d(1, "statusBarsIgnoringVisibility");
        this.f۱۰۲۰۶o = C۰۷۴۴d.d(7, "systemBarsIgnoringVisibility");
        this.f۱۰۲۰۷p = C۰۷۴۴d.d(64, "tappableElementIgnoringVisibility");
        this.f۱۰۲۰۸q = C۰۷۴۴d.d(8, "imeAnimationTarget");
        this.f۱۰۲۰۹r = C۰۷۴۴d.d(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f۱۰۲۱۰s = bool != null ? bool.booleanValue() : true;
        this.f۱۰۲۱۲u = new C(this);
    }

    public static void a(a0 a0Var, T t3) {
        boolean z3 = false;
        a0Var.f۱۰۱۹۲a.f(t3, 0);
        a0Var.f۱۰۱۹۴c.f(t3, 0);
        a0Var.f۱۰۱۹۳b.f(t3, 0);
        a0Var.f۱۰۱۹۶e.f(t3, 0);
        a0Var.f۱۰۱۹۷f.f(t3, 0);
        a0Var.f۱۰۱۹۸g.f(t3, 0);
        a0Var.f۱۰۱۹۹h.f(t3, 0);
        a0Var.f۱۰۲۰۰i.f(t3, 0);
        a0Var.f۱۰۱۹۵d.f(t3, 0);
        a0Var.f۱۰۲۰۳l.f(AbstractC۰۷۴۵e.e(t3.f۷۸۳۲a.g(4)));
        a0Var.f۱۰۲۰۴m.f(AbstractC۰۷۴۵e.e(t3.f۷۸۳۲a.g(2)));
        a0Var.f۱۰۲۰۵n.f(AbstractC۰۷۴۵e.e(t3.f۷۸۳۲a.g(1)));
        a0Var.f۱۰۲۰۶o.f(AbstractC۰۷۴۵e.e(t3.f۷۸۳۲a.g(7)));
        a0Var.f۱۰۲۰۷p.f(AbstractC۰۷۴۵e.e(t3.f۷۸۳۲a.g(64)));
        C۰۵۲۷e r6 = t3.f۷۸۳۲a.e();
        if (r6 != null) {
            a0Var.f۱۰۲۰۱j.f(AbstractC۰۷۴۵e.e(Build.VERSION.SDK_INT >= 30 ? c.c(AbstractC۰۵۲۶d.b(r6.f۷۸۴۰a)) : c.f۶۶۲۳e));
        }
        synchronized (n.f۶۳۲۰b) {
            B b3 = ((C۰۴۳۳b) n.f۶۳۲۷i.get()).f۶۲۸۳h;
            if (b3 != null && b3.h()) {
                z3 = true;
            }
        }
        if (z3) {
            n.a();
        }
    }
}
