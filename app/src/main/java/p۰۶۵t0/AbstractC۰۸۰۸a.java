package p۰۶۵t0;

import A2.y;
import B2.e;
import E.C۰۱۳۶z0;
import H.AbstractC۰۲۱۰s;
import H.B0;
import H.C۰۲۰۲n0;
import H.C۰۲۰۷q;
import H.EnumC۰۲۱۷v0;
import H.U;
import H.X;
import H.Y;
import P.a;
import T.b;
import T.r;
import Y0.d;
import Y1.k;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.J;
import c2.i;
import c2.j;
import com.youdidking.nightlineng.R;
import java.lang.ref.WeakReference;
import p۰۴۵m2.u;
import p۰۷۸w2.AbstractC۰۸۵۹a;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.F;
import p۰۷۸w2.h0;
import p۰۷۸w2.n0;

/* JADX INFO: renamed from: t0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۰۸a extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f۱۱۱۹۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IBinder f۱۱۱۹۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p1 f۱۱۱۹۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AbstractC۰۲۱۰s f۱۱۱۹۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C۰۱۳۶z0 f۱۱۱۹۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۱۱۱۹۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۱۱۲۰۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f۱۱۲۰۱o;

    public /* synthetic */ AbstractC۰۸۰۸a(Context context) {
        this(context, null, 0);
    }

    private final void setParentContext(AbstractC۰۲۱۰s r3) {
        if (this.f۱۱۱۹۷k != r3) {
            this.f۱۱۱۹۷k = r3;
            if (r3 != null) {
                this.f۱۱۱۹۴h = null;
            }
            p1 p1Var = this.f۱۱۱۹۶j;
            if (p1Var != null) {
                p1Var.a();
                this.f۱۱۱۹۶j = null;
                if (isAttachedToWindow()) {
                    e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f۱۱۱۹۵i != iBinder) {
            this.f۱۱۱۹۵i = iBinder;
            this.f۱۱۱۹۴h = null;
        }
    }

    public abstract void a(int i3, C۰۲۰۷q r3);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i3, layoutParams);
    }

    public final void b() {
        if (this.f۱۱۲۰۰n) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f۱۱۱۹۷k == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
        }
        e();
    }

    public final void d() {
        p1 p1Var = this.f۱۱۱۹۶j;
        if (p1Var != null) {
            p1Var.a();
        }
        this.f۱۱۱۹۶j = null;
        requestLayout();
    }

    public final void e() {
        if (this.f۱۱۱۹۶j == null) {
            try {
                this.f۱۱۲۰۰n = true;
                this.f۱۱۱۹۶j = r1.a(this, h(), new a(-656146368, new y(16, this), true));
            } finally {
                this.f۱۱۲۰۰n = false;
            }
        }
    }

    public void f(boolean z3, int i3, int i4, int i5, int i6) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i5 - i3) - getPaddingRight(), (i6 - i4) - getPaddingBottom());
        }
    }

    public void g(int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i3, i4);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i3)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i4)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public final boolean getHasComposition() {
        return this.f۱۱۱۹۶j != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f۱۱۱۹۹m;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [H.s] */
    /* JADX WARN: Type inference failed for: r1v1, types: [H.s] */
    /* JADX WARN: Type inference failed for: r1v18, types: [H.B0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [H.s] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v35 */
    public final AbstractC۰۲۱۰s h() {
        i iVar;
        C۰۲۰۲n0 r5;
        AbstractC۰۲۱۰s r3;
        int i3 = 2;
        ?? B3 = this.f۱۱۱۹۷k;
        if (B3 == 0) {
            B3 = l1.b(this);
            if (B3 == 0) {
                ViewParent parent = getParent();
                B3 = B3;
                while (B3 == 0 && (parent instanceof View)) {
                    AbstractC۰۲۱۰s r4 = l1.b((View) parent);
                    parent = parent.getParent();
                    B3 = r4;
                }
            }
            if (B3 != 0) {
                ?? r6 = (!(B3 instanceof B0) || ((EnumC۰۲۱۷v0) ((B0) B3).f۲۵۷۹r.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۸۸i) > 0) ? B3 : 0;
                if (r6 != 0) {
                    this.f۱۱۱۹۴h = new WeakReference(r6);
                }
            } else {
                B3 = 0;
            }
            if (B3 == 0) {
                WeakReference weakReference = this.f۱۱۱۹۴h;
                if (weakReference == null || (r3 = (AbstractC۰۲۱۰s) weakReference.get()) == null) {
                    B3 = 0;
                } else {
                    boolean z3 = r3 instanceof B0;
                    B3 = r3;
                    if (z3) {
                        int iCompareTo = ((EnumC۰۲۱۷v0) ((B0) r3).f۲۵۷۹r.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۸۸i);
                        B3 = r3;
                        if (iCompareTo <= 0) {
                            B3 = 0;
                        }
                    }
                }
                if (B3 == 0) {
                    if (!isAttachedToWindow()) {
                        d.R("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC۰۲۱۰s r7 = l1.b(view);
                    if (r7 == null) {
                        ((b1) d1.f۱۱۲۲۱a.get()).getClass();
                        i iVar2 = j.f۷۹۱۸h;
                        k kVar = X.f۱۱۱۷۹t;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            iVar = (i) X.f۱۱۱۷۹t.getValue();
                        } else {
                            iVar = (i) X.f۱۱۱۸۰u.get();
                            if (iVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread".toString());
                            }
                        }
                        i iVarK = iVar.k(iVar2);
                        Y y3 = (Y) iVarK.O(X.f۲۷۲۲i);
                        if (y3 != null) {
                            r5 = new C۰۲۰۲n0(y3);
                            U u3 = (U) r5.f۲۷۸۰j;
                            synchronized (u3.f۲۷۰۰b) {
                                u3.f۲۶۹۹a = false;
                            }
                        } else {
                            r5 = null;
                        }
                        u uVar = new u();
                        i iVar3 = (r) iVarK.O(b.f۶۴۵۶w);
                        if (iVar3 == null) {
                            iVar3 = new C۰۸۵۸z0();
                            uVar.f۹۳۱۲h = iVar3;
                        }
                        if (r5 != null) {
                            iVar2 = r5;
                        }
                        i iVarK2 = iVarK.k(iVar2).k(iVar3);
                        B0 b3 = new B0(iVarK2);
                        synchronized (b3.f۲۵۶۳b) {
                            b3.f۲۵۷۸q = true;
                        }
                        e eVarA = AbstractC۰۸۸۳z.a(iVarK2);
                        InterfaceC۰۵۰۶t r8 = J.g(view);
                        C۰۵۰۸v r9 = r8 != null ? r8.e() : null;
                        if (r9 == null) {
                            d.S("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new e1(view, b3));
                        r9.a(new i1(eVarA, r5, b3, uVar, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, b3);
                        Handler handler = view.getHandler();
                        int i4 = p۰۸۲x2.e.f۱۲۱۵۹a;
                        i iVar4 = new p۰۸۲x2.d(handler, "windowRecomposer cleanup", false).f۱۲۱۵۸m;
                        c1 c1Var = new c1(b3, view, null);
                        if ((2 & 1) != 0) {
                            iVar4 = j.f۷۹۱۸h;
                        }
                        int i5 = (2 & 2) != 0 ? 1 : 0;
                        i iVarH = AbstractC۰۸۸۳z.h(j.f۷۹۱۸h, iVar4, true);
                        D2.d dVar = F.f۱۱۶۷۶a;
                        if (iVarH != dVar && iVarH.O(c2.e.f۷۹۱۶h) == null) {
                            iVarH = iVarH.k(dVar);
                        }
                        if (i5 == 0) {
                            throw null;
                        }
                        AbstractC۰۸۵۹a h0Var = i5 == 2 ? new h0(iVarH, c1Var) : new n0(iVarH, true);
                        h0Var.h0(i5, h0Var, c1Var);
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC۰۸۵۱w(i3, h0Var));
                        B3 = b3;
                    } else {
                        if (!(r7 instanceof B0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer".toString());
                        }
                        B3 = (B0) r7;
                    }
                    ?? r10 = ((EnumC۰۲۱۷v0) B3.f۲۵۷۹r.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۸۸i) > 0 ? B3 : 0;
                    if (r10 != 0) {
                        this.f۱۱۱۹۴h = new WeakReference(r10);
                    }
                }
            }
        }
        return B3;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f۱۱۲۰۱o || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        f(z3, i3, i4, i5, i6);
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        e();
        g(i3, i4);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i3);
    }

    public final void setParentCompositionContext(AbstractC۰۲۱۰s r3) {
        setParentContext(r3);
    }

    public final void setShowLayoutBounds(boolean z3) {
        this.f۱۱۱۹۹m = z3;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C۰۸۴۵t) ((p۰۶۲s0.h0) childAt)).setShowLayoutBounds(z3);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z3) {
        super.setTransitionGroup(z3);
        this.f۱۱۲۰۱o = true;
    }

    public final void setViewCompositionStrategy(S0 s3) {
        C۰۱۳۶z0 r3 = this.f۱۱۱۹۸l;
        if (r3 != null) {
            r3.invoke();
        }
        ((M) s3).getClass();
        ViewOnAttachStateChangeListenerC۰۸۵۱w r4 = new ViewOnAttachStateChangeListenerC۰۸۵۱w(1, this);
        addOnAttachStateChangeListener(r4);
        B.r rVar = new B.r(12);
        X.k.A(this).f۸۰۹۱a.add(rVar);
        this.f۱۱۱۹۸l = new C۰۱۳۶z0(this, r4, rVar, 8);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractC۰۸۰۸a(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC۰۸۵۱w r3 = new ViewOnAttachStateChangeListenerC۰۸۵۱w(1, this);
        addOnAttachStateChangeListener(r3);
        B.r rVar = new B.r(12);
        X.k.A(this).f۸۰۹۱a.add(rVar);
        this.f۱۱۱۹۸l = new C۰۱۳۶z0(this, r3, rVar, 8);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3) {
        b();
        super.addView(view, i3);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z3) {
        b();
        return super.addViewInLayout(view, i3, layoutParams, z3);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, int i4) {
        b();
        super.addView(view, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i3, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
