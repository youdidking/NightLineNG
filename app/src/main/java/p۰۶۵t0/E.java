package p۰۶۵t0;

import A.k;
import A0.a;
import B.e0;
import B0.AbstractC۰۰۳۵g;
import B0.AbstractC۰۰۴۰l;
import B0.C;
import B0.C۰۰۳۲d;
import B0.C۰۰۳۴f;
import B0.C۰۰۳۹k;
import B0.G;
import B0.L;
import C0.u;
import D.t;
import G0.C۰۱۷۲l;
import G0.v;
import G0.z;
import I1.C۰۲۷۴h0;
import M0.l;
import Y0.d;
import Z1.m;
import Z1.w;
import android.content.ClipDescription;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import c1.h;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p۰۰۱a0.K;
import p۰۰۵b1.AbstractC۰۵۲۴b;
import p۰۳۱j.AbstractC۰۵۹۳h;
import p۰۳۱j.AbstractC۰۵۹۴i;
import p۰۳۱j.AbstractC۰۵۹۵j;
import p۰۳۱j.C۰۵۹۱f;
import p۰۳۱j.I;
import p۰۳۱j.o;
import p۰۳۱j.p;
import p۰۳۱j.q;
import p۰۳۱j.r;
import p۰۳۶k0.c;
import p۰۳۸l.H;
import p۰۴۱l2.f;
import p۰۴۵m2.j;
import p۰۶۲s0.b0;
import p۰۸۶y2.b;
import p۰۸۶y2.i;
import p۰۸۷z.s;
import p۰۸۸z0.e;
import p۰۸۸z0.g;
import p۰۸۸z0.n;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC۰۵۲۴b {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final p f۱۱۰۳۰N;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public q f۱۱۰۳۱A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final r f۱۱۰۳۲B;
    public final o C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final o f۱۱۰۳۳D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f۱۱۰۳۴E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f۱۱۰۳۵F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C۰۱۷۲l f۱۱۰۳۶G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final q f۱۱۰۳۷H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public N0 f۱۱۰۳۸I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f۱۱۰۳۹J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final t f۱۱۰۴۰K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ArrayList f۱۱۰۴۱L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final C f۱۱۰۴۲M;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۸۴۵t f۱۱۰۴۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۱۱۰۴۴e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C f۱۱۰۴۵f = new C(this, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AccessibilityManager f۱۱۰۴۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f۱۱۰۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AccessibilityManagerAccessibilityStateChangeListenerC۰۸۴۷u f۱۱۰۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC۰۸۴۹v f۱۱۰۴۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f۱۱۰۵۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f۱۱۰۵۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f۱۱۰۵۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۱۱۰۵۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h f۱۱۰۵۴o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۱۱۰۵۵p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final q f۱۱۰۵۶q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q f۱۱۰۵۷r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final I f۱۱۰۵۸s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final I f۱۱۰۵۹t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f۱۱۰۶۰u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f۱۱۰۶۱v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C۰۵۹۱f f۱۱۰۶۲w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b f۱۱۰۶۳x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f۱۱۰۶۴y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public A f۱۱۰۶۵z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i3 = AbstractC۰۵۹۳h.f۸۵۸۲a;
        p pVar = new p(32);
        int i4 = pVar.f۸۶۰۵b;
        if (i4 < 0) {
            StringBuilder sbL = k.l(i4, "Index ", " must be in 0..");
            sbL.append(pVar.f۸۶۰۵b);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        int i5 = i4 + 32;
        pVar.b(i5);
        int[] iArr2 = pVar.f۸۶۰۴a;
        int i6 = pVar.f۸۶۰۵b;
        if (i4 != i6) {
            m.Z(iArr2, iArr2, i5, i4, i6);
        }
        m.b0(iArr, iArr2, i4, 0, 12);
        pVar.f۸۶۰۵b += 32;
        f۱۱۰۳۰N = pVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [t0.u] */
    /* JADX WARN: Type inference failed for: r2v5, types: [t0.v] */
    public E(C۰۸۴۵t r5) {
        this.f۱۱۰۴۳d = r5;
        Object systemService = r5.getContext().getSystemService("accessibility");
        j.d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f۱۱۰۴۶g = accessibilityManager;
        this.f۱۱۰۴۷h = 100L;
        this.f۱۱۰۴۸i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: t0.u
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z3) {
                E e3 = this.f۱۱۴۲۷a;
                e3.f۱۱۰۵۰k = z3 ? e3.f۱۱۰۴۶g.getEnabledAccessibilityServiceList(-1) : w.f۶۸۷۷h;
            }
        };
        this.f۱۱۰۴۹j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: t0.v
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z3) {
                E e3 = this.f۱۱۴۳۰a;
                e3.f۱۱۰۵۰k = e3.f۱۱۰۴۶g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f۱۱۰۵۰k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f۱۱۰۵۱l = new Handler(Looper.getMainLooper());
        this.f۱۱۰۵۲m = new s(this);
        this.f۱۱۰۵۳n = Integer.MIN_VALUE;
        this.f۱۱۰۵۶q = new q();
        this.f۱۱۰۵۷r = new q();
        this.f۱۱۰۵۸s = new I(0);
        this.f۱۱۰۵۹t = new I(0);
        this.f۱۱۰۶۰u = -1;
        this.f۱۱۰۶۲w = new C۰۵۹۱f();
        this.f۱۱۰۶۳x = i.a(1, 0, 6);
        this.f۱۱۰۶۴y = true;
        q qVar = AbstractC۰۵۹۴i.f۸۵۸۳a;
        j.d(qVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f۱۱۰۳۱A = qVar;
        this.f۱۱۰۳۲B = new r();
        this.C = new o();
        this.f۱۱۰۳۳D = new o();
        this.f۱۱۰۳۴E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f۱۱۰۳۵F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f۱۱۰۳۶G = new C۰۱۷۲l(6);
        this.f۱۱۰۳۷H = new q();
        n nVarA = r5.getSemanticsOwner().a();
        j.d(qVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f۱۱۰۳۸I = new N0(nVarA, qVar);
        r5.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC۰۸۵۱w(0, this));
        this.f۱۱۰۴۰K = new t(11, this);
        this.f۱۱۰۴۱L = new ArrayList();
        this.f۱۱۰۴۲M = new C(this, 1);
    }

    public static /* synthetic */ void C(E e3, int i3, int i4, Integer num, int i5) {
        if ((i5 & 4) != 0) {
            num = null;
        }
        e3.B(i3, i4, num, null);
    }

    public static CharSequence L(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i3 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i3 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i3);
                j.d(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static final h b(E e3, int i3) {
        InterfaceC۰۵۰۶t r3;
        C۰۵۰۸v r4;
        C۰۸۴۵t r5 = e3.f۱۱۰۴۳d;
        Trace.beginSection("checkIfDestroyed");
        try {
            C۰۸۳۰l viewTreeOwners = r5.getViewTreeOwners();
            EnumC۰۵۰۲o r6 = (viewTreeOwners == null || (r3 = viewTreeOwners.f۱۱۲۸۵a) == null || (r4 = r3.e()) == null) ? null : r4.f۷۵۱۷c;
            EnumC۰۵۰۲o r7 = EnumC۰۵۰۲o.f۷۵۰۶h;
            Trace.endSection();
            if (r6 == r7) {
                return null;
            }
            Trace.beginSection("createAccessibilityNodeInfoObject");
            try {
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                h hVar = new h(accessibilityNodeInfoObtain);
                Trace.endSection();
                Trace.beginSection("calculateNodeWithAdjustedBounds");
                try {
                    O0 o3 = (O0) e3.m().f(i3);
                    Trace.endSection();
                    if (o3 == null) {
                        return null;
                    }
                    Trace.beginSection("setParentForAccessibility");
                    int i4 = -1;
                    n nVar = o3.f۱۱۱۴۰a;
                    try {
                        if (i3 == -1) {
                            Object parentForAccessibility = r5.getParentForAccessibility();
                            View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                            hVar.f۷۹۰۷b = -1;
                            accessibilityNodeInfoObtain.setParent(view);
                        } else {
                            n nVarJ = nVar.j();
                            Integer numValueOf = nVarJ != null ? Integer.valueOf(nVarJ.f۱۲۴۰۰g) : null;
                            if (numValueOf == null) {
                                d.S("semanticsNode " + i3 + " has null parent");
                                throw null;
                            }
                            int iIntValue = numValueOf.intValue();
                            if (iIntValue != r5.getSemanticsOwner().a().f۱۲۴۰۰g) {
                                i4 = iIntValue;
                            }
                            hVar.f۷۹۰۷b = i4;
                            accessibilityNodeInfoObtain.setParent(r5, i4);
                        }
                        Trace.endSection();
                        hVar.f۷۹۰۸c = i3;
                        accessibilityNodeInfoObtain.setSource(r5, i3);
                        Trace.beginSection("setBoundsInScreen");
                        try {
                            accessibilityNodeInfoObtain.setBoundsInScreen(e3.d(o3));
                            Trace.endSection();
                            Trace.beginSection("populateAccessibilityNodeInfoProperties");
                            try {
                                e3.v(i3, hVar, nVar);
                                return hVar;
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            } catch (Throwable th4) {
                Trace.endSection();
                throw th4;
            }
        } catch (Throwable th5) {
            Trace.endSection();
            throw th5;
        }
    }

    public static boolean n(n nVar) {
        a aVar = (a) p۰۶۸u.k.e(nVar.f۱۲۳۹۷d, p۰۸۸z0.q.f۱۲۴۱۷B);
        p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۴۰s;
        p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
        g gVar = (g) p۰۶۸u.k.e(jVar, tVar);
        boolean z3 = aVar != null;
        Object obj = jVar.f۱۲۳۸۹h.get(p۰۸۸z0.q.f۱۲۴۱۶A);
        if (obj == null) {
            obj = null;
        }
        if (((Boolean) obj) != null) {
            return gVar != null ? g.a(gVar.f۱۲۳۵۸a, 4) : false ? z3 : true;
        }
        return z3;
    }

    public static C۰۰۳۴f p(n nVar) {
        C۰۰۳۴f r3 = (C۰۰۳۴f) p۰۶۸u.k.e(nVar.f۱۲۳۹۷d, p۰۸۸z0.q.f۱۲۴۴۵x);
        List list = (List) p۰۶۸u.k.e(nVar.f۱۲۳۹۷d, p۰۸۸z0.q.f۱۲۴۴۲u);
        return r3 == null ? list != null ? (C۰۰۳۴f) Z1.n.f0(list) : null : r3;
    }

    public static String q(n nVar) {
        C۰۰۳۴f r4;
        if (nVar == null) {
            return null;
        }
        p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۲۲a;
        p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
        if (jVar.f۱۲۳۸۹h.containsKey(tVar)) {
            return c.Y((List) jVar.b(tVar), ",", null, 62);
        }
        p۰۸۸z0.t tVar2 = p۰۸۸z0.q.f۱۲۴۴۵x;
        LinkedHashMap linkedHashMap = jVar.f۱۲۳۸۹h;
        if (linkedHashMap.containsKey(tVar2)) {
            C۰۰۳۴f r5 = (C۰۰۳۴f) p۰۶۸u.k.e(jVar, tVar2);
            if (r5 != null) {
                return r5.f۴۶۳a;
            }
            return null;
        }
        Object obj = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۴۲u);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        if (list == null || (r4 = (C۰۰۳۴f) Z1.n.f0(list)) == null) {
            return null;
        }
        return r4.f۴۶۳a;
    }

    public static final boolean u(p۰۸۸z0.h hVar, float f3) {
        p۰۴۱l2.a aVar = hVar.f۱۲۳۵۹a;
        return (f3 < 0.0f && ((Number) aVar.invoke()).floatValue() > 0.0f) || (f3 > 0.0f && ((Number) aVar.invoke()).floatValue() < ((Number) hVar.f۱۲۳۶۰b.invoke()).floatValue());
    }

    public static final boolean w(p۰۸۸z0.h hVar) {
        p۰۴۱l2.a aVar = hVar.f۱۲۳۵۹a;
        float fFloatValue = ((Number) aVar.invoke()).floatValue();
        boolean z3 = hVar.f۱۲۳۶۱c;
        return (fFloatValue > 0.0f && !z3) || (((Number) aVar.invoke()).floatValue() < ((Number) hVar.f۱۲۳۶۰b.invoke()).floatValue() && z3);
    }

    public static final boolean x(p۰۸۸z0.h hVar) {
        p۰۴۱l2.a aVar = hVar.f۱۲۳۵۹a;
        float fFloatValue = ((Number) aVar.invoke()).floatValue();
        float fFloatValue2 = ((Number) hVar.f۱۲۳۶۰b.invoke()).floatValue();
        boolean z3 = hVar.f۱۲۳۶۱c;
        return (fFloatValue < fFloatValue2 && !z3) || (((Number) aVar.invoke()).floatValue() > 0.0f && z3);
    }

    public final boolean A(AccessibilityEvent accessibilityEvent) {
        if (!r()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f۱۱۰۵۵p = true;
        }
        try {
            return ((Boolean) this.f۱۱۰۴۵f.i(accessibilityEvent)).booleanValue();
        } finally {
            this.f۱۱۰۵۵p = false;
        }
    }

    public final boolean B(int i3, int i4, Integer num, List list) {
        if (i3 == Integer.MIN_VALUE || !r()) {
            return false;
        }
        AccessibilityEvent accessibilityEventH = h(i3, i4);
        if (num != null) {
            accessibilityEventH.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventH.setContentDescription(c.Y(list, ",", null, 62));
        }
        Trace.beginSection("sendEvent");
        try {
            return A(accessibilityEventH);
        } finally {
            Trace.endSection();
        }
    }

    public final void D(int i3, int i4, String str) {
        AccessibilityEvent accessibilityEventH = h(y(i3), 32);
        accessibilityEventH.setContentChangeTypes(i4);
        if (str != null) {
            accessibilityEventH.getText().add(str);
        }
        A(accessibilityEventH);
    }

    public final void E(int i3) {
        A a3 = this.f۱۱۰۶۵z;
        if (a3 != null) {
            n nVar = a3.f۱۰۹۹۶a;
            if (i3 != nVar.f۱۲۴۰۰g) {
                return;
            }
            if (SystemClock.uptimeMillis() - a3.f۱۱۰۰۱f <= 1000) {
                AccessibilityEvent accessibilityEventH = h(y(nVar.f۱۲۴۰۰g), 131072);
                accessibilityEventH.setFromIndex(a3.f۱۰۹۹۹d);
                accessibilityEventH.setToIndex(a3.f۱۱۰۰۰e);
                accessibilityEventH.setAction(a3.f۱۰۹۹۷b);
                accessibilityEventH.setMovementGranularity(a3.f۱۰۹۹۸c);
                accessibilityEventH.getText().add(q(nVar));
                A(accessibilityEventH);
            }
        }
        this.f۱۱۰۶۵z = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0297  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:110:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:111:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d2 A[LOOP:4: B:113:0x02c1->B:118:0x02d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:123:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f4 A[LOOP:5: B:121:0x02dc->B:126:0x02f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x0312 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x0318  */
    /* JADX WARN: Code duplicated, block: B:134:0x031b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0322  */
    /* JADX WARN: Code duplicated, block: B:139:0x0326 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x0354  */
    /* JADX WARN: Code duplicated, block: B:145:0x0386 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x038d  */
    /* JADX WARN: Code duplicated, block: B:149:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:150:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:159:0x0427  */
    /* JADX WARN: Code duplicated, block: B:161:0x042e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0430  */
    /* JADX WARN: Code duplicated, block: B:166:0x0442  */
    /* JADX WARN: Code duplicated, block: B:169:0x0453 A[LOOP:3: B:165:0x0440->B:169:0x0453, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0460  */
    /* JADX WARN: Code duplicated, block: B:176:0x046d  */
    /* JADX WARN: Code duplicated, block: B:180:0x047c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0490  */
    /* JADX WARN: Code duplicated, block: B:185:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:187:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:189:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:193:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:195:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:197:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:200:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:207:0x0529  */
    /* JADX WARN: Code duplicated, block: B:212:0x0550  */
    /* JADX WARN: Code duplicated, block: B:214:0x0567  */
    /* JADX WARN: Code duplicated, block: B:215:0x0569  */
    /* JADX WARN: Code duplicated, block: B:218:0x056f  */
    /* JADX WARN: Code duplicated, block: B:221:0x057c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0582 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x0585 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:254:0x051f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0515 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0531 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0438 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0547 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x04d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0501 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0456 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x044c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x02d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x02db A[EDGE_INSN: B:283:0x02db->B:120:0x02db BREAK  A[LOOP:4: B:113:0x02c1->B:118:0x02d2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x02f9 A[EDGE_INSN: B:285:0x02f9->B:127:0x02f9 BREAK  A[LOOP:5: B:121:0x02dc->B:126:0x02f4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    /* JADX WARN: Code duplicated, block: B:52:0x012d  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0162  */
    /* JADX WARN: Code duplicated, block: B:61:0x0197  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0207  */
    /* JADX WARN: Code duplicated, block: B:83:0x020c  */
    /* JADX WARN: Code duplicated, block: B:85:0x020f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code duplicated, block: B:89:0x022a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0242  */
    /* JADX WARN: Code duplicated, block: B:93:0x025b  */
    /* JADX WARN: Code duplicated, block: B:96:0x027e  */
    /* JADX WARN: Not found block with instruction: 0x02be: MOVE (r0v18 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] (LINE:703) */
    public final void F(q qVar) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i3;
        int i4;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i5;
        int i6;
        int i7;
        int i8;
        M0 m3;
        boolean z3;
        p۰۸۸z0.t tVar;
        p۰۸۸z0.t tVar2;
        String str;
        int i9;
        ArrayList arrayList3;
        int[] iArr3;
        int i10;
        boolean zA;
        int i11;
        int i12;
        p۰۸۸z0.t tVar3;
        boolean zA2;
        p۰۶۲s0.E e3;
        LinkedHashMap linkedHashMap;
        Object obj;
        g gVar;
        boolean zA3;
        int i13;
        int iY;
        int i14;
        Object obj2;
        AccessibilityEvent accessibilityEventH;
        List list;
        String strY;
        List list2;
        String strY2;
        p۰۸۸z0.t tVar4;
        String str2;
        N0 n3;
        int i15;
        C۰۰۳۴f r3;
        CharSequence charSequence;
        CharSequence charSequenceL;
        int length;
        int length2;
        int i16;
        int i17;
        int i18;
        boolean zContainsKey;
        boolean z4;
        boolean z5;
        AccessibilityEvent accessibilityEventI;
        int i19;
        p۰۸۸z0.t tVar5;
        boolean zA4;
        int i20;
        C۰۰۳۴f r4;
        String str3;
        boolean zA5;
        int size;
        int i21;
        M0 m4;
        Object obj3;
        Object obj4;
        Object value;
        p۰۸۸z0.t tVar6;
        p۰۸۸z0.a aVar;
        Object objE;
        p۰۸۸z0.a aVar2;
        boolean z6;
        List list3;
        List list4;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        q qVar2 = qVar;
        ArrayList arrayList4 = this.f۱۱۰۴۱L;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr4 = qVar2.f۸۶۰۷b;
        long[] jArr3 = qVar2.f۸۶۰۶a;
        int length3 = jArr3.length - 2;
        if (length3 < 0) {
            return;
        }
        int i22 = 0;
        while (true) {
            long j3 = jArr3[i22];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i23 = 8;
                int i24 = 8 - ((~(i22 - length3)) >>> 31);
                long j4 = j3;
                int i25 = 0;
                while (i25 < i24) {
                    if ((j4 & 255) < 128) {
                        int i26 = iArr4[(i22 << 3) + i25];
                        N0 n4 = (N0) this.f۱۱۰۳۷H.f(i26);
                        if (n4 == null) {
                            i4 = i25;
                            arrayList2 = arrayList5;
                            iArr2 = iArr4;
                            jArr2 = jArr3;
                            i5 = length3;
                            i6 = i23;
                            i7 = i24;
                        } else {
                            O0 o3 = (O0) qVar2.f(i26);
                            n nVar = o3 != null ? o3.f۱۱۱۴۰a : null;
                            if (nVar == null) {
                                d.S("no value for specified key");
                                throw null;
                            }
                            p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
                            Iterator it = jVar.iterator();
                            boolean z7 = false;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                p۰۸۸z0.j jVar2 = n4.f۱۱۱۳۶a;
                                if (!zHasNext) {
                                    i4 = i25;
                                    arrayList2 = arrayList5;
                                    iArr2 = iArr4;
                                    jArr2 = jArr3;
                                    i5 = length3;
                                    n nVar2 = nVar;
                                    int i27 = i26;
                                    i6 = i23;
                                    i7 = i24;
                                    if (!z7) {
                                        Iterator it2 = jVar2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z7 = false;
                                                break;
                                            }
                                            if (!nVar2.i().f۱۲۳۸۹h.containsKey((p۰۸۸z0.t) ((Map.Entry) it2.next()).getKey())) {
                                                z7 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z7) {
                                        break;
                                    }
                                    C(this, y(i27), 2048, 0, i6);
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                N0 n5 = n4;
                                p۰۸۸z0.t tVar7 = p۰۸۸z0.q.f۱۲۴۳۶o;
                                if (j.a(key, tVar7)) {
                                    i8 = i25;
                                } else {
                                    i8 = i25;
                                    if (!j.a(entry.getKey(), p۰۸۸z0.q.f۱۲۴۳۷p)) {
                                        z3 = false;
                                    }
                                    if (z3 || !j.a(entry.getValue(), p۰۶۸u.k.e(jVar2, (p۰۸۸z0.t) entry.getKey()))) {
                                        tVar = (p۰۸۸z0.t) entry.getKey();
                                        tVar2 = p۰۸۸z0.q.f۱۲۴۲۵d;
                                        if (j.a(tVar, tVar2)) {
                                            Object value2 = entry.getValue();
                                            j.d(value2, "null cannot be cast to non-null type kotlin.String");
                                            str = (String) value2;
                                            if (jVar2.f۱۲۳۸۹h.containsKey(tVar2)) {
                                                D(i26, 8, str);
                                                i9 = i24;
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                                nVar = nVar;
                                                i26 = i26;
                                                i10 = 8;
                                            }
                                        } else {
                                            if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۳b)) {
                                                zA = true;
                                            } else {
                                                zA = j.a(tVar, p۰۸۸z0.q.f۱۲۴۱۷B);
                                            }
                                            if (zA) {
                                                C(this, y(i26), 2048, 64, 8);
                                                C(this, y(i26), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                                nVar = nVar;
                                                i26 = i26;
                                                i10 = 8;
                                                i9 = i24;
                                            } else {
                                                i11 = i24;
                                                i12 = 8;
                                                if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۴c)) {
                                                    C(this, y(i26), 2048, 64, 8);
                                                    C(this, y(i26), 2048, 0, 8);
                                                    arrayList3 = arrayList5;
                                                    iArr3 = iArr4;
                                                } else {
                                                    tVar3 = p۰۸۸z0.q.f۱۲۴۱۶A;
                                                    zA2 = j.a(tVar, tVar3);
                                                    e3 = nVar.f۱۲۳۹۶c;
                                                    arrayList3 = arrayList5;
                                                    linkedHashMap = jVar.f۱۲۳۸۹h;
                                                    iArr3 = iArr4;
                                                    if (zA2) {
                                                        obj = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۴۰s);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        gVar = (g) obj;
                                                        if (gVar == null) {
                                                            zA3 = false;
                                                        } else {
                                                            zA3 = g.a(gVar.f۱۲۳۵۸a, 4);
                                                        }
                                                        if (zA3) {
                                                            obj2 = linkedHashMap.get(tVar3);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (j.a(obj2, Boolean.TRUE)) {
                                                                accessibilityEventH = h(y(i26), 4);
                                                                n nVar3 = new n(nVar.f۱۲۳۹۴a, true, e3, jVar);
                                                                list = (List) p۰۶۸u.k.e(nVar3.i(), p۰۸۸z0.q.f۱۲۴۲۲a);
                                                                if (list != null) {
                                                                    strY = c.Y(list, ",", null, 62);
                                                                } else {
                                                                    strY = null;
                                                                }
                                                                list2 = (List) p۰۶۸u.k.e(nVar3.i(), p۰۸۸z0.q.f۱۲۴۴۲u);
                                                                if (list2 != null) {
                                                                    strY2 = c.Y(list2, ",", null, 62);
                                                                } else {
                                                                    strY2 = null;
                                                                }
                                                                if (strY != null) {
                                                                    accessibilityEventH.setContentDescription(strY);
                                                                }
                                                                if (strY2 != null) {
                                                                    accessibilityEventH.getText().add(strY2);
                                                                }
                                                                A(accessibilityEventH);
                                                                nVar = nVar;
                                                                i26 = i26;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i9 = i11;
                                                                i10 = 8;
                                                            } else {
                                                                iY = y(i26);
                                                                i14 = 0;
                                                                i12 = 8;
                                                                i13 = 2048;
                                                            }
                                                        } else {
                                                            i12 = 8;
                                                            i13 = 2048;
                                                            C(this, y(i26), 2048, 64, 8);
                                                            iY = y(i26);
                                                            i14 = 0;
                                                        }
                                                        C(this, iY, i13, i14, i12);
                                                    } else {
                                                        i12 = 8;
                                                        if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۲a)) {
                                                            int iY2 = y(i26);
                                                            Object value3 = entry.getValue();
                                                            j.d(value3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            B(iY2, 2048, 4, (List) value3);
                                                        } else {
                                                            tVar4 = p۰۸۸z0.q.f۱۲۴۴۵x;
                                                            str2 = "";
                                                            if (j.a(tVar, tVar4)) {
                                                                if (linkedHashMap.containsKey(p۰۸۸z0.i.f۱۲۳۷۱i)) {
                                                                    r3 = (C۰۰۳۴f) p۰۶۸u.k.e(jVar2, tVar4);
                                                                    if (r3 == null) {
                                                                        r3 = "";
                                                                    }
                                                                    charSequence = (C۰۰۳۴f) p۰۶۸u.k.e(jVar, tVar4);
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequenceL = L(charSequence);
                                                                    length = r3.length();
                                                                    length2 = charSequence.length();
                                                                    if (length > length2) {
                                                                        i16 = length2;
                                                                    } else {
                                                                        i16 = length;
                                                                    }
                                                                    i17 = 0;
                                                                    while (true) {
                                                                        jArr3 = jArr3;
                                                                        if (i17 >= i16) {
                                                                            length3 = length3;
                                                                            break;
                                                                        }
                                                                        length3 = length3;
                                                                        if (r3.charAt(i17) != charSequence.charAt(i17)) {
                                                                            break;
                                                                        }
                                                                        i17++;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                    }
                                                                    i18 = 0;
                                                                    while (i18 < i16 - i17) {
                                                                        i19 = i16;
                                                                        if (r3.charAt((length - 1) - i18) != charSequence.charAt((length2 - 1) - i18)) {
                                                                            break;
                                                                        }
                                                                        i18++;
                                                                        i16 = i19;
                                                                    }
                                                                    int i28 = (length - i18) - i17;
                                                                    int i29 = (length2 - i18) - i17;
                                                                    p۰۸۸z0.t tVar8 = p۰۸۸z0.q.C;
                                                                    LinkedHashMap linkedHashMap2 = jVar2.f۱۲۳۸۹h;
                                                                    boolean zContainsKey2 = linkedHashMap2.containsKey(tVar8);
                                                                    boolean zContainsKey3 = linkedHashMap.containsKey(tVar8);
                                                                    zContainsKey = linkedHashMap2.containsKey(p۰۸۸z0.q.f۱۲۴۴۵x);
                                                                    if (zContainsKey || zContainsKey2 || !zContainsKey3) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = true;
                                                                    }
                                                                    if (zContainsKey || !zContainsKey2 || zContainsKey3) {
                                                                        z5 = false;
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    if (!z4 || z5) {
                                                                        i15 = i8;
                                                                        n3 = n5;
                                                                        i10 = 8;
                                                                        accessibilityEventI = i(y(i26), 0, 0, Integer.valueOf(length2), charSequenceL);
                                                                    } else {
                                                                        accessibilityEventI = h(y(i26), 16);
                                                                        accessibilityEventI.setFromIndex(i17);
                                                                        accessibilityEventI.setRemovedCount(i28);
                                                                        accessibilityEventI.setAddedCount(i29);
                                                                        accessibilityEventI.setBeforeText(r3);
                                                                        accessibilityEventI.getText().add(charSequenceL);
                                                                        i10 = 8;
                                                                        int i30 = i8;
                                                                        n3 = n5;
                                                                        i15 = i30;
                                                                    }
                                                                    accessibilityEventI.setClassName("android.widget.EditText");
                                                                    A(accessibilityEventI);
                                                                    if (z4 || z5) {
                                                                        long j5 = ((B0.I) jVar.b(p۰۸۸z0.q.f۱۲۴۴۶y)).f۴۳۸a;
                                                                        accessibilityEventI.setFromIndex((int) (j5 >> 32));
                                                                        accessibilityEventI.setToIndex((int) (j5 & 4294967295L));
                                                                        A(accessibilityEventI);
                                                                    }
                                                                } else {
                                                                    i26 = i26;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    i11 = i11;
                                                                    i10 = 8;
                                                                    int i31 = i8;
                                                                    n3 = n5;
                                                                    i15 = i31;
                                                                    C(this, y(i26), 2048, 2, 8);
                                                                }
                                                                i26 = i26;
                                                                i9 = i11;
                                                            } else {
                                                                nVar = nVar;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i10 = 8;
                                                                i9 = i11;
                                                                int i32 = i8;
                                                                n3 = n5;
                                                                i15 = i32;
                                                                tVar5 = p۰۸۸z0.q.f۱۲۴۴۶y;
                                                                zA4 = j.a(tVar, tVar5);
                                                                i20 = nVar.f۱۲۴۰۰g;
                                                                if (zA4) {
                                                                    r4 = (C۰۰۳۴f) p۰۶۸u.k.e(jVar, tVar4);
                                                                    if (r4 != null && (str3 = r4.f۴۶۳a) != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    B0.I i33 = (B0.I) jVar.b(tVar5);
                                                                    int iY3 = y(i26);
                                                                    long j6 = i33.f۴۳۸a;
                                                                    A(i(iY3, Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str2.length()), L(str2)));
                                                                    E(i20);
                                                                    i9 = i9;
                                                                    i26 = i26;
                                                                } else {
                                                                    i26 = i26;
                                                                    if (j.a(tVar, tVar7)) {
                                                                        zA5 = true;
                                                                    } else {
                                                                        zA5 = j.a(tVar, p۰۸۸z0.q.f۱۲۴۳۷p);
                                                                    }
                                                                    if (zA5) {
                                                                        t(e3);
                                                                        size = arrayList4.size();
                                                                        i21 = 0;
                                                                        while (true) {
                                                                            if (i21 >= size) {
                                                                                m4 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((M0) arrayList4.get(i21)).f۱۱۱۰۱h == i26) {
                                                                                    m4 = (M0) arrayList4.get(i21);
                                                                                    break;
                                                                                }
                                                                                i21++;
                                                                            }
                                                                        }
                                                                        j.c(m4);
                                                                        obj3 = linkedHashMap.get(tVar7);
                                                                        if (obj3 == null) {
                                                                            obj3 = null;
                                                                        }
                                                                        m4.f۱۱۱۰۵l = (p۰۸۸z0.h) obj3;
                                                                        obj4 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۳۷p);
                                                                        if (obj4 == null) {
                                                                            obj4 = null;
                                                                        }
                                                                        m4.f۱۱۱۰۶m = (p۰۸۸z0.h) obj4;
                                                                        if (m4.f۱۱۱۰۲i.contains(m4)) {
                                                                            this.f۱۱۰۴۳d.getSnapshotObserver().a(m4, this.f۱۱۰۴۲M, new e0(m4, 13, this));
                                                                        }
                                                                    } else if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۳۲k)) {
                                                                        value = entry.getValue();
                                                                        j.d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            A(h(y(i20), 8));
                                                                        }
                                                                        C(this, y(i20), 2048, 0, 8);
                                                                    } else {
                                                                        tVar6 = p۰۸۸z0.i.f۱۲۳۸۴v;
                                                                        if (j.a(tVar, tVar6)) {
                                                                            list3 = (List) jVar.b(tVar6);
                                                                            list4 = (List) p۰۶۸u.k.e(jVar2, tVar6);
                                                                            if (list4 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list3.size() > 0) {
                                                                                    H.h(list3.get(0));
                                                                                    throw null;
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list4.size() > 0) {
                                                                                    H.h(list4.get(0));
                                                                                    throw null;
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                    z7 = true;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                            } else if (!list3.isEmpty()) {
                                                                                z7 = true;
                                                                                i24 = i9;
                                                                                i23 = 8;
                                                                                i25 = i15;
                                                                                n4 = n3;
                                                                                arrayList5 = arrayList3;
                                                                                jArr3 = jArr3;
                                                                                length3 = length3;
                                                                                i26 = i26;
                                                                                nVar = nVar;
                                                                                iArr4 = iArr3;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof p۰۸۸z0.a) {
                                                                                Object value4 = entry.getValue();
                                                                                j.d(value4, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                aVar = (p۰۸۸z0.a) value4;
                                                                                objE = p۰۶۸u.k.e(jVar2, (p۰۸۸z0.t) entry.getKey());
                                                                                if (aVar != objE) {
                                                                                    if (objE instanceof p۰۸۸z0.a) {
                                                                                        aVar2 = (p۰۸۸z0.a) objE;
                                                                                        if (j.a(aVar.f۱۲۳۴۷a, aVar2.f۱۲۳۴۷a)) {
                                                                                            Y1.c cVar = aVar2.f۱۲۳۴۸b;
                                                                                            Y1.c cVar2 = aVar.f۱۲۳۴۸b;
                                                                                            z6 = (cVar2 == null || cVar == null) && (cVar2 == null || cVar != null);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (z6) {
                                                                                    z7 = false;
                                                                                }
                                                                            }
                                                                            z7 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i26 = i26;
                                                            i24 = i9;
                                                            nVar = nVar;
                                                            i23 = i10;
                                                            i25 = i15;
                                                            n4 = n3;
                                                            arrayList5 = arrayList3;
                                                            iArr4 = iArr3;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                        }
                                                    }
                                                }
                                                i10 = i12;
                                                i9 = i11;
                                            }
                                        }
                                        int i34 = i8;
                                        n3 = n5;
                                        i15 = i34;
                                        i26 = i26;
                                        i24 = i9;
                                        nVar = nVar;
                                        i23 = i10;
                                        i25 = i15;
                                        n4 = n3;
                                        arrayList5 = arrayList3;
                                        iArr4 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    }
                                    i9 = i24;
                                    arrayList3 = arrayList5;
                                    iArr3 = iArr4;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                    i10 = 8;
                                    nVar = nVar;
                                    i26 = i26;
                                    int i35 = i8;
                                    n3 = n5;
                                    i15 = i35;
                                    i26 = i26;
                                    i24 = i9;
                                    nVar = nVar;
                                    i23 = i10;
                                    i25 = i15;
                                    n4 = n3;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                                int size2 = arrayList5.size();
                                int i36 = 0;
                                while (true) {
                                    if (i36 >= size2) {
                                        m3 = null;
                                        break;
                                    }
                                    int i37 = size2;
                                    if (((M0) arrayList5.get(i36)).f۱۱۱۰۱h == i26) {
                                        m3 = (M0) arrayList5.get(i36);
                                        break;
                                    } else {
                                        i36++;
                                        size2 = i37;
                                    }
                                }
                                if (m3 != null) {
                                    z3 = false;
                                } else {
                                    m3 = new M0(i26, arrayList4);
                                    z3 = true;
                                }
                                arrayList4.add(m3);
                                if (z3) {
                                    tVar = (p۰۸۸z0.t) entry.getKey();
                                    tVar2 = p۰۸۸z0.q.f۱۲۴۲۵d;
                                    if (j.a(tVar, tVar2)) {
                                        Object value5 = entry.getValue();
                                        j.d(value5, "null cannot be cast to non-null type kotlin.String");
                                        str = (String) value5;
                                        if (jVar2.f۱۲۳۸۹h.containsKey(tVar2)) {
                                            D(i26, 8, str);
                                            i9 = i24;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            nVar = nVar;
                                            i26 = i26;
                                            i10 = 8;
                                        } else {
                                            i9 = i24;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            i10 = 8;
                                            nVar = nVar;
                                            i26 = i26;
                                        }
                                    } else {
                                        if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۳b)) {
                                            zA = true;
                                        } else {
                                            zA = j.a(tVar, p۰۸۸z0.q.f۱۲۴۱۷B);
                                        }
                                        if (zA) {
                                            C(this, y(i26), 2048, 64, 8);
                                            C(this, y(i26), 2048, 0, 8);
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            nVar = nVar;
                                            i26 = i26;
                                            i10 = 8;
                                            i9 = i24;
                                        } else {
                                            i11 = i24;
                                            i12 = 8;
                                            if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۴c)) {
                                                C(this, y(i26), 2048, 64, 8);
                                                C(this, y(i26), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                            } else {
                                                tVar3 = p۰۸۸z0.q.f۱۲۴۱۶A;
                                                zA2 = j.a(tVar, tVar3);
                                                e3 = nVar.f۱۲۳۹۶c;
                                                arrayList3 = arrayList5;
                                                linkedHashMap = jVar.f۱۲۳۸۹h;
                                                iArr3 = iArr4;
                                                if (zA2) {
                                                    obj = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۴۰s);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    gVar = (g) obj;
                                                    if (gVar == null) {
                                                        zA3 = false;
                                                    } else {
                                                        zA3 = g.a(gVar.f۱۲۳۵۸a, 4);
                                                    }
                                                    if (zA3) {
                                                        obj2 = linkedHashMap.get(tVar3);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (j.a(obj2, Boolean.TRUE)) {
                                                            accessibilityEventH = h(y(i26), 4);
                                                            n nVar4 = new n(nVar.f۱۲۳۹۴a, true, e3, jVar);
                                                            list = (List) p۰۶۸u.k.e(nVar4.i(), p۰۸۸z0.q.f۱۲۴۲۲a);
                                                            if (list != null) {
                                                                strY = c.Y(list, ",", null, 62);
                                                            } else {
                                                                strY = null;
                                                            }
                                                            list2 = (List) p۰۶۸u.k.e(nVar4.i(), p۰۸۸z0.q.f۱۲۴۴۲u);
                                                            if (list2 != null) {
                                                                strY2 = c.Y(list2, ",", null, 62);
                                                            } else {
                                                                strY2 = null;
                                                            }
                                                            if (strY != null) {
                                                                accessibilityEventH.setContentDescription(strY);
                                                            }
                                                            if (strY2 != null) {
                                                                accessibilityEventH.getText().add(strY2);
                                                            }
                                                            A(accessibilityEventH);
                                                            nVar = nVar;
                                                            i26 = i26;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i9 = i11;
                                                            i10 = 8;
                                                        } else {
                                                            iY = y(i26);
                                                            i14 = 0;
                                                            i12 = 8;
                                                            i13 = 2048;
                                                        }
                                                    } else {
                                                        i12 = 8;
                                                        i13 = 2048;
                                                        C(this, y(i26), 2048, 64, 8);
                                                        iY = y(i26);
                                                        i14 = 0;
                                                    }
                                                    C(this, iY, i13, i14, i12);
                                                } else {
                                                    i12 = 8;
                                                    if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۲a)) {
                                                        int iY4 = y(i26);
                                                        Object value6 = entry.getValue();
                                                        j.d(value6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        B(iY4, 2048, 4, (List) value6);
                                                    } else {
                                                        tVar4 = p۰۸۸z0.q.f۱۲۴۴۵x;
                                                        str2 = "";
                                                        if (j.a(tVar, tVar4)) {
                                                            if (linkedHashMap.containsKey(p۰۸۸z0.i.f۱۲۳۷۱i)) {
                                                                r3 = (C۰۰۳۴f) p۰۶۸u.k.e(jVar2, tVar4);
                                                                if (r3 == null) {
                                                                    r3 = "";
                                                                }
                                                                charSequence = (C۰۰۳۴f) p۰۶۸u.k.e(jVar, tVar4);
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceL = L(charSequence);
                                                                length = r3.length();
                                                                length2 = charSequence.length();
                                                                if (length > length2) {
                                                                    i16 = length2;
                                                                } else {
                                                                    i16 = length;
                                                                }
                                                                i17 = 0;
                                                                while (true) {
                                                                    jArr3 = jArr3;
                                                                    if (i17 >= i16) {
                                                                        length3 = length3;
                                                                        break;
                                                                    }
                                                                    length3 = length3;
                                                                    if (r3.charAt(i17) != charSequence.charAt(i17)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i17++;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                    }
                                                                }
                                                                i18 = 0;
                                                                while (i18 < i16 - i17) {
                                                                    i19 = i16;
                                                                    if (r3.charAt((length - 1) - i18) != charSequence.charAt((length2 - 1) - i18)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i18++;
                                                                        i16 = i19;
                                                                    }
                                                                }
                                                                int i210 = (length - i18) - i17;
                                                                int i211 = (length2 - i18) - i17;
                                                                p۰۸۸z0.t tVar9 = p۰۸۸z0.q.C;
                                                                LinkedHashMap linkedHashMap3 = jVar2.f۱۲۳۸۹h;
                                                                boolean zContainsKey4 = linkedHashMap3.containsKey(tVar9);
                                                                boolean zContainsKey5 = linkedHashMap.containsKey(tVar9);
                                                                zContainsKey = linkedHashMap3.containsKey(p۰۸۸z0.q.f۱۲۴۴۵x);
                                                                if (zContainsKey) {
                                                                    z4 = false;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (zContainsKey) {
                                                                    z5 = false;
                                                                } else {
                                                                    z5 = false;
                                                                }
                                                                if (z4) {
                                                                    i15 = i8;
                                                                    n3 = n5;
                                                                    i10 = 8;
                                                                    accessibilityEventI = i(y(i26), 0, 0, Integer.valueOf(length2), charSequenceL);
                                                                } else {
                                                                    i15 = i8;
                                                                    n3 = n5;
                                                                    i10 = 8;
                                                                    accessibilityEventI = i(y(i26), 0, 0, Integer.valueOf(length2), charSequenceL);
                                                                }
                                                                accessibilityEventI.setClassName("android.widget.EditText");
                                                                A(accessibilityEventI);
                                                                if (z4) {
                                                                    long j7 = ((B0.I) jVar.b(p۰۸۸z0.q.f۱۲۴۴۶y)).f۴۳۸a;
                                                                    accessibilityEventI.setFromIndex((int) (j7 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j7 & 4294967295L));
                                                                    A(accessibilityEventI);
                                                                } else {
                                                                    long j8 = ((B0.I) jVar.b(p۰۸۸z0.q.f۱۲۴۴۶y)).f۴۳۸a;
                                                                    accessibilityEventI.setFromIndex((int) (j8 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j8 & 4294967295L));
                                                                    A(accessibilityEventI);
                                                                }
                                                            } else {
                                                                i26 = i26;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i11 = i11;
                                                                i10 = 8;
                                                                int i38 = i8;
                                                                n3 = n5;
                                                                i15 = i38;
                                                                C(this, y(i26), 2048, 2, 8);
                                                            }
                                                            i26 = i26;
                                                            i9 = i11;
                                                        } else {
                                                            nVar = nVar;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i10 = 8;
                                                            i9 = i11;
                                                            int i39 = i8;
                                                            n3 = n5;
                                                            i15 = i39;
                                                            tVar5 = p۰۸۸z0.q.f۱۲۴۴۶y;
                                                            zA4 = j.a(tVar, tVar5);
                                                            i20 = nVar.f۱۲۴۰۰g;
                                                            if (zA4) {
                                                                r4 = (C۰۰۳۴f) p۰۶۸u.k.e(jVar, tVar4);
                                                                if (r4 != null) {
                                                                    str2 = str3;
                                                                }
                                                                B0.I i310 = (B0.I) jVar.b(tVar5);
                                                                int iY5 = y(i26);
                                                                long j9 = i310.f۴۳۸a;
                                                                A(i(iY5, Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str2.length()), L(str2)));
                                                                E(i20);
                                                                i9 = i9;
                                                                i26 = i26;
                                                            } else {
                                                                i26 = i26;
                                                                if (j.a(tVar, tVar7)) {
                                                                    zA5 = true;
                                                                } else {
                                                                    zA5 = j.a(tVar, p۰۸۸z0.q.f۱۲۴۳۷p);
                                                                }
                                                                if (zA5) {
                                                                    t(e3);
                                                                    size = arrayList4.size();
                                                                    i21 = 0;
                                                                    while (true) {
                                                                        if (i21 >= size) {
                                                                            m4 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((M0) arrayList4.get(i21)).f۱۱۱۰۱h == i26) {
                                                                                m4 = (M0) arrayList4.get(i21);
                                                                                break;
                                                                            }
                                                                            i21++;
                                                                        }
                                                                    }
                                                                    j.c(m4);
                                                                    obj3 = linkedHashMap.get(tVar7);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    m4.f۱۱۱۰۵l = (p۰۸۸z0.h) obj3;
                                                                    obj4 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۳۷p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    m4.f۱۱۱۰۶m = (p۰۸۸z0.h) obj4;
                                                                    if (m4.f۱۱۱۰۲i.contains(m4)) {
                                                                        this.f۱۱۰۴۳d.getSnapshotObserver().a(m4, this.f۱۱۰۴۲M, new e0(m4, 13, this));
                                                                    }
                                                                } else if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۳۲k)) {
                                                                    value = entry.getValue();
                                                                    j.d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        A(h(y(i20), 8));
                                                                    }
                                                                    C(this, y(i20), 2048, 0, 8);
                                                                } else {
                                                                    tVar6 = p۰۸۸z0.i.f۱۲۳۸۴v;
                                                                    if (j.a(tVar, tVar6)) {
                                                                        list3 = (List) jVar.b(tVar6);
                                                                        list4 = (List) p۰۶۸u.k.e(jVar2, tVar6);
                                                                        if (list4 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list3.size() > 0) {
                                                                                H.h(list3.get(0));
                                                                                throw null;
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list4.size() > 0) {
                                                                                H.h(list4.get(0));
                                                                                throw null;
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z7 = true;
                                                                        } else if (!list3.isEmpty()) {
                                                                            z7 = true;
                                                                            i24 = i9;
                                                                            i23 = 8;
                                                                            i25 = i15;
                                                                            n4 = n3;
                                                                            arrayList5 = arrayList3;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                            i26 = i26;
                                                                            nVar = nVar;
                                                                            iArr4 = iArr3;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof p۰۸۸z0.a) {
                                                                            Object value7 = entry.getValue();
                                                                            j.d(value7, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            aVar = (p۰۸۸z0.a) value7;
                                                                            objE = p۰۶۸u.k.e(jVar2, (p۰۸۸z0.t) entry.getKey());
                                                                            if (aVar != objE) {
                                                                                if (objE instanceof p۰۸۸z0.a) {
                                                                                    aVar2 = (p۰۸۸z0.a) objE;
                                                                                    if (j.a(aVar.f۱۲۳۴۷a, aVar2.f۱۲۳۴۷a)) {
                                                                                        Y1.c cVar3 = aVar2.f۱۲۳۴۸b;
                                                                                        Y1.c cVar4 = aVar.f۱۲۳۴۸b;
                                                                                        if (cVar4 == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (z6) {
                                                                                z7 = false;
                                                                            }
                                                                        }
                                                                        z7 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i26 = i26;
                                                        i24 = i9;
                                                        nVar = nVar;
                                                        i23 = i10;
                                                        i25 = i15;
                                                        n4 = n3;
                                                        arrayList5 = arrayList3;
                                                        iArr4 = iArr3;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                    }
                                                }
                                            }
                                            i10 = i12;
                                            i9 = i11;
                                        }
                                    }
                                    int i311 = i8;
                                    n3 = n5;
                                    i15 = i311;
                                    i26 = i26;
                                    i24 = i9;
                                    nVar = nVar;
                                    i23 = i10;
                                    i25 = i15;
                                    n4 = n3;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                } else {
                                    tVar = (p۰۸۸z0.t) entry.getKey();
                                    tVar2 = p۰۸۸z0.q.f۱۲۴۲۵d;
                                    if (j.a(tVar, tVar2)) {
                                        Object value8 = entry.getValue();
                                        j.d(value8, "null cannot be cast to non-null type kotlin.String");
                                        str = (String) value8;
                                        if (jVar2.f۱۲۳۸۹h.containsKey(tVar2)) {
                                            D(i26, 8, str);
                                            i9 = i24;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            nVar = nVar;
                                            i26 = i26;
                                            i10 = 8;
                                        } else {
                                            i9 = i24;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            i10 = 8;
                                            nVar = nVar;
                                            i26 = i26;
                                        }
                                    } else {
                                        if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۳b)) {
                                            zA = true;
                                        } else {
                                            zA = j.a(tVar, p۰۸۸z0.q.f۱۲۴۱۷B);
                                        }
                                        if (zA) {
                                            C(this, y(i26), 2048, 64, 8);
                                            C(this, y(i26), 2048, 0, 8);
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            nVar = nVar;
                                            i26 = i26;
                                            i10 = 8;
                                            i9 = i24;
                                        } else {
                                            i11 = i24;
                                            i12 = 8;
                                            if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۴c)) {
                                                C(this, y(i26), 2048, 64, 8);
                                                C(this, y(i26), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                            } else {
                                                tVar3 = p۰۸۸z0.q.f۱۲۴۱۶A;
                                                zA2 = j.a(tVar, tVar3);
                                                e3 = nVar.f۱۲۳۹۶c;
                                                arrayList3 = arrayList5;
                                                linkedHashMap = jVar.f۱۲۳۸۹h;
                                                iArr3 = iArr4;
                                                if (zA2) {
                                                    obj = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۴۰s);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    gVar = (g) obj;
                                                    if (gVar == null) {
                                                        zA3 = false;
                                                    } else {
                                                        zA3 = g.a(gVar.f۱۲۳۵۸a, 4);
                                                    }
                                                    if (zA3) {
                                                        obj2 = linkedHashMap.get(tVar3);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (j.a(obj2, Boolean.TRUE)) {
                                                            accessibilityEventH = h(y(i26), 4);
                                                            n nVar5 = new n(nVar.f۱۲۳۹۴a, true, e3, jVar);
                                                            list = (List) p۰۶۸u.k.e(nVar5.i(), p۰۸۸z0.q.f۱۲۴۲۲a);
                                                            if (list != null) {
                                                                strY = c.Y(list, ",", null, 62);
                                                            } else {
                                                                strY = null;
                                                            }
                                                            list2 = (List) p۰۶۸u.k.e(nVar5.i(), p۰۸۸z0.q.f۱۲۴۴۲u);
                                                            if (list2 != null) {
                                                                strY2 = c.Y(list2, ",", null, 62);
                                                            } else {
                                                                strY2 = null;
                                                            }
                                                            if (strY != null) {
                                                                accessibilityEventH.setContentDescription(strY);
                                                            }
                                                            if (strY2 != null) {
                                                                accessibilityEventH.getText().add(strY2);
                                                            }
                                                            A(accessibilityEventH);
                                                            nVar = nVar;
                                                            i26 = i26;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i9 = i11;
                                                            i10 = 8;
                                                        } else {
                                                            iY = y(i26);
                                                            i14 = 0;
                                                            i12 = 8;
                                                            i13 = 2048;
                                                        }
                                                    } else {
                                                        i12 = 8;
                                                        i13 = 2048;
                                                        C(this, y(i26), 2048, 64, 8);
                                                        iY = y(i26);
                                                        i14 = 0;
                                                    }
                                                    C(this, iY, i13, i14, i12);
                                                } else {
                                                    i12 = 8;
                                                    if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۲۲a)) {
                                                        int iY6 = y(i26);
                                                        Object value9 = entry.getValue();
                                                        j.d(value9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        B(iY6, 2048, 4, (List) value9);
                                                    } else {
                                                        tVar4 = p۰۸۸z0.q.f۱۲۴۴۵x;
                                                        str2 = "";
                                                        if (j.a(tVar, tVar4)) {
                                                            if (linkedHashMap.containsKey(p۰۸۸z0.i.f۱۲۳۷۱i)) {
                                                                r3 = (C۰۰۳۴f) p۰۶۸u.k.e(jVar2, tVar4);
                                                                if (r3 == null) {
                                                                    r3 = "";
                                                                }
                                                                charSequence = (C۰۰۳۴f) p۰۶۸u.k.e(jVar, tVar4);
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceL = L(charSequence);
                                                                length = r3.length();
                                                                length2 = charSequence.length();
                                                                if (length > length2) {
                                                                    i16 = length2;
                                                                } else {
                                                                    i16 = length;
                                                                }
                                                                i17 = 0;
                                                                while (true) {
                                                                    jArr3 = jArr3;
                                                                    if (i17 >= i16) {
                                                                        length3 = length3;
                                                                        break;
                                                                    }
                                                                    length3 = length3;
                                                                    if (r3.charAt(i17) != charSequence.charAt(i17)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i17++;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                    }
                                                                }
                                                                i18 = 0;
                                                                while (i18 < i16 - i17) {
                                                                    i19 = i16;
                                                                    if (r3.charAt((length - 1) - i18) != charSequence.charAt((length2 - 1) - i18)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i18++;
                                                                        i16 = i19;
                                                                    }
                                                                }
                                                                int i212 = (length - i18) - i17;
                                                                int i213 = (length2 - i18) - i17;
                                                                p۰۸۸z0.t tVar10 = p۰۸۸z0.q.C;
                                                                LinkedHashMap linkedHashMap4 = jVar2.f۱۲۳۸۹h;
                                                                boolean zContainsKey6 = linkedHashMap4.containsKey(tVar10);
                                                                boolean zContainsKey7 = linkedHashMap.containsKey(tVar10);
                                                                zContainsKey = linkedHashMap4.containsKey(p۰۸۸z0.q.f۱۲۴۴۵x);
                                                                if (zContainsKey) {
                                                                    z4 = false;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (zContainsKey) {
                                                                    z5 = false;
                                                                } else {
                                                                    z5 = false;
                                                                }
                                                                if (z4) {
                                                                    i15 = i8;
                                                                    n3 = n5;
                                                                    i10 = 8;
                                                                    accessibilityEventI = i(y(i26), 0, 0, Integer.valueOf(length2), charSequenceL);
                                                                } else {
                                                                    i15 = i8;
                                                                    n3 = n5;
                                                                    i10 = 8;
                                                                    accessibilityEventI = i(y(i26), 0, 0, Integer.valueOf(length2), charSequenceL);
                                                                }
                                                                accessibilityEventI.setClassName("android.widget.EditText");
                                                                A(accessibilityEventI);
                                                                if (z4) {
                                                                    long j10 = ((B0.I) jVar.b(p۰۸۸z0.q.f۱۲۴۴۶y)).f۴۳۸a;
                                                                    accessibilityEventI.setFromIndex((int) (j10 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j10 & 4294967295L));
                                                                    A(accessibilityEventI);
                                                                } else {
                                                                    long j11 = ((B0.I) jVar.b(p۰۸۸z0.q.f۱۲۴۴۶y)).f۴۳۸a;
                                                                    accessibilityEventI.setFromIndex((int) (j11 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j11 & 4294967295L));
                                                                    A(accessibilityEventI);
                                                                }
                                                            } else {
                                                                i26 = i26;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i11 = i11;
                                                                i10 = 8;
                                                                int i312 = i8;
                                                                n3 = n5;
                                                                i15 = i312;
                                                                C(this, y(i26), 2048, 2, 8);
                                                            }
                                                            i26 = i26;
                                                            i9 = i11;
                                                        } else {
                                                            nVar = nVar;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i10 = 8;
                                                            i9 = i11;
                                                            int i313 = i8;
                                                            n3 = n5;
                                                            i15 = i313;
                                                            tVar5 = p۰۸۸z0.q.f۱۲۴۴۶y;
                                                            zA4 = j.a(tVar, tVar5);
                                                            i20 = nVar.f۱۲۴۰۰g;
                                                            if (zA4) {
                                                                r4 = (C۰۰۳۴f) p۰۶۸u.k.e(jVar, tVar4);
                                                                if (r4 != null) {
                                                                    str2 = str3;
                                                                }
                                                                B0.I i314 = (B0.I) jVar.b(tVar5);
                                                                int iY7 = y(i26);
                                                                long j12 = i314.f۴۳۸a;
                                                                A(i(iY7, Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) (j12 & 4294967295L)), Integer.valueOf(str2.length()), L(str2)));
                                                                E(i20);
                                                                i9 = i9;
                                                                i26 = i26;
                                                            } else {
                                                                i26 = i26;
                                                                if (j.a(tVar, tVar7)) {
                                                                    zA5 = true;
                                                                } else {
                                                                    zA5 = j.a(tVar, p۰۸۸z0.q.f۱۲۴۳۷p);
                                                                }
                                                                if (zA5) {
                                                                    t(e3);
                                                                    size = arrayList4.size();
                                                                    i21 = 0;
                                                                    while (true) {
                                                                        if (i21 >= size) {
                                                                            m4 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((M0) arrayList4.get(i21)).f۱۱۱۰۱h == i26) {
                                                                                m4 = (M0) arrayList4.get(i21);
                                                                                break;
                                                                            }
                                                                            i21++;
                                                                        }
                                                                    }
                                                                    j.c(m4);
                                                                    obj3 = linkedHashMap.get(tVar7);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    m4.f۱۱۱۰۵l = (p۰۸۸z0.h) obj3;
                                                                    obj4 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۳۷p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    m4.f۱۱۱۰۶m = (p۰۸۸z0.h) obj4;
                                                                    if (m4.f۱۱۱۰۲i.contains(m4)) {
                                                                        this.f۱۱۰۴۳d.getSnapshotObserver().a(m4, this.f۱۱۰۴۲M, new e0(m4, 13, this));
                                                                    }
                                                                } else if (j.a(tVar, p۰۸۸z0.q.f۱۲۴۳۲k)) {
                                                                    value = entry.getValue();
                                                                    j.d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        A(h(y(i20), 8));
                                                                    }
                                                                    C(this, y(i20), 2048, 0, 8);
                                                                } else {
                                                                    tVar6 = p۰۸۸z0.i.f۱۲۳۸۴v;
                                                                    if (j.a(tVar, tVar6)) {
                                                                        list3 = (List) jVar.b(tVar6);
                                                                        list4 = (List) p۰۶۸u.k.e(jVar2, tVar6);
                                                                        if (list4 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list3.size() > 0) {
                                                                                H.h(list3.get(0));
                                                                                throw null;
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list4.size() > 0) {
                                                                                H.h(list4.get(0));
                                                                                throw null;
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z7 = true;
                                                                        } else if (!list3.isEmpty()) {
                                                                            z7 = true;
                                                                            i24 = i9;
                                                                            i23 = 8;
                                                                            i25 = i15;
                                                                            n4 = n3;
                                                                            arrayList5 = arrayList3;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                            i26 = i26;
                                                                            nVar = nVar;
                                                                            iArr4 = iArr3;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof p۰۸۸z0.a) {
                                                                            Object value10 = entry.getValue();
                                                                            j.d(value10, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            aVar = (p۰۸۸z0.a) value10;
                                                                            objE = p۰۶۸u.k.e(jVar2, (p۰۸۸z0.t) entry.getKey());
                                                                            if (aVar != objE) {
                                                                                if (objE instanceof p۰۸۸z0.a) {
                                                                                    aVar2 = (p۰۸۸z0.a) objE;
                                                                                    if (j.a(aVar.f۱۲۳۴۷a, aVar2.f۱۲۳۴۷a)) {
                                                                                        Y1.c cVar5 = aVar2.f۱۲۳۴۸b;
                                                                                        Y1.c cVar6 = aVar.f۱۲۳۴۸b;
                                                                                        if (cVar6 == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (z6) {
                                                                                z7 = false;
                                                                            }
                                                                        }
                                                                        z7 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i26 = i26;
                                                        i24 = i9;
                                                        nVar = nVar;
                                                        i23 = i10;
                                                        i25 = i15;
                                                        n4 = n3;
                                                        arrayList5 = arrayList3;
                                                        iArr4 = iArr3;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                    }
                                                }
                                            }
                                            i10 = i12;
                                            i9 = i11;
                                        }
                                    }
                                    int i315 = i8;
                                    n3 = n5;
                                    i15 = i315;
                                    i26 = i26;
                                    i24 = i9;
                                    nVar = nVar;
                                    i23 = i10;
                                    i25 = i15;
                                    n4 = n3;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                            }
                        }
                    } else {
                        i4 = i25;
                        arrayList2 = arrayList5;
                        iArr2 = iArr4;
                        jArr2 = jArr3;
                        i5 = length3;
                        i6 = i23;
                        i7 = i24;
                    }
                    j4 >>= i6;
                    i25 = i4 + 1;
                    qVar2 = qVar;
                    i24 = i7;
                    i23 = i6;
                    arrayList5 = arrayList2;
                    iArr4 = iArr2;
                    jArr3 = jArr2;
                    length3 = i5;
                }
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr3;
                int i40 = length3;
                if (i24 != i23) {
                    return;
                } else {
                    i3 = i40;
                }
            } else {
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr3;
                i3 = length3;
            }
            if (i22 == i3) {
                return;
            }
            i22++;
            qVar2 = qVar;
            length3 = i3;
            arrayList5 = arrayList;
            iArr4 = iArr;
            jArr3 = jArr;
        }
    }

    public final void G(p۰۶۲s0.E e3, r rVar) {
        p۰۸۸z0.j jVarO;
        if (e3.D() && !this.f۱۱۰۴۳d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(e3)) {
            C۰۵۹۱f r3 = this.f۱۱۰۶۲w;
            int i3 = r3.f۸۵۸۰j;
            for (int i4 = 0; i4 < i3; i4++) {
                if (M.t((p۰۶۲s0.E) r3.f۸۵۷۹i[i4], e3)) {
                    return;
                }
            }
            Trace.beginSection("GetSemanticsNode");
            try {
                p۰۶۲s0.E e4 = null;
                if (!e3.C.f(8)) {
                    do {
                        e3 = e3.s();
                        if (e3 == null) {
                            e3 = null;
                            break;
                        }
                    } while (!e3.C.f(8));
                }
                if (e3 != null && (jVarO = e3.o()) != null) {
                    if (!jVarO.f۱۲۳۹۰i) {
                        for (p۰۶۲s0.E eS = e3.s(); eS != null; eS = eS.s()) {
                            p۰۸۸z0.j jVarO2 = eS.o();
                            if (jVarO2 != null && jVarO2.f۱۲۳۹۰i) {
                                e4 = eS;
                                break;
                            }
                        }
                        if (e4 != null) {
                            e3 = e4;
                        }
                    }
                    int i5 = e3.f۱۰۴۸۱i;
                    Trace.endSection();
                    if (rVar.a(i5)) {
                        C(this, y(i5), 2048, 1, 8);
                        return;
                    }
                    return;
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public final void H(p۰۶۲s0.E e3) {
        if (e3.D() && !this.f۱۱۰۴۳d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(e3)) {
            int i3 = e3.f۱۰۴۸۱i;
            p۰۸۸z0.h hVar = (p۰۸۸z0.h) this.f۱۱۰۵۶q.f(i3);
            p۰۸۸z0.h hVar2 = (p۰۸۸z0.h) this.f۱۱۰۵۷r.f(i3);
            if (hVar == null && hVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventH = h(i3, 4096);
            if (hVar != null) {
                accessibilityEventH.setScrollX((int) ((Number) hVar.f۱۲۳۵۹a.invoke()).floatValue());
                accessibilityEventH.setMaxScrollX((int) ((Number) hVar.f۱۲۳۶۰b.invoke()).floatValue());
            }
            if (hVar2 != null) {
                accessibilityEventH.setScrollY((int) ((Number) hVar2.f۱۲۳۵۹a.invoke()).floatValue());
                accessibilityEventH.setMaxScrollY((int) ((Number) hVar2.f۱۲۳۶۰b.invoke()).floatValue());
            }
            A(accessibilityEventH);
        }
    }

    public final boolean I(n nVar, int i3, int i4, boolean z3) {
        String strQ;
        p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
        p۰۸۸z0.t tVar = p۰۸۸z0.i.f۱۲۳۷۰h;
        if (jVar.f۱۲۳۸۹h.containsKey(tVar) && M.l(nVar)) {
            f fVar = (f) ((p۰۸۸z0.a) nVar.f۱۲۳۹۷d.b(tVar)).f۱۲۳۴۸b;
            if (fVar != null) {
                return ((Boolean) fVar.f(Integer.valueOf(i3), Integer.valueOf(i4), Boolean.valueOf(z3))).booleanValue();
            }
            return false;
        }
        if ((i3 == i4 && i4 == this.f۱۱۰۶۰u) || (strQ = q(nVar)) == null) {
            return false;
        }
        if (i3 < 0 || i3 != i4 || i4 > strQ.length()) {
            i3 = -1;
        }
        this.f۱۱۰۶۰u = i3;
        boolean z4 = strQ.length() > 0;
        int i5 = nVar.f۱۲۴۰۰g;
        A(i(y(i5), z4 ? Integer.valueOf(this.f۱۱۰۶۰u) : null, z4 ? Integer.valueOf(this.f۱۱۰۶۰u) : null, z4 ? Integer.valueOf(strQ.length()) : null, strQ));
        E(i5);
        return true;
    }

    public final void J() {
        o oVar = this.C;
        oVar.a();
        o oVar2 = this.f۱۱۰۳۳D;
        oVar2.a();
        O0 o3 = (O0) m().f(-1);
        n nVar = o3 != null ? o3.f۱۱۱۴۰a : null;
        j.c(nVar);
        ArrayList arrayListK = K(M.m(nVar), Z1.o.T(nVar));
        int iR = Z1.o.R(arrayListK);
        int i3 = 1;
        if (1 > iR) {
            return;
        }
        while (true) {
            int i4 = ((n) arrayListK.get(i3 - 1)).f۱۲۴۰۰g;
            int i5 = ((n) arrayListK.get(i3)).f۱۲۴۰۰g;
            oVar.g(i4, i5);
            oVar2.g(i5, i4);
            if (i3 == iR) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[EDGE_INSN: B:28:0x00b8->B:29:0x00cc BREAK  A[LOOP:2: B:17:0x0051->B:27:0x00b6]] */
    public final ArrayList K(boolean z3, ArrayList arrayList) {
        q qVar = AbstractC۰۵۹۴i.f۸۵۸۳a;
        q qVar2 = new q();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            j((n) arrayList.get(i3), arrayList2, qVar2);
        }
        ArrayList arrayList3 = new ArrayList();
        int iR = Z1.o.R(arrayList2);
        if (iR >= 0) {
            int i4 = 0;
            while (true) {
                n nVar = (n) arrayList2.get(i4);
                if (i4 == 0) {
                    arrayList3.add(new Y1.g(nVar.f(), Z1.o.T(nVar)));
                    break;
                }
                Z.d dVarF = nVar.f();
                Z.d dVarF2 = nVar.f();
                float f3 = dVarF.f۶۷۹۷b;
                float f4 = dVarF2.f۶۷۹۹d;
                boolean z4 = f3 >= f4;
                int iR2 = Z1.o.R(arrayList3);
                if (iR2 < 0) {
                    arrayList3.add(new Y1.g(nVar.f(), Z1.o.T(nVar)));
                    break;
                }
                int i5 = 0;
                while (true) {
                    Z.d dVar = (Z.d) ((Y1.g) arrayList3.get(i5)).f۶۷۶۱h;
                    float f5 = dVar.f۶۷۹۷b;
                    float f6 = dVar.f۶۷۹۹d;
                    boolean z5 = f5 >= f6;
                    if (!z4 && !z5 && Math.max(f3, f5) < Math.min(f4, f6)) {
                        arrayList3.set(i5, new Y1.g(new Z.d(Math.max(dVar.f۶۷۹۶a, 0.0f), Math.max(dVar.f۶۷۹۷b, f3), Math.min(dVar.f۶۷۹۸c, Float.POSITIVE_INFINITY), Math.min(f6, f4)), ((Y1.g) arrayList3.get(i5)).f۶۷۶۲i));
                        ((List) ((Y1.g) arrayList3.get(i5)).f۶۷۶۲i).add(nVar);
                        break;
                    }
                    if (i5 == iR2) {
                        arrayList3.add(new Y1.g(nVar.f(), Z1.o.T(nVar)));
                        break;
                    }
                    i5++;
                }
                if (i4 == iR) {
                    break;
                }
                i4++;
            }
        }
        Z1.s.X(arrayList3, C۰۸۵۷z.f۱۱۴۴۹d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i6 = 0; i6 < size2; i6++) {
            Y1.g gVar = (Y1.g) arrayList3.get(i6);
            Z1.s.X((List) gVar.f۶۷۶۲i, new D(new D(z3 ? C۰۸۵۷z.f۱۱۴۴۸c : C۰۸۵۷z.f۱۱۴۴۷b)));
            arrayList4.addAll((Collection) gVar.f۶۷۶۲i);
        }
        Z1.s.X(arrayList4, new u(4));
        int size3 = 0;
        while (size3 <= Z1.o.R(arrayList4)) {
            List list = (List) qVar2.f(((n) arrayList4.get(size3)).f۱۲۴۰۰g);
            if (list != null) {
                if (s((n) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0095 A[LOOP:0: B:5:0x001d->B:31:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x009f A[EDGE_INSN: B:93:0x009f->B:32:0x009f BREAK  A[LOOP:0: B:5:0x001d->B:31:0x0095], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [t0.E] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r29v0, types: [t0.E] */
    public final void M() {
        ?? r13;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i3;
        int i4;
        int[] iArr2;
        int iNumberOfTrailingZeros;
        N0 n3;
        p۰۸۸z0.j jVar;
        r rVar = new r();
        r rVar2 = this.f۱۱۰۳۲B;
        int[] iArr3 = rVar2.f۸۶۱۳b;
        long[] jArr3 = rVar2.f۸۶۱۲a;
        int length = jArr3.length - 2;
        q qVar = this.f۱۱۰۳۷H;
        char c3 = 7;
        long j3 = -9187201950435737472L;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j4 = jArr3[i6];
                if ((((~j4) << c3) & j4 & j3) != j3) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((j4 & 255) < 128) {
                            int i9 = iArr3[(i6 << 3) + i8];
                            O0 o3 = (O0) m().f(i9);
                            Object obj = null;
                            n nVar = o3 != null ? o3.f۱۱۱۴۰a : null;
                            if (nVar == null) {
                                rVar.a(i9);
                                n3 = (N0) qVar.f(i9);
                                if (n3 != null) {
                                    Object obj2 = jVar.f۱۲۳۸۹h.get(p۰۸۸z0.q.f۱۲۴۲۵d);
                                    obj = (String) (obj2 != null ? obj2 : null);
                                }
                                D(i9, 32, obj);
                            } else if (!nVar.f۱۲۳۹۷d.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۲۵d)) {
                                rVar.a(i9);
                                n3 = (N0) qVar.f(i9);
                                if (n3 != null && (jVar = n3.f۱۱۱۳۶a) != null) {
                                    Object obj3 = jVar.f۱۲۳۸۹h.get(p۰۸۸z0.q.f۱۲۴۲۵d);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                D(i9, 32, obj);
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    }
                    if (i6 != length) {
                        break;
                    }
                    i6++;
                    c3 = 7;
                    j3 = -9187201950435737472L;
                } else if (i6 != length) {
                    break;
                    break;
                } else {
                    i6++;
                    c3 = 7;
                    j3 = -9187201950435737472L;
                }
            }
        }
        int[] iArr4 = rVar.f۸۶۱۳b;
        long[] jArr4 = rVar.f۸۶۱۲a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i10 = 0;
            while (true) {
                long j5 = jArr4[i10];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length2)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j5 & 255) < 128) {
                            int i13 = iArr4[(i10 << 3) + i12];
                            int iHashCode = Integer.hashCode(i13) * (-862048943);
                            int i14 = iHashCode ^ (iHashCode << 16);
                            int i15 = i14 & 127;
                            int i16 = rVar2.f۸۶۱۴c;
                            int i17 = (i14 >>> 7) & i16;
                            int i18 = 0;
                            while (true) {
                                long[] jArr5 = rVar2.f۸۶۱۲a;
                                int i19 = i17 >> 3;
                                jArr2 = jArr4;
                                int i20 = (i17 & 7) << 3;
                                long j6 = (jArr5[i19] >>> i20) | ((jArr5[i19 + 1] << (64 - i20)) & ((-i20) >> 63));
                                iArr2 = iArr4;
                                i3 = length2;
                                long j7 = (((long) i15) * 72340172838076673L) ^ j6;
                                long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
                                while (j8 != 0) {
                                    iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j8) >> 3)) & i16;
                                    int i21 = i15;
                                    if (rVar2.f۸۶۱۳b[iNumberOfTrailingZeros] == i13) {
                                        break;
                                    }
                                    j8 &= j8 - 1;
                                    i15 = i21;
                                }
                                int i22 = i15;
                                if ((j6 & ((~j6) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i18 += 8;
                                i17 = (i17 + i18) & i16;
                                iArr4 = iArr2;
                                length2 = i3;
                                jArr4 = jArr2;
                                i15 = i22;
                            }
                            int i23 = iNumberOfTrailingZeros;
                            if (i23 >= 0) {
                                rVar2.f(i23);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr4;
                            i3 = length2;
                            i4 = i5;
                            iArr2 = iArr4;
                        }
                        j5 >>= i4;
                        i12++;
                        iArr4 = iArr2;
                        length2 = i3;
                        jArr4 = jArr2;
                        i5 = i4;
                    }
                    jArr = jArr4;
                    int i24 = length2;
                    int i25 = i5;
                    iArr = iArr4;
                    if (i11 != i25) {
                        break;
                    } else {
                        length2 = i24;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i10 == length2) {
                    break;
                }
                i10++;
                iArr4 = iArr;
                jArr4 = jArr;
                i5 = 8;
            }
        }
        qVar.a();
        q qVarM = m();
        int[] iArr5 = qVarM.f۸۶۰۷b;
        Object[] objArr = qVarM.f۸۶۰۸c;
        long[] jArr6 = qVarM.f۸۶۰۶a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i26 = 0;
            while (true) {
                long j9 = jArr6[i26];
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i27 = 8 - ((~(i26 - length3)) >>> 31);
                    for (int i28 = 0; i28 < i27; i28++) {
                        if ((j9 & 255) < 128) {
                            int i29 = (i26 << 3) + i28;
                            int i30 = iArr5[i29];
                            O0 o4 = (O0) objArr[i29];
                            p۰۸۸z0.j jVar2 = o4.f۱۱۱۴۰a.f۱۲۳۹۷d;
                            p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۲۵d;
                            boolean zContainsKey = jVar2.f۱۲۳۸۹h.containsKey(tVar);
                            n nVar2 = o4.f۱۱۱۴۰a;
                            if (zContainsKey && rVar2.a(i30)) {
                                D(i30, 16, (String) nVar2.f۱۲۳۹۷d.b(tVar));
                            }
                            qVar.i(i30, new N0(nVar2, m()));
                        }
                        j9 >>= 8;
                    }
                    r13 = this;
                    r13 = r13;
                    if (i27 != 8) {
                        break;
                    }
                } else {
                    r13 = this;
                }
                if (i26 == length3) {
                    break;
                } else {
                    i26++;
                }
            }
        } else {
            r13 = this;
        }
        r13.f۱۱۰۳۸I = new N0(r13.f۱۱۰۴۳d.getSemanticsOwner().a(), m());
    }

    @Override // p۰۰۵b1.AbstractC۰۵۲۴b
    public final s a(View view) {
        return this.f۱۱۰۵۲m;
    }

    public final void c(int i3, h hVar, String str, Bundle bundle) {
        n nVar;
        RectF rectF;
        int i4;
        O0 o3 = (O0) m().f(i3);
        if (o3 == null || (nVar = o3.f۱۱۱۴۰a) == null) {
            return;
        }
        String strQ = q(nVar);
        boolean zA = j.a(str, this.f۱۱۰۳۴E);
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f۷۹۰۶a;
        if (zA) {
            o oVar = this.C;
            int iC = oVar.c(i3);
            i4 = iC >= 0 ? oVar.f۸۶۰۰c[iC] : -1;
            if (i4 == -1) {
                return;
            }
        } else {
            if (!j.a(str, this.f۱۱۰۳۵F)) {
                p۰۸۸z0.t tVar = p۰۸۸z0.i.f۱۲۳۶۳a;
                p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
                if (!jVar.f۱۲۳۸۹h.containsKey(tVar) || bundle == null || !j.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
                    p۰۸۸z0.t tVar2 = p۰۸۸z0.q.f۱۲۴۴۱t;
                    LinkedHashMap linkedHashMap = jVar.f۱۲۳۸۹h;
                    if (!linkedHashMap.containsKey(tVar2) || bundle == null || !j.a(str, "androidx.compose.ui.semantics.testTag")) {
                        if (j.a(str, "androidx.compose.ui.semantics.id")) {
                            accessibilityNodeInfo.getExtras().putInt(str, nVar.f۱۲۴۰۰g);
                            return;
                        }
                        return;
                    } else {
                        Object obj = linkedHashMap.get(tVar2);
                        String str2 = (String) (obj != null ? obj : null);
                        if (str2 != null) {
                            accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                            return;
                        }
                        return;
                    }
                }
                int i5 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                int i6 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                if (i6 > 0 && i5 >= 0) {
                    if (i5 < (strQ != null ? strQ.length() : Integer.MAX_VALUE)) {
                        G gR = M.r(jVar);
                        if (gR == null) {
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        int i7 = 0;
                        while (i7 < i6) {
                            int i8 = i5 + i7;
                            if (i8 >= gR.f۴۲۶a.f۴۱۶a.f۴۶۳a.length()) {
                                arrayList.add(null);
                                accessibilityNodeInfo = accessibilityNodeInfo;
                            } else {
                                Z.d dVarB = gR.b(i8);
                                b0 b0VarC = nVar.c();
                                long jZ = 0;
                                if (b0VarC != null) {
                                    if (!b0VarC.Q0().f۶۴۸۲t) {
                                        b0VarC = null;
                                    }
                                    if (b0VarC != null) {
                                        jZ = b0VarC.z(0L);
                                    }
                                }
                                Z.d dVarI = dVarB.i(jZ);
                                Z.d dVarE = nVar.e();
                                Z.d dVarE2 = dVarI.g(dVarE) ? dVarI.e(dVarE) : null;
                                if (dVarE2 != null) {
                                    long jG = X.d.g(dVarE2.f۶۷۹۶a, dVarE2.f۶۷۹۷b);
                                    C۰۸۴۵t r14 = this.f۱۱۰۴۳d;
                                    long jS = r14.s(jG);
                                    long jS2 = r14.s(X.d.g(dVarE2.f۶۷۹۸c, dVarE2.f۶۷۹۹d));
                                    rectF = new RectF(Z.c.d(jS), Z.c.e(jS), Z.c.d(jS2), Z.c.e(jS2));
                                } else {
                                    rectF = null;
                                }
                                arrayList.add(rectF);
                            }
                            i7++;
                            accessibilityNodeInfo = accessibilityNodeInfo;
                        }
                        accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                        return;
                    }
                }
                Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
                return;
            }
            o oVar2 = this.f۱۱۰۳۳D;
            int iC2 = oVar2.c(i3);
            i4 = iC2 >= 0 ? oVar2.f۸۶۰۰c[iC2] : -1;
            if (i4 == -1) {
                return;
            }
        }
        accessibilityNodeInfo.getExtras().putInt(str, i4);
    }

    public final Rect d(O0 o3) {
        Rect rect = o3.f۱۱۱۴۱b;
        long jG = X.d.g(rect.left, rect.top);
        C۰۸۴۵t r3 = this.f۱۱۰۴۳d;
        long jS = r3.s(jG);
        long jS2 = r3.s(X.d.g(rect.right, rect.bottom));
        return new Rect((int) Math.floor(Z.c.d(jS)), (int) Math.floor(Z.c.e(jS)), (int) Math.ceil(Z.c.d(jS2)), (int) Math.ceil(Z.c.e(jS2)));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #3 {all -> 0x0048, blocks: (B:56:0x00e5, B:27:0x005e, B:31:0x0071, B:33:0x0079, B:57:0x00ea, B:58:0x00ed, B:20:0x0044, B:13:0x002c, B:34:0x0081, B:37:0x0089, B:39:0x008e, B:41:0x009c, B:43:0x00a7, B:45:0x00ae, B:46:0x00b1, B:48:0x00b3, B:49:0x00b6, B:50:0x00b7, B:52:0x00be, B:53:0x00c7, B:40:0x0099, B:42:0x00a4), top: B:71:0x0020, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0089 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002c, B:34:0x0081, B:37:0x0089, B:39:0x008e, B:41:0x009c, B:43:0x00a7, B:45:0x00ae, B:46:0x00b1, B:48:0x00b3, B:49:0x00b6, B:50:0x00b7, B:52:0x00be, B:53:0x00c7, B:40:0x0099, B:42:0x00a4), top: B:68:0x002c, outer: #3, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008e A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002c, B:34:0x0081, B:37:0x0089, B:39:0x008e, B:41:0x009c, B:43:0x00a7, B:45:0x00ae, B:46:0x00b1, B:48:0x00b3, B:49:0x00b6, B:50:0x00b7, B:52:0x00be, B:53:0x00c7, B:40:0x0099, B:42:0x00a4), top: B:68:0x002c, outer: #3, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00be A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002c, B:34:0x0081, B:37:0x0089, B:39:0x008e, B:41:0x009c, B:43:0x00a7, B:45:0x00ae, B:46:0x00b1, B:48:0x00b3, B:49:0x00b6, B:50:0x00b7, B:52:0x00be, B:53:0x00c7, B:40:0x0099, B:42:0x00a4), top: B:68:0x002c, outer: #3, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00e2 -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.attributes.nodes.LoopInfo.getExitNodes(LoopInfo.java:47)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        */
    public final java.lang.Object e(c2.d r13) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۶۵t0.E.e(c2.d):java.lang.Object");
    }

    public final boolean f(boolean z3, int i3, long j3) {
        p۰۸۸z0.t tVar;
        long[] jArr;
        Object[] objArr;
        int i4;
        p۰۸۸z0.h hVar;
        int i5 = 0;
        if (!j.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        q qVarM = m();
        if (!Z.c.b(j3, 9205357640488583168L) && Z.c.f(j3)) {
            if (z3) {
                tVar = p۰۸۸z0.q.f۱۲۴۳۷p;
            } else {
                if (z3) {
                    throw new B1.c();
                }
                tVar = p۰۸۸z0.q.f۱۲۴۳۶o;
            }
            Object[] objArr2 = qVarM.f۸۶۰۸c;
            long[] jArr2 = qVarM.f۸۶۰۶a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i6 = 0;
                boolean z4 = false;
                while (true) {
                    long j4 = jArr2[i6];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8;
                        int i8 = 8 - ((~(i6 - length)) >>> 31);
                        int i9 = i5;
                        while (i9 < i8) {
                            if ((j4 & 255) < 128) {
                                O0 o3 = (O0) objArr2[(i6 << 3) + i9];
                                Rect rect = o3.f۱۱۱۴۱b;
                                if ((Z.c.d(j3) >= ((float) rect.left) && Z.c.d(j3) < ((float) rect.right) && Z.c.e(j3) >= ((float) rect.top) && Z.c.e(j3) < ((float) rect.bottom)) && (hVar = (p۰۸۸z0.h) p۰۶۸u.k.e(o3.f۱۱۱۴۰a.f۱۲۳۹۷d, tVar)) != null) {
                                    boolean z5 = hVar.f۱۲۳۶۱c;
                                    int i10 = z5 ? -i3 : i3;
                                    if (i3 == 0 && z5) {
                                        i10 = -1;
                                    }
                                    p۰۴۱l2.a aVar = hVar.f۱۲۳۵۹a;
                                    if (i10 >= 0 ? ((Number) aVar.invoke()).floatValue() < ((Number) hVar.f۱۲۳۶۰b.invoke()).floatValue() : ((Number) aVar.invoke()).floatValue() > 0.0f) {
                                        z4 = true;
                                    }
                                }
                                i4 = 8;
                            } else {
                                i4 = i7;
                            }
                            j4 >>= i4;
                            i9++;
                            i7 = i4;
                            jArr2 = jArr2;
                            objArr2 = objArr2;
                        }
                        jArr = jArr2;
                        objArr = objArr2;
                        if (i8 != i7) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        objArr = objArr2;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    jArr2 = jArr;
                    objArr2 = objArr;
                    i5 = 0;
                }
                return z4;
            }
        }
        return false;
    }

    public final void g() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (r()) {
                z(this.f۱۱۰۴۳d.getSemanticsOwner().a(), this.f۱۱۰۳۸I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                F(m());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    M();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent h(int i3, int i4) {
        O0 o3;
        C۰۸۴۵t r3 = this.f۱۱۰۴۳d;
        Trace.beginSection("obtainAccessibilityEvent");
        try {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i4);
            Trace.endSection();
            accessibilityEventObtain.setEnabled(true);
            accessibilityEventObtain.setClassName("android.view.View");
            Trace.beginSection("event.packageName");
            try {
                accessibilityEventObtain.setPackageName(r3.getContext().getPackageName());
                Trace.endSection();
                Trace.beginSection("event.setSource");
                try {
                    accessibilityEventObtain.setSource(r3, i3);
                    Trace.endSection();
                    if (r() && (o3 = (O0) m().f(i3)) != null) {
                        accessibilityEventObtain.setPassword(o3.f۱۱۱۴۰a.f۱۲۳۹۷d.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.C));
                    }
                    return accessibilityEventObtain;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final AccessibilityEvent i(int i3, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventH = h(i3, 8192);
        if (num != null) {
            accessibilityEventH.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventH.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventH.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventH.getText().add(charSequence);
        }
        return accessibilityEventH;
    }

    public final void j(n nVar, ArrayList arrayList, q qVar) {
        boolean zM = M.m(nVar);
        Object obj = nVar.f۱۲۳۹۷d.f۱۲۳۸۹h.get(p۰۸۸z0.q.f۱۲۴۳۳l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i3 = nVar.f۱۲۴۰۰g;
        if ((zBooleanValue || s(nVar)) && m().c(i3)) {
            arrayList.add(nVar);
        }
        if (zBooleanValue) {
            qVar.i(i3, K(zM, Z1.n.A0(n.h(nVar, false, 7))));
            return;
        }
        List listH = n.h(nVar, false, 7);
        int size = listH.size();
        for (int i4 = 0; i4 < size; i4++) {
            j((n) listH.get(i4), arrayList, qVar);
        }
    }

    public final int k(n nVar) {
        p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
        if (!jVar.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۲۲a)) {
            p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۴۶y;
            p۰۸۸z0.j jVar2 = nVar.f۱۲۳۹۷d;
            if (jVar2.f۱۲۳۸۹h.containsKey(tVar)) {
                return (int) (4294967295L & ((B0.I) jVar2.b(tVar)).f۴۳۸a);
            }
        }
        return this.f۱۱۰۶۰u;
    }

    public final int l(n nVar) {
        p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
        if (!jVar.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۲۲a)) {
            p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۴۶y;
            p۰۸۸z0.j jVar2 = nVar.f۱۲۳۹۷d;
            if (jVar2.f۱۲۳۸۹h.containsKey(tVar)) {
                return (int) (((B0.I) jVar2.b(tVar)).f۴۳۸a >> 32);
            }
        }
        return this.f۱۱۰۶۰u;
    }

    public final q m() {
        if (this.f۱۱۰۶۴y) {
            this.f۱۱۰۶۴y = false;
            Trace.beginSection("generateCurrentSemanticsNodes");
            try {
                q qVarP = M.p(this.f۱۱۰۴۳d.getSemanticsOwner());
                Trace.endSection();
                this.f۱۱۰۳۱A = qVarP;
                if (r()) {
                    Trace.beginSection("setTraversalValues");
                    try {
                        J();
                    } finally {
                        Trace.endSection();
                    }
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        return this.f۱۱۰۳۱A;
    }

    public final String o(n nVar) {
        Resources resources;
        int i3;
        Object objE = p۰۶۸u.k.e(nVar.f۱۲۳۹۷d, p۰۸۸z0.q.f۱۲۴۲۳b);
        p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۱۷B;
        p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
        a aVar = (a) p۰۶۸u.k.e(jVar, tVar);
        p۰۸۸z0.t tVar2 = p۰۸۸z0.q.f۱۲۴۴۰s;
        LinkedHashMap linkedHashMap = jVar.f۱۲۳۸۹h;
        Object obj = linkedHashMap.get(tVar2);
        Object string = null;
        if (obj == null) {
            obj = null;
        }
        g gVar = (g) obj;
        int iS = 0;
        C۰۸۴۵t r8 = this.f۱۱۰۴۳d;
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                if ((gVar == null ? false : g.a(gVar.f۱۲۳۵۸a, 2)) && objE == null) {
                    resources = r8.getContext().getResources();
                    i3 = R.string.state_on;
                    objE = resources.getString(i3);
                }
            } else if (iOrdinal == 1) {
                if ((gVar == null ? false : g.a(gVar.f۱۲۳۵۸a, 2)) && objE == null) {
                    resources = r8.getContext().getResources();
                    i3 = R.string.state_off;
                    objE = resources.getString(i3);
                }
            } else if (iOrdinal == 2 && objE == null) {
                resources = r8.getContext().getResources();
                i3 = R.string.indeterminate;
                objE = resources.getString(i3);
            }
        }
        Object obj2 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۱۶A);
        if (obj2 == null) {
            obj2 = null;
        }
        Boolean bool = (Boolean) obj2;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(gVar == null ? false : g.a(gVar.f۱۲۳۵۸a, 4)) && objE == null) {
                objE = r8.getContext().getResources().getString(zBooleanValue ? R.string.selected : R.string.not_selected);
            }
        }
        Object obj3 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۲۴c);
        if (obj3 == null) {
            obj3 = null;
        }
        p۰۸۸z0.f fVar = (p۰۸۸z0.f) obj3;
        if (fVar != null) {
            if (fVar != p۰۸۸z0.f.f۱۲۳۵۵c) {
                if (objE == null) {
                    p۰۶۰r2.a aVar2 = fVar.f۱۲۳۵۶a;
                    float f3 = aVar2.f۱۰۳۰۰b;
                    float f4 = aVar2.f۱۰۲۹۹a;
                    float f5 = ((f3 - f4) > 0.0f ? 1 : ((f3 - f4) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (0.0f - f4) / (aVar2.f۱۰۳۰۰b - f4);
                    if (f5 < 0.0f) {
                        f5 = 0.0f;
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    if (!(f5 == 0.0f)) {
                        iS = (f5 == 1.0f ? 1 : 0) != 0 ? 100 : X.k.s(Math.round(f5 * 100), 1, 99);
                    }
                    objE = r8.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iS));
                }
            } else if (objE == null) {
                objE = r8.getContext().getResources().getString(R.string.in_progress);
            }
        }
        p۰۸۸z0.t tVar3 = p۰۸۸z0.q.f۱۲۴۴۵x;
        if (linkedHashMap.containsKey(tVar3)) {
            p۰۸۸z0.j jVarI = new n(nVar.f۱۲۳۹۴a, true, nVar.f۱۲۳۹۶c, jVar).i();
            Collection collection = (Collection) p۰۶۸u.k.e(jVarI, p۰۸۸z0.q.f۱۲۴۲۲a);
            if (collection == null || collection.isEmpty()) {
                p۰۸۸z0.t tVar4 = p۰۸۸z0.q.f۱۲۴۴۲u;
                LinkedHashMap linkedHashMap2 = jVarI.f۱۲۳۸۹h;
                Object obj4 = linkedHashMap2.get(tVar4);
                if (obj4 == null) {
                    obj4 = null;
                }
                Collection collection2 = (Collection) obj4;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj5 = linkedHashMap2.get(tVar3);
                    if (obj5 == null) {
                        obj5 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj5;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = r8.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            objE = string;
        }
        return (String) objE;
    }

    public final boolean r() {
        return this.f۱۱۰۴۶g.isEnabled() && (this.f۱۱۰۵۰k.isEmpty() ^ true);
    }

    public final boolean s(n nVar) {
        List list = (List) p۰۶۸u.k.e(nVar.f۱۲۳۹۷d, p۰۸۸z0.q.f۱۲۴۲۲a);
        boolean z3 = ((list != null ? (String) Z1.n.f0(list) : null) == null && p(nVar) == null && o(nVar) == null && !n(nVar)) ? false : true;
        if (nVar.f۱۲۳۹۷d.f۱۲۳۹۰i) {
            return true;
        }
        return nVar.m() && z3;
    }

    public final void t(p۰۶۲s0.E e3) {
        if (this.f۱۱۰۶۲w.add(e3)) {
            this.f۱۱۰۶۳x.j(Y1.n.f۶۷۷۲a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:250:0x0503  */
    /* JADX WARN: Code duplicated, block: B:276:0x0555  */
    /* JADX WARN: Code duplicated, block: B:289:0x0580  */
    /* JADX WARN: Code duplicated, block: B:345:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:346:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:349:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:356:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:361:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:363:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:365:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:367:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:454:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:566:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:614:0x06e4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v91, types: [Z1.w] */
    /* JADX WARN: Type inference failed for: r2v92, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v93, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r30v0, types: [t0.E] */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v72, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v79, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v80, types: [java.util.ArrayList] */
    public final void v(int i3, h hVar, n nVar) {
        c1.c cVar;
        C۰۸۴۵t r25;
        p۰۸۸z0.j jVar;
        g gVar;
        SpannableString spannableString;
        g gVar2;
        boolean z3;
        h hVar2;
        int i4;
        C۰۸۴۵t r3;
        p۰۸۸z0.b bVar;
        int i5;
        p۰۶۲s0.E eS;
        p۰۸۸z0.j jVarO;
        boolean zA;
        Object obj;
        p۰۸۸z0.j jVarO2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean zBooleanValue;
        ?? arrayList;
        ?? arrayList2;
        C۰۱۷۲l r9;
        Object obj2;
        int i6;
        Resources resources;
        int i7;
        hVar.g("android.view.View");
        if (nVar.f۱۲۳۹۷d.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۴۵x)) {
            hVar.g("android.widget.EditText");
        }
        p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۴۲u;
        p۰۸۸z0.j jVar2 = nVar.f۱۲۳۹۷d;
        if (jVar2.f۱۲۳۸۹h.containsKey(tVar)) {
            hVar.g("android.widget.TextView");
        }
        p۰۸۸z0.t tVar2 = p۰۸۸z0.q.f۱۲۴۴۰s;
        LinkedHashMap linkedHashMap = jVar2.f۱۲۳۸۹h;
        Object obj3 = linkedHashMap.get(tVar2);
        if (obj3 == null) {
            obj3 = null;
        }
        g gVar3 = (g) obj3;
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f۷۹۰۶a;
        C۰۸۴۵t r5 = this.f۱۱۰۴۳d;
        if (gVar3 != null && (nVar.f۱۲۳۹۸e || n.h(nVar, true, 4).isEmpty())) {
            int i8 = gVar3.f۱۲۳۵۸a;
            if (g.a(i8, 4)) {
                resources = r5.getContext().getResources();
                i7 = R.string.tab;
            } else if (g.a(i8, 2)) {
                resources = r5.getContext().getResources();
                i7 = R.string.switch_role;
            } else {
                String strB = M.B(i8);
                if (!g.a(i8, 5) || nVar.m() || jVar2.f۱۲۳۹۰i) {
                    hVar.g(strB);
                }
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(i7));
        }
        if (linkedHashMap.containsKey(p۰۸۸z0.i.f۱۲۳۷۱i)) {
            hVar.g("android.widget.EditText");
        }
        if (linkedHashMap.containsKey(tVar)) {
            hVar.g("android.widget.TextView");
        }
        accessibilityNodeInfo.setPackageName(r5.getContext().getPackageName());
        accessibilityNodeInfo.setImportantForAccessibility(M.u(nVar));
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        for (int i9 = 0; i9 < size; i9++) {
            n nVar2 = (n) listH.get(i9);
            if (m().b(nVar2.f۱۲۴۰۰g)) {
                H.h(r5.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(nVar2.f۱۲۳۹۶c));
                int i10 = nVar2.f۱۲۴۰۰g;
                if (i10 != -1) {
                    accessibilityNodeInfo.addChild(r5, i10);
                }
            }
        }
        if (i3 == this.f۱۱۰۵۳n) {
            accessibilityNodeInfo.setAccessibilityFocused(true);
            cVar = c1.c.f۷۸۹۵d;
        } else {
            accessibilityNodeInfo.setAccessibilityFocused(false);
            cVar = c1.c.f۷۸۹۴c;
        }
        hVar.a(cVar);
        C۰۰۳۴f r4 = p(nVar);
        if (r4 != null) {
            r5.getFontFamilyResolver();
            N0.b density = r5.getDensity();
            String str = r4.f۴۶۳a;
            SpannableString spannableString2 = new SpannableString(str);
            List list = r4.f۴۶۴b;
            if (list != null) {
                int size2 = list.size();
                int i11 = 0;
                while (i11 < size2) {
                    int i12 = size2;
                    C۰۰۳۲d r10 = (C۰۰۳۲d) list.get(i11);
                    List list2 = list;
                    C c3 = (C) r10.f۴۵۹a;
                    long jB = c3.f۳۹۴a.b();
                    C۰۸۴۵t r26 = r5;
                    M0.m cVar2 = c3.f۳۹۴a;
                    p۰۸۸z0.j jVar3 = jVar2;
                    g gVar4 = gVar3;
                    if (!p۰۰۱a0.u.c(jB, cVar2.b())) {
                        cVar2 = jB != 16 ? new M0.c(jB) : l.f۴۴۹۸a;
                    }
                    long jB2 = cVar2.b();
                    int i13 = r10.f۴۶۰b;
                    int i14 = r10.f۴۶۱c;
                    p۰۵۳o2.a.s0(spannableString2, jB2, i13, i14);
                    p۰۵۳o2.a.t0(spannableString2, c3.f۳۹۵b, density, i13, i14);
                    z zVar = c3.f۳۹۶c;
                    v vVar = c3.f۳۹۷d;
                    if (zVar == null && vVar == null) {
                        i6 = 33;
                    } else {
                        if (zVar == null) {
                            zVar = z.f۲۴۶۶l;
                        }
                        StyleSpan styleSpan = new StyleSpan(p۰۵۳o2.a.X(vVar != null ? vVar.f۲۴۶۰a : 0, zVar));
                        i6 = 33;
                        spannableString2.setSpan(styleSpan, i13, i14, 33);
                    }
                    M0.j jVar4 = c3.f۴۰۶m;
                    if (jVar4 != null) {
                        int i15 = jVar4.f۴۴۹۶a;
                        if ((i15 | 1) == i15) {
                            spannableString2.setSpan(new UnderlineSpan(), i13, i14, i6);
                        }
                        if ((i15 | 2) == i15) {
                            spannableString2.setSpan(new StrikethroughSpan(), i13, i14, i6);
                        }
                    }
                    M0.n nVar3 = c3.f۴۰۳j;
                    if (nVar3 != null) {
                        spannableString2.setSpan(new ScaleXSpan(nVar3.f۴۵۰۰a), i13, i14, i6);
                    }
                    I0.b bVar2 = c3.f۴۰۴k;
                    if (bVar2 != null) {
                        spannableString2.setSpan(K0.a.f۴۲۶۴a.a(bVar2), i13, i14, i6);
                    }
                    long j3 = c3.f۴۰۵l;
                    if (j3 != 16) {
                        spannableString2.setSpan(new BackgroundColorSpan(K.C(j3)), i13, i14, i6);
                    }
                    i11++;
                    size2 = i12;
                    list = list2;
                    r5 = r26;
                    jVar2 = jVar3;
                    gVar3 = gVar4;
                }
            }
            r25 = r5;
            jVar = jVar2;
            gVar = gVar3;
            int length = str.length();
            ?? arrayList3 = w.f۶۸۷۷h;
            List list3 = r4.f۴۶۶d;
            if (list3 != null) {
                arrayList = new ArrayList(list3.size());
                int size3 = list3.size();
                for (int i16 = 0; i16 < size3; i16++) {
                    Object obj4 = list3.get(i16);
                    C۰۰۳۲d r11 = (C۰۰۳۲d) obj4;
                    if ((r11.f۴۵۹a instanceof L) && AbstractC۰۰۳۵g.c(0, length, r11.f۴۶۰b, r11.f۴۶۱c)) {
                        arrayList.add(obj4);
                    }
                }
            } else {
                arrayList = arrayList3;
            }
            int size4 = arrayList.size();
            for (int i17 = 0; i17 < size4; i17++) {
                C۰۰۳۲d r12 = (C۰۰۳۲d) arrayList.get(i17);
                L l3 = (L) r12.f۴۵۹a;
                if (!(l3 instanceof L)) {
                    throw new B1.c();
                }
                spannableString2.setSpan(new TtsSpan.VerbatimBuilder(l3.f۴۴۴a).build(), r12.f۴۶۰b, r12.f۴۶۱c, 33);
            }
            int length2 = str.length();
            if (list3 != null) {
                arrayList2 = new ArrayList(list3.size());
                int size5 = list3.size();
                for (int i18 = 0; i18 < size5; i18++) {
                    Object obj5 = list3.get(i18);
                    C۰۰۳۲d r13 = (C۰۰۳۲d) obj5;
                    if ((r13.f۴۵۹a instanceof B0.K) && AbstractC۰۰۳۵g.c(0, length2, r13.f۴۶۰b, r13.f۴۶۱c)) {
                        arrayList2.add(obj5);
                    }
                }
            } else {
                arrayList2 = arrayList3;
            }
            int size6 = arrayList2.size();
            int i19 = 0;
            while (true) {
                r9 = this.f۱۱۰۳۶G;
                if (i19 >= size6) {
                    break;
                }
                C۰۰۳۲d r14 = (C۰۰۳۲d) arrayList2.get(i19);
                B0.K k2 = (B0.K) r14.f۴۵۹a;
                WeakHashMap weakHashMap = (WeakHashMap) r9.f۲۴۴۱b;
                Object uRLSpan = weakHashMap.get(k2);
                if (uRLSpan == null) {
                    uRLSpan = new URLSpan(k2.f۴۴۳a);
                    weakHashMap.put(k2, uRLSpan);
                }
                spannableString2.setSpan((URLSpan) uRLSpan, r14.f۴۶۰b, r14.f۴۶۱c, 33);
                i19++;
            }
            int length3 = str.length();
            if (list3 != null) {
                arrayList3 = new ArrayList(list3.size());
                int size7 = list3.size();
                for (int i20 = 0; i20 < size7; i20++) {
                    Object obj6 = list3.get(i20);
                    C۰۰۳۲d r15 = (C۰۰۳۲d) obj6;
                    if ((r15.f۴۵۹a instanceof AbstractC۰۰۴۰l) && AbstractC۰۰۳۵g.c(0, length3, r15.f۴۶۰b, r15.f۴۶۱c)) {
                        arrayList3.add(obj6);
                    }
                }
            }
            int size8 = arrayList3.size();
            for (int i21 = 0; i21 < size8; i21++) {
                C۰۰۳۲d r6 = (C۰۰۳۲d) arrayList3.get(i21);
                Object obj7 = r6.f۴۵۹a;
                AbstractC۰۰۴۰l r8 = (AbstractC۰۰۴۰l) obj7;
                boolean z7 = r8 instanceof C۰۰۳۹k;
                int i22 = r6.f۴۶۱c;
                int i23 = r6.f۴۶۰b;
                if (z7) {
                    r8.getClass();
                    j.d(obj7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                    C۰۰۳۹k r7 = (C۰۰۳۹k) obj7;
                    C۰۰۳۲d r16 = new C۰۰۳۲d(i23, i22, r7);
                    WeakHashMap weakHashMap2 = (WeakHashMap) r9.f۲۴۴۲c;
                    Object uRLSpan2 = weakHashMap2.get(r16);
                    if (uRLSpan2 == null) {
                        uRLSpan2 = new URLSpan(r7.f۴۷۹a);
                        weakHashMap2.put(r16, uRLSpan2);
                    }
                    obj2 = (URLSpan) uRLSpan2;
                } else {
                    WeakHashMap weakHashMap3 = (WeakHashMap) r9.f۲۴۴۳d;
                    Object fVar = weakHashMap3.get(r6);
                    if (fVar == null) {
                        fVar = new J0.f(r8);
                        weakHashMap3.put(r6, fVar);
                    }
                    obj2 = (ClickableSpan) fVar;
                }
                spannableString2.setSpan(obj2, i23, i22, 33);
            }
            spannableString = (SpannableString) L(spannableString2);
        } else {
            r25 = r5;
            jVar = jVar2;
            gVar = gVar3;
            spannableString = null;
        }
        accessibilityNodeInfo.setText(spannableString);
        p۰۸۸z0.t tVar3 = p۰۸۸z0.q.f۱۲۴۱۸D;
        if (linkedHashMap.containsKey(tVar3)) {
            accessibilityNodeInfo.setContentInvalid(true);
            Object obj8 = linkedHashMap.get(tVar3);
            if (obj8 == null) {
                obj8 = null;
            }
            accessibilityNodeInfo.setError((CharSequence) obj8);
        }
        String strO = o(nVar);
        if (Build.VERSION.SDK_INT >= 30) {
            c1.d.c(accessibilityNodeInfo, strO);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strO);
        }
        accessibilityNodeInfo.setCheckable(n(nVar));
        Object obj9 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۱۷B);
        if (obj9 == null) {
            obj9 = null;
        }
        a aVar = (a) obj9;
        if (aVar != null) {
            if (aVar == a.f۸۸h) {
                accessibilityNodeInfo.setChecked(true);
            } else if (aVar == a.f۸۹i) {
                accessibilityNodeInfo.setChecked(false);
            }
        }
        Object obj10 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۱۶A);
        if (obj10 == null) {
            obj10 = null;
        }
        Boolean bool = (Boolean) obj10;
        if (bool != null) {
            boolean zBooleanValue2 = bool.booleanValue();
            gVar2 = gVar;
            if (gVar == null ? false : g.a(gVar2.f۱۲۳۵۸a, 4)) {
                accessibilityNodeInfo.setSelected(zBooleanValue2);
            } else {
                accessibilityNodeInfo.setChecked(zBooleanValue2);
            }
        } else {
            gVar2 = gVar;
        }
        p۰۸۸z0.j jVar5 = jVar;
        if (!jVar5.f۱۲۳۹۰i || n.h(nVar, true, 4).isEmpty()) {
            Object obj11 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۲۲a);
            if (obj11 == null) {
                obj11 = null;
            }
            List list4 = (List) obj11;
            accessibilityNodeInfo.setContentDescription(list4 != null ? (String) Z1.n.f0(list4) : null);
        }
        Object obj12 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۴۱t);
        if (obj12 == null) {
            obj12 = null;
        }
        String str2 = (String) obj12;
        if (str2 != null) {
            n nVarJ = nVar;
            while (true) {
                if (nVarJ == null) {
                    zBooleanValue = false;
                    break;
                }
                p۰۸۸z0.t tVar4 = p۰۸۸z0.r.f۱۲۴۴۸a;
                p۰۸۸z0.j jVar6 = nVarJ.f۱۲۳۹۷d;
                if (jVar6.f۱۲۳۸۹h.containsKey(tVar4)) {
                    zBooleanValue = ((Boolean) jVar6.b(tVar4)).booleanValue();
                    break;
                }
                nVarJ = nVarJ.j();
            }
            if (zBooleanValue) {
                accessibilityNodeInfo.setViewIdResourceName(str2);
            }
        }
        p۰۸۸z0.t tVar5 = p۰۸۸z0.q.f۱۲۴۲۲a;
        Object obj13 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۲۹h);
        if (obj13 == null) {
            obj13 = null;
        }
        if (((Y1.n) obj13) != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                accessibilityNodeInfo.setHeading(true);
            } else {
                Bundle extras = accessibilityNodeInfo.getExtras();
                if (extras != null) {
                    extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
                }
            }
        }
        accessibilityNodeInfo.setPassword(linkedHashMap.containsKey(p۰۸۸z0.q.C));
        accessibilityNodeInfo.setEditable(linkedHashMap.containsKey(p۰۸۸z0.q.f۱۲۴۲۰F));
        Object obj14 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۲۱G);
        if (obj14 == null) {
            obj14 = null;
        }
        Integer num = (Integer) obj14;
        accessibilityNodeInfo.setMaxTextLength(num != null ? num.intValue() : -1);
        accessibilityNodeInfo.setEnabled(M.l(nVar));
        p۰۸۸z0.t tVar6 = p۰۸۸z0.q.f۱۲۴۳۲k;
        accessibilityNodeInfo.setFocusable(linkedHashMap.containsKey(tVar6));
        if (accessibilityNodeInfo.isFocusable()) {
            accessibilityNodeInfo.setFocused(((Boolean) jVar5.b(tVar6)).booleanValue());
            accessibilityNodeInfo.addAction(accessibilityNodeInfo.isFocused() ? 2 : 1);
        }
        b0 b0VarC = nVar.c();
        if (b0VarC != null ? b0VarC.X0() : false) {
            z3 = false;
        } else if (jVar5.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۳۴m)) {
            z3 = false;
        } else {
            z3 = true;
        }
        accessibilityNodeInfo.setVisibleToUser(z3);
        Object obj15 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۳۱j);
        if (obj15 == null) {
            obj15 = null;
        }
        if (((e) obj15) != null) {
            accessibilityNodeInfo.setLiveRegion(1);
        }
        accessibilityNodeInfo.setClickable(false);
        Object obj16 = linkedHashMap.get(p۰۸۸z0.i.f۱۲۳۶۴b);
        if (obj16 == null) {
            obj16 = null;
        }
        p۰۸۸z0.a aVar2 = (p۰۸۸z0.a) obj16;
        if (aVar2 == null) {
            hVar2 = hVar;
        } else {
            Object obj17 = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۱۶A);
            if (obj17 == null) {
                obj17 = null;
            }
            boolean zA2 = j.a(obj17, Boolean.TRUE);
            if (gVar2 == null ? false : g.a(gVar2.f۱۲۳۵۸a, 4)) {
                z6 = true;
            } else if (gVar2 == null ? false : g.a(gVar2.f۱۲۳۵۸a, 3)) {
                z6 = true;
            } else {
                z6 = false;
            }
            accessibilityNodeInfo.setClickable(!z6 || (z6 && !zA2));
            if (M.l(nVar) && accessibilityNodeInfo.isClickable()) {
                c1.c cVar3 = new c1.c(null, 16, aVar2.f۱۲۳۴۷a, null);
                hVar2 = hVar;
                hVar2.a(cVar3);
            } else {
                hVar2 = hVar;
            }
        }
        accessibilityNodeInfo.setLongClickable(false);
        p۰۸۸z0.a aVar3 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۶۵c);
        if (aVar3 != null) {
            accessibilityNodeInfo.setLongClickable(true);
            if (M.l(nVar)) {
                hVar2.a(new c1.c(null, 32, aVar3.f۱۲۳۴۷a, null));
            }
        }
        p۰۸۸z0.a aVar4 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۷۷o);
        if (aVar4 != null) {
            hVar2.a(new c1.c(null, 16384, aVar4.f۱۲۳۴۷a, null));
        }
        if (M.l(nVar)) {
            p۰۸۸z0.a aVar5 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۷۱i);
            if (aVar5 != null) {
                hVar2.a(new c1.c(null, 2097152, aVar5.f۱۲۳۴۷a, null));
            }
            p۰۸۸z0.a aVar6 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۷۶n);
            if (aVar6 != null) {
                hVar2.a(new c1.c(null, android.R.id.accessibilityActionImeEnter, aVar6.f۱۲۳۴۷a, null));
            }
            p۰۸۸z0.a aVar7 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۷۸p);
            if (aVar7 != null) {
                hVar2.a(new c1.c(null, 65536, aVar7.f۱۲۳۴۷a, null));
            }
            p۰۸۸z0.a aVar8 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۷۹q);
            if (aVar8 != null && accessibilityNodeInfo.isFocused()) {
                ClipDescription primaryClipDescription = r25.getClipboardManager().f۱۱۲۳۶a.getPrimaryClipDescription();
                if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                    hVar2.a(new c1.c(null, 32768, aVar8.f۱۲۳۴۷a, null));
                }
            }
        }
        String strQ = q(nVar);
        if (!(strQ == null || strQ.length() == 0)) {
            hVar2.i(l(nVar), k(nVar));
            p۰۸۸z0.a aVar9 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۷۰h);
            hVar2.a(new c1.c(null, 131072, aVar9 != null ? aVar9.f۱۲۳۴۷a : null, null));
            accessibilityNodeInfo.addAction(256);
            accessibilityNodeInfo.addAction(512);
            accessibilityNodeInfo.setMovementGranularities(11);
            List list5 = (List) p۰۶۸u.k.e(jVar5, p۰۸۸z0.q.f۱۲۴۲۲a);
            if (list5 == null || list5.isEmpty()) {
                if (jVar5.f۱۲۳۸۹h.containsKey(p۰۸۸z0.i.f۱۲۳۶۳a)) {
                    if (!nVar.f۱۲۳۹۷d.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۴۵x)) {
                        eS = nVar.f۱۲۳۹۶c;
                        do {
                            eS = eS.s();
                            if (eS != null) {
                                eS = null;
                                break;
                            }
                            jVarO2 = eS.o();
                            if (jVarO2 != null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        } while (!z4);
                        if (eS != null) {
                            jVarO = eS.o();
                            if (jVarO != null) {
                                obj = jVarO.f۱۲۳۸۹h.get(p۰۸۸z0.q.f۱۲۴۳۲k);
                                if (obj == null) {
                                    obj = null;
                                }
                                zA = j.a(obj, Boolean.TRUE);
                            } else {
                                zA = false;
                            }
                            if (zA) {
                            }
                        }
                    } else if (j.a(p۰۶۸u.k.e(nVar.f۱۲۳۹۷d, p۰۸۸z0.q.f۱۲۴۳۲k), Boolean.TRUE)) {
                        eS = nVar.f۱۲۳۹۶c;
                        do {
                            eS = eS.s();
                            if (eS != null) {
                                eS = null;
                                break;
                            }
                            jVarO2 = eS.o();
                            if (jVarO2 != null || !jVarO2.f۱۲۳۹۰i) {
                                z4 = false;
                            } else if (jVarO2.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۴۵x)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } while (!z4);
                        if (eS != null) {
                            jVarO = eS.o();
                            if (jVarO != null) {
                                obj = jVarO.f۱۲۳۸۹h.get(p۰۸۸z0.q.f۱۲۴۳۲k);
                                if (obj == null) {
                                    obj = null;
                                }
                                zA = j.a(obj, Boolean.TRUE);
                            } else {
                                zA = false;
                            }
                            z5 = zA ? false : true;
                        }
                    }
                    if (!z5) {
                        accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfo.getMovementGranularities() | 20);
                    }
                }
            }
        }
        int i24 = Build.VERSION.SDK_INT;
        if (i24 >= 26) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add("androidx.compose.ui.semantics.id");
            CharSequence charSequenceE = hVar.e();
            if (!(charSequenceE == null || charSequenceE.length() == 0)) {
                if (jVar5.f۱۲۳۸۹h.containsKey(p۰۸۸z0.i.f۱۲۳۶۳a)) {
                    arrayList4.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                }
            }
            if (jVar5.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۴۱t)) {
                arrayList4.add("androidx.compose.ui.semantics.testTag");
            }
            hVar2.f(arrayList4);
        }
        p۰۸۸z0.f fVar2 = (p۰۸۸z0.f) p۰۶۸u.k.e(jVar5, p۰۸۸z0.q.f۱۲۴۲۴c);
        if (fVar2 != null) {
            p۰۸۸z0.t tVar7 = p۰۸۸z0.i.f۱۲۳۶۹g;
            hVar2.g(jVar5.f۱۲۳۸۹h.containsKey(tVar7) ? "android.widget.SeekBar" : "android.widget.ProgressBar");
            p۰۸۸z0.f fVar3 = p۰۸۸z0.f.f۱۲۳۵۵c;
            p۰۶۰r2.a aVar10 = fVar2.f۱۲۳۵۶a;
            if (fVar2 != fVar3) {
                hVar2.h(new C۰۲۷۴h0(AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(aVar10.f۱۰۲۹۹a).floatValue(), Float.valueOf(aVar10.f۱۰۳۰۰b).floatValue(), 0.0f)));
            }
            if (jVar5.f۱۲۳۸۹h.containsKey(tVar7) && M.l(nVar)) {
                if (0.0f < X.k.o(Float.valueOf(aVar10.f۱۰۳۰۰b).floatValue(), Float.valueOf(aVar10.f۱۰۲۹۹a).floatValue())) {
                    hVar2.a(c1.c.f۷۸۹۶e);
                }
                if (0.0f > X.k.p(Float.valueOf(aVar10.f۱۰۲۹۹a).floatValue(), Float.valueOf(aVar10.f۱۰۳۰۰b).floatValue())) {
                    hVar2.a(c1.c.f۷۸۹۷f);
                }
            }
        }
        AbstractC۰۸۵۳x.a(hVar, nVar);
        p۰۸۸z0.b bVar3 = (p۰۸۸z0.b) p۰۶۸u.k.e(nVar.i(), p۰۸۸z0.q.f۱۲۴۲۷f);
        AccessibilityNodeInfo accessibilityNodeInfo2 = hVar2.f۷۹۰۶a;
        if (bVar3 != null) {
            accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(bVar3.f۱۲۳۴۹a, bVar3.f۱۲۳۵۰b, false, 0));
        } else {
            ArrayList arrayList5 = new ArrayList();
            if (p۰۶۸u.k.e(nVar.i(), p۰۸۸z0.q.f۱۲۴۲۶e) != null) {
                List listH2 = n.h(nVar, true, 4);
                int size9 = listH2.size();
                for (int i25 = 0; i25 < size9; i25++) {
                    n nVar4 = (n) listH2.get(i25);
                    if (nVar4.i().f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۱۶A)) {
                        arrayList5.add(nVar4);
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                boolean zB = p۰۶۹u0.a.b(arrayList5);
                accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zB ? 1 : arrayList5.size(), zB ? arrayList5.size() : 1, false, 0));
            }
        }
        H.h(p۰۶۸u.k.e(nVar.i(), p۰۸۸z0.q.f۱۲۴۲۸g));
        n nVarJ2 = nVar.j();
        if (nVarJ2 != null && p۰۶۸u.k.e(nVarJ2.i(), p۰۸۸z0.q.f۱۲۴۲۶e) != null && ((bVar = (p۰۸۸z0.b) p۰۶۸u.k.e(nVarJ2.i(), p۰۸۸z0.q.f۱۲۴۲۷f)) == null || (bVar.f۱۲۳۴۹a >= 0 && bVar.f۱۲۳۵۰b >= 0))) {
            if (nVar.i().f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۱۶A)) {
                ArrayList arrayList6 = new ArrayList();
                List listH3 = n.h(nVarJ2, true, 4);
                int size10 = listH3.size();
                int i26 = 0;
                int i27 = 0;
                while (i26 < size10) {
                    n nVar5 = (n) listH3.get(i26);
                    if (nVar5.i().f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۱۶A)) {
                        arrayList6.add(nVar5);
                        if (nVar5.f۱۲۳۹۶c.t() < nVar.f۱۲۳۹۶c.t()) {
                            i5 = 1;
                            i27++;
                        } else {
                            i5 = 1;
                        }
                    } else {
                        i5 = 1;
                    }
                    i26 += i5;
                }
                if (!arrayList6.isEmpty()) {
                    boolean zB2 = p۰۶۹u0.a.b(arrayList6);
                    int i28 = zB2 ? 0 : i27;
                    int i29 = zB2 ? i27 : 0;
                    Object obj18 = nVar.i().f۱۲۳۸۹h.get(p۰۸۸z0.q.f۱۲۴۱۶A);
                    Object obj19 = obj18;
                    if (obj18 == null) {
                        obj19 = Boolean.FALSE;
                    }
                    hVar2.f۷۹۰۶a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i28, 1, i29, 1, false, ((Boolean) obj19).booleanValue()));
                }
            }
        }
        p۰۸۸z0.h hVar3 = (p۰۸۸z0.h) p۰۶۸u.k.e(jVar5, p۰۸۸z0.q.f۱۲۴۳۶o);
        p۰۸۸z0.a aVar11 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۶۶d);
        if (hVar3 != null && aVar11 != null) {
            if (!((p۰۶۸u.k.e(nVar.i(), p۰۸۸z0.q.f۱۲۴۲۷f) == null && p۰۶۸u.k.e(nVar.i(), p۰۸۸z0.q.f۱۲۴۲۶e) == null) ? false : true)) {
                hVar2.g("android.widget.HorizontalScrollView");
            }
            if (((Number) hVar3.f۱۲۳۶۰b.invoke()).floatValue() > 0.0f) {
                accessibilityNodeInfo.setScrollable(true);
            }
            if (M.l(nVar)) {
                if (x(hVar3)) {
                    hVar2.a(c1.c.f۷۸۹۶e);
                    hVar2.a(!M.m(nVar) ? c1.c.f۷۹۰۱j : c1.c.f۷۸۹۹h);
                }
                if (w(hVar3)) {
                    hVar2.a(c1.c.f۷۸۹۷f);
                    hVar2.a(!M.m(nVar) ? c1.c.f۷۸۹۹h : c1.c.f۷۹۰۱j);
                }
            }
        }
        p۰۸۸z0.h hVar4 = (p۰۸۸z0.h) p۰۶۸u.k.e(jVar5, p۰۸۸z0.q.f۱۲۴۳۷p);
        if (hVar4 != null && aVar11 != null) {
            if (!((p۰۶۸u.k.e(nVar.i(), p۰۸۸z0.q.f۱۲۴۲۷f) == null && p۰۶۸u.k.e(nVar.i(), p۰۸۸z0.q.f۱۲۴۲۶e) == null) ? false : true)) {
                hVar2.g("android.widget.ScrollView");
            }
            if (((Number) hVar4.f۱۲۳۶۰b.invoke()).floatValue() > 0.0f) {
                accessibilityNodeInfo.setScrollable(true);
            }
            if (M.l(nVar)) {
                if (x(hVar4)) {
                    hVar2.a(c1.c.f۷۸۹۶e);
                    hVar2.a(c1.c.f۷۹۰۰i);
                }
                if (w(hVar4)) {
                    hVar2.a(c1.c.f۷۸۹۷f);
                    hVar2.a(c1.c.f۷۸۹۸g);
                }
            }
        }
        if (i24 >= 29) {
            AbstractC۰۸۵۵y.a(hVar, nVar);
        }
        CharSequence charSequence = (CharSequence) p۰۶۸u.k.e(jVar5, p۰۸۸z0.q.f۱۲۴۲۵d);
        if (i24 >= 28) {
            accessibilityNodeInfo.setPaneTitle(charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
        if (M.l(nVar)) {
            p۰۸۸z0.a aVar12 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۸۰r);
            if (aVar12 != null) {
                hVar2.a(new c1.c(null, 262144, aVar12.f۱۲۳۴۷a, null));
            }
            p۰۸۸z0.a aVar13 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۸۱s);
            if (aVar13 != null) {
                hVar2.a(new c1.c(null, 524288, aVar13.f۱۲۳۴۷a, null));
            }
            p۰۸۸z0.a aVar14 = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar5, p۰۸۸z0.i.f۱۲۳۸۲t);
            if (aVar14 != null) {
                hVar2.a(new c1.c(null, 1048576, aVar14.f۱۲۳۴۷a, null));
            }
            p۰۸۸z0.t tVar8 = p۰۸۸z0.i.f۱۲۳۸۴v;
            if (jVar5.f۱۲۳۸۹h.containsKey(tVar8)) {
                List list6 = (List) jVar5.b(tVar8);
                int size11 = list6.size();
                p pVar = f۱۱۰۳۰N;
                if (size11 >= pVar.f۸۶۰۵b) {
                    throw new IllegalStateException("Can't have more than " + pVar.f۸۶۰۵b + " custom actions for one widget");
                }
                I i30 = new I(0);
                p۰۳۱j.v vVar2 = p۰۳۱j.C.f۸۵۵۰a;
                p۰۳۱j.v vVar3 = new p۰۳۱j.v();
                I i31 = this.f۱۱۰۵۹t;
                i4 = i3;
                if (i31.b(i4)) {
                    p۰۳۱j.v vVar4 = (p۰۳۱j.v) i31.c(i4);
                    p pVar2 = new p();
                    int[] iArr = pVar.f۸۶۰۴a;
                    int i32 = pVar.f۸۶۰۵b;
                    for (int i33 = 0; i33 < i32; i33++) {
                        pVar2.a(iArr[i33]);
                    }
                    ArrayList arrayList7 = new ArrayList();
                    if (list6.size() > 0) {
                        H.h(list6.get(0));
                        j.c(vVar4);
                        throw null;
                    }
                    if (arrayList7.size() > 0) {
                        H.h(arrayList7.get(0));
                        pVar2.c(0);
                        throw null;
                    }
                } else if (list6.size() > 0) {
                    H.h(list6.get(0));
                    pVar.c(0);
                    throw null;
                }
                this.f۱۱۰۵۸s.e(i4, i30);
                i31.e(i4, vVar3);
            } else {
                i4 = i3;
            }
        } else {
            i4 = i3;
        }
        boolean zS = s(nVar);
        if (Build.VERSION.SDK_INT >= 28) {
            accessibilityNodeInfo.setScreenReaderFocusable(zS);
        } else {
            Bundle extras2 = accessibilityNodeInfo.getExtras();
            if (extras2 != null) {
                extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zS ? 1 : 0) | (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
            }
        }
        o oVar = this.C;
        int iC = oVar.c(i4);
        int i34 = iC >= 0 ? oVar.f۸۶۰۰c[iC] : -1;
        if (i34 != -1) {
            M.z(r25.getAndroidViewsHandler$ui_release(), i34);
            r3 = r25;
            hVar2.j(r3, i34);
            c(i4, hVar2, this.f۱۱۰۳۴E, null);
        } else {
            r3 = r25;
        }
        o oVar2 = this.f۱۱۰۳۳D;
        int iC2 = oVar2.c(i4);
        int i35 = iC2 >= 0 ? oVar2.f۸۶۰۰c[iC2] : -1;
        if (i35 != -1) {
            M.z(r3.getAndroidViewsHandler$ui_release(), i35);
        }
    }

    public final int y(int i3) {
        if (i3 == this.f۱۱۰۴۳d.getSemanticsOwner().a().f۱۲۴۰۰g) {
            return -1;
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008a A[LOOP:1: B:16:0x004d->B:29:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[EDGE_INSN: B:43:0x008c->B:30:0x008c BREAK  A[LOOP:1: B:16:0x004d->B:29:0x008a], SYNTHETIC] */
    public final void z(n nVar, N0 n3) {
        int[] iArr = AbstractC۰۵۹۵j.f۸۵۸۴a;
        r rVar = new r();
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        int i3 = 0;
        while (true) {
            p۰۶۲s0.E e3 = nVar.f۱۲۳۹۶c;
            if (i3 >= size) {
                r rVar2 = n3.f۱۱۱۳۷b;
                int[] iArr2 = rVar2.f۸۶۱۳b;
                long[] jArr = rVar2.f۸۶۱۲a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j3 = jArr[i4];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((j3 & 255) < 128 && !rVar.c(iArr2[(i4 << 3) + i6])) {
                                    t(e3);
                                    return;
                                }
                                j3 >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                List listH2 = n.h(nVar, true, 4);
                int size2 = listH2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    n nVar2 = (n) listH2.get(i7);
                    if (m().b(nVar2.f۱۲۴۰۰g)) {
                        Object objF = this.f۱۱۰۳۷H.f(nVar2.f۱۲۴۰۰g);
                        j.c(objF);
                        z(nVar2, (N0) objF);
                    }
                }
                return;
            }
            n nVar3 = (n) listH.get(i3);
            if (m().b(nVar3.f۱۲۴۰۰g)) {
                r rVar3 = n3.f۱۱۱۳۷b;
                int i8 = nVar3.f۱۲۴۰۰g;
                if (!rVar3.c(i8)) {
                    t(e3);
                    return;
                }
                rVar.a(i8);
            }
            i3++;
        }
    }
}
