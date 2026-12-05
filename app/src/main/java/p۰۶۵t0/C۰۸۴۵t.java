package p۰۶۵t0;

import B.e0;
import B0.I;
import C0.AbstractC۰۰۵۲h;
import D.F;
import D.t;
import E.C۰۱۰۱n0;
import F.K;
import G0.C۰۱۷۲l;
import G0.InterfaceC۰۱۷۴n;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۲۱۴u;
import H.H;
import H.X;
import H0.B;
import H0.D;
import H0.l;
import H0.m;
import H0.r;
import H0.w;
import I1.C۰۲۷۸i1;
import I1.C۰۲۸۱j1;
import R.C۰۴۳۳b;
import R.n;
import T.p;
import T.q;
import U.a;
import U.g;
import Y1.f;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.InterfaceC۰۴۹۲e;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.J;
import c2.i;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۴۹f;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.M;
import p۰۰۵b1.AbstractC۰۵۴۰s;
import p۰۰۵b1.AbstractC۰۵۴۱t;
import p۰۰۵b1.AbstractC۰۵۴۲u;
import p۰۴۱l2.c;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۲m.q0;
import p۰۴۳m0.C;
import p۰۴۳m0.d;
import p۰۴۳m0.u;
import p۰۴۳m0.v;
import p۰۴۵m2.j;
import p۰۵۶q0.O;
import p۰۵۶q0.S;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۲s0.C۰۷۸۳s;
import p۰۶۲s0.C۰۷۸۵u;
import p۰۶۲s0.E;
import p۰۶۲s0.G;
import p۰۶۲s0.N;
import p۰۶۲s0.T;
import p۰۶۲s0.b0;
import p۰۶۲s0.g0;
import p۰۶۲s0.h0;
import p۰۶۲s0.j0;
import p۰۶۲s0.m0;
import p۰۶۲s0.n0;
import p۰۶۲s0.p0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۸۴y0.k;
import p۰۸۷z.A;
import p۰۸۷z.e;
import p۰۸۷z.s;
import p۰۸۸z0.o;

