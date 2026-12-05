package Q0;

import E.C۰۰۹۵l0;
import E.C۰۱۰۱n0;
import H.AbstractC۰۲۱۰s;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.H;
import H.X;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.J;
import com.youdidking.nightlineng.R;
import java.util.UUID;
import p۰۶۵t0.AbstractC۰۸۰۸a;

/* JADX INFO: loaded from: classes.dex */
public final class w extends AbstractC۰۸۰۸a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public N0.i f۶۲۴۰A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final H f۶۲۴۱B;
    public final Rect C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final R.u f۶۲۴۲D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Object f۶۲۴۳E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final C۰۱۹۸l0 f۶۲۴۴F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f۶۲۴۵G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int[] f۶۲۴۶H;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p۰۴۱l2.a f۶۲۴۷p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A f۶۲۴۸q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f۶۲۴۹r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f۶۲۵۰s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final y f۶۲۵۱t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final WindowManager f۶۲۵۲u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final WindowManager.LayoutParams f۶۲۵۳v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public z f۶۲۵۴w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public N0.k f۶۲۵۵x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C۰۱۹۸l0 f۶۲۵۶y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C۰۱۹۸l0 f۶۲۵۷z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(p۰۴۱l2.a aVar, A a3, String str, View view, N0.b bVar, z zVar, UUID uuid) {
        super(view.getContext());
        y xVar = Build.VERSION.SDK_INT >= 29 ? new x() : new y();
        this.f۶۲۴۷p = aVar;
        this.f۶۲۴۸q = a3;
        this.f۶۲۴۹r = str;
        this.f۶۲۵۰s = view;
        this.f۶۲۵۱t = xVar;
        Object systemService = view.getContext().getSystemService("window");
        p۰۴۵m2.j.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f۶۲۵۲u = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        A a4 = this.f۶۲۴۸q;
        boolean zB = m.b(view);
        boolean z3 = a4.f۶۱۶۸b;
        int i3 = a4.f۶۱۶۷a;
        if (z3 && zB) {
            i3 |= 8192;
        } else if (z3 && !zB) {
            i3 &= -8193;
        }
        layoutParams.flags = i3;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f۶۲۵۳v = layoutParams;
        this.f۶۲۵۴w = zVar;
        this.f۶۲۵۵x = N0.k.f۴۶۰۷h;
        X x3 = X.f۲۷۲۶m;
        this.f۶۲۵۶y = C۰۱۸۱d.O(null, x3);
        this.f۶۲۵۷z = C۰۱۸۱d.O(null, x3);
        this.f۶۲۴۱B = C۰۱۸۱d.F(new A.h(14, this));
        this.C = new Rect();
        this.f۶۲۴۲D = new R.u(new j(this, 2));
        setId(android.R.id.content);
        J.k(this, J.g(view));
        J.l(this, J.h(view));
        p۰۶۹u0.a.h(this, p۰۶۹u0.a.e(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(bVar.O((float) 8));
        setOutlineProvider(new C۰۱۰۱n0(2));
        this.f۶۲۴۴F = C۰۱۸۱d.O(q.f۶۲۲۳a, x3);
        this.f۶۲۴۶H = new int[2];
    }

    private final p۰۴۱l2.e getContent() {
        return (p۰۴۱l2.e) this.f۶۲۴۴F.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p۰۵۶q0.r getParentLayoutCoordinates() {
        return (p۰۵۶q0.r) this.f۶۲۵۷z.getValue();
    }

    private final void setContent(p۰۴۱l2.e eVar) {
        this.f۶۲۴۴F.setValue(eVar);
    }

    private final void setParentLayoutCoordinates(p۰۵۶q0.r rVar) {
        this.f۶۲۵۷z.setValue(rVar);
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final void a(int i3, C۰۲۰۷q r4) {
        int i4;
        r4.b0(-857613600);
        if ((i3 & 6) == 0) {
            i4 = (r4.i(this) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r4.F()) {
            r4.U();
        } else {
            getContent().invoke(r4, 0);
        }
        C۰۲۱۵u0 r5 = r4.v();
        if (r5 != null) {
            r5.f۲۸۶۳d = new C۰۰۹۵l0(i3, 2, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.f۶۲۴۸q.f۶۱۶۹c) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                p۰۴۱l2.a aVar = this.f۶۲۴۷p;
                if (aVar != null) {
                    aVar.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final void f(boolean z3, int i3, int i4, int i5, int i6) {
        super.f(z3, i3, i4, i5, i6);
        this.f۶۲۴۸q.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f۶۲۵۳v;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.f۶۲۵۱t.getClass();
        this.f۶۲۵۲u.updateViewLayout(this, layoutParams);
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final void g(int i3, int i4) {
        this.f۶۲۴۸q.getClass();
        super.g(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f۶۲۴۱B.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f۶۲۵۳v;
    }

    public final N0.k getParentLayoutDirection() {
        return this.f۶۲۵۵x;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final N0.j m۱getPopupContentSizebOM6tXw() {
        return (N0.j) this.f۶۲۵۶y.getValue();
    }

    public final z getPositionProvider() {
        return this.f۶۲۵۴w;
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f۶۲۴۵G;
    }

    public final String getTestTag() {
        return this.f۶۲۴۹r;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void j(AbstractC۰۲۱۰s r3, p۰۴۱l2.e eVar) {
        setParentCompositionContext(r3);
        setContent(eVar);
        this.f۶۲۴۵G = true;
    }

    public final void k(p۰۴۱l2.a aVar, A a3, String str, N0.k kVar) {
        int i3;
        this.f۶۲۴۷p = aVar;
        this.f۶۲۴۹r = str;
        if (!p۰۴۵m2.j.a(this.f۶۲۴۸q, a3)) {
            a3.getClass();
            WindowManager.LayoutParams layoutParams = this.f۶۲۵۳v;
            this.f۶۲۴۸q = a3;
            boolean zB = m.b(this.f۶۲۵۰s);
            boolean z3 = a3.f۶۱۶۸b;
            int i4 = a3.f۶۱۶۷a;
            if (z3 && zB) {
                i4 |= 8192;
            } else if (z3 && !zB) {
                i4 &= -8193;
            }
            layoutParams.flags = i4;
            this.f۶۲۵۱t.getClass();
            this.f۶۲۵۲u.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = kVar.ordinal();
        if (iOrdinal != 0) {
            i3 = 1;
            if (iOrdinal != 1) {
                throw new B1.c();
            }
        } else {
            i3 = 0;
        }
        super.setLayoutDirection(i3);
    }

    public final void l() {
        p۰۵۶q0.r parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.p()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jX = parentLayoutCoordinates.x();
            long jK = parentLayoutCoordinates.k(0L);
            long j3 = p۰۵۳o2.a.j(Math.round(Z.c.d(jK)), Math.round(Z.c.e(jK)));
            int i3 = (int) (j3 >> 32);
            int i4 = (int) (j3 & 4294967295L);
            N0.i iVar = new N0.i(i3, i4, ((int) (jX >> 32)) + i3, ((int) (jX & 4294967295L)) + i4);
            if (iVar.equals(this.f۶۲۴۰A)) {
                return;
            }
            this.f۶۲۴۰A = iVar;
            n();
        }
    }

    public final void m(p۰۵۶q0.r rVar) {
        setParentLayoutCoordinates(rVar);
        l();
    }

    public final void n() {
        N0.j jVar;
        N0.i iVar = this.f۶۲۴۰A;
        if (iVar == null || (jVar = m۱getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        y yVar = this.f۶۲۵۱t;
        yVar.getClass();
        View view = this.f۶۲۵۰s;
        Rect rect = this.C;
        view.getWindowVisibleDisplayFrame(rect);
        long jM = p۰۰۰a.a.m(rect.right - rect.left, rect.bottom - rect.top);
        p۰۴۵m2.t tVar = new p۰۴۵m2.t();
        tVar.f۹۳۱۱h = 0L;
        this.f۶۲۴۲D.c(this, c.f۶۱۸۵o, new v(tVar, this, iVar, jM, jVar.f۴۶۰۶a));
        WindowManager.LayoutParams layoutParams = this.f۶۲۵۳v;
        long j3 = tVar.f۹۳۱۱h;
        layoutParams.x = (int) (j3 >> 32);
        layoutParams.y = (int) (j3 & 4294967295L);
        if (this.f۶۲۴۸q.f۶۱۷۱e) {
            yVar.a(this, (int) (jM >> 32), (int) (jM & 4294967295L));
        }
        yVar.getClass();
        this.f۶۲۵۲u.updateViewLayout(this, layoutParams);
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f۶۲۴۲D.d();
        if (!this.f۶۲۴۸q.f۶۱۶۹c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f۶۲۴۳E == null) {
            this.f۶۲۴۳E = n.a(this.f۶۲۴۷p);
        }
        n.b(this, this.f۶۲۴۳E);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        R.u uVar = this.f۶۲۴۲D;
        E1.n nVar = uVar.f۶۳۵۶g;
        if (nVar != null) {
            nVar.a();
        }
        uVar.b();
        if (Build.VERSION.SDK_INT >= 33) {
            n.c(this, this.f۶۲۴۳E);
        }
        this.f۶۲۴۳E = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f۶۲۴۸q.f۶۱۷۰d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            p۰۴۱l2.a aVar = this.f۶۲۴۷p;
            if (aVar != null) {
                aVar.invoke();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        p۰۴۱l2.a aVar2 = this.f۶۲۴۷p;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return true;
    }

    public final void setParentLayoutDirection(N0.k kVar) {
        this.f۶۲۵۵x = kVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m۲setPopupContentSizefhxjrPA(N0.j jVar) {
        this.f۶۲۵۶y.setValue(jVar);
    }

    public final void setPositionProvider(z zVar) {
        this.f۶۲۵۴w = zVar;
    }

    public final void setTestTag(String str) {
        this.f۶۲۴۹r = str;
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public AbstractC۰۸۰۸a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
    }
}
