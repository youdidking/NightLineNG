package p۰۰۳b;

import I1.C۰۲۸۱j1;
import Z1.l;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f۷۶۲۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f۷۶۲۹b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f۷۶۳۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f۷۶۳۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f۷۶۳۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۷۶۳۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۷۶۳۴g;

    public D(Runnable runnable) {
        this.f۷۶۲۸a = runnable;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            this.f۷۶۳۱d = i3 >= 34 ? A.f۷۶۲۱a.a(new w(this, 0), new w(this, 1), new x(this, 0), new x(this, 1)) : y.f۷۷۰۴a.a(new x(this, 2));
        }
    }

    public final void a(InterfaceC۰۵۰۶t r10, v vVar) {
        j.f(r10, "owner");
        j.f(vVar, "onBackPressedCallback");
        C۰۵۰۸v r11 = r10.e();
        if (r11.f۷۵۱۷c == EnumC۰۵۰۲o.f۷۵۰۶h) {
            return;
        }
        vVar.f۷۶۹۸b.add(new B(this, r11, vVar));
        f();
        vVar.f۷۶۹۹c = new C۰۲۸۱j1(0, this, D.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 3);
    }

    public final C b(v vVar) {
        j.f(vVar, "onBackPressedCallback");
        this.f۷۶۲۹b.i(vVar);
        C c3 = new C(this, vVar);
        vVar.f۷۶۹۸b.add(c3);
        f();
        vVar.f۷۶۹۹c = new C۰۲۸۱j1(0, this, D.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 4);
        return c3;
    }

    public final void c() {
        Object objPrevious;
        if (this.f۷۶۳۰c == null) {
            l lVar = this.f۷۶۲۹b;
            ListIterator<E> listIterator = lVar.listIterator(lVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((v) objPrevious).f۷۶۹۷a);
        }
        this.f۷۶۳۰c = null;
    }

    public final void d() {
        Object objPrevious;
        v vVar = this.f۷۶۳۰c;
        if (vVar == null) {
            l lVar = this.f۷۶۲۹b;
            ListIterator<E> listIterator = lVar.listIterator(lVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((v) objPrevious).f۷۶۹۷a);
            vVar = (v) objPrevious;
        }
        this.f۷۶۳۰c = null;
        if (vVar != null) {
            vVar.a();
            return;
        }
        Runnable runnable = this.f۷۶۲۸a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e(boolean z3) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f۷۶۳۲e;
        OnBackInvokedCallback onBackInvokedCallback = this.f۷۶۳۱d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        y yVar = y.f۷۷۰۴a;
        if (z3 && !this.f۷۶۳۳f) {
            yVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f۷۶۳۳f = true;
        } else {
            if (z3 || !this.f۷۶۳۳f) {
                return;
            }
            yVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f۷۶۳۳f = false;
        }
    }

    public final void f() {
        boolean z3 = this.f۷۶۳۴g;
        l lVar = this.f۷۶۲۹b;
        boolean z4 = false;
        if (!(lVar instanceof Collection) || !lVar.isEmpty()) {
            Iterator it = lVar.iterator();
            while (it.hasNext()) {
                if (((v) it.next()).f۷۶۹۷a) {
                    z4 = true;
                    break;
                }
            }
        }
        this.f۷۶۳۴g = z4;
        if (z4 == z3 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z4);
    }
}
