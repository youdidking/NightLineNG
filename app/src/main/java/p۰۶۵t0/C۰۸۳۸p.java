package p۰۶۵t0;

import Q0.u;
import X.d;
import Y.b;
import Y.g;
import Y1.n;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p۰۰۱a0.K;
import p۰۳۶k0.a;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: t0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۳۸p extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۳۰۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۸۴۵t f۱۱۳۱۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۸۳۸p(C۰۸۴۵t r3, int i3) {
        super(1);
        this.f۱۱۳۰۹i = i3;
        this.f۱۱۳۱۰j = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        b bVar;
        switch (this.f۱۱۳۰۹i) {
            case 0:
                KeyEvent keyEvent = ((p۰۳۶k0.b) obj).f۸۷۱۳a;
                C۰۸۴۵t r3 = this.f۱۱۳۱۰j;
                r3.getClass();
                long jD0 = p۰۳۶k0.c.d0(keyEvent);
                if (a.a(jD0, a.f۸۷۰۵h)) {
                    bVar = new b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (a.a(jD0, a.f۸۷۰۳f)) {
                    bVar = new b(4);
                } else if (a.a(jD0, a.f۸۷۰۲e)) {
                    bVar = new b(3);
                } else {
                    if (a.a(jD0, a.f۸۷۰۰c) ? true : a.a(jD0, a.f۸۷۰۸k)) {
                        bVar = new b(5);
                    } else {
                        if (a.a(jD0, a.f۸۷۰۱d) ? true : a.a(jD0, a.f۸۷۰۹l)) {
                            bVar = new b(6);
                        } else {
                            if (a.a(jD0, a.f۸۷۰۴g) ? true : a.a(jD0, a.f۸۷۰۶i) ? true : a.a(jD0, a.f۸۷۱۰m)) {
                                bVar = new b(7);
                            } else {
                                bVar = a.a(jD0, a.f۸۶۹۹b) ? true : a.a(jD0, a.f۸۷۰۷j) ? new b(8) : null;
                            }
                        }
                    }
                }
                if (bVar != null && d.w(p۰۳۶k0.c.i0(keyEvent), 2)) {
                    Z.d dVarX = r3.x();
                    g focusOwner = r3.getFocusOwner();
                    C۰۸۳۶o r4 = new C۰۸۳۶o(bVar, 1);
                    int i3 = bVar.f۶۷۱۱a;
                    Boolean boolC = ((androidx.compose.ui.focus.b) focusOwner).c(i3, dVarX, r4);
                    if (!(boolC != null ? boolC.booleanValue() : true)) {
                        if (b.a(i3, 1) ? true : b.a(i3, 2)) {
                            Integer numJ = Y.d.J(i3);
                            if (numJ == null) {
                                throw new IllegalStateException("Invalid focus direction".toString());
                            }
                            int iIntValue = numJ.intValue();
                            Rect rectA = dVarX != null ? K.A(dVarX) : null;
                            if (rectA == null) {
                                throw new IllegalStateException("Invalid rect".toString());
                            }
                            View viewFindNextFocus = r3;
                            while (true) {
                                if (viewFindNextFocus != null) {
                                    FocusFinder focusFinder = FocusFinder.getInstance();
                                    View rootView = r3.getRootView();
                                    j.d(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                                    viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, iIntValue);
                                    if (viewFindNextFocus != null) {
                                        if (!viewFindNextFocus.equals(r3)) {
                                            ViewParent parent = viewFindNextFocus.getParent();
                                            while (true) {
                                                if (parent != null) {
                                                    if (parent != r3) {
                                                        parent = parent.getParent();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    viewFindNextFocus = null;
                                }
                            }
                            if (!(!j.a(viewFindNextFocus, r3))) {
                                viewFindNextFocus = null;
                            }
                            if ((viewFindNextFocus == null || !Y.d.E(viewFindNextFocus, Integer.valueOf(iIntValue), rectA)) && ((androidx.compose.ui.focus.b) r3.getFocusOwner()).a(i3, false, false)) {
                                Boolean boolC2 = ((androidx.compose.ui.focus.b) r3.getFocusOwner()).c(i3, null, new C۰۸۳۶o(bVar, 0));
                                return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
                            }
                        }
                    }
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                p۰۴۱l2.a aVar = (p۰۴۱l2.a) obj;
                C۰۸۴۵t r5 = this.f۱۱۳۱۰j;
                Handler handler = r5.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.invoke();
                } else {
                    Handler handler2 = r5.getHandler();
                    if (handler2 != null) {
                        handler2.post(new u(aVar, 1));
                    }
                }
                return n.f۶۷۷۲a;
            default:
                C۰۸۴۵t r6 = this.f۱۱۳۱۰j;
                return new T(r6, r6.getTextInputService(), (InterfaceC۰۸۸۲y) obj);
        }
    }
}
