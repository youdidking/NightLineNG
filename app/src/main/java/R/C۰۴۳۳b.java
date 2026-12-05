package R;

import B.P;
import H.Z;
import java.util.List;

/* JADX INFO: renamed from: R.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۳۳b extends C۰۴۳۴c {
    /* JADX WARN: Illegal instructions before constructor call */
    public C۰۴۳۳b(int i3, l lVar) {
        p۰۴۱l2.c p3;
        synchronized (n.f۶۳۲۰b) {
            List list = n.f۶۳۲۶h;
            p۰۴۵m2.j.f(list, "<this>");
            p3 = (p۰۴۱l2.c) (list.size() == 1 ? list.get(0) : null);
            p3 = p3 == null ? new P(6, list) : p3;
        }
        super(i3, lVar, null, p3);
    }

    @Override // R.C۰۴۳۴c
    public final C۰۴۳۴c B(p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2) {
        return (C۰۴۳۴c) ((g) n.f(new Z(2, new C۰۴۳۲a(cVar, cVar2, 0))));
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void c() {
        synchronized (n.f۶۳۲۰b) {
            int i3 = this.f۶۲۹۸d;
            if (i3 >= 0) {
                n.u(i3);
                this.f۶۲۹۸d = -1;
            }
        }
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void k() {
        s.g();
        throw null;
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void l() {
        s.g();
        throw null;
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void m() {
        n.a();
    }

    @Override // R.C۰۴۳۴c, R.g
    public final g t(p۰۴۱l2.c cVar) {
        return (g) n.f(new Z(2, new Z(1, cVar)));
    }

    @Override // R.C۰۴۳۴c
    public final s v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }
}