/* JADX INFO: renamed from: t0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۴۵t extends ViewGroup implements h0, n0, v, InterfaceC۰۴۹۲e {

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static Class f۱۱۳۳۴F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static Method f۱۱۳۳۵G0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f۱۱۳۳۶A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final r f۱۱۳۳۷A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final d f۱۱۳۳۸B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final InterfaceC۰۸۱۵d0 f۱۱۳۳۹B0;
    public final F C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public boolean f۱۱۳۴۰C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public c f۱۱۳۴۱D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final k f۱۱۳۴۲D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final a f۱۱۳۴۳E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final C۰۸۴۰q f۱۱۳۴۴E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f۱۱۳۴۵F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C۰۸۲۲h f۱۱۳۴۶G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final j0 f۱۱۳۴۷H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f۱۱۳۴۸I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public C۰۸۱۱b0 f۱۱۳۴۹J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C۰۸۴۱q0 f۱۱۳۵۰K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public N0.a f۱۱۳۵۱L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f۱۱۳۵۲M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final T f۱۱۳۵۳N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final Z f۱۱۳۵۴O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public long f۱۱۳۵۵P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int[] f۱۱۳۵۶Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final float[] f۱۱۳۵۷R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final float[] f۱۱۳۵۸S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final float[] f۱۱۳۵۹T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f۱۱۳۶۰U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f۱۱۳۶۱V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f۱۱۳۶۲W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f۱۱۳۶۳a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۱۳۶۴b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final H f۱۱۳۶۵c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public c f۱۱۳۶۶d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC۰۸۲۴i f۱۱۳۶۷e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC۰۸۲۶j f۱۱۳۶۸f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ViewTreeObserverOnTouchModeChangeListenerC۰۸۲۸k f۱۱۳۶۹g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f۱۱۳۷۰h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final D f۱۱۳۷۱h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f۱۱۳۷۲i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final B f۱۱۳۷۳i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final G f۱۱۳۷۴j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final AtomicReference f۱۱۳۷۵j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۱۳۷۶k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final C۰۸۳۱l0 f۱۱۳۷۷k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f۱۱۳۷۸l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final C۰۸۴۸u0 f۱۱۳۷۹l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f۱۱۳۸۰m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۱۳۸۱m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewOnDragListenerC۰۸۳۹p0 f۱۱۳۸۲n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f۱۱۳۸۳n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a1 f۱۱۳۸۴o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۱۳۸۵o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C۰۴۶۱s f۱۱۳۸۶p;
    public final p۰۲۸i0.b p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final E f۱۱۳۸۷q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final p۰۳۲j0.c f۱۱۳۸۸q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C۰۸۴۵t f۱۱۳۸۹r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final p۰۵۹r0.d f۱۱۳۹۰r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final o f۱۱۳۹۱s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final U f۱۱۳۹۲s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final E f۱۱۳۹۳t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public MotionEvent f۱۱۳۹۴t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public V.c f۱۱۳۹۵u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public long f۱۱۳۹۶u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C۰۸۲۰g f۱۱۳۹۷v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final s f۱۱۳۹۸v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C۰۴۴۹f f۱۱۳۹۹w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final J.d f۱۱۴۰۰w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final g f۱۱۴۰۱x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final androidx.room.o f۱۱۴۰۲x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f۱۱۴۰۳y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final t f۱۱۴۰۴y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ArrayList f۱۱۴۰۵z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f۱۱۴۰۶z0;

    /* JADX WARN: Type inference failed for: r3v14, types: [t0.i] */
    /* JADX WARN: Type inference failed for: r3v15, types: [t0.j] */
    /* JADX WARN: Type inference failed for: r3v16, types: [t0.k] */
    public C۰۸۴۵t(Context context, i iVar) {
        N0.k kVar;
        super(context);
        this.f۱۱۳۷۰h = 9205357640488583168L;
        int i3 = 1;
        this.f۱۱۳۷۲i = true;
        this.f۱۱۳۷۴j = new G();
        N0.d dVarE = p۰۰۰a.a.e(context);
        X x3 = X.f۲۷۲۴k;
        this.f۱۱۳۷۶k = C۰۱۸۱d.O(dVarE, x3);
        p۰۸۸z0.d dVar = new p۰۸۸z0.d();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(dVar);
        this.f۱۱۳۷۸l = new b(new C۰۲۷۸i1(1, this, C۰۸۴۵t.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 1), new C۰۸۳۴n(2, 0, C۰۸۴۵t.class, this, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z"), new C۰۲۷۸i1(1, this, C۰۸۴۵t.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 2), new C۰۲۸۱j1(0, this, C۰۸۴۵t.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 6), new C۰۲۸۱j1(0, this, C۰۸۴۵t.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 7), new K(0, 1, C۰۸۴۵t.class, this, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;"));
        ViewOnDragListenerC۰۸۳۹p0 r15 = new ViewOnDragListenerC۰۸۳۹p0();
        this.f۱۱۳۸۰m = iVar;
        this.f۱۱۳۸۲n = r15;
        this.f۱۱۳۸۴o = new a1();
        q qVarA = androidx.compose.ui.input.key.a.a(new C۰۸۳۸p(this, 0));
        q qVarA2 = androidx.compose.ui.input.rotary.a.a();
        this.f۱۱۳۸۶p = new C۰۴۶۱s();
        E e3 = new E(3, 0, false);
        e3.a0(p۰۵۶q0.T.f۱۰۰۵۴b);
        e3.X(getDensity());
        e3.b0(emptySemanticsElement.j(qVarA2).j(qVarA).j(((b) getFocusOwner()).f۷۲۱۲i).j(r15.f۱۱۳۱۳c));
        this.f۱۱۳۸۷q = e3;
        this.f۱۱۳۸۹r = this;
        this.f۱۱۳۹۱s = new o(getRoot(), dVar);
        E e4 = new E(this);
        this.f۱۱۳۹۳t = e4;
        this.f۱۱۳۹۵u = new V.c(this, new C۰۲۸۱j1(0, this, M.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 5));
        this.f۱۱۳۹۷v = new C۰۸۲۰g(context);
        this.f۱۱۳۹۹w = new C۰۴۴۹f(this);
        this.f۱۱۴۰۱x = new g();
        this.f۱۱۴۰۳y = new ArrayList();
        this.f۱۱۳۳۸B = new d();
        E root = getRoot();
        F f3 = new F();
        f3.f۷۲۸b = root;
        f3.f۷۲۹c = new C۰۱۷۲l((C۰۷۸۵u) root.C.f۲۸۵۳c);
        f3.f۷۳۰d = new q0();
        f3.f۷۳۱e = new C۰۷۸۳s();
        this.C = f3;
        this.f۱۱۳۴۱D = C۰۸۳۲m.f۱۱۲۸۹j;
        this.f۱۱۳۴۳E = h() ? new a(this, getAutofillTree()) : null;
        this.f۱۱۳۴۶G = new C۰۸۲۲h(context);
        this.f۱۱۳۴۷H = new j0(new C۰۸۳۸p(this, i3));
        this.f۱۱۳۵۳N = new T(getRoot());
        this.f۱۱۳۵۴O = new Z(ViewConfiguration.get(context));
        this.f۱۱۳۵۵P = p۰۵۳o2.a.j(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f۱۱۳۵۶Q = new int[]{0, 0};
        float[] fArrA = p۰۰۱a0.E.a();
        this.f۱۱۳۵۷R = fArrA;
        this.f۱۱۳۵۸S = p۰۰۱a0.E.a();
        this.f۱۱۳۵۹T = p۰۰۱a0.E.a();
        this.f۱۱۳۶۰U = -1L;
        this.f۱۱۳۶۲W = 9187343241974906880L;
        this.f۱۱۳۶۳a0 = true;
        X x4 = X.f۲۷۲۶m;
        this.f۱۱۳۶۴b0 = C۰۱۸۱d.O(null, x4);
        this.f۱۱۳۶۵c0 = C۰۱۸۱d.F(new r(this, i3));
        this.f۱۱۳۶۷e0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: t0.i
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f۱۱۲۴۵a.J();
            }
        };
        this.f۱۱۳۶۸f0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: t0.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f۱۱۲۵۳a.J();
            }
        };
        this.f۱۱۳۶۹g0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: t0.k
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z3) {
                p۰۳۲j0.c cVar = this.f۱۱۲۸۲a.f۱۱۳۸۸q0;
                int i4 = z3 ? 1 : 2;
                cVar.getClass();
                cVar.f۸۶۶۷a.setValue(new p۰۳۲j0.a(i4));
            }
        };
        D d3 = new D(getView(), this);
        this.f۱۱۳۷۱h0 = d3;
        this.f۱۱۳۷۳i0 = new B(d3);
        this.f۱۱۳۷۵j0 = new AtomicReference(null);
        this.f۱۱۳۷۷k0 = new C۰۸۳۱l0(getTextInputService());
        this.f۱۱۳۷۹l0 = new C۰۸۴۸u0();
        this.f۱۱۳۸۱m0 = C۰۱۸۱d.O(p۰۰۰a.a.R(context), x3);
        Configuration configuration = context.getResources().getConfiguration();
        int i4 = Build.VERSION.SDK_INT;
        this.f۱۱۳۸۳n0 = i4 >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        N0.k kVar2 = N0.k.f۴۶۰۷h;
        if (layoutDirection != 0) {
            kVar = layoutDirection != 1 ? null : N0.k.f۴۶۰۸i;
        } else {
            kVar = kVar2;
        }
        this.f۱۱۳۸۵o0 = C۰۱۸۱d.O(kVar != null ? kVar : kVar2, x4);
        this.p0 = new p۰۲۸i0.b(this);
        this.f۱۱۳۸۸q0 = new p۰۳۲j0.c(isInTouchMode() ? 1 : 2);
        this.f۱۱۳۹۰r0 = new p۰۵۹r0.d(this);
        this.f۱۱۳۹۲s0 = new U(this);
        this.f۱۱۳۹۸v0 = new s(27);
        this.f۱۱۴۰۰w0 = new J.d(new p۰۴۱l2.a[16]);
        this.f۱۱۴۰۲x0 = new androidx.room.o(i3, this);
        this.f۱۱۴۰۴y0 = new t(10, this);
        this.f۱۱۳۳۷A0 = new r(this, 0);
        this.f۱۱۳۳۹B0 = i4 < 29 ? new V0.i(fArrA) : new C۰۸۱۷e0();
        addOnAttachStateChangeListener(this.f۱۱۳۹۵u);
        setWillNotDraw(false);
        setFocusable(true);
        if (i4 >= 26) {
            L.f۱۱۰۹۵a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        int i5 = AbstractC۰۵۴۰s.f۷۸۵۳a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        setAccessibilityDelegate(e4.f۷۸۳۹b);
        setOnDragListener(r15);
        getRoot().e(this);
        if (i4 >= 29) {
            G.f۱۱۰۷۵a.a(this);
        }
        this.f۱۱۳۴۲D0 = i4 >= 31 ? new k() : null;
        this.f۱۱۳۴۴E0 = new C۰۸۴۰q(this);
    }

    public static final boolean d(C۰۸۴۵t r3, Y.b bVar, Z.d dVar) {
        Integer numJ;
        if (r3.isFocused() || r3.hasFocus()) {
            return true;
        }
        return super.requestFocus((bVar == null || (numJ = Y.d.J(bVar.f۶۷۱۱a)) == null) ? 130 : numJ.intValue(), dVar != null ? p۰۰۱a0.K.A(dVar) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C۰۸۳۰l get_viewTreeOwners() {
        return (C۰۸۳۰l) this.f۱۱۳۶۴b0.getValue();
    }

    public static boolean h() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static void i(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof C۰۸۴۵t) {
                ((C۰۸۴۵t) childAt).w();
            } else if (childAt instanceof ViewGroup) {
                i((ViewGroup) childAt);
            }
        }
    }

    public static long j(int i3) {
        long j3;
        long j4;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                j3 = ((long) 0) << 32;
                size = Integer.MAX_VALUE;
            } else {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j4 = size;
                j3 = j4 << 32;
            }
            return j3 | j4;
        }
        j3 = ((long) 0) << 32;
        j4 = size;
        return j3 | j4;
    }

    public static View l(View view, int i3) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (j.a(declaredMethod.invoke(view, null), Integer.valueOf(i3))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View viewL = l(viewGroup.getChildAt(i4), i3);
                    if (viewL != null) {
                        return viewL;
                    }
                }
            }
        }
        return null;
    }

    public static void n(E e3) {
        e3.z();
        J.d dVarV = e3.v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                n((E) objArr[i4]);
                i4++;
            } while (i4 < i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    public static boolean p(MotionEvent motionEvent) {
        boolean z3;
        float x3 = motionEvent.getX();
        if (Float.isInfinite(x3) || Float.isNaN(x3)) {
            z3 = true;
        } else {
            float y3 = motionEvent.getY();
            if (Float.isInfinite(y3) || Float.isNaN(y3)) {
                z3 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z3 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
            }
        }
        if (!z3) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i3 = 1; i3 < pointerCount; i3++) {
                float x4 = motionEvent.getX(i3);
                if (Float.isInfinite(x4) || Float.isNaN(x4)) {
                    z3 = true;
                } else {
                    float y4 = motionEvent.getY(i3);
                    if (Float.isInfinite(y4) || Float.isNaN(y4) || (Build.VERSION.SDK_INT >= 29 && !A0.f۱۱۰۰۲a.a(motionEvent, i3))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    break;
                }
            }
        }
        return z3;
    }

    private void setDensity(N0.b bVar) {
        this.f۱۱۳۷۶k.setValue(bVar);
    }

    private void setFontFamilyResolver(G0.o oVar) {
        this.f۱۱۳۸۱m0.setValue(oVar);
    }

    private void setLayoutDirection(N0.k kVar) {
        this.f۱۱۳۸۵o0.setValue(kVar);
    }

    private final void set_viewTreeOwners(C۰۸۳۰l r3) {
        this.f۱۱۳۶۴b0.setValue(r3);
    }

    public final void A(E e3, boolean z3, boolean z4) {
        T t3 = this.f۱۱۳۵۳N;
        if (z3) {
            t3.getClass();
            int iC = AbstractC۰۶۲۱j.c(e3.f۱۰۴۷۰D.f۱۰۵۶۸c);
            if (iC != 0) {
                if (iC == 1) {
                    return;
                }
                if (iC != 2) {
                    if (iC == 3) {
                        return;
                    }
                    if (iC != 4) {
                        throw new B1.c();
                    }
                }
            }
            N n3 = e3.f۱۰۴۷۰D;
            if ((n3.f۱۰۵۷۲g || n3.f۱۰۵۷۳h) && !z4) {
                return;
            }
            n3.f۱۰۵۷۳h = true;
            n3.f۱۰۵۷۴i = true;
            n3.f۱۰۵۷۰e = true;
            n3.f۱۰۵۷۱f = true;
            if (e3.f۱۰۴۷۷K) {
                return;
            }
            E eS = e3.s();
            boolean zA = j.a(e3.F(), Boolean.TRUE);
            s sVar = t3.f۱۰۶۰۴b;
            if (zA && ((eS == null || !eS.f۱۰۴۷۰D.f۱۰۵۷۲g) && (eS == null || !eS.f۱۰۴۷۰D.f۱۰۵۷۳h))) {
                sVar.p(e3, true);
            } else if (e3.E() && ((eS == null || !eS.f۱۰۴۷۰D.f۱۰۵۷۰e) && (eS == null || !eS.f۱۰۴۷۰D.f۱۰۵۶۹d))) {
                sVar.p(e3, false);
            }
            if (t3.f۱۰۶۰۶d) {
                return;
            }
        } else {
            t3.getClass();
            int iC2 = AbstractC۰۶۲۱j.c(e3.f۱۰۴۷۰D.f۱۰۵۶۸c);
            if (iC2 == 0 || iC2 == 1 || iC2 == 2 || iC2 == 3) {
                return;
            }
            if (iC2 != 4) {
                throw new B1.c();
            }
            N n4 = e3.f۱۰۴۷۰D;
            if (!z4 && e3.E() == n4.f۱۰۵۸۳r.f۱۰۵۳۴A && (n4.f۱۰۵۶۹d || n4.f۱۰۵۷۰e)) {
                return;
            }
            n4.f۱۰۵۷۰e = true;
            n4.f۱۰۵۷۱f = true;
            if (e3.f۱۰۴۷۷K || !n4.f۱۰۵۸۳r.f۱۰۵۳۴A) {
                return;
            }
            E eS2 = e3.s();
            if ((eS2 == null || !eS2.f۱۰۴۷۰D.f۱۰۵۷۰e) && (eS2 == null || !eS2.f۱۰۴۷۰D.f۱۰۵۶۹d)) {
                t3.f۱۰۶۰۴b.p(e3, false);
            }
            if (t3.f۱۰۶۰۶d) {
                return;
            }
        }
        E(null);
    }

    public final void B() {
        E e3 = this.f۱۱۳۹۳t;
        e3.f۱۱۰۶۴y = true;
        if (e3.r() && !e3.f۱۱۰۳۹J) {
            e3.f۱۱۰۳۹J = true;
            e3.f۱۱۰۵۱l.post(e3.f۱۱۰۴۰K);
        }
        V.c cVar = this.f۱۱۳۹۵u;
        cVar.f۶۵۶۳o = true;
        if (!cVar.h() || cVar.f۶۵۷۱w) {
            return;
        }
        cVar.f۶۵۷۱w = true;
        cVar.f۶۵۶۶r.post(cVar.f۶۵۷۲x);
    }

    public final void C() {
        if (this.f۱۱۳۶۱V) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f۱۱۳۶۰U) {
            this.f۱۱۳۶۰U = jCurrentAnimationTimeMillis;
            InterfaceC۰۸۱۵d0 r3 = this.f۱۱۳۳۹B0;
            float[] fArr = this.f۱۱۳۵۸S;
            r3.a(this, fArr);
            M.s(fArr, this.f۱۱۳۵۹T);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f۱۱۳۵۶Q;
            view.getLocationOnScreen(iArr);
            float f3 = iArr[0];
            float f4 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f۱۱۳۶۲W = X.d.g(f3 - iArr[0], f4 - iArr[1]);
        }
    }

    public final void D(g0 g0Var) {
        s sVar;
        Reference referencePoll;
        J.d dVar;
        if (this.f۱۱۳۵۰K != null) {
            C۰۱۰۱n0 r3 = V0.f۱۱۱۵۹w;
        }
        do {
            sVar = this.f۱۱۳۹۸v0;
            referencePoll = ((ReferenceQueue) sVar.f۱۲۳۰۶j).poll();
            dVar = (J.d) sVar.f۱۲۳۰۵i;
            if (referencePoll != null) {
                dVar.n(referencePoll);
            }
        } while (referencePoll != null);
        dVar.b(new WeakReference(g0Var, (ReferenceQueue) sVar.f۱۲۳۰۶j));
    }

    public final void E(E e3) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (e3 != null) {
            while (e3 != null && e3.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۵۳r == 1) {
                if (!this.f۱۱۳۵۲M) {
                    E eS = e3.s();
                    if (eS == null) {
                        break;
                    }
                    long j3 = ((C۰۷۸۵u) eS.C.f۲۸۵۳c).f۱۰۰۴۷k;
                    if (N0.a.f(j3) && N0.a.e(j3)) {
                        break;
                    }
                }
                e3 = e3.s();
            }
            if (e3 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long F(long j3) {
        C();
        float fD = Z.c.d(j3) - Z.c.d(this.f۱۱۳۶۲W);
        float fE = Z.c.e(j3) - Z.c.e(this.f۱۱۳۶۲W);
        return p۰۰۱a0.E.b(X.d.g(fD, fE), this.f۱۱۳۵۹T);
    }

    public final int G(MotionEvent motionEvent) {
        Object obj;
        int iE = 0;
        if (this.f۱۱۳۴۰C0) {
            this.f۱۱۳۴۰C0 = false;
            int metaState = motionEvent.getMetaState();
            this.f۱۱۳۸۴o.getClass();
            a1.f۱۱۲۰۳b.setValue(new u(metaState));
        }
        d dVar = this.f۱۱۳۳۸B;
        s sVarA = dVar.a(motionEvent, this);
        F f3 = this.C;
        if (sVarA != null) {
            List list = (List) sVarA.f۱۲۳۰۵i;
            int size = list.size() - 1;
            if (size < 0) {
                obj = null;
                break;
            }
            while (true) {
                int i3 = size - 1;
                obj = list.get(size);
                if (((p۰۴۳m0.t) obj).f۹۲۷۱e) {
                    break;
                }
                if (i3 < 0) {
                    obj = null;
                    break;
                }
                size = i3;
            }
            p۰۴۳m0.t tVar = (p۰۴۳m0.t) obj;
            if (tVar != null) {
                this.f۱۱۳۷۰h = tVar.f۹۲۷۰d;
            }
            iE = f3.e(sVarA, this, q(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (iE & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                dVar.f۹۲۲۱c.delete(pointerId);
                dVar.f۹۲۲۰b.delete(pointerId);
            }
        } else {
            f3.f();
        }
        return iE;
    }

    public final void H(MotionEvent motionEvent, int i3, long j3, boolean z3) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i3 != 9 && i3 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerPropertiesArr[i4] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i5 = 0; i5 < pointerCount; i5++) {
            pointerCoordsArr[i5] = new MotionEvent.PointerCoords();
        }
        int i6 = 0;
        while (i6 < pointerCount) {
            int i7 = ((actionIndex < 0 || i6 < actionIndex) ? 0 : 1) + i6;
            motionEvent.getPointerProperties(i7, pointerPropertiesArr[i6]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i6];
            motionEvent.getPointerCoords(i7, pointerCoords);
            long jS = s(X.d.g(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = Z.c.d(jS);
            pointerCoords.y = Z.c.e(jS);
            i6++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j3 : motionEvent.getDownTime(), j3, i3, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z3 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        s sVarA = this.f۱۱۳۳۸B.a(motionEventObtain, this);
        j.c(sVarA);
        this.C.e(sVarA, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void I(e eVar, c2.d dVar) throws Throwable {
        C۰۸۴۳s r3;
        if (dVar instanceof C۰۸۴۳s) {
            r3 = (C۰۸۴۳s) dVar;
            int i3 = r3.f۱۱۳۳۱j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۱۱۳۳۱j = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۸۴۳s(this, dVar);
            }
        } else {
            r3 = new C۰۸۴۳s(this, dVar);
        }
        Object obj = r3.f۱۱۳۲۹h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۱۱۳۳۱j;
        if (i4 == 0) {
            Y0.d.T(obj);
            AtomicReference atomicReference = this.f۱۱۳۷۵j0;
            C۰۸۳۸p r4 = new C۰۸۳۸p(this, 2);
            r3.f۱۱۳۳۱j = 1;
            if (AbstractC۰۸۸۳z.e(new T.t(r4, atomicReference, eVar, null), r3) == aVar) {
                return;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        throw new B1.c();
    }

    public final void J() {
        int[] iArr = this.f۱۱۳۵۶Q;
        getLocationOnScreen(iArr);
        long j3 = this.f۱۱۳۵۵P;
        int i3 = (int) (j3 >> 32);
        int i4 = (int) (j3 & 4294967295L);
        boolean z3 = false;
        int i5 = iArr[0];
        if (i3 != i5 || i4 != iArr[1]) {
            this.f۱۱۳۵۵P = p۰۵۳o2.a.j(i5, iArr[1]);
            if (i3 != Integer.MAX_VALUE && i4 != Integer.MAX_VALUE) {
                getRoot().f۱۰۴۷۰D.f۱۰۵۸۳r.w0();
                z3 = true;
            }
        }
        this.f۱۱۳۵۳N.a(z3);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        a aVar;
        if (!h() || (aVar = this.f۱۱۳۴۳E) == null) {
            return;
        }
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            AutofillValue autofillValueE = AbstractC۰۰۵۲h.e(sparseArray.get(iKeyAt));
            U.e eVar = U.e.f۶۵۲۳a;
            if (eVar.d(autofillValueE)) {
                eVar.i(autofillValueE).toString();
                p۰۳۸l.H.h(aVar.f۶۵۲۰b.f۶۵۲۵a.get(Integer.valueOf(iKeyAt)));
            } else {
                if (eVar.b(autofillValueE)) {
                    throw new f("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (eVar.c(autofillValueE)) {
                    throw new f("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (eVar.e(autofillValueE)) {
                    throw new f("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC۰۴۹۲e
    public final void b(InterfaceC۰۵۰۶t r3) {
        setShowLayoutBounds(C۰۸۴۸u0.a());
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i3) {
        return this.f۱۱۳۹۳t.f(false, i3, this.f۱۱۳۷۰h);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i3) {
        return this.f۱۱۳۹۳t.f(true, i3, this.f۱۱۳۷۰h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z3;
        if (!isAttachedToWindow()) {
            n(getRoot());
        }
        t(true);
        synchronized (n.f۶۳۲۰b) {
            p۰۳۱j.B b3 = ((C۰۴۳۳b) n.f۶۳۲۷i.get()).f۶۲۸۳h;
            z3 = b3 != null && b3.h();
        }
        if (z3) {
            n.a();
        }
        this.f۱۱۳۳۶A = true;
        C۰۴۶۱s r3 = this.f۱۱۳۸۶p;
        C۰۴۴۶c r4 = r3.f۶۹۷۵a;
        Canvas canvas2 = r4.f۶۹۴۸a;
        r4.f۶۹۴۸a = canvas;
        getRoot().j(r4, null);
        r3.f۶۹۷۵a.f۶۹۴۸a = canvas2;
        if (true ^ this.f۱۱۴۰۳y.isEmpty()) {
            int size = this.f۱۱۴۰۳y.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((g0) this.f۱۱۴۰۳y.get(i3)).g();
            }
        }
        if (V0.f۱۱۱۵۸A) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.f۱۱۴۰۳y.clear();
        this.f۱۱۳۳۶A = false;
        ArrayList arrayList = this.f۱۱۴۰۵z;
        if (arrayList != null) {
            this.f۱۱۴۰۳y.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        float fA;
        p۰۵۱o0.a aVar;
        int size;
        C۰۲۱۴u r3;
        p pVarF;
        C۰۲۱۴u r5;
        if (this.f۱۱۴۰۶z0) {
            t tVar = this.f۱۱۴۰۴y0;
            removeCallbacks(tVar);
            if (motionEvent.getActionMasked() == 8) {
                this.f۱۱۴۰۶z0 = false;
            } else {
                tVar.run();
            }
        }
        if (motionEvent.getActionMasked() != 8 || p(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.isFromSource(4194304)) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            float f3 = -motionEvent.getAxisValue(26);
            Context context = getContext();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26) {
                Method method = AbstractC۰۵۴۲u.f۷۸۵۴a;
                fA = AbstractC۰۵۴۱t.b(viewConfiguration);
            } else {
                fA = AbstractC۰۵۴۲u.a(viewConfiguration, context);
            }
            p۰۵۱o0.b bVar = new p۰۵۱o0.b(f3 * fA, (i3 >= 26 ? AbstractC۰۵۴۱t.a(viewConfiguration) : AbstractC۰۵۴۲u.a(viewConfiguration, getContext())) * f3, motionEvent.getDeviceId(), motionEvent.getEventTime());
            b bVar2 = (b) getFocusOwner();
            if (!(!bVar2.f۷۲۱۰g.a())) {
                throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.".toString());
            }
            Y.s sVarG = Y.d.g(bVar2.f۷۲۰۹f);
            if (sVarG != null) {
                p pVar = sVarG.f۶۴۷۰h;
                if (!pVar.f۶۴۸۲t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                E eT = AbstractC۰۷۷۲g.t(sVarG);
                loop0: while (true) {
                    if (eT == null) {
                        pVarF = null;
                        break;
                    }
                    if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 16384) != 0) {
                        while (pVar != null) {
                            if ((pVar.f۶۴۷۲j & 16384) != 0) {
                                J.d dVar = null;
                                pVarF = pVar;
                                while (pVarF != null) {
                                    if (pVarF instanceof p۰۵۱o0.a) {
                                        break loop0;
                                    }
                                    if ((pVarF.f۶۴۷۲j & 16384) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                        int i4 = 0;
                                        for (p pVar2 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
                                            if ((pVar2.f۶۴۷۲j & 16384) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    pVarF = pVar2;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new J.d(new p[16]);
                                                    }
                                                    if (pVarF != null) {
                                                        dVar.b(pVarF);
                                                        pVarF = null;
                                                    }
                                                    dVar.b(pVar2);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    pVarF = AbstractC۰۷۷۲g.f(dVar);
                                }
                            }
                            pVar = pVar.f۶۴۷۴l;
                        }
                    }
                    eT = eT.s();
                    pVar = (eT == null || (r5 = eT.C) == null) ? null : (p0) r5.f۲۸۵۵e;
                }
                aVar = (p۰۵۱o0.a) pVarF;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                p۰۵۱o0.a aVar2 = aVar;
                p pVar3 = aVar2.f۶۴۷۰h;
                if (!pVar3.f۶۴۸۲t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                p pVar4 = pVar3.f۶۴۷۴l;
                E eT2 = AbstractC۰۷۷۲g.t(aVar);
                ArrayList arrayList = null;
                while (eT2 != null) {
                    if ((((p) eT2.C.f۲۸۵۶f).f۶۴۷۳k & 16384) != 0) {
                        while (pVar4 != null) {
                            if ((pVar4.f۶۴۷۲j & 16384) != 0) {
                                p pVarF2 = pVar4;
                                J.d dVar2 = null;
                                while (pVarF2 != null) {
                                    if (pVarF2 instanceof p۰۵۱o0.a) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(pVarF2);
                                    } else if ((pVarF2.f۶۴۷۲j & 16384) != 0 && (pVarF2 instanceof AbstractC۰۷۷۹n)) {
                                        int i5 = 0;
                                        for (p pVar5 = ((AbstractC۰۷۷۹n) pVarF2).f۱۰۷۱۲v; pVar5 != null; pVar5 = pVar5.f۶۴۷۵m) {
                                            if ((pVar5.f۶۴۷۲j & 16384) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    pVarF2 = pVar5;
                                                } else {
                                                    if (dVar2 == null) {
                                                        dVar2 = new J.d(new p[16]);
                                                    }
                                                    if (pVarF2 != null) {
                                                        dVar2.b(pVarF2);
                                                        pVarF2 = null;
                                                    }
                                                    dVar2.b(pVar5);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    pVarF2 = AbstractC۰۷۷۲g.f(dVar2);
                                }
                            }
                            pVar4 = pVar4.f۶۴۷۴l;
                        }
                    }
                    eT2 = eT2.s();
                    pVar4 = (eT2 == null || (r3 = eT2.C) == null) ? null : (p0) r3.f۲۸۵۵e;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i6 = size - 1;
                        c cVar = ((p۰۵۱o0.a) arrayList.get(size)).f۹۶۰۴v;
                        if (cVar != null ? ((Boolean) cVar.i(bVar)).booleanValue() : false) {
                            return true;
                        }
                        if (i6 < 0) {
                            break;
                        }
                        size = i6;
                    }
                }
                p pVarF3 = aVar2.f۶۴۷۰h;
                J.d dVar3 = null;
                while (pVarF3 != null) {
                    if (pVarF3 instanceof p۰۵۱o0.a) {
                        c cVar2 = ((p۰۵۱o0.a) pVarF3).f۹۶۰۴v;
                        if (cVar2 != null ? ((Boolean) cVar2.i(bVar)).booleanValue() : false) {
                            return true;
                        }
                    } else if ((pVarF3.f۶۴۷۲j & 16384) != 0 && (pVarF3 instanceof AbstractC۰۷۷۹n)) {
                        int i7 = 0;
                        for (p pVar6 = ((AbstractC۰۷۷۹n) pVarF3).f۱۰۷۱۲v; pVar6 != null; pVar6 = pVar6.f۶۴۷۵m) {
                            if ((pVar6.f۶۴۷۲j & 16384) != 0) {
                                i7++;
                                if (i7 == 1) {
                                    pVarF3 = pVar6;
                                } else {
                                    if (dVar3 == null) {
                                        dVar3 = new J.d(new p[16]);
                                    }
                                    if (pVarF3 != null) {
                                        dVar3.b(pVarF3);
                                        pVarF3 = null;
                                    }
                                    dVar3.b(pVar6);
                                }
                            }
                        }
                        if (i7 == 1) {
                        }
                    }
                    pVarF3 = AbstractC۰۷۷۲g.f(dVar3);
                }
                p pVarF4 = aVar2.f۶۴۷۰h;
                J.d dVar4 = null;
                while (pVarF4 != null) {
                    if (pVarF4 instanceof p۰۵۱o0.a) {
                        c cVar3 = ((p۰۵۱o0.a) pVarF4).f۹۶۰۳u;
                        if (cVar3 != null ? ((Boolean) cVar3.i(bVar)).booleanValue() : false) {
                            return true;
                        }
                    } else if ((pVarF4.f۶۴۷۲j & 16384) != 0 && (pVarF4 instanceof AbstractC۰۷۷۹n)) {
                        int i8 = 0;
                        for (p pVar7 = ((AbstractC۰۷۷۹n) pVarF4).f۱۰۷۱۲v; pVar7 != null; pVar7 = pVar7.f۶۴۷۵m) {
                            if ((pVar7.f۶۴۷۲j & 16384) != 0) {
                                i8++;
                                if (i8 == 1) {
                                    pVarF4 = pVar7;
                                } else {
                                    if (dVar4 == null) {
                                        dVar4 = new J.d(new p[16]);
                                    }
                                    if (pVarF4 != null) {
                                        dVar4.b(pVarF4);
                                        pVarF4 = null;
                                    }
                                    dVar4.b(pVar7);
                                }
                            }
                        }
                        if (i8 == 1) {
                        }
                    }
                    pVarF4 = AbstractC۰۷۷۲g.f(dVar4);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        c cVar4 = ((p۰۵۱o0.a) arrayList.get(i9)).f۹۶۰۳u;
                        if (cVar4 != null ? ((Boolean) cVar4.i(bVar)).booleanValue() : false) {
                            return true;
                        }
                    }
                }
            }
        } else if ((m(motionEvent) & 1) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iY;
        C۰۲۱۴u r8;
        boolean z3;
        boolean z4 = this.f۱۱۴۰۶z0;
        t tVar = this.f۱۱۴۰۴y0;
        if (z4) {
            removeCallbacks(tVar);
            tVar.run();
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        E e3 = this.f۱۱۳۹۳t;
        AccessibilityManager accessibilityManager = e3.f۱۱۰۴۶g;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            C۰۸۴۵t r13 = e3.f۱۱۰۴۳d;
            if (action == 7 || action == 9) {
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                r13.t(true);
                C۰۷۸۳s r23 = new C۰۷۸۳s();
                E root = r13.getRoot();
                long jG = X.d.g(x3, y3);
                C۰۲۱۴u r5 = root.C;
                b0 b0Var = (b0) r5.f۲۸۵۴d;
                M m3 = b0.f۱۰۶۳۷N;
                ((b0) r5.f۲۸۵۴d).U0(b0.f۱۰۶۴۱R, b0Var.N0(jG, true), r23, true, true);
                p pVar = (p) Z1.n.m0(r23);
                E eT = pVar != null ? AbstractC۰۷۷۲g.t(pVar) : null;
                if (eT == null || (r8 = eT.C) == null || !r8.f(8)) {
                    iY = Integer.MIN_VALUE;
                } else {
                    p۰۸۸z0.n nVarA = p۰۶۹u0.a.a(eT, false);
                    b0 b0VarC = nVarA.c();
                    if (b0VarC != null ? b0VarC.X0() : false) {
                        z3 = false;
                    } else if (nVarA.f۱۲۳۹۷d.f۱۲۳۸۹h.containsKey(p۰۸۸z0.q.f۱۲۴۳۴m)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        p۰۳۸l.H.h(r13.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(eT));
                        iY = e3.y(eT.f۱۰۴۸۱i);
                    } else {
                        iY = Integer.MIN_VALUE;
                    }
                }
                r13.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                int i3 = e3.f۱۱۰۴۴e;
                if (i3 != iY) {
                    e3.f۱۱۰۴۴e = iY;
                    E.C(e3, iY, 128, null, 12);
                    E.C(e3, i3, 256, null, 12);
                }
            } else if (action == 10) {
                int i4 = e3.f۱۱۰۴۴e;
                if (i4 == Integer.MIN_VALUE) {
                    r13.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                } else if (i4 != Integer.MIN_VALUE) {
                    e3.f۱۱۰۴۴e = Integer.MIN_VALUE;
                    E.C(e3, Integer.MIN_VALUE, 128, null, 12);
                    E.C(e3, i4, 256, null, 12);
                }
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && q(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.f۱۱۳۹۴t0;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f۱۱۳۹۴t0 = MotionEvent.obtainNoHistory(motionEvent);
                this.f۱۱۴۰۶z0 = true;
                postDelayed(tVar, 8L);
                return false;
            }
        } else if (!r(motionEvent)) {
            return false;
        }
        return (m(motionEvent) & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((b) getFocusOwner()).b(keyEvent, new e0(this, 12, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f۱۱۳۸۴o.getClass();
        a1.f۱۱۲۰۳b.setValue(new u(metaState));
        return ((b) getFocusOwner()).b(keyEvent, Y.f.f۶۷۱۹j) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C۰۲۱۴u r3;
        if (isFocused()) {
            b bVar = (b) getFocusOwner();
            if (!(!bVar.f۷۲۱۰g.a())) {
                throw new IllegalStateException("Dispatching intercepted soft keyboard event while focus system is invalidated.".toString());
            }
            Y.s sVarG = Y.d.g(bVar.f۷۲۰۹f);
            if (sVarG != null) {
                p pVar = sVarG.f۶۴۷۰h;
                if (!pVar.f۶۴۸۲t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                E eT = AbstractC۰۷۷۲g.t(sVarG);
                while (eT != null) {
                    if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 131072) != 0) {
                        while (pVar != null) {
                            if ((pVar.f۶۴۷۲j & 131072) != 0) {
                                p pVarF = pVar;
                                J.d dVar = null;
                                while (pVarF != null) {
                                    if ((pVarF.f۶۴۷۲j & 131072) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                        int i3 = 0;
                                        for (p pVar2 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
                                            if ((pVar2.f۶۴۷۲j & 131072) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    pVarF = pVar2;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new J.d(new p[16]);
                                                    }
                                                    if (pVarF != null) {
                                                        dVar.b(pVarF);
                                                        pVarF = null;
                                                    }
                                                    dVar.b(pVar2);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    pVarF = AbstractC۰۷۷۲g.f(dVar);
                                }
                            }
                            pVar = pVar.f۶۴۷۴l;
                        }
                    }
                    eT = eT.s();
                    pVar = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            F.f۱۱۰۶۷a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f۱۱۴۰۶z0) {
            t tVar = this.f۱۱۴۰۴y0;
            removeCallbacks(tVar);
            MotionEvent motionEvent2 = this.f۱۱۳۹۴t0;
            j.c(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f۱۱۴۰۶z0 = false;
            } else {
                tVar.run();
            }
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !r(motionEvent)) {
            return false;
        }
        int iM = m(motionEvent);
        if ((iM & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iM & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i3) throws IllegalAccessException, InvocationTargetException {
        View viewL = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i3));
                if (objInvoke instanceof View) {
                    viewL = (View) objInvoke;
                }
            } else {
                viewL = l(this, i3);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewL;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i3) {
        if (view != null) {
            Z.d dVarD = Y.d.d(view);
            Y.b bVarK = Y.d.K(i3);
            if (j.a(((b) getFocusOwner()).c(bVarK != null ? bVarK.f۶۷۱۱a : 6, dVarD, C۰۸۳۲m.f۱۱۲۹۰k), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i3);
    }

    public final C۰۸۱۱b0 getAndroidViewsHandler$ui_release() {
        if (this.f۱۱۳۴۹J == null) {
            C۰۸۱۱b0 r3 = new C۰۸۱۱b0(getContext());
            this.f۱۱۳۴۹J = r3;
            addView(r3, -1);
            requestLayout();
        }
        C۰۸۱۱b0 r4 = this.f۱۱۳۴۹J;
        j.c(r4);
        return r4;
    }

    public U.b getAutofill() {
        return this.f۱۱۳۴۳E;
    }

    public g getAutofillTree() {
        return this.f۱۱۴۰۱x;
    }

    public C۰۸۲۲h getClipboardManager() {
        return this.f۱۱۳۴۶G;
    }

    public final c getConfigurationChangeObserver() {
        return this.f۱۱۳۴۱D;
    }

    public final V.c getContentCaptureManager$ui_release() {
        return this.f۱۱۳۹۵u;
    }

    public i getCoroutineContext() {
        return this.f۱۱۳۸۰m;
    }

    public N0.b getDensity() {
        return (N0.b) this.f۱۱۳۷۶k.getValue();
    }

    public W.a getDragAndDropManager() {
        return this.f۱۱۳۸۲n;
    }

    public Y.g getFocusOwner() {
        return this.f۱۱۳۷۸l;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        Y1.n nVar;
        Z.d dVarX = x();
        if (dVarX != null) {
            rect.left = Math.round(dVarX.f۶۷۹۶a);
            rect.top = Math.round(dVarX.f۶۷۹۷b);
            rect.right = Math.round(dVarX.f۶۷۹۸c);
            rect.bottom = Math.round(dVarX.f۶۷۹۹d);
            nVar = Y1.n.f۶۷۷۲a;
        } else {
            nVar = null;
        }
        if (nVar == null) {
            super.getFocusedRect(rect);
        }
    }

    public G0.o getFontFamilyResolver() {
        return (G0.o) this.f۱۱۳۸۱m0.getValue();
    }

    public InterfaceC۰۱۷۴n getFontLoader() {
        return this.f۱۱۳۷۹l0;
    }

    public p۰۰۱a0.B getGraphicsContext() {
        return this.f۱۱۳۹۹w;
    }

    public p۰۲۸i0.a getHapticFeedBack() {
        return this.p0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f۱۱۳۵۳N.f۱۰۶۰۴b.E();
    }

    public p۰۳۲j0.b getInputModeManager() {
        return this.f۱۱۳۸۸q0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f۱۱۳۶۰U;
    }

    @Override // android.view.View, android.view.ViewParent
    public N0.k getLayoutDirection() {
        return (N0.k) this.f۱۱۳۸۵o0.getValue();
    }

    public long getMeasureIteration() {
        T t3 = this.f۱۱۳۵۳N;
        if (t3.f۱۰۶۰۵c) {
            return t3.f۱۰۶۰۹g;
        }
        Y0.d.Q("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public p۰۵۹r0.d getModifierLocalManager() {
        return this.f۱۱۳۹۰r0;
    }

    public O getPlacementScope() {
        int i3 = S.f۱۰۰۵۳b;
        return new p۰۵۶q0.E(1, this);
    }

    public p۰۴۳m0.o getPointerIconService() {
        return this.f۱۱۳۴۴E0;
    }

    public E getRoot() {
        return this.f۱۱۳۸۷q;
    }

    public n0 getRootForTest() {
        return this.f۱۱۳۸۹r;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.f۱۱۳۴۲D0) == null) {
            return false;
        }
        return ((Boolean) kVar.f۱۲۲۰۹a.getValue()).booleanValue();
    }

    public o getSemanticsOwner() {
        return this.f۱۱۳۹۱s;
    }

    public G getSharedDrawScope() {
        return this.f۱۱۳۷۴j;
    }

    public boolean getShowLayoutBounds() {
        return this.f۱۱۳۴۸I;
    }

    public j0 getSnapshotObserver() {
        return this.f۱۱۳۴۷H;
    }

    public P0 getSoftwareKeyboardController() {
        return this.f۱۱۳۷۷k0;
    }

    public B getTextInputService() {
        return this.f۱۱۳۷۳i0;
    }

    public Q0 getTextToolbar() {
        return this.f۱۱۳۹۲s0;
    }

    public T0 getViewConfiguration() {
        return this.f۱۱۳۵۴O;
    }

    public final C۰۸۳۰l getViewTreeOwners() {
        return (C۰۸۳۰l) this.f۱۱۳۶۵c0.getValue();
    }

    public Z0 getWindowInfo() {
        return this.f۱۱۳۸۴o;
    }

    public final g0 k(p۰۴۱l2.e eVar, p۰۴۱l2.a aVar, p۰۰۹d0.b bVar) {
        Reference referencePoll;
        J.d dVar;
        Object obj;
        if (bVar != null) {
            return new C۰۸۴۶t0(bVar, null, this, eVar, aVar);
        }
        do {
            s sVar = this.f۱۱۳۹۸v0;
            referencePoll = ((ReferenceQueue) sVar.f۱۲۳۰۶j).poll();
            dVar = (J.d) sVar.f۱۲۳۰۵i;
            if (referencePoll != null) {
                dVar.n(referencePoll);
            }
        } while (referencePoll != null);
        do {
            if (!dVar.m()) {
                obj = null;
                break;
            }
            obj = ((Reference) dVar.o(dVar.f۴۰۱۵j - 1)).get();
        } while (obj == null);
        g0 g0Var = (g0) obj;
        if (g0Var != null) {
            g0Var.b(eVar, aVar);
            return g0Var;
        }
        if (isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            return new C۰۸۴۶t0(getGraphicsContext().b(), getGraphicsContext(), this, eVar, aVar);
        }
        if (isHardwareAccelerated() && this.f۱۱۳۶۳a0) {
            try {
                return new J0(this, eVar, aVar);
            } catch (Throwable unused) {
                this.f۱۱۳۶۳a0 = false;
            }
        }
        if (this.f۱۱۳۵۰K == null) {
            if (!V0.f۱۱۱۶۲z) {
                M.C(new View(getContext()));
            }
            C۰۸۴۱q0 r10 = V0.f۱۱۱۵۸A ? new C۰۸۴۱q0(getContext()) : new W0(getContext());
            this.f۱۱۳۵۰K = r10;
            addView(r10, -1);
        }
        C۰۸۴۱q0 r3 = this.f۱۱۳۵۰K;
        j.c(r3);
        return new V0(this, r3, eVar, aVar);
    }

    public final int m(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.f۱۱۳۵۸S;
        removeCallbacks(this.f۱۱۴۰۲x0);
        try {
            this.f۱۱۳۶۰U = AnimationUtils.currentAnimationTimeMillis();
            this.f۱۱۳۳۹B0.a(this, fArr);
            M.s(fArr, this.f۱۱۳۵۹T);
            long jB = p۰۰۱a0.E.b(X.d.g(motionEvent.getX(), motionEvent.getY()), fArr);
            this.f۱۱۳۶۲W = X.d.g(motionEvent.getRawX() - Z.c.d(jB), motionEvent.getRawY() - Z.c.e(jB));
            boolean z3 = true;
            this.f۱۱۳۶۱V = true;
            t(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.f۱۱۳۹۴t0;
                boolean z4 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                F f3 = this.C;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            f3.f();
                        } else if (motionEvent2.getActionMasked() != 10 && z4) {
                            H(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                boolean z5 = motionEvent.getToolType(0) == 3;
                if (!z4 && z5 && actionMasked2 != 3 && actionMasked2 != 9 && q(motionEvent)) {
                    H(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.f۱۱۳۹۴t0;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.f۱۱۳۹۴t0;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    d dVar = this.f۱۱۳۳۸B;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            dVar.f۹۲۲۱c.delete(pointerId);
                            dVar.f۹۲۲۰b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.f۱۱۳۹۴t0;
                        float x3 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.f۱۱۳۹۴t0;
                        boolean z6 = (x3 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.f۱۱۳۹۴t0;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z3 = false;
                        }
                        if (z6 || z3) {
                            if (pointerId >= 0) {
                                dVar.f۹۲۲۱c.delete(pointerId);
                                dVar.f۹۲۲۰b.delete(pointerId);
                            }
                            ((p۰۴۳m0.g) ((C۰۱۷۲l) f3.f۷۲۹c).f۲۴۴۲c).f۹۲۳۴a.h();
                        }
                    }
                }
                this.f۱۱۳۹۴t0 = MotionEvent.obtainNoHistory(motionEvent);
                int iG = G(motionEvent);
                Trace.endSection();
                this.f۱۱۳۶۱V = false;
                return iG;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.f۱۱۳۶۱V = false;
            throw th2;
        }
    }

    public final void o(E e3) {
        int i3 = 0;
        this.f۱۱۳۵۳N.p(e3, false);
        J.d dVarV = e3.v();
        int i4 = dVarV.f۴۰۱۵j;
        if (i4 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            do {
                o((E) objArr[i3]);
                i3++;
            } while (i3 < i4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC۰۵۰۶t r3;
        C۰۵۰۸v r4;
        InterfaceC۰۵۰۶t r5;
        InterfaceC۰۵۰۶t r6;
        a aVar;
        super.onAttachedToWindow();
        this.f۱۱۳۸۴o.f۱۱۲۰۴a.setValue(Boolean.valueOf(hasWindowFocus()));
        o(getRoot());
        n(getRoot());
        getSnapshotObserver().f۱۰۷۰۰a.d();
        if (h() && (aVar = this.f۱۱۳۴۳E) != null) {
            U.f.f۶۵۲۴a.a(aVar);
        }
        InterfaceC۰۵۰۶t r7 = J.g(this);
        p۰۸۱x1.f fVarE = p۰۶۹u0.a.e(this);
        C۰۸۳۰l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (r7 != null && fVarE != null && (r7 != (r6 = viewTreeOwners.f۱۱۲۸۵a) || fVarE != r6))) {
            if (r7 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (fVarE == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (r3 = viewTreeOwners.f۱۱۲۸۵a) != null && (r4 = r3.e()) != null) {
                r4.f(this);
            }
            r7.e().a(this);
            C۰۸۳۰l r8 = new C۰۸۳۰l(r7, fVarE);
            set_viewTreeOwners(r8);
            c cVar = this.f۱۱۳۶۶d0;
            if (cVar != null) {
                cVar.i(r8);
            }
            this.f۱۱۳۶۶d0 = null;
        }
        int i3 = isInTouchMode() ? 1 : 2;
        p۰۳۲j0.c cVar2 = this.f۱۱۳۸۸q0;
        cVar2.getClass();
        cVar2.f۸۶۶۷a.setValue(new p۰۳۲j0.a(i3));
        C۰۸۳۰l viewTreeOwners2 = getViewTreeOwners();
        C۰۵۰۸v r9 = (viewTreeOwners2 == null || (r5 = viewTreeOwners2.f۱۱۲۸۵a) == null) ? null : r5.e();
        if (r9 == null) {
            Y0.d.S("No lifecycle owner exists");
            throw null;
        }
        r9.a(this);
        r9.a(this.f۱۱۳۹۵u);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f۱۱۳۶۷e0);
        getViewTreeObserver().addOnScrollChangedListener(this.f۱۱۳۶۸f0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f۱۱۳۶۹g0);
        if (Build.VERSION.SDK_INT >= 31) {
            I.f۱۱۰۷۸a.b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        T.s sVar = (T.s) this.f۱۱۳۷۵j0.get();
        T t3 = (T) (sVar != null ? sVar.f۶۴۸۵b : null);
        if (t3 == null) {
            return this.f۱۱۳۷۱h0.f۲۹۳۲d;
        }
        T.s sVar2 = (T.s) t3.f۱۱۱۵۳k.get();
        C۰۸۵۰v0 r3 = (C۰۸۵۰v0) (sVar2 != null ? sVar2.f۶۴۸۵b : null);
        return r3 != null && (r3.f۱۱۴۳۵e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(p۰۰۰a.a.e(getContext()));
        int i3 = Build.VERSION.SDK_INT;
        if ((i3 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f۱۱۳۸۳n0) {
            this.f۱۱۳۸۳n0 = i3 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(p۰۰۰a.a.R(getContext()));
        }
        this.f۱۱۳۴۱D.i(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0118  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection qVar;
        int i3;
        int i4;
        T.s sVar = (T.s) this.f۱۱۳۷۵j0.get();
        InputConnection inputConnection = null;
        T t3 = (T) (sVar != null ? sVar.f۶۴۸۵b : null);
        if (t3 != null) {
            T.s sVar2 = (T.s) t3.f۱۱۱۵۳k.get();
            C۰۸۵۰v0 r3 = (C۰۸۵۰v0) (sVar2 != null ? sVar2.f۶۴۸۵b : null);
            if (r3 != null) {
                synchronized (r3.f۱۱۴۳۳c) {
                    if (!r3.f۱۱۴۳۵e) {
                        A a3 = r3.f۱۱۴۳۱a.a(editorInfo);
                        C۰۷۶۶a r4 = new C۰۷۶۶a(10, r3);
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 34) {
                            qVar = new r(a3, r4);
                        } else {
                            qVar = i5 >= 25 ? new H0.q(a3, r4) : new H0.p(a3, r4);
                        }
                        inputConnection = qVar;
                        r3.f۱۱۴۳۴d.b(new WeakReference(inputConnection));
                    }
                }
            }
            return inputConnection;
        }
        D d3 = this.f۱۱۳۷۱h0;
        if (!d3.f۲۹۳۲d) {
            return null;
        }
        m mVar = d3.f۲۹۳۶h;
        H0.A a4 = d3.f۲۹۳۵g;
        int i6 = mVar.f۲۹۹۳e;
        boolean zA = l.a(i6, 1);
        boolean z3 = mVar.f۲۹۸۹a;
        int i7 = 0;
        if (zA) {
            if (z3) {
                i7 = 6;
            }
        } else if (l.a(i6, 0)) {
            i7 = 1;
        } else if (l.a(i6, 2)) {
            i7 = 2;
        } else if (l.a(i6, 6)) {
            i7 = 5;
        } else if (l.a(i6, 5)) {
            i7 = 7;
        } else if (l.a(i6, 3)) {
            i7 = 3;
        } else if (l.a(i6, 4)) {
            i7 = 4;
        } else {
            if (!l.a(i6, 7)) {
                throw new IllegalStateException("invalid ImeAction".toString());
            }
            i7 = 6;
        }
        editorInfo.imeOptions = i7;
        int i8 = mVar.f۲۹۹۲d;
        if (H0.o.a(i8, 1)) {
            editorInfo.inputType = 1;
        } else if (H0.o.a(i8, 2)) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (H0.o.a(i8, 3)) {
            editorInfo.inputType = 2;
        } else if (H0.o.a(i8, 4)) {
            editorInfo.inputType = 3;
        } else {
            if (H0.o.a(i8, 5)) {
                i3 = 17;
            } else if (H0.o.a(i8, 6)) {
                i3 = 33;
            } else if (H0.o.a(i8, 7)) {
                i3 = 129;
            } else if (H0.o.a(i8, 8)) {
                i3 = 18;
            } else {
                if (!H0.o.a(i8, 9)) {
                    throw new IllegalStateException("Invalid Keyboard Type".toString());
                }
                i3 = 8194;
            }
            editorInfo.inputType = i3;
        }
        if (!z3) {
            int i9 = editorInfo.inputType;
            if ((i9 & 1) == 1) {
                editorInfo.inputType = i9 | 131072;
                if (l.a(mVar.f۲۹۹۳e, 1)) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int i10 = mVar.f۲۹۹۰b;
            if (H0.n.a(i10, 1)) {
                i4 = editorInfo.inputType | 4096;
            } else if (H0.n.a(i10, 2)) {
                i4 = editorInfo.inputType | 8192;
            } else if (H0.n.a(i10, 3)) {
                i4 = editorInfo.inputType | 16384;
            } else if (mVar.f۲۹۹۱c) {
                editorInfo.inputType |= 32768;
            }
            editorInfo.inputType = i4;
            if (mVar.f۲۹۹۱c) {
                editorInfo.inputType |= 32768;
            }
        }
        long j3 = a4.f۲۹۲۰b;
        int i11 = I.f۴۳۷c;
        editorInfo.initialSelStart = (int) (j3 >> 32);
        editorInfo.initialSelEnd = (int) (j3 & 4294967295L);
        Y0.d.M(editorInfo, a4.f۲۹۱۹a.f۴۶۳a);
        editorInfo.imeOptions |= 33554432;
        if (p۰۴۰l1.i.c()) {
            p۰۴۰l1.i.a().g(editorInfo);
        }
        w wVar = new w(d3.f۲۹۳۵g, new B.X(d3), d3.f۲۹۳۶h.f۲۹۹۱c);
        d3.f۲۹۳۷i.add(new WeakReference(wVar));
        return wVar;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        V.c cVar = this.f۱۱۳۹۵u;
        cVar.getClass();
        V.a.f۶۵۵۰a.b(cVar, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a aVar;
        InterfaceC۰۵۰۶t r3;
        super.onDetachedFromWindow();
        R.u uVar = getSnapshotObserver().f۱۰۷۰۰a;
        E1.n nVar = uVar.f۶۳۵۶g;
        if (nVar != null) {
            nVar.a();
        }
        uVar.b();
        C۰۸۳۰l viewTreeOwners = getViewTreeOwners();
        C۰۵۰۸v r4 = (viewTreeOwners == null || (r3 = viewTreeOwners.f۱۱۲۸۵a) == null) ? null : r3.e();
        if (r4 == null) {
            Y0.d.S("No lifecycle owner exists");
            throw null;
        }
        r4.f(this.f۱۱۳۹۵u);
        r4.f(this);
        if (h() && (aVar = this.f۱۱۳۴۳E) != null) {
            U.f.f۶۵۲۴a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f۱۱۳۶۷e0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f۱۱۳۶۸f0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f۱۱۳۶۹g0);
        if (Build.VERSION.SDK_INT >= 31) {
            I.f۱۱۰۷۸a.a(this);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z3, int i3, Rect rect) {
        super.onFocusChanged(z3, i3, rect);
        if (z3 || hasFocus()) {
            return;
        }
        b bVar = (b) getFocusOwner();
        B.T t3 = bVar.f۷۲۱۱h;
        boolean z4 = t3.f۲۱۵b;
        Y.s sVar = bVar.f۷۲۰۹f;
        if (z4) {
            Y.d.e(sVar, true, true);
            return;
        }
        try {
            t3.f۲۱۵b = true;
            Y.d.e(sVar, true, true);
        } finally {
            B.T.b(t3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        this.f۱۱۳۵۳N.j(this.f۱۱۳۳۷A0);
        this.f۱۱۳۵۱L = null;
        J();
        if (this.f۱۱۳۴۹J != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i5 - i3, i6 - i4);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        T t3 = this.f۱۱۳۵۳N;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                o(getRoot());
            }
            long j3 = j(i3);
            long j4 = j(i4);
            long jC = p۰۳۶k0.c.c((int) (j3 >>> 32), (int) (j3 & 4294967295L), (int) (j4 >>> 32), (int) (4294967295L & j4));
            N0.a aVar = this.f۱۱۳۵۱L;
            if (aVar == null) {
                this.f۱۱۳۵۱L = new N0.a(jC);
                this.f۱۱۳۵۲M = false;
            } else if (!N0.a.b(aVar.f۴۵۹۱a, jC)) {
                this.f۱۱۳۵۲M = true;
            }
            t3.q(jC);
            t3.l();
            setMeasuredDimension(getRoot().f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۰۴۴h, getRoot().f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۰۴۵i);
            if (this.f۱۱۳۴۹J != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۰۴۴h, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۰۴۵i, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i3) {
        a aVar;
        if (!h() || viewStructure == null || (aVar = this.f۱۱۳۴۳E) == null) {
            return;
        }
        U.c cVar = U.c.f۶۵۲۲a;
        g gVar = aVar.f۶۵۲۰b;
        int iA = cVar.a(viewStructure, gVar.f۶۵۲۵a.size());
        for (Map.Entry entry : gVar.f۶۵۲۵a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            p۰۳۸l.H.h(entry.getValue());
            ViewStructure viewStructureB = cVar.b(viewStructure, iA);
            if (viewStructureB != null) {
                U.e eVar = U.e.f۶۵۲۳a;
                AutofillId autofillIdA = eVar.a(viewStructure);
                j.c(autofillIdA);
                eVar.g(viewStructureB, autofillIdA, iIntValue);
                cVar.d(viewStructureB, iIntValue, aVar.f۶۵۱۹a.getContext().getPackageName(), null, null);
                eVar.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        N0.k kVar;
        if (this.f۱۱۳۷۲i) {
            N0.k kVar2 = N0.k.f۴۶۰۷h;
            if (i3 != 0) {
                kVar = i3 != 1 ? null : N0.k.f۴۶۰۸i;
            } else {
                kVar = kVar2;
            }
            if (kVar != null) {
                kVar2 = kVar;
            }
            setLayoutDirection(kVar2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.f۱۱۳۴۲D0) == null) {
            return;
        }
        kVar.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        V.c cVar = this.f۱۱۳۹۵u;
        cVar.getClass();
        V.a.f۶۵۵۰a.c(cVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        boolean zA;
        this.f۱۱۳۸۴o.f۱۱۲۰۴a.setValue(Boolean.valueOf(z3));
        this.f۱۱۳۴۰C0 = true;
        super.onWindowFocusChanged(z3);
        if (!z3 || getShowLayoutBounds() == (zA = C۰۸۴۸u0.a())) {
            return;
        }
        setShowLayoutBounds(zA);
        n(getRoot());
    }

    public final boolean q(MotionEvent motionEvent) {
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        return 0.0f <= x3 && x3 <= ((float) getWidth()) && 0.0f <= y3 && y3 <= ((float) getHeight());
    }

    public final boolean r(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f۱۱۳۹۴t0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i3, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int iOrdinal = ((b) getFocusOwner()).f۷۲۰۹f.J0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return super.requestFocus(i3, rect);
        }
        if (iOrdinal != 3) {
            throw new B1.c();
        }
        if (isInTouchMode()) {
            return false;
        }
        Y.b bVarK = Y.d.K(i3);
        int i4 = bVarK != null ? bVarK.f۶۷۱۱a : 7;
        Boolean boolC = ((b) getFocusOwner()).c(i4, rect != null ? new Z.d(rect.left, rect.top, rect.right, rect.bottom) : null, new Y.i(i4, 1));
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public final long s(long j3) {
        C();
        long jB = p۰۰۱a0.E.b(j3, this.f۱۱۳۵۸S);
        return X.d.g(Z.c.d(this.f۱۱۳۶۲W) + Z.c.d(jB), Z.c.e(this.f۱۱۳۶۲W) + Z.c.e(jB));
    }

    public void setAccessibilityEventBatchIntervalMillis(long j3) {
        this.f۱۱۳۹۳t.f۱۱۰۴۷h = j3;
    }

    public final void setConfigurationChangeObserver(c cVar) {
        this.f۱۱۳۴۱D = cVar;
    }

    public final void setContentCaptureManager$ui_release(V.c cVar) {
        this.f۱۱۳۹۵u = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void setCoroutineContext(i iVar) {
        int i3;
        int i4;
        this.f۱۱۳۸۰m = iVar;
        p pVar = (p) getRoot().C.f۲۸۵۶f;
        if (pVar instanceof C) {
            ((C) pVar).K0();
        }
        p pVar2 = pVar.f۶۴۷۰h;
        if (!pVar2.f۶۴۸۲t) {
            Y0.d.R("visitSubtree called on an unattached node");
            throw null;
        }
        p pVar3 = pVar2.f۶۴۷۵m;
        E eT = AbstractC۰۷۷۲g.t(pVar);
        int[] iArrCopyOf = new int[16];
        J.d[] dVarArr = new J.d[16];
        int i5 = 0;
        while (eT != null) {
            if (pVar3 == null) {
                pVar3 = (p) eT.C.f۲۸۵۶f;
            }
            if ((pVar3.f۶۴۷۳k & 16) != 0) {
                while (pVar3 != null) {
                    if ((pVar3.f۶۴۷۲j & 16) != 0) {
                        ?? F3 = pVar3;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof m0) {
                                m0 m0Var = (m0) F3;
                                if (m0Var instanceof C) {
                                    ((C) m0Var).K0();
                                }
                            } else if ((F3.f۶۴۷۲j & 16) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                p pVar4 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                int i6 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar4 != null) {
                                    if ((pVar4.f۶۴۷۲j & 16) != 0) {
                                        i6++;
                                        dVar = dVar;
                                        if (i6 == 1) {
                                            F3 = pVar4;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new J.d(new p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.b(F3);
                                                F3 = 0;
                                            }
                                            dVar.b(pVar4);
                                        }
                                    }
                                    pVar4 = pVar4.f۶۴۷۵m;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i6 == 1) {
                                }
                            }
                            F3 = AbstractC۰۷۷۲g.f(dVar);
                        }
                    }
                    pVar3 = pVar3.f۶۴۷۵m;
                }
            }
            J.d dVarV = eT.v();
            if (!dVarV.l()) {
                if (i5 >= iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                    j.e(iArrCopyOf, "copyOf(this, newSize)");
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    j.e(objArrCopyOf, "copyOf(this, newSize)");
                    dVarArr = (J.d[]) objArrCopyOf;
                }
                iArrCopyOf[i5] = dVarV.f۴۰۱۵j - 1;
                dVarArr[i5] = dVarV;
                i5++;
            }
            if (i5 <= 0 || (i4 = iArrCopyOf[(i3 = i5 - 1)]) < 0) {
                eT = null;
            } else {
                if (i5 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()".toString());
                }
                J.d dVar2 = dVarArr[i3];
                j.c(dVar2);
                if (i4 > 0) {
                    iArrCopyOf[i3] = iArrCopyOf[i3] - 1;
                } else if (i4 == 0) {
                    dVarArr[i3] = null;
                    i5--;
                }
                eT = (E) dVar2.f۴۰۱۳h[i4];
            }
            pVar3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j3) {
        this.f۱۱۳۶۰U = j3;
    }

    public final void setOnViewTreeOwnersAvailable(c cVar) {
        C۰۸۳۰l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.i(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f۱۱۳۶۶d0 = cVar;
    }

    public void setShowLayoutBounds(boolean z3) {
        this.f۱۱۳۴۸I = z3;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(boolean z3) {
        r rVar;
        T t3 = this.f۱۱۳۵۳N;
        if (t3.f۱۰۶۰۴b.E() || ((J.d) t3.f۱۰۶۰۷e.f۱۲۳۰۵i).m()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z3) {
                try {
                    rVar = this.f۱۱۳۳۷A0;
                } finally {
                    Trace.endSection();
                }
            } else {
                rVar = null;
            }
            if (t3.j(rVar)) {
                requestLayout();
            }
            t3.a(false);
        }
    }

    public final void u(E e3, long j3) {
        T t3 = this.f۱۱۳۵۳N;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            t3.k(e3, j3);
            if (!t3.f۱۰۶۰۴b.E()) {
                t3.a(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void v(g0 g0Var, boolean z3) {
        ArrayList arrayList = this.f۱۱۴۰۳y;
        if (!z3) {
            if (this.f۱۱۳۳۶A) {
                return;
            }
            arrayList.remove(g0Var);
            ArrayList arrayList2 = this.f۱۱۴۰۵z;
            if (arrayList2 != null) {
                arrayList2.remove(g0Var);
                return;
            }
            return;
        }
        if (!this.f۱۱۳۳۶A) {
            arrayList.add(g0Var);
            return;
        }
        ArrayList arrayList3 = this.f۱۱۴۰۵z;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f۱۱۴۰۵z = arrayList3;
        }
        arrayList3.add(g0Var);
    }

    public final void w() {
        if (this.f۱۱۳۴۵F) {
            R.u uVar = getSnapshotObserver().f۱۰۷۰۰a;
            synchronized (uVar.f۶۳۵۵f) {
                try {
                    J.d dVar = uVar.f۶۳۵۵f;
                    int i3 = dVar.f۴۰۱۵j;
                    int i4 = 0;
                    for (int i5 = 0; i5 < i3; i5++) {
                        R.t tVar = (R.t) dVar.f۴۰۱۳h[i5];
                        tVar.e();
                        if (!(tVar.f۶۳۴۳f.f۸۶۵۲e != 0)) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr = dVar.f۴۰۱۳h;
                            objArr[i5 - i4] = objArr[i5];
                        }
                    }
                    int i6 = i3 - i4;
                    Z1.m.f0(dVar.f۴۰۱۳h, i6, i3);
                    dVar.f۴۰۱۵j = i6;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f۱۱۳۴۵F = false;
        }
        C۰۸۱۱b0 r3 = this.f۱۱۳۴۹J;
        if (r3 != null) {
            i(r3);
        }
        while (this.f۱۱۴۰۰w0.m()) {
            int i7 = this.f۱۱۴۰۰w0.f۴۰۱۵j;
            for (int i8 = 0; i8 < i7; i8++) {
                Object[] objArr2 = this.f۱۱۴۰۰w0.f۴۰۱۳h;
                p۰۴۱l2.a aVar = (p۰۴۱l2.a) objArr2[i8];
                objArr2[i8] = null;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            this.f۱۱۴۰۰w0.p(0, i7);
        }
    }

    public final Z.d x() {
        if (isFocused()) {
            Y.s sVarG = Y.d.g(((b) getFocusOwner()).f۷۲۰۹f);
            if (sVarG != null) {
                return Y.d.j(sVarG);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return Y.d.d(viewFindFocus);
        }
        return null;
    }

    public final void y(E e3) {
        E e4 = this.f۱۱۳۹۳t;
        e4.f۱۱۰۶۴y = true;
        if (e4.r()) {
            e4.t(e3);
        }
        V.c cVar = this.f۱۱۳۹۵u;
        cVar.f۶۵۶۳o = true;
        if (cVar.h() && cVar.f۶۵۶۴p.add(e3)) {
            cVar.f۶۵۶۵q.j(Y1.n.f۶۷۷۲a);
        }
    }

    public final void z(E e3, boolean z3, boolean z4, boolean z5) {
        E eS;
        E eS2;
        p۰۶۲s0.J j3;
        p۰۶۲s0.F f3;
        T t3 = this.f۱۱۳۵۳N;
        if (z3) {
            t3.getClass();
            if (e3.f۱۰۴۸۲j == null) {
                Y0.d.R("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
                throw null;
            }
            N n3 = e3.f۱۰۴۷۰D;
            int iC = AbstractC۰۶۲۱j.c(n3.f۱۰۵۶۸c);
            if (iC != 0) {
                if (iC == 1) {
                    return;
                }
                if (iC != 2 && iC != 3) {
                    if (iC != 4) {
                        throw new B1.c();
                    }
                    if (n3.f۱۰۵۷۲g && !z4) {
                        return;
                    }
                    n3.f۱۰۵۷۲g = true;
                    n3.f۱۰۵۶۹d = true;
                    if (e3.f۱۰۴۷۷K) {
                        return;
                    }
                    boolean zA = j.a(e3.F(), Boolean.TRUE);
                    s sVar = t3.f۱۰۶۰۴b;
                    if ((zA || (n3.f۱۰۵۷۲g && (e3.q() == 1 || !((j3 = n3.f۱۰۵۸۴s) == null || (f3 = j3.f۱۰۵۳۲y) == null || !f3.f())))) && ((eS = e3.s()) == null || !eS.f۱۰۴۷۰D.f۱۰۵۷۲g)) {
                        sVar.p(e3, true);
                    } else if ((e3.E() || T.h(e3)) && ((eS2 = e3.s()) == null || !eS2.f۱۰۴۷۰D.f۱۰۵۶۹d)) {
                        sVar.p(e3, false);
                    }
                    if (t3.f۱۰۶۰۶d || !z5) {
                        return;
                    }
                }
            }
            t3.f۱۰۶۱۰h.b(new p۰۶۲s0.S(e3, true, z4));
            return;
        }
        if (!t3.p(e3, z4) || !z5) {
            return;
        }
        E(e3);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3) {
        j.c(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i3, layoutParams, true);
    }

    public C۰۸۲۰g getAccessibilityManager() {
        return this.f۱۱۳۹۷v;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, int i4) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i3;
        layoutParamsGenerateDefaultLayoutParams.height = i4;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i3, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @Y1.a
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
