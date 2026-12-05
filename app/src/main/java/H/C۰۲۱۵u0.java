package H;

/* JADX INFO: renamed from: H.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۱۵u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۲۸۶۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C۰۲۱۶v f۲۸۶۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C۰۱۷۹c f۲۸۶۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p۰۴۱l2.e f۲۸۶۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۲۸۶۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p۰۳۱j.v f۲۸۶۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p۰۳۱j.y f۲۸۶۶g;

    public C۰۲۱۵u0(C۰۲۱۶v r3) {
        this.f۲۸۶۱b = r3;
    }

    public static boolean a(H h3, p۰۳۱j.y yVar) {
        p۰۴۵m2.j.d(h3, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        O0 o3 = h3.f۲۶۱۹j;
        if (o3 == null) {
            o3 = X.f۲۷۲۶m;
        }
        return !o3.a(h3.i().f۲۵۹۶f, yVar.e(h3));
    }

    public final boolean b() {
        if (this.f۲۸۶۱b == null) {
            return false;
        }
        C۰۱۷۹c r3 = this.f۲۸۶۲c;
        return r3 != null ? r3.a() : false;
    }

    public final int c(Object obj) {
        int iQ;
        C۰۲۱۶v r3 = this.f۲۸۶۱b;
        if (r3 == null || (iQ = r3.q(this, obj)) == 0) {
            return 1;
        }
        return iQ;
    }

    public final void d() {
        C۰۲۱۶v r3 = this.f۲۸۶۱b;
        if (r3 != null) {
            r3.x();
        }
        this.f۲۸۶۱b = null;
        this.f۲۸۶۵f = null;
        this.f۲۸۶۶g = null;
    }

    public final void e(boolean z3) {
        this.f۲۸۶۰a = z3 ? this.f۲۸۶۰a | 32 : this.f۲۸۶۰a & (-33);
    }

    public final void f(p۰۴۱l2.e eVar) {
        this.f۲۸۶۳d = eVar;
    }
}
