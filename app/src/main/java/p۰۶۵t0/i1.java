package p۰۶۵t0;

import B2.e;
import H.B0;
import H.C۰۲۰۲n0;
import H.U;
import Y1.n;
import android.view.View;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.r;
import c2.d;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import p۰۴۵m2.u;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class i1 implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۱۱۲۴۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۲۰۲n0 f۱۱۲۴۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ B0 f۱۱۲۵۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u f۱۱۲۵۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f۱۱۲۵۲l;

    public i1(e eVar, C۰۲۰۲n0 r3, B0 b3, u uVar, View view) {
        this.f۱۱۲۴۸h = eVar;
        this.f۱۱۲۴۹i = r3;
        this.f۱۱۲۵۰j = b3;
        this.f۱۱۲۵۱k = uVar;
        this.f۱۱۲۵۲l = view;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r12, EnumC۰۵۰۱n r13) throws IllegalAccessException, InvocationTargetException {
        boolean z3;
        int i3 = f1.f۱۱۲۲۷a[r13.ordinal()];
        InterfaceC۰۸۶۴f r3 = null;
        if (i3 == 1) {
            AbstractC۰۸۸۳z.r(this.f۱۱۲۴۸h, null, 4, new h1(this.f۱۱۲۵۱k, this.f۱۱۲۵۰j, r12, this, this.f۱۱۲۵۲l, null), 1);
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    return;
                }
                this.f۱۱۲۵۰j.t();
                return;
            } else {
                B0 b3 = this.f۱۱۲۵۰j;
                synchronized (b3.f۲۵۶۳b) {
                    b3.f۲۵۷۸q = true;
                }
                return;
            }
        }
        C۰۲۰۲n0 r14 = this.f۱۱۲۴۹i;
        if (r14 != null) {
            U u3 = (U) r14.f۲۷۸۰j;
            synchronized (u3.f۲۷۰۰b) {
                try {
                    synchronized (u3.f۲۷۰۰b) {
                        z3 = u3.f۲۶۹۹a;
                    }
                    if (!z3) {
                        List list = (List) u3.f۲۷۰۱c;
                        u3.f۲۷۰۱c = (List) u3.f۲۷۰۲d;
                        u3.f۲۷۰۲d = list;
                        u3.f۲۶۹۹a = true;
                        int size = list.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            ((d) list.get(i4)).resumeWith(n.f۶۷۷۲a);
                        }
                        list.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        B0 b4 = this.f۱۱۲۵۰j;
        synchronized (b4.f۲۵۶۳b) {
            if (b4.f۲۵۷۸q) {
                b4.f۲۵۷۸q = false;
                r3 = b4.u();
            }
        }
        if (r3 != null) {
            r3.resumeWith(n.f۶۷۷۲a);
        }
    }
}
