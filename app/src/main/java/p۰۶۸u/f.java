package p۰۶۸u;

import X.k;
import Y1.n;
import c2.d;
import java.util.concurrent.CancellationException;
import p۰۱۵e2.i;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۴۳m0.g;
import p۰۴۶n.G;
import p۰۵۴p.C۰۶۷۹h;
import p۰۵۴p.C۰۶۸۵k;
import p۰۵۶q0.r;
import p۰۶۲s0.b0;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۵۴۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f۱۱۵۴۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ r f۱۱۵۴۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a f۱۱۵۴۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, b0 b0Var, a aVar, d dVar) {
        super(2, dVar);
        this.f۱۱۵۴۶i = iVar;
        this.f۱۱۵۴۷j = b0Var;
        this.f۱۱۵۴۸k = aVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new f(this.f۱۱۵۴۶i, (b0) this.f۱۱۵۴۷j, this.f۱۱۵۴۸k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۱۵۴۵h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            i iVar = this.f۱۱۵۴۶i;
            C۰۶۸۵k r3 = iVar.f۱۱۵۵۸u;
            e eVar = new e(iVar, (b0) this.f۱۱۵۴۷j, this.f۱۱۵۴۸k);
            this.f۱۱۵۴۵h = 1;
            r3.getClass();
            Z.d dVar = (Z.d) eVar.invoke();
            if (dVar == null || r3.K0(dVar, r3.C)) {
                objS = nVar;
            } else {
                C۰۸۶۵g r13 = new C۰۸۶۵g(1, k.C(this));
                r13.t();
                C۰۶۷۹h r5 = new C۰۶۷۹h(eVar, r13);
                g gVar = r3.f۹۸۹۰y;
                gVar.getClass();
                Z.d dVar2 = (Z.d) eVar.invoke();
                if (dVar2 == null) {
                    r13.resumeWith(nVar);
                } else {
                    r13.v(new G(gVar, 1, r5));
                    J.d dVar3 = gVar.f۹۲۳۴a;
                    int i4 = new p۰۶۰r2.d(0, dVar3.f۴۰۱۵j - 1, 1).f۱۰۳۰۲i;
                    if (i4 < 0) {
                        dVar3.a(0, r5);
                        break;
                    }
                    while (true) {
                        Z.d dVar4 = (Z.d) ((C۰۶۷۹h) dVar3.f۴۰۱۳h[i4]).f۹۸۵۹a.invoke();
                        if (dVar4 != null) {
                            Z.d dVarE = dVar2.e(dVar4);
                            if (!dVarE.equals(dVar2)) {
                                if (!dVarE.equals(dVar4)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    int i5 = dVar3.f۴۰۱۵j - 1;
                                    if (i5 <= i4) {
                                        while (true) {
                                            ((C۰۶۷۹h) dVar3.f۴۰۱۳h[i4]).f۹۸۶۰b.q(cancellationException);
                                            if (i5 == i4) {
                                                break;
                                            }
                                            i5++;
                                        }
                                    }
                                }
                            } else {
                                dVar3.a(i4 + 1, r5);
                                break;
                            }
                        }
                        if (i4 == 0) {
                            dVar3.a(0, r5);
                            break;
                        }
                        i4--;
                    }
                    if (!r3.f۹۸۸۵D) {
                        r3.L0();
                    }
                }
                objS = r13.s();
                if (objS != p۰۱۱d2.a.f۸۰۵۰h) {
                    objS = nVar;
                }
            }
            if (objS == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
