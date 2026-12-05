package p۰۵۸r;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import N0.b;
import N0.k;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import p۰۴۱l2.c;
import p۰۴۶n.G;

/* JADX INFO: renamed from: r.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۴۴d implements InterfaceC۰۷۴۸h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۲۲۲a;

    public /* synthetic */ C۰۷۴۴d(int i3) {
        this.f۱۰۲۲۲a = i3;
    }

    public static final C۰۷۴۳c c(int i3, String str) {
        WeakHashMap weakHashMap = a0.f۱۰۱۹۱v;
        return new C۰۷۴۳c(i3, str);
    }

    public static final Y d(int i3, String str) {
        WeakHashMap weakHashMap = a0.f۱۰۱۹۱v;
        return new Y(new F(0, 0, 0, 0), str);
    }

    public static a0 e(C۰۲۰۷q r4) {
        a0 a0Var;
        View view = (View) r4.l(AndroidCompositionLocals_androidKt.f۷۲۵۱f);
        WeakHashMap weakHashMap = a0.f۱۰۱۹۱v;
        synchronized (weakHashMap) {
            try {
                Object a0Var2 = weakHashMap.get(view);
                if (a0Var2 == null) {
                    a0Var2 = new a0(view);
                    weakHashMap.put(view, a0Var2);
                }
                a0Var = (a0) a0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zI = r4.i(a0Var) | r4.i(view);
        Object objP = r4.P();
        if (zI || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new G(a0Var, 6, view);
            r4.j0(objP);
        }
        C۰۱۸۱d.d(a0Var, (c) objP, r4);
        return a0Var;
    }

    @Override // p۰۵۸r.InterfaceC۰۷۴۸h
    public void b(b bVar, int i3, int[] iArr, k kVar, int[] iArr2) {
        switch (this.f۱۰۲۲۲a) {
            case 0:
                AbstractC۰۷۵۲l.b(iArr, iArr2, false);
                break;
            case 1:
                AbstractC۰۷۵۲l.c(i3, iArr, iArr2, false);
                break;
            default:
                if (kVar != k.f۴۶۰۷h) {
                    AbstractC۰۷۵۲l.c(i3, iArr, iArr2, true);
                } else {
                    AbstractC۰۷۵۲l.b(iArr, iArr2, false);
                }
                break;
        }
    }

    public String toString() {
        switch (this.f۱۰۲۲۲a) {
            case 0:
                return "AbsoluteArrangement#Left";
            case 1:
                return "AbsoluteArrangement#Right";
            case 2:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }
}
