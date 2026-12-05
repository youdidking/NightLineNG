package p۰۰۵b1;

import C0.l;
import W0.c;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p۰۵۸r.C;
import p۰۵۸r.a0;

/* JADX INFO: loaded from: classes.dex */
public final class B extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f۷۷۹۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f۷۷۹۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f۷۷۹۵c;

    public B(C c3) {
        super(c3.f۱۰۱۳۱i);
        this.f۷۷۹۵c = new HashMap();
        this.f۷۷۹۳a = c3;
    }

    public final E a(WindowInsetsAnimation windowInsetsAnimation) {
        E e3 = (E) this.f۷۷۹۵c.get(windowInsetsAnimation);
        if (e3 == null) {
            e3 = new E(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                e3.f۷۸۰۰a = new C(windowInsetsAnimation);
            }
            this.f۷۷۹۵c.put(windowInsetsAnimation, e3);
        }
        return e3;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f۷۷۹۳a.b(a(windowInsetsAnimation));
        this.f۷۷۹۵c.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        C c3 = this.f۷۷۹۳a;
        a(windowInsetsAnimation);
        c3.f۱۰۱۳۳k = true;
        c3.f۱۰۱۳۴l = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f۷۷۹۴b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f۷۷۹۴b = arrayList2;
            Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationI = l.i(list.get(size));
            E eA = a(windowInsetsAnimationI);
            eA.f۷۸۰۰a.c(windowInsetsAnimationI.getFraction());
            this.f۷۷۹۴b.add(eA);
        }
        C c3 = this.f۷۷۹۳a;
        T tB = T.b(null, windowInsets);
        a0 a0Var = c3.f۱۰۱۳۲j;
        a0.a(a0Var, tB);
        if (a0Var.f۱۰۲۱۰s) {
            tB = T.f۷۸۳۱b;
        }
        return tB.a();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        C c3 = this.f۷۷۹۳a;
        a(windowInsetsAnimation);
        c cVarC = c.c(bounds.getLowerBound());
        c cVarC2 = c.c(bounds.getUpperBound());
        c3.f۱۰۱۳۳k = false;
        l.k();
        return l.g(cVarC.d(), cVarC2.d());
    }
}
