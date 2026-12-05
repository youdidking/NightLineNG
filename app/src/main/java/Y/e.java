package Y;

import I1.C۰۲۷۸i1;
import I1.C۰۲۸۱j1;
import p۰۳۱j.B;
import p۰۳۱j.G;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۴۱l2.c f۶۷۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۴۱l2.a f۶۷۱۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f۶۷۱۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f۶۷۱۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f۶۷۱۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f۶۷۱۸f;

    public e(C۰۲۷۸i1 r3, C۰۲۸۱j1 r4) {
        this.f۶۷۱۳a = r3;
        this.f۶۷۱۴b = r4;
        int i3 = G.f۸۵۵۴a;
        this.f۶۷۱۵c = new B();
        this.f۶۷۱۶d = new B();
        this.f۶۷۱۷e = new B();
        this.f۶۷۱۸f = new B();
    }

    public final boolean a() {
        return this.f۶۷۱۵c.h() || this.f۶۷۱۷e.h() || this.f۶۷۱۶d.h();
    }

    public final void b(B b3, Object obj) {
        if (b3.a(obj) && this.f۶۷۱۵c.f۸۵۴۸d + this.f۶۷۱۶d.f۸۵۴۸d + this.f۶۷۱۷e.f۸۵۴۸d == 1) {
            this.f۶۷۱۳a.i(new C۰۲۸۱j1(0, this, e.class, "invalidateNodes", "invalidateNodes()V", 0, 1));
        }
    }
}
