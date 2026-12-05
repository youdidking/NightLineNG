package p۰۵۶q0;

import java.util.Map;
import p۰۴۱l2.c;
import p۰۶۲s0.C۰۷۸۵u;
import p۰۶۲s0.Q;

/* JADX INFO: renamed from: q0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۳۸x implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۱۰۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۱۰۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f۱۰۱۰۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f۱۰۱۱۰d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C۰۷۳۹y f۱۰۱۱۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۱۱۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f۱۰۱۱۳g;

    public C۰۷۳۸x(int i3, int i4, Map map, C۰۷۳۹y r4, D d3, c cVar) {
        this.f۱۰۱۰۷a = i3;
        this.f۱۰۱۰۸b = i4;
        this.f۱۰۱۰۹c = map;
        this.f۱۰۱۱۱e = r4;
        this.f۱۰۱۱۲f = d3;
        this.f۱۰۱۱۳g = cVar;
    }

    @Override // p۰۵۶q0.I
    public final int f() {
        return this.f۱۰۱۰۷a;
    }

    @Override // p۰۵۶q0.I
    public final int h() {
        return this.f۱۰۱۰۸b;
    }

    @Override // p۰۵۶q0.I
    public final Map i() {
        return this.f۱۰۱۰۹c;
    }

    @Override // p۰۵۶q0.I
    public final void j() {
        Q q3;
        boolean zH = this.f۱۰۱۱۱e.H();
        c cVar = this.f۱۰۱۱۳g;
        D d3 = this.f۱۰۱۱۲f;
        if (!zH || (q3 = ((C۰۷۸۵u) d3.f۱۰۰۱۸h.C.f۲۸۵۳c).f۱۰۷۳۴T) == null) {
            cVar.i(((C۰۷۸۵u) d3.f۱۰۰۱۸h.C.f۲۸۵۳c).f۱۰۵۹۱p);
        } else {
            cVar.i(q3.f۱۰۵۹۱p);
        }
    }

    @Override // p۰۵۶q0.I
    public final c k() {
        return this.f۱۰۱۱۰d;
    }
}
