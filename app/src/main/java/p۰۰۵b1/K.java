package p۰۰۵b1;

import W0.c;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class K extends P {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f۷۸۱۴h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f۷۸۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f۷۸۱۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f۷۸۱۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f۷۸۱۸l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f۷۸۱۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c[] f۷۸۲۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f۷۸۲۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public T f۷۸۲۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f۷۸۲۳g;

    public K(T t3, WindowInsets windowInsets) {
        super(t3);
        this.f۷۸۲۱e = null;
        this.f۷۸۱۹c = windowInsets;
    }

    private c s(int i3, boolean z3) {
        c cVarA = c.f۶۶۲۳e;
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((i3 & i4) != 0) {
                cVarA = c.a(cVarA, t(i4, z3));
            }
        }
        return cVarA;
    }

    private c u() {
        T t3 = this.f۷۸۲۲f;
        return t3 != null ? t3.f۷۸۳۲a.i() : c.f۶۶۲۳e;
    }

    private c v(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f۷۸۱۴h) {
            x();
        }
        Method method = f۷۸۱۵i;
        if (method != null && f۷۸۱۶j != null && f۷۸۱۷k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f۷۸۱۷k.get(f۷۸۱۸l.get(objInvoke));
                if (rect != null) {
                    return c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e3) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e3.getMessage(), e3);
            }
        }
        return null;
    }

    private static void x() {
        try {
            f۷۸۱۵i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f۷۸۱۶j = cls;
            f۷۸۱۷k = cls.getDeclaredField("mVisibleInsets");
            f۷۸۱۸l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f۷۸۱۷k.setAccessible(true);
            f۷۸۱۸l.setAccessible(true);
        } catch (ReflectiveOperationException e3) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e3.getMessage(), e3);
        }
        f۷۸۱۴h = true;
    }

    @Override // p۰۰۵b1.P
    public void d(View view) {
        c cVarV = v(view);
        if (cVarV == null) {
            cVarV = c.f۶۶۲۳e;
        }
        y(cVarV);
    }

    @Override // p۰۰۵b1.P
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f۷۸۲۳g, ((K) obj).f۷۸۲۳g);
        }
        return false;
    }

    @Override // p۰۰۵b1.P
    public c f(int i3) {
        return s(i3, false);
    }

    @Override // p۰۰۵b1.P
    public c g(int i3) {
        return s(i3, true);
    }

    @Override // p۰۰۵b1.P
    public final c k() {
        if (this.f۷۸۲۱e == null) {
            WindowInsets windowInsets = this.f۷۸۱۹c;
            this.f۷۸۲۱e = c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f۷۸۲۱e;
    }

    @Override // p۰۰۵b1.P
    public boolean n() {
        return this.f۷۸۱۹c.isRound();
    }

    @Override // p۰۰۵b1.P
    public boolean o(int i3) {
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((i3 & i4) != 0 && !w(i4)) {
                return false;
            }
        }
        return true;
    }

    @Override // p۰۰۵b1.P
    public void p(c[] cVarArr) {
        this.f۷۸۲۰d = cVarArr;
    }

    @Override // p۰۰۵b1.P
    public void q(T t3) {
        this.f۷۸۲۲f = t3;
    }

    public c t(int i3, boolean z3) {
        c cVarI;
        int i4;
        if (i3 == 1) {
            return z3 ? c.b(0, Math.max(u().f۶۶۲۵b, k().f۶۶۲۵b), 0, 0) : c.b(0, k().f۶۶۲۵b, 0, 0);
        }
        if (i3 == 2) {
            if (z3) {
                c cVarU = u();
                c cVarI2 = i();
                return c.b(Math.max(cVarU.f۶۶۲۴a, cVarI2.f۶۶۲۴a), 0, Math.max(cVarU.f۶۶۲۶c, cVarI2.f۶۶۲۶c), Math.max(cVarU.f۶۶۲۷d, cVarI2.f۶۶۲۷d));
            }
            c cVarK = k();
            T t3 = this.f۷۸۲۲f;
            cVarI = t3 != null ? t3.f۷۸۳۲a.i() : null;
            int iMin = cVarK.f۶۶۲۷d;
            if (cVarI != null) {
                iMin = Math.min(iMin, cVarI.f۶۶۲۷d);
            }
            return c.b(cVarK.f۶۶۲۴a, 0, cVarK.f۶۶۲۶c, iMin);
        }
        c cVar = c.f۶۶۲۳e;
        if (i3 == 8) {
            c[] cVarArr = this.f۷۸۲۰d;
            cVarI = cVarArr != null ? cVarArr[3] : null;
            if (cVarI != null) {
                return cVarI;
            }
            c cVarK2 = k();
            c cVarU2 = u();
            int i5 = cVarK2.f۶۶۲۷d;
            if (i5 > cVarU2.f۶۶۲۷d) {
                return c.b(0, 0, 0, i5);
            }
            c cVar2 = this.f۷۸۲۳g;
            return (cVar2 == null || cVar2.equals(cVar) || (i4 = this.f۷۸۲۳g.f۶۶۲۷d) <= cVarU2.f۶۶۲۷d) ? cVar : c.b(0, 0, 0, i4);
        }
        if (i3 == 16) {
            return j();
        }
        if (i3 == 32) {
            return h();
        }
        if (i3 == 64) {
            return l();
        }
        if (i3 != 128) {
            return cVar;
        }
        T t4 = this.f۷۸۲۲f;
        C۰۵۲۷e r6 = t4 != null ? t4.f۷۸۳۲a.e() : e();
        if (r6 == null) {
            return cVar;
        }
        int i6 = Build.VERSION.SDK_INT;
        return c.b(i6 >= 28 ? AbstractC۰۵۲۵c.d(r6.f۷۸۴۰a) : 0, i6 >= 28 ? AbstractC۰۵۲۵c.f(r6.f۷۸۴۰a) : 0, i6 >= 28 ? AbstractC۰۵۲۵c.e(r6.f۷۸۴۰a) : 0, i6 >= 28 ? AbstractC۰۵۲۵c.c(r6.f۷۸۴۰a) : 0);
    }

    public boolean w(int i3) {
        if (i3 != 1 && i3 != 2) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 8 && i3 != 128) {
                return true;
            }
        }
        return !t(i3, false).equals(c.f۶۶۲۳e);
    }

    public void y(c cVar) {
        this.f۷۸۲۳g = cVar;
    }
}
