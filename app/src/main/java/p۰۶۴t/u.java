package p۰۶۴t;

import H.C۰۱۸۱d;
import H.C۰۱۹۲i0;
import H.C۰۱۹۸l0;
import H.X;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۱۰۹۸۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f۱۰۹۸۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۱۹۲i0 f۱۰۹۸۴c = C۰۱۸۱d.N(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۱۹۲i0 f۱۰۹۸۵d = C۰۱۸۱d.N(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۹۸۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۹۸۷f;

    public u(Object obj, v vVar) {
        this.f۱۰۹۸۲a = obj;
        this.f۱۰۹۸۳b = vVar;
        X x3 = X.f۲۷۲۶m;
        this.f۱۰۹۸۶e = C۰۱۸۱d.O(null, x3);
        this.f۱۰۹۸۷f = C۰۱۸۱d.O(null, x3);
    }

    public final int a() {
        return this.f۱۰۹۸۵d.h();
    }

    public final u b() {
        C۰۱۹۲i0 r3 = this.f۱۰۹۸۵d;
        if (r3.h() == 0) {
            this.f۱۰۹۸۳b.f۱۰۹۸۸h.add(this);
            u uVar = (u) this.f۱۰۹۸۷f.getValue();
            if (uVar != null) {
                uVar.b();
            } else {
                uVar = null;
            }
            this.f۱۰۹۸۶e.setValue(uVar);
        }
        r3.i(r3.h() + 1);
        return this;
    }

    public final void c() {
        C۰۱۹۲i0 r3 = this.f۱۰۹۸۵d;
        if (r3.h() <= 0) {
            throw new IllegalStateException("Release should only be called once".toString());
        }
        r3.i(r3.h() - 1);
        if (r3.h() == 0) {
            this.f۱۰۹۸۳b.f۱۰۹۸۸h.remove(this);
            C۰۱۹۸l0 r4 = this.f۱۰۹۸۶e;
            u uVar = (u) r4.getValue();
            if (uVar != null) {
                uVar.c();
            }
            r4.setValue(null);
        }
    }
}
