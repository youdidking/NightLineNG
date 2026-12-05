package p۰۵۴p;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۶n.Z;
import p۰۴۶n.c0;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: p.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۹۷q implements InterfaceC۰۷۰۳t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f۹۹۲۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۶۹۵p f۹۹۲۷b = new C۰۶۹۵p(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f۹۹۲۸c = new c0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۹۲۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۹۳۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۹۳۱f;

    public C۰۶۹۷q(c cVar) {
        this.f۹۹۲۶a = cVar;
        Boolean bool = Boolean.FALSE;
        X x3 = X.f۲۷۲۶m;
        this.f۹۹۲۹d = C۰۱۸۱d.O(bool, x3);
        this.f۹۹۳۰e = C۰۱۸۱d.O(bool, x3);
        this.f۹۹۳۱f = C۰۱۸۱d.O(bool, x3);
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final float b(float f3) {
        return ((Number) this.f۹۹۲۶a.i(Float.valueOf(f3))).floatValue();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean d() {
        return ((Boolean) this.f۹۹۲۹d.getValue()).booleanValue();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final Object e(Z z3, e eVar, d dVar) throws Throwable {
        Object objE = AbstractC۰۸۸۳z.e(new C۰۶۹۳o(this, z3, eVar, null), dVar);
        return objE == a.f۸۰۵۰h ? objE : n.f۶۷۷۲a;
    }
}
