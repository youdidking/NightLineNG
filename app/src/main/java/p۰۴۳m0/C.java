package p۰۴۳m0;

import E.C0;
import J.d;
import N0.b;
import T.p;
import X.k;
import Y1.n;
import java.util.ArrayList;
import java.util.List;
import p۰۱۱d2.a;
import p۰۴۱l2.e;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.m0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.n0;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p implements b, m0 {
    public h C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f۹۲۰۸u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f۹۲۰۹v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object[] f۹۲۱۰w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e f۹۲۱۱x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public n0 f۹۲۱۲y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public h f۹۲۱۳z = w.f۹۲۷۹a;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final d f۹۲۰۵A = new d(new A[16]);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final d f۹۲۰۶B = new d(new A[16]);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f۹۲۰۷D = 0;

    public C(Object obj, Object obj2, Object[] objArr, e eVar) {
        this.f۹۲۰۸u = obj;
        this.f۹۲۰۹v = obj2;
        this.f۹۲۱۰w = objArr;
        this.f۹۲۱۱x = eVar;
    }

    @Override // T.p
    public final void B0() {
        K0();
    }

    public final Object I0(e eVar, c2.d dVar) {
        C۰۸۶۵g r3 = new C۰۸۶۵g(1, k.C(dVar));
        r3.t();
        A a3 = new A(this, r3);
        synchronized (this.f۹۲۰۵A) {
            this.f۹۲۰۵A.b(a3);
            new c2.k(k.C(k.w(a3, a3, eVar)), a.f۸۰۵۰h).resumeWith(n.f۶۷۷۲a);
        }
        r3.v(new C0(22, a3));
        return r3.s();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void J0(h hVar, i iVar) {
        d dVar;
        int i3;
        Object[] objArr;
        int i4;
        A a3;
        InterfaceC۰۸۶۴f r5;
        InterfaceC۰۸۶۴f r4;
        synchronized (this.f۹۲۰۵A) {
            d dVar2 = this.f۹۲۰۶B;
            dVar2.c(dVar2.f۴۰۱۵j, this.f۹۲۰۵A);
        }
        try {
            int iOrdinal = iVar.ordinal();
            if (iOrdinal == 0) {
                dVar = this.f۹۲۰۶B;
                i3 = dVar.f۴۰۱۵j;
                if (i3 > 0) {
                    objArr = dVar.f۴۰۱۳h;
                    i4 = 0;
                    do {
                        a3 = (A) objArr[i4];
                        if (iVar == a3.f۹۲۰۱k && (r5 = a3.f۹۲۰۰j) != null) {
                            a3.f۹۲۰۰j = null;
                            r5.resumeWith(hVar);
                        }
                        i4++;
                    } while (i4 < i3);
                }
            } else if (iOrdinal == 1) {
                d dVar3 = this.f۹۲۰۶B;
                int i5 = dVar3.f۴۰۱۵j;
                if (i5 > 0) {
                    int i6 = i5 - 1;
                    Object[] objArr2 = dVar3.f۴۰۱۳h;
                    do {
                        A a4 = (A) objArr2[i6];
                        if (iVar == a4.f۹۲۰۱k && (r4 = a4.f۹۲۰۰j) != null) {
                            a4.f۹۲۰۰j = null;
                            r4.resumeWith(hVar);
                        }
                        i6--;
                    } while (i6 >= 0);
                }
            } else if (iOrdinal == 2) {
                dVar = this.f۹۲۰۶B;
                i3 = dVar.f۴۰۱۵j;
                if (i3 > 0) {
                    objArr = dVar.f۴۰۱۳h;
                    i4 = 0;
                    do {
                        a3 = (A) objArr[i4];
                        if (iVar == a3.f۹۲۰۱k) {
                            a3.f۹۲۰۰j = null;
                            r5.resumeWith(hVar);
                        }
                        i4++;
                    } while (i4 < i3);
                }
            }
        } finally {
            this.f۹۲۰۶B.h();
        }
    }

    public final void K0() {
        n0 n0Var = this.f۹۲۱۲y;
        if (n0Var != null) {
            n0Var.v(new A2.p("Pointer input was reset", 4));
            this.f۹۲۱۲y = null;
        }
    }

    @Override // p۰۶۲s0.m0
    public final void M() {
        K0();
    }

    @Override // p۰۶۲s0.m0
    public final void T() {
        h hVar = this.C;
        if (hVar == null) {
            return;
        }
        List list = hVar.f۹۲۳۵a;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!(!((r) list.get(i3)).f۹۲۵۴d)) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    r rVar = (r) list.get(i4);
                    long j3 = rVar.f۹۲۵۱a;
                    boolean z3 = rVar.f۹۲۵۴d;
                    long j4 = rVar.f۹۲۵۲b;
                    long j5 = rVar.f۹۲۵۳c;
                    arrayList.add(new r(j3, j4, j5, false, rVar.f۹۲۵۵e, j4, j5, z3, z3, 1, 0L));
                }
                h hVar2 = new h(arrayList, null);
                this.f۹۲۱۳z = hVar2;
                J0(hVar2, i.f۹۲۳۸h);
                J0(hVar2, i.f۹۲۳۹i);
                J0(hVar2, i.f۹۲۴۰j);
                this.C = null;
                return;
            }
        }
    }

    @Override // N0.b
    public final float b() {
        return AbstractC۰۷۷۲g.t(this).f۱۰۴۹۶x.b();
    }

    @Override // p۰۶۲s0.m0
    public final void m0(h hVar, i iVar, long j3) {
        this.f۹۲۰۷D = j3;
        if (iVar == i.f۹۲۳۸h) {
            this.f۹۲۱۳z = hVar;
        }
        if (this.f۹۲۱۲y == null) {
            this.f۹۲۱۲y = AbstractC۰۸۸۳z.r(w0(), null, 4, new B(this, null), 1);
        }
        J0(hVar, iVar);
        List list = hVar.f۹۲۳۵a;
        int size = list.size();
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z3 = true;
                break;
            } else if (!p.c((r) list.get(i3))) {
                break;
            } else {
                i3++;
            }
        }
        if (!(!z3)) {
            hVar = null;
        }
        this.C = hVar;
    }

    @Override // p۰۶۲s0.m0
    public final void n() {
        K0();
    }

    @Override // N0.b
    public final float r() {
        return AbstractC۰۷۷۲g.t(this).f۱۰۴۹۶x.r();
    }
}
