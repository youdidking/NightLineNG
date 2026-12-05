package p۰۶۴t;

import B1.c;
import N0.k;
import p۰۴۳m0.g;
import p۰۵۴p.X;
import p۰۵۶q0.AbstractC۰۷۲۳h;
import p۰۵۶q0.V;
import p۰۵۹r0.f;
import p۰۵۹r0.h;
import p۰۶۱s.e;

/* JADX INFO: loaded from: classes.dex */
public final class l implements f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C۰۸۰۷j f۱۰۹۵۹g = new C۰۸۰۷j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f۱۰۹۶۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f۱۰۹۶۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۱۰۹۶۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f۱۰۹۶۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X f۱۰۹۶۴f;

    public l(e eVar, g gVar, boolean z3, k kVar, X x3) {
        this.f۱۰۹۶۰b = eVar;
        this.f۱۰۹۶۱c = gVar;
        this.f۱۰۹۶۲d = z3;
        this.f۱۰۹۶۳e = kVar;
        this.f۱۰۹۶۴f = x3;
    }

    @Override // p۰۵۹r0.f
    public final h getKey() {
        return AbstractC۰۷۲۳h.f۱۰۰۸۱a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final boolean l(C۰۸۰۶i r5, int i3) {
        boolean z3;
        boolean zF = V.f(i3, 5) ? true : V.f(i3, 6);
        X x3 = this.f۱۰۹۶۴f;
        if (!zF) {
            if (!(V.f(i3, 3) ? true : V.f(i3, 4))) {
                if (!(V.f(i3, 1) ? true : V.f(i3, 2))) {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                }
            } else if (x3 == X.f۹۷۹۵h) {
                z3 = true;
            }
            z3 = false;
        } else if (x3 == X.f۹۷۹۶i) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return false;
        }
        if (m(i3)) {
            if (r5.f۱۰۹۵۵b < this.f۱۰۹۶۰b.f۱۰۳۲۸a.g().f۱۰۳۹۸m - 1) {
                return true;
            }
        } else if (r5.f۱۰۹۵۴a > 0) {
            return true;
        }
        return false;
    }

    public final boolean m(int i3) {
        if (!V.f(i3, 1)) {
            if (V.f(i3, 2)) {
                return true;
            }
            boolean zF = V.f(i3, 5);
            boolean z3 = this.f۱۰۹۶۲d;
            if (!zF) {
                if (!V.f(i3, 6)) {
                    boolean zF2 = V.f(i3, 3);
                    k kVar = this.f۱۰۹۶۳e;
                    if (zF2) {
                        int iOrdinal = kVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new c();
                            }
                            if (!z3) {
                                return true;
                            }
                        }
                    } else {
                        if (!V.f(i3, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                        }
                        int iOrdinal2 = kVar.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new c();
                            }
                        } else if (!z3) {
                            return true;
                        }
                    }
                } else if (!z3) {
                    return true;
                }
            }
            return z3;
        }
        return false;
    }

    @Override // p۰۵۹r0.f
    public final Object getValue() {
        return this;
    }
}
