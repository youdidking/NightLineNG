package T2;

import H.X0;
import M2.h;
import Y2.k;

/* JADX INFO: loaded from: classes.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۵۰۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۶۵۱۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f۶۵۱۱c;

    public /* synthetic */ e(f fVar, boolean z3, int i3) {
        this.f۶۵۰۹a = i3;
        this.f۶۵۱۱c = fVar;
        this.f۶۵۱۰b = z3;
    }

    @Override // T2.g
    public final M2.e a() {
        b bVar;
        e eVar;
        e eVar2;
        switch (this.f۶۵۰۹a) {
            case 0:
                f fVar = this.f۶۵۱۱c;
                boolean zC = ((X2.c) fVar.f۶۵۱۳a).c(22);
                X2.b bVar2 = fVar.f۶۵۱۳a;
                boolean z3 = this.f۶۵۱۰b;
                if (!zC) {
                    boolean zC2 = ((X2.c) bVar2).c(11);
                    X0 x3 = fVar.f۶۵۱۶d;
                    X0 x4 = fVar.f۶۵۱۵c;
                    if (!zC2) {
                        if (!z3) {
                            if (!((X2.c) bVar2).c(10)) {
                                k kVarL = ((X2.c) bVar2).l();
                                throw new J2.b("while parsing a flow mapping", (L2.a) x3.b(), "expected ',' or '}', but got ".concat(A.k.w(kVarL.a())), kVarL.f۶۷۸۶a, null);
                            }
                            ((X2.c) bVar2).j();
                            if (((X2.c) bVar2).c(22)) {
                                eVar = new e(fVar, true, 0);
                            }
                        }
                        if (((X2.c) bVar2).c(15)) {
                            k kVarJ = ((X2.c) bVar2).j();
                            if (((X2.c) bVar2).c(20, 10, 11)) {
                                fVar.f۶۵۱۷e = new b(fVar, 12);
                                return f.a(fVar, kVarJ.f۶۷۸۷b);
                            }
                            bVar = new b(fVar, 12);
                        } else {
                            if (!((X2.c) bVar2).c(11)) {
                                bVar = new b(fVar, 10);
                            }
                        }
                        x4.c(bVar);
                        return fVar.e(false, false);
                    }
                    k kVarJ2 = ((X2.c) bVar2).j();
                    M2.g gVar = new M2.g(kVarJ2.f۶۷۸۶a, kVarJ2.f۶۷۸۷b, 0);
                    x3.b();
                    fVar.f۶۵۱۷e = !((X2.c) bVar2).c(22) ? (g) x4.b() : new b(fVar, 9);
                    return gVar;
                }
                eVar = new e(fVar, z3, 0);
                fVar.f۶۵۱۷e = eVar;
                return f.b(fVar, (Y2.e) ((X2.c) bVar2).j());
            default:
                f fVar2 = this.f۶۵۱۱c;
                boolean zC3 = ((X2.c) fVar2.f۶۵۱۳a).c(22);
                X2.b bVar3 = fVar2.f۶۵۱۳a;
                boolean z4 = this.f۶۵۱۰b;
                if (!zC3) {
                    boolean zC4 = ((X2.c) bVar3).c(13);
                    X0 x5 = fVar2.f۶۵۱۵c;
                    X0 x6 = fVar2.f۶۵۱۶d;
                    if (!zC4) {
                        if (!z4) {
                            if (!((X2.c) bVar3).c(10)) {
                                k kVarL2 = ((X2.c) bVar3).l();
                                throw new J2.b("while parsing a flow sequence", (L2.a) x6.b(), "expected ',' or ']', but got ".concat(A.k.w(kVarL2.a())), kVarL2.f۶۷۸۶a, null);
                            }
                            ((X2.c) bVar3).j();
                            if (((X2.c) bVar3).c(22)) {
                                eVar2 = new e(fVar2, true, 1);
                            }
                        }
                        if (((X2.c) bVar3).c(15)) {
                            k kVarL3 = ((X2.c) bVar3).l();
                            h hVar = new h(null, null, true, kVarL3.f۶۷۸۶a, kVarL3.f۶۷۸۷b, H2.a.FLOW);
                            fVar2.f۶۵۱۷e = new b(fVar2, 14);
                            return hVar;
                        }
                        if (!((X2.c) bVar3).c(13)) {
                            x5.c(new e(fVar2, false, 1));
                            return fVar2.e(false, false);
                        }
                    }
                    k kVarJ3 = ((X2.c) bVar3).j();
                    M2.g gVar2 = new M2.g(kVarJ3.f۶۷۸۶a, kVarJ3.f۶۷۸۷b, 1);
                    fVar2.f۶۵۱۷e = !((X2.c) bVar3).c(22) ? (g) x5.b() : new b(fVar2, 9);
                    x6.b();
                    return gVar2;
                }
                eVar2 = new e(fVar2, z4, 1);
                fVar2.f۶۵۱۷e = eVar2;
                return f.b(fVar2, (Y2.e) ((X2.c) bVar3).j());
        }
    }
}
