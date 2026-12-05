package p۰۶۵t0;

import B.C۰۰۰۴a;
import H.A;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import H.C۰۲۱۵u0;
import H.X;
import H.Z0;
import p۰۴۱l2.e;
import p۰۶۲s0.h0;

/* JADX INFO: renamed from: t0.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۲۷j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z0 f۱۱۲۵۴a = new Z0(N.f۱۱۱۲۵q);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z0 f۱۱۲۵۵b = new Z0(N.f۱۱۱۲۶r);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z0 f۱۱۲۵۶c = new Z0(N.f۱۱۱۲۷s);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Z0 f۱۱۲۵۷d = new Z0(N.f۱۱۱۲۸t);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Z0 f۱۱۲۵۸e = new Z0(N.f۱۱۱۳۳y);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Z0 f۱۱۲۵۹f = new Z0(N.f۱۱۱۲۹u);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۰g = new Z0(N.f۱۱۱۳۰v);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۱h = new Z0(N.f۱۱۱۳۲x);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۲i = new Z0(N.f۱۱۱۳۱w);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۳j = new Z0(N.f۱۱۱۳۴z);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۴k = new Z0(N.f۱۱۱۰۷A);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۵l = new Z0(N.f۱۱۱۰۸B);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۶m = new Z0(N.f۱۱۱۱۱F);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۷n = new Z0(N.f۱۱۱۱۰E);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۸o = new Z0(N.f۱۱۱۱۲G);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Z0 f۱۱۲۶۹p = new Z0(N.f۱۱۱۱۳H);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Z0 f۱۱۲۷۰q = new Z0(N.f۱۱۱۱۴I);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Z0 f۱۱۲۷۱r = new Z0(N.f۱۱۱۱۵J);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Z0 f۱۱۲۷۲s = new Z0(N.C);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final A f۱۱۲۷۳t = new A(X.f۲۷۲۶m, N.f۱۱۱۰۹D);

    public static final void a(h0 h0Var, Y y3, e eVar, C۰۲۰۷q r31, int i3) {
        int i4;
        r31.b0(874662829);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? r31.g(h0Var) : r31.i(h0Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? r31.g(y3) : r31.i(y3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r31.i(eVar) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r31.F()) {
            r31.U();
        } else {
            C۰۸۴۵t r6 = (C۰۸۴۵t) h0Var;
            C۰۲۱۱s0 r9 = f۱۱۲۵۴a.a(r6.getAccessibilityManager());
            C۰۲۱۱s0 r10 = f۱۱۲۵۵b.a(r6.getAutofill());
            C۰۲۱۱s0 r11 = f۱۱۲۵۶c.a(r6.getAutofillTree());
            C۰۲۱۱s0 r12 = f۱۱۲۵۷d.a(r6.getClipboardManager());
            C۰۲۱۱s0 r13 = f۱۱۲۵۹f.a(r6.getDensity());
            C۰۲۱۱s0 r14 = f۱۱۲۶۰g.a(r6.getFocusOwner());
            C۰۲۱۱s0 r15 = f۱۱۲۶۱h.a(r6.getFontLoader());
            r15.f۲۸۴۵f = false;
            C۰۲۱۱s0 r7 = f۱۱۲۶۲i.a(r6.getFontFamilyResolver());
            r7.f۲۸۴۵f = false;
            C۰۱۸۱d.b(new C۰۲۱۱s0[]{r9, r10, r11, r12, r13, r14, r15, r7, f۱۱۲۶۳j.a(r6.getHapticFeedBack()), f۱۱۲۶۴k.a(r6.getInputModeManager()), f۱۱۲۶۵l.a(r6.getLayoutDirection()), f۱۱۲۶۶m.a(r6.getTextInputService()), f۱۱۲۶۷n.a(r6.getSoftwareKeyboardController()), f۱۱۲۶۸o.a(r6.getTextToolbar()), f۱۱۲۶۹p.a(y3), f۱۱۲۷۰q.a(r6.getViewConfiguration()), f۱۱۲۷۱r.a(r6.getWindowInfo()), f۱۱۲۷۲s.a(r6.getPointerIconService()), f۱۱۲۵۸e.a(r6.getGraphicsContext())}, eVar, r31, ((i4 >> 3) & 112) | 8);
        }
        C۰۲۱۵u0 r8 = r31.v();
        if (r8 != null) {
            r8.f۲۸۶۳d = new C۰۰۰۴a(h0Var, y3, eVar, i3, 9);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
