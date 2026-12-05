package p۰۴۶n;

import H.C۰۲۱۴u;
import T.p;
import android.view.ViewGroup;
import android.view.ViewParent;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۴p.C۰۶۶۵a;
import p۰۵۴p.C۰۶۷۰c0;
import p۰۵۵q.l;
import p۰۵۵q.n;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.E;
import p۰۶۲s0.p0;
import p۰۶۲s0.r0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: n.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۲c extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f۹۴۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۴۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۱w f۹۴۰۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۹۴۰۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l f۹۴۱۰l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۲c(C۰۶۶۱w r3, long j3, l lVar, d dVar) {
        super(2, dVar);
        this.f۹۴۰۸j = r3;
        this.f۹۴۰۹k = j3;
        this.f۹۴۱۰l = lVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۴۲c(this.f۹۴۰۸j, this.f۹۴۰۹k, this.f۹۴۱۰l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۴۲c) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [T.p] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.view.ViewGroup] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z3;
        boolean z4;
        C۰۲۱۴u r6;
        boolean z5;
        n nVar;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۴۰۷i;
        C۰۶۶۱w r4 = this.f۹۴۰۸j;
        if (i3 != 0) {
            if (i3 == 1) {
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                nVar = this.f۹۴۰۶h;
                Y0.d.T(obj);
            }
            r4.f۹۵۲۶G = nVar;
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        C۰۶۶۵a r3 = C۰۶۷۰c0.f۹۸۳۵v;
        p pVar = r4.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        p pVar2 = pVar.f۶۴۷۴l;
        E eT = AbstractC۰۷۷۲g.t(r4);
        boolean z6 = false;
        loop0: while (eT != null) {
            if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 262144) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 262144) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof r0) {
                                r0 r0Var = (r0) F3;
                                if (r3.equals(r0Var.x())) {
                                    z6 = z6 || ((C۰۶۷۰c0) r0Var).f۹۸۳۶u;
                                    z5 = !z6;
                                } else {
                                    z5 = true;
                                }
                                if (!z5) {
                                    break loop0;
                                }
                            } else if ((F3.f۶۴۷۲j & 262144) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                int i4 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar3 != null) {
                                    if ((pVar3.f۶۴۷۲j & 262144) != 0) {
                                        i4++;
                                        dVar = dVar;
                                        if (i4 == 1) {
                                            F3 = pVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new J.d(new p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.b(F3);
                                                F3 = 0;
                                            }
                                            dVar.b(pVar3);
                                        }
                                    }
                                    pVar3 = pVar3.f۶۴۷۵m;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i4 == 1) {
                                }
                            }
                            F3 = AbstractC۰۷۷۲g.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r6 = eT.C) == null) ? null : (p0) r6.f۲۸۵۵e;
        }
        if (z6) {
            z3 = true;
        } else {
            int i5 = AbstractC۰۶۶۲x.f۹۵۳۸b;
            ?? V3 = AbstractC۰۷۷۲g.v(r4);
            while (true) {
                ViewParent parent = V3.getParent();
                if (parent == null || !(parent instanceof ViewGroup)) {
                    z4 = false;
                    break;
                }
                V3 = (ViewGroup) parent;
                if (V3.shouldDelayChildPressedState()) {
                    z4 = true;
                    break;
                }
            }
            if (z4) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            long j3 = AbstractC۰۶۶۲x.f۹۵۳۷a;
            this.f۹۴۰۷i = 1;
            if (AbstractC۰۸۸۳z.f(j3, this) == aVar) {
                return aVar;
            }
        }
        nVar = new n(this.f۹۴۰۹k);
        this.f۹۴۰۶h = nVar;
        this.f۹۴۰۷i = 2;
        if (this.f۹۴۱۰l.b(nVar, this) == aVar) {
            return aVar;
        }
        r4.f۹۵۲۶G = nVar;
        return Y1.n.f۶۷۷۲a;
    }
}
