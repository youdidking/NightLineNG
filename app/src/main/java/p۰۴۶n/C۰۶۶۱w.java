package p۰۴۶n;

import X.k;
import Y.c;
import Y.r;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p۰۳۶k0.d;
import p۰۴۱l2.a;
import p۰۴۳m0.C;
import p۰۴۳m0.p;
import p۰۴۳m0.w;
import p۰۴۵m2.j;
import p۰۵۵q.h;
import p۰۵۵q.i;
import p۰۵۵q.l;
import p۰۵۵q.m;
import p۰۵۵q.n;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.m0;
import p۰۶۲s0.o0;
import p۰۶۲s0.r0;
import p۰۶۳s2.e;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۸z0.g;
import p۰۸۸z0.q;
import p۰۸۸z0.s;

/* JADX INFO: renamed from: n.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۶۶۱w extends AbstractC۰۷۷۹n implements m0, d, c, o0, r0 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final d0 f۹۵۲۰N = new d0(2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f۹۵۲۱A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public a f۹۵۲۲B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final J f۹۵۲۳D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public C f۹۵۲۴E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public InterfaceC۰۷۷۸m f۹۵۲۵F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public n f۹۵۲۶G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public h f۹۵۲۷H;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public l f۹۵۳۰K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f۹۵۳۱L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final d0 f۹۵۳۲M;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public l f۹۵۳۳w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public U f۹۵۳۴x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f۹۵۳۵y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public g f۹۵۳۶z;
    public final E C = new E();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final LinkedHashMap f۹۵۲۸I = new LinkedHashMap();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f۹۵۲۹J = 0;

    public C۰۶۶۱w(l lVar, U u3, boolean z3, String str, g gVar, a aVar) {
        this.f۹۵۳۳w = lVar;
        this.f۹۵۳۴x = u3;
        this.f۹۵۳۵y = str;
        this.f۹۵۳۶z = gVar;
        this.f۹۵۲۱A = z3;
        this.f۹۵۲۲B = aVar;
        this.f۹۵۲۳D = new J(lVar);
        l lVar2 = this.f۹۵۳۳w;
        this.f۹۵۳۰K = lVar2;
        this.f۹۵۳۱L = lVar2 == null && this.f۹۵۳۴x != null;
        this.f۹۵۳۲M = f۹۵۲۰N;
    }

    @Override // T.p
    public final void A0() {
        if (!this.f۹۵۳۱L) {
            N0();
        }
        if (this.f۹۵۲۱A) {
            I0(this.C);
            I0(this.f۹۵۲۳D);
        }
    }

    @Override // T.p
    public final void B0() {
        M0();
        if (this.f۹۵۳۰K == null) {
            this.f۹۵۳۳w = null;
        }
        InterfaceC۰۷۷۸m r3 = this.f۹۵۲۵F;
        if (r3 != null) {
            J0(r3);
        }
        this.f۹۵۲۵F = null;
    }

    public final void M0() {
        l lVar = this.f۹۵۳۳w;
        LinkedHashMap linkedHashMap = this.f۹۵۲۸I;
        if (lVar != null) {
            n nVar = this.f۹۵۲۶G;
            if (nVar != null) {
                lVar.c(new m(nVar));
            }
            h hVar = this.f۹۵۲۷H;
            if (hVar != null) {
                lVar.c(new i(hVar));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                lVar.c(new m((n) it.next()));
            }
        }
        this.f۹۵۲۶G = null;
        this.f۹۵۲۷H = null;
        linkedHashMap.clear();
    }

    public final void N0() {
        U u3;
        if (this.f۹۵۲۵F == null && (u3 = this.f۹۵۳۴x) != null) {
            if (this.f۹۵۳۳w == null) {
                this.f۹۵۳۳w = new l();
            }
            this.f۹۵۲۳D.L0(this.f۹۵۳۳w);
            l lVar = this.f۹۵۳۳w;
            j.c(lVar);
            InterfaceC۰۷۷۸m r3 = u3.b(lVar);
            I0(r3);
            this.f۹۵۲۵F = r3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    public final void O0(l lVar, U u3, boolean z3, String str, g gVar, a aVar) {
        boolean z4;
        boolean z5;
        InterfaceC۰۷۷۸m r4;
        boolean z6 = false;
        if (j.a(this.f۹۵۳۰K, lVar)) {
            z4 = false;
        } else {
            M0();
            this.f۹۵۳۰K = lVar;
            this.f۹۵۳۳w = lVar;
            z4 = true;
        }
        if (!j.a(this.f۹۵۳۴x, u3)) {
            this.f۹۵۳۴x = u3;
            z4 = true;
        }
        boolean z7 = this.f۹۵۲۱A;
        J j3 = this.f۹۵۲۳D;
        if (z7 != z3) {
            InterfaceC۰۷۷۸m r5 = this.C;
            if (z3) {
                I0(r5);
                I0(j3);
            } else {
                J0(r5);
                J0(j3);
                M0();
            }
            AbstractC۰۷۷۲g.o(this);
            this.f۹۵۲۱A = z3;
        }
        if (!j.a(this.f۹۵۳۵y, str)) {
            this.f۹۵۳۵y = str;
            AbstractC۰۷۷۲g.o(this);
        }
        if (!j.a(this.f۹۵۳۶z, gVar)) {
            this.f۹۵۳۶z = gVar;
            AbstractC۰۷۷۲g.o(this);
        }
        this.f۹۵۲۲B = aVar;
        boolean z8 = this.f۹۵۳۱L;
        l lVar2 = this.f۹۵۳۰K;
        if (z8 != (lVar2 == null && this.f۹۵۳۴x != null)) {
            if (lVar2 == null && this.f۹۵۳۴x != null) {
                z6 = true;
            }
            this.f۹۵۳۱L = z6;
            z5 = (z6 || this.f۹۵۲۵F != null) ? z4 : true;
        }
        if (z5 && ((r4 = this.f۹۵۲۵F) != null || !this.f۹۵۳۱L)) {
            if (r4 != null) {
                J0(r4);
            }
            this.f۹۵۲۵F = null;
            N0();
        }
        j3.L0(this.f۹۵۳۳w);
    }

    @Override // p۰۶۲s0.m0
    public final void T() {
        h hVar;
        l lVar = this.f۹۵۳۳w;
        if (lVar != null && (hVar = this.f۹۵۲۷H) != null) {
            lVar.c(new i(hVar));
        }
        this.f۹۵۲۷H = null;
        C c3 = this.f۹۵۲۴E;
        if (c3 != null) {
            c3.T();
        }
    }

    @Override // p۰۶۲s0.o0
    public final boolean Z() {
        return true;
    }

    @Override // Y.c
    public final void f0(r rVar) {
        if (rVar.a()) {
            N0();
        }
        if (this.f۹۵۲۱A) {
            this.f۹۵۲۳D.f0(rVar);
        }
    }

    @Override // p۰۶۲s0.o0
    public final void k(p۰۸۸z0.j jVar) {
        g gVar = this.f۹۵۳۶z;
        if (gVar != null) {
            s.e(jVar, gVar.f۱۲۳۵۸a);
        }
        String str = this.f۹۵۳۵y;
        A.h hVar = new A.h(23, this);
        e[] eVarArr = s.f۱۲۴۴۹a;
        jVar.c(p۰۸۸z0.i.f۱۲۳۶۴b, new p۰۸۸z0.a(str, hVar));
        if (this.f۹۵۲۱A) {
            this.f۹۵۲۳D.k(jVar);
        } else {
            jVar.c(q.f۱۲۴۳۰i, Y1.n.f۶۷۷۲a);
        }
        L0(jVar);
    }

    @Override // p۰۶۲s0.m0
    public final void m0(p۰۴۳m0.h hVar, p۰۴۳m0.i iVar, long j3) {
        InterfaceC۰۸۸۲y r3;
        p۰۴۱l2.e eVar;
        long j4 = ((j3 >> 33) << 32) | (((j3 << 32) >> 33) & 4294967295L);
        this.f۹۵۲۹J = X.d.g((int) (j4 >> 32), (int) (j4 & 4294967295L));
        N0();
        if (this.f۹۵۲۱A && iVar == p۰۴۳m0.i.f۹۲۳۹i) {
            int i3 = hVar.f۹۲۳۷c;
            if (p.d(i3, 4)) {
                r3 = w0();
                eVar = new C۰۶۴۶g(this, null);
            } else if (p.d(i3, 5)) {
                r3 = w0();
                eVar = new C۰۶۴۷h(this, null);
            }
            AbstractC۰۸۸۳z.r(r3, null, 0, eVar, 3);
        }
        if (this.f۹۵۲۴E == null) {
            C۰۶۴۸i r4 = new C۰۶۴۸i(this, null);
            p۰۴۳m0.h hVar2 = w.f۹۲۷۹a;
            C c3 = new C(null, null, null, r4);
            I0(c3);
            this.f۹۵۲۴E = c3;
        }
        C c4 = this.f۹۵۲۴E;
        if (c4 != null) {
            c4.m0(hVar, iVar, j3);
        }
    }

    @Override // p۰۳۶k0.d
    public final boolean p(KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // p۰۳۶k0.d
    public final boolean t(KeyEvent keyEvent) {
        int iD0;
        n nVar;
        int iD1;
        N0();
        boolean z3 = this.f۹۵۲۱A;
        LinkedHashMap linkedHashMap = this.f۹۵۲۸I;
        if (z3) {
            int i3 = AbstractC۰۶۶۲x.f۹۵۳۸b;
            if (X.d.w(p۰۳۶k0.c.i0(keyEvent), 2) && ((iD1 = (int) (p۰۳۶k0.c.d0(keyEvent) >> 32)) == 23 || iD1 == 66 || iD1 == 160)) {
                if (linkedHashMap.containsKey(new p۰۳۶k0.a(k.d(keyEvent.getKeyCode())))) {
                    return false;
                }
                n nVar2 = new n(this.f۹۵۲۹J);
                linkedHashMap.put(new p۰۳۶k0.a(k.d(keyEvent.getKeyCode())), nVar2);
                if (this.f۹۵۳۳w != null) {
                    AbstractC۰۸۸۳z.r(w0(), null, 0, new C۰۶۴۴e(this, nVar2, null), 3);
                }
            } else {
                if (this.f۹۵۲۱A) {
                    return false;
                }
                int i4 = AbstractC۰۶۶۲x.f۹۵۳۸b;
                if (X.d.w(p۰۳۶k0.c.i0(keyEvent), 1)) {
                    return false;
                }
                iD0 = (int) (p۰۳۶k0.c.d0(keyEvent) >> 32);
                if (iD0 == 23 && iD0 != 66 && iD0 != 160) {
                    return false;
                }
                nVar = (n) linkedHashMap.remove(new p۰۳۶k0.a(k.d(keyEvent.getKeyCode())));
                if (nVar != null && this.f۹۵۳۳w != null) {
                    AbstractC۰۸۸۳z.r(w0(), null, 0, new C۰۶۴۵f(this, nVar, null), 3);
                }
                this.f۹۵۲۲B.invoke();
            }
        } else {
            if (this.f۹۵۲۱A) {
                return false;
            }
            int i5 = AbstractC۰۶۶۲x.f۹۵۳۸b;
            if (X.d.w(p۰۳۶k0.c.i0(keyEvent), 1)) {
                return false;
            }
            iD0 = (int) (p۰۳۶k0.c.d0(keyEvent) >> 32);
            if (iD0 == 23) {
            }
            nVar = (n) linkedHashMap.remove(new p۰۳۶k0.a(k.d(keyEvent.getKeyCode())));
            if (nVar != null) {
                AbstractC۰۸۸۳z.r(w0(), null, 0, new C۰۶۴۵f(this, nVar, null), 3);
            }
            this.f۹۵۲۲B.invoke();
        }
        return true;
    }

    @Override // p۰۶۲s0.r0
    public final Object x() {
        return this.f۹۵۳۲M;
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }

    public void L0(p۰۸۸z0.j jVar) {
    }
}
