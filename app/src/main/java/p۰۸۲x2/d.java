package p۰۸۲x2;

import B2.p;
import android.os.Handler;
import android.os.Looper;
import c2.i;
import java.util.concurrent.CancellationException;
import p۰۴۵m2.j;
import p۰۴۶n.G;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.C;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.F;
import p۰۷۸w2.H;
import p۰۷۸w2.X;
import p۰۷۸w2.k0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC۰۸۷۸u implements C {
    private volatile d _immediate;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f۱۲۱۵۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f۱۲۱۵۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f۱۲۱۵۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f۱۲۱۵۸m;

    public d(Handler handler) {
        this(handler, null, false);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void R(i iVar, Runnable runnable) {
        if (this.f۱۲۱۵۵j.post(runnable)) {
            return;
        }
        U(iVar, runnable);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final boolean T() {
        return (this.f۱۲۱۵۷l && j.a(Looper.myLooper(), this.f۱۲۱۵۵j.getLooper())) ? false : true;
    }

    public final void U(i iVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        X x3 = (X) iVar.O(C۰۸۷۹v.f۱۱۷۶۲i);
        if (x3 != null) {
            x3.b(cancellationException);
        }
        F.f۱۱۶۷۷b.R(iVar, runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f۱۲۱۵۵j == this.f۱۲۱۵۵j;
    }

    @Override // p۰۷۸w2.C
    public final void f(long j3, C۰۸۶۵g r7) {
        B2.i iVar = new B2.i(r7, 5, this);
        if (j3 > 4611686018427387903L) {
            j3 = 4611686018427387903L;
        }
        if (this.f۱۲۱۵۵j.postDelayed(iVar, j3)) {
            r7.v(new G(this, 21, iVar));
        } else {
            U(r7.f۱۱۷۲۸l, iVar);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f۱۲۱۵۵j);
    }

    @Override // p۰۷۸w2.C
    public final H j(long j3, final Runnable runnable, i iVar) {
        if (j3 > 4611686018427387903L) {
            j3 = 4611686018427387903L;
        }
        if (this.f۱۲۱۵۵j.postDelayed(runnable, j3)) {
            return new H() { // from class: x2.c
                @Override // p۰۷۸w2.H
                public final void b() {
                    this.f۱۲۱۵۳h.f۱۲۱۵۵j.removeCallbacks(runnable);
                }
            };
        }
        U(iVar, runnable);
        return k0.f۱۱۷۳۶h;
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final String toString() {
        d dVar;
        String str;
        D2.d dVar2 = F.f۱۱۶۷۶a;
        d dVar3 = p.f۶۲۸a;
        if (this == dVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar3.f۱۲۱۵۸m;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f۱۲۱۵۶k;
        if (string == null) {
            string = this.f۱۲۱۵۵j.toString();
        }
        if (!this.f۱۲۱۵۷l) {
            return string;
        }
        return string + ".immediate";
    }

    public d(Handler handler, String str, boolean z3) {
        this.f۱۲۱۵۵j = handler;
        this.f۱۲۱۵۶k = str;
        this.f۱۲۱۵۷l = z3;
        this._immediate = z3 ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, str, true);
            this._immediate = dVar;
        }
        this.f۱۲۱۵۸m = dVar;
    }
}
