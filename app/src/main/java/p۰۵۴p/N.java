package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۴۱l2.c;
import p۰۴۳m0.C;
import p۰۴۳m0.h;
import p۰۴۳m0.i;
import p۰۴۳m0.w;
import p۰۴۵m2.j;
import p۰۵۵q.b;
import p۰۵۵q.l;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.InterfaceC۰۷۷۷l;
import p۰۶۲s0.m0;
import p۰۸۶y2.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class N extends AbstractC۰۷۷۹n implements m0, InterfaceC۰۷۷۷l {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public f f۹۷۲۸A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public b f۹۷۲۹B;
    public boolean C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public C f۹۷۳۰D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public X f۹۷۳۱w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public c f۹۷۳۲x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f۹۷۳۳y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public l f۹۷۳۴z;

    public N(c cVar, boolean z3, l lVar, X x3) {
        this.f۹۷۳۱w = x3;
        this.f۹۷۳۲x = cVar;
        this.f۹۷۳۳y = z3;
        this.f۹۷۳۴z = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object L0(N n3, d dVar) throws Throwable {
        I i3;
        n3.getClass();
        if (dVar instanceof I) {
            i3 = (I) dVar;
            int i4 = i3.f۹۶۸۷k;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                i3.f۹۶۸۷k = i4 - Integer.MIN_VALUE;
            } else {
                i3 = new I(n3, dVar);
            }
        } else {
            i3 = new I(n3, dVar);
        }
        Object obj = i3.f۹۶۸۵i;
        a aVar = a.f۸۰۵۰h;
        int i5 = i3.f۹۶۸۷k;
        if (i5 == 0) {
            Y0.d.T(obj);
            b bVar = n3.f۹۷۲۹B;
            if (bVar != null) {
                l lVar = n3.f۹۷۳۴z;
                if (lVar != null) {
                    p۰۵۵q.a aVar2 = new p۰۵۵q.a(bVar);
                    i3.f۹۶۸۴h = n3;
                    i3.f۹۶۸۷k = 1;
                    if (lVar.b(aVar2, i3) == aVar) {
                        return aVar;
                    }
                }
            }
            n3.R0(0L);
            return n.f۶۷۷۲a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n3 = i3.f۹۶۸۴h;
        Y0.d.T(obj);
        n3.f۹۷۲۹B = null;
        n3.R0(0L);
        return n.f۶۷۷۲a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object M0(N n3, C۰۷۰۲t r7, d dVar) throws Throwable {
        J j3;
        l lVar;
        b bVar;
        N n4;
        b bVar2;
        n3.getClass();
        if (dVar instanceof J) {
            j3 = (J) dVar;
            int i3 = j3.f۹۶۹۹m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                j3.f۹۶۹۹m = i3 - Integer.MIN_VALUE;
            } else {
                j3 = new J(n3, dVar);
            }
        } else {
            j3 = new J(n3, dVar);
        }
        Object obj = j3.f۹۶۹۷k;
        a aVar = a.f۸۰۵۰h;
        int i4 = j3.f۹۶۹۹m;
        if (i4 != 0) {
            if (i4 == 1) {
                r7 = j3.f۹۶۹۵i;
                n3 = j3.f۹۶۹۴h;
                Y0.d.T(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = j3.f۹۶۹۶j;
                r7 = j3.f۹۶۹۵i;
                n4 = j3.f۹۶۹۴h;
                Y0.d.T(obj);
            }
            bVar = bVar2;
            n3 = n4;
            n3.f۹۷۲۹B = bVar;
            n3.Q0(r7.f۹۹۵۲a);
            return n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        b bVar3 = n3.f۹۷۲۹B;
        if (bVar3 != null && (lVar = n3.f۹۷۳۴z) != null) {
            p۰۵۵q.a aVar2 = new p۰۵۵q.a(bVar3);
            j3.f۹۶۹۴h = n3;
            j3.f۹۶۹۵i = r7;
            j3.f۹۶۹۹m = 1;
            if (lVar.b(aVar2, j3) == aVar) {
                return aVar;
            }
        }
        bVar = new b();
        l lVar2 = n3.f۹۷۳۴z;
        if (lVar2 != null) {
            j3.f۹۶۹۴h = n3;
            j3.f۹۶۹۵i = r7;
            j3.f۹۶۹۶j = bVar;
            j3.f۹۶۹۹m = 2;
            if (lVar2.b(bVar, j3) == aVar) {
                return aVar;
            }
            n4 = n3;
            bVar2 = bVar;
            bVar = bVar2;
            n3 = n4;
        }
        n3.f۹۷۲۹B = bVar;
        n3.Q0(r7.f۹۹۵۲a);
        return n.f۶۷۷۲a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object N0(N n3, C۰۷۰۴u r6, d dVar) throws Throwable {
        K k2;
        n3.getClass();
        if (dVar instanceof K) {
            k2 = (K) dVar;
            int i3 = k2.f۹۷۱۰l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                k2.f۹۷۱۰l = i3 - Integer.MIN_VALUE;
            } else {
                k2 = new K(n3, dVar);
            }
        } else {
            k2 = new K(n3, dVar);
        }
        Object obj = k2.f۹۷۰۸j;
        a aVar = a.f۸۰۵۰h;
        int i4 = k2.f۹۷۱۰l;
        if (i4 == 0) {
            Y0.d.T(obj);
            b bVar = n3.f۹۷۲۹B;
            if (bVar != null) {
                l lVar = n3.f۹۷۳۴z;
                if (lVar != null) {
                    p۰۵۵q.c cVar = new p۰۵۵q.c(bVar);
                    k2.f۹۷۰۶h = n3;
                    k2.f۹۷۰۷i = r6;
                    k2.f۹۷۱۰l = 1;
                    if (lVar.b(cVar, k2) == aVar) {
                        return aVar;
                    }
                }
            }
            n3.R0(r6.f۹۹۵۳a);
            return n.f۶۷۷۲a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r6 = k2.f۹۷۰۷i;
        n3 = k2.f۹۷۰۶h;
        Y0.d.T(obj);
        n3.f۹۷۲۹B = null;
        n3.R0(r6.f۹۹۵۳a);
        return n.f۶۷۷۲a;
    }

    @Override // T.p
    public final void B0() {
        this.C = false;
        O0();
    }

    public final void O0() {
        b bVar = this.f۹۷۲۹B;
        if (bVar != null) {
            l lVar = this.f۹۷۳۴z;
            if (lVar != null) {
                lVar.c(new p۰۵۵q.a(bVar));
            }
            this.f۹۷۲۹B = null;
        }
    }

    public abstract Object P0(L l3, d dVar);

    public abstract void Q0(long j3);

    public abstract void R0(long j3);

    public abstract boolean S0();

    @Override // p۰۶۲s0.m0
    public final void T() {
        C c3 = this.f۹۷۳۰D;
        if (c3 != null) {
            c3.T();
        }
    }

    public final void T0(c cVar, boolean z3, l lVar, X x3, boolean z4) {
        C c3;
        this.f۹۷۳۲x = cVar;
        boolean z5 = true;
        if (this.f۹۷۳۳y != z3) {
            this.f۹۷۳۳y = z3;
            if (!z3) {
                O0();
                C c4 = this.f۹۷۳۰D;
                if (c4 != null) {
                    J0(c4);
                }
                this.f۹۷۳۰D = null;
            }
            z4 = true;
        }
        if (!j.a(this.f۹۷۳۴z, lVar)) {
            O0();
            this.f۹۷۳۴z = lVar;
        }
        if (this.f۹۷۳۱w != x3) {
            this.f۹۷۳۱w = x3;
        } else {
            z5 = z4;
        }
        if (!z5 || (c3 = this.f۹۷۳۰D) == null) {
            return;
        }
        c3.K0();
    }

    @Override // p۰۶۲s0.m0
    public void m0(h hVar, i iVar, long j3) {
        if (this.f۹۷۳۳y && this.f۹۷۳۰D == null) {
            H h3 = new H(this, null);
            h hVar2 = w.f۹۲۷۹a;
            C c3 = new C(null, null, null, h3);
            I0(c3);
            this.f۹۷۳۰D = c3;
        }
        C c4 = this.f۹۷۳۰D;
        if (c4 != null) {
            c4.m0(hVar, iVar, j3);
        }
    }
}
