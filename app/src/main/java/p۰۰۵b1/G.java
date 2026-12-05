package p۰۰۵b1;

import W0.c;
import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class G extends J {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f۷۸۰۵e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f۷۸۰۶f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f۷۸۰۷g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f۷۸۰۸h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f۷۸۰۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f۷۸۱۰d;

    public G() {
        this.f۷۸۰۹c = i();
    }

    private static WindowInsets i() {
        if (!f۷۸۰۶f) {
            try {
                f۷۸۰۵e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e3);
            }
            f۷۸۰۶f = true;
        }
        Field field = f۷۸۰۵e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e4);
            }
        }
        if (!f۷۸۰۸h) {
            try {
                f۷۸۰۷g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e5);
            }
            f۷۸۰۸h = true;
        }
        Constructor constructor = f۷۸۰۷g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e6);
            }
        }
        return null;
    }

    @Override // p۰۰۵b1.J
    public T b() {
        a();
        T tB = T.b(null, this.f۷۸۰۹c);
        c[] cVarArr = this.f۷۸۱۳b;
        P p3 = tB.f۷۸۳۲a;
        p3.p(cVarArr);
        p3.r(this.f۷۸۱۰d);
        return tB;
    }

    @Override // p۰۰۵b1.J
    public void e(c cVar) {
        this.f۷۸۱۰d = cVar;
    }

    @Override // p۰۰۵b1.J
    public void g(c cVar) {
        WindowInsets windowInsets = this.f۷۸۰۹c;
        if (windowInsets != null) {
            this.f۷۸۰۹c = windowInsets.replaceSystemWindowInsets(cVar.f۶۶۲۴a, cVar.f۶۶۲۵b, cVar.f۶۶۲۶c, cVar.f۶۶۲۷d);
        }
    }

    public G(T t3) {
        super(t3);
        this.f۷۸۰۹c = t3.a();
    }
}
