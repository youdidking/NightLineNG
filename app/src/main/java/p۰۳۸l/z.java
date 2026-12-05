package p۰۳۸l;

import H.Z;
import N0.h;
import N0.j;
import java.util.Map;
import p۰۴۱l2.c;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.P;
import p۰۴۲m.l0;
import p۰۴۲m.m0;
import p۰۴۲m.n0;
import p۰۴۲m.t0;
import p۰۵۳o2.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f۸۸۴۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final P f۸۸۴۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final P f۸۸۴۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final P f۸۸۴۷d;

    static {
        t tVar = t.f۸۸۲۱k;
        t tVar2 = t.f۸۸۲۲l;
        m0 m0Var = n0.f۹۱۵۲a;
        f۸۸۴۴a = new m0(tVar, tVar2);
        f۸۸۴۵b = AbstractC۰۶۱۶e.h(400.0f, null, 5);
        Map map = t0.f۹۱۸۰a;
        f۸۸۴۶c = AbstractC۰۶۱۶e.h(400.0f, new h(a.j(1, 1)), 1);
        f۸۸۴۷d = AbstractC۰۶۱۶e.h(400.0f, new j(p۰۰۰a.a.m(1, 1)), 1);
    }

    public static E a(l0 l0Var) {
        return new E(new P(new G(0.0f, l0Var), null, null, false, null, 62));
    }

    public static F b(l0 l0Var) {
        return new F(new P(new G(0.0f, l0Var), null, null, false, null, 62));
    }

    public static final E c(c cVar, l0 l0Var) {
        return new E(new P(null, new N(new Z(4, cVar), l0Var), null, false, null, 61));
    }

    public static final F d(c cVar, l0 l0Var) {
        return new F(new P(null, new N(new Z(5, cVar), l0Var), null, false, null, 61));
    }
}
