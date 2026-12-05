package p۰۹۰z2;

import A2.AbstractC۰۰۰۱b;
import A2.AbstractC۰۰۰۲c;
import A2.AbstractC۰۰۰۳d;
import A2.r;
import B2.x;
import X.k;
import Y1.n;
import c2.d;
import c2.i;
import java.util.Arrays;
import p۰۱۱d2.a;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۷۸w2.C۰۸۶۳e;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public class G extends AbstractC۰۰۰۱b implements z, InterfaceC۰۹۱۶e, r {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f۱۲۴۹۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f۱۲۴۹۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f۱۲۴۹۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object[] f۱۲۴۹۳o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f۱۲۴۹۴p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f۱۲۴۹۵q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f۱۲۴۹۶r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f۱۲۴۹۷s;

    public G(int i3, int i4, int i5) {
        this.f۱۲۴۹۰l = i3;
        this.f۱۲۴۹۱m = i4;
        this.f۱۲۴۹۲n = i5;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:34:0x0081, B:38:0x0094, B:41:0x009b, B:42:0x009f, B:43:0x00a0, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0094 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:34:0x0081, B:38:0x0094, B:41:0x009b, B:42:0x009f, B:43:0x00a0, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [z2.f] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [A2.b] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [z2.G] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [z2.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [A2.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [z2.I] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [z2.I] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ae -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x0092
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void m(p۰۹۰z2.G r8, p۰۹۰z2.InterfaceC۰۹۱۷f r9, c2.d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof p۰۹۰z2.F
            if (r0 == 0) goto L13
            r0 = r10
            z2.F r0 = (p۰۹۰z2.F) r0
            int r1 = r0.f۱۲۴۸۹n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f۱۲۴۸۹n = r1
            goto L18
        L13:
            z2.F r0 = new z2.F
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f۱۲۴۸۷l
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۱۲۴۸۹n
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            w2.X r8 = r0.f۱۲۴۸۶k
            z2.I r9 = r0.f۱۲۴۸۵j
            z2.f r2 = r0.f۱۲۴۸۴i
            z2.G r5 = r0.f۱۲۴۸۳h
            Y0.d.T(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L76
        L38:
            r8 = move-exception
            goto Lb4
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            w2.X r8 = r0.f۱۲۴۸۶k
            z2.I r9 = r0.f۱۲۴۸۵j
            z2.f r2 = r0.f۱۲۴۸۴i
            z2.G r5 = r0.f۱۲۴۸۳h
            Y0.d.T(r10)     // Catch: java.lang.Throwable -> L38
            goto L79
        L4f:
            z2.I r9 = r0.f۱۲۴۸۵j
            z2.f r8 = r0.f۱۲۴۸۴i
            z2.G r2 = r0.f۱۲۴۸۳h
            Y0.d.T(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb4
        L5e:
            Y0.d.T(r10)
            A2.d r10 = r8.a()
            z2.I r10 = (p۰۹۰z2.I) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            c2.i r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lb1
            w2.v r5 = p۰۷۸w2.C۰۸۷۹v.f۱۱۷۶۲i     // Catch: java.lang.Throwable -> Lb1
            c2.g r2 = r2.O(r5)     // Catch: java.lang.Throwable -> Lb1
            w2.X r2 = (p۰۷۸w2.X) r2     // Catch: java.lang.Throwable -> Lb1
        L76:
            r5 = r8
            r8 = r2
            r2 = r10
        L79:
            java.lang.Object r10 = r5.u(r9)     // Catch: java.lang.Throwable -> L38
            B2.x r6 = p۰۹۰z2.H.f۱۲۴۹۸a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L92
            r0.f۱۲۴۸۳h = r5     // Catch: java.lang.Throwable -> L38
            r0.f۱۲۴۸۴i = r2     // Catch: java.lang.Throwable -> L38
            r0.f۱۲۴۸۵j = r9     // Catch: java.lang.Throwable -> L38
            r0.f۱۲۴۸۶k = r8     // Catch: java.lang.Throwable -> L38
            r0.f۱۲۴۸۹n = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.j(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L79
            return
        L92:
            if (r8 == 0) goto La0
            boolean r6 = r8.a()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9b
            goto La0
        L9b:
            java.util.concurrent.CancellationException r8 = r8.g()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La0:
            r0.f۱۲۴۸۳h = r5     // Catch: java.lang.Throwable -> L38
            r0.f۱۲۴۸۴i = r2     // Catch: java.lang.Throwable -> L38
            r0.f۱۲۴۸۵j = r9     // Catch: java.lang.Throwable -> L38
            r0.f۱۲۴۸۶k = r8     // Catch: java.lang.Throwable -> L38
            r0.f۱۲۴۸۹n = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.c(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Lb1:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb4:
            r5.g(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۹۰z2.G.m(z2.G, z2.f, c2.d):void");
    }

    @Override // p۰۹۰z2.z
    public final void b() {
        synchronized (this) {
            v(q() + ((long) this.f۱۲۴۹۶r), this.f۱۲۴۹۵q, q() + ((long) this.f۱۲۴۹۶r), q() + ((long) this.f۱۲۴۹۶r) + ((long) this.f۱۲۴۹۷s));
        }
    }

    @Override // p۰۹۰z2.InterfaceC۰۹۱۷f
    public final Object c(Object obj, d dVar) {
        d[] dVarArrP;
        E e3;
        if (d(obj)) {
            return n.f۶۷۷۲a;
        }
        C۰۸۶۵g r6 = new C۰۸۶۵g(1, k.C(dVar));
        r6.t();
        d[] dVarArrP2 = AbstractC۰۰۰۲c.f۱۰۹a;
        synchronized (this) {
            try {
                if (s(obj)) {
                    r6.resumeWith(n.f۶۷۷۲a);
                    dVarArrP = p(dVarArrP2);
                    e3 = null;
                } else {
                    E e4 = new E(this, ((long) (this.f۱۲۴۹۶r + this.f۱۲۴۹۷s)) + q(), obj, r6);
                    o(e4);
                    this.f۱۲۴۹۷s++;
                    if (this.f۱۲۴۹۱m == 0) {
                        dVarArrP2 = p(dVarArrP2);
                    }
                    dVarArrP = dVarArrP2;
                    e3 = e4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (e3 != null) {
            r6.v(new C۰۸۶۳e(1, e3));
        }
        for (d dVar2 : dVarArrP) {
            if (dVar2 != null) {
                dVar2.resumeWith(n.f۶۷۷۲a);
            }
        }
        Object objS = r6.s();
        a aVar = a.f۸۰۵۰h;
        if (objS != aVar) {
            objS = n.f۶۷۷۲a;
        }
        return objS == aVar ? objS : n.f۶۷۷۲a;
    }

    @Override // p۰۹۰z2.z
    public final boolean d(Object obj) {
        int i3;
        boolean z3;
        d[] dVarArrP = AbstractC۰۰۰۲c.f۱۰۹a;
        synchronized (this) {
            if (s(obj)) {
                dVarArrP = p(dVarArrP);
                z3 = true;
            } else {
                z3 = false;
            }
        }
        for (d dVar : dVarArrP) {
            if (dVar != null) {
                dVar.resumeWith(n.f۶۷۷۲a);
            }
        }
        return z3;
    }

    @Override // A2.AbstractC۰۰۰۱b
    public final AbstractC۰۰۰۳d e() {
        I i3 = new I();
        i3.f۱۲۵۰۱a = -1L;
        return i3;
    }

    @Override // A2.AbstractC۰۰۰۱b
    public final AbstractC۰۰۰۳d[] f() {
        return new I[2];
    }

    @Override // A2.r
    public final InterfaceC۰۹۱۶e h(i iVar, int i3, int i4) {
        return H.l(this, iVar, i3, i4);
    }

    public final Object j(I i3, F f3) {
        C۰۸۶۵g r3 = new C۰۸۶۵g(1, k.C(f3));
        r3.t();
        synchronized (this) {
            if (t(i3) < 0) {
                i3.f۱۲۵۰۲b = r3;
            } else {
                r3.resumeWith(n.f۶۷۷۲a);
            }
        }
        Object objS = r3.s();
        return objS == a.f۸۰۵۰h ? objS : n.f۶۷۷۲a;
    }

    @Override // p۰۹۰z2.InterfaceC۰۹۱۶e
    public final Object k(InterfaceC۰۹۱۷f r3, d dVar) throws Throwable {
        m(this, r3, dVar);
        return a.f۸۰۵۰h;
    }

    public final void l() {
        if (this.f۱۲۴۹۱m != 0 || this.f۱۲۴۹۷s > 1) {
            Object[] objArr = this.f۱۲۴۹۳o;
            j.c(objArr);
            while (this.f۱۲۴۹۷s > 0) {
                long jQ = q();
                int i3 = this.f۱۲۴۹۶r;
                int i4 = this.f۱۲۴۹۷s;
                if (objArr[((int) ((jQ + ((long) (i3 + i4))) - 1)) & (objArr.length - 1)] != H.f۱۲۴۹۸a) {
                    return;
                }
                this.f۱۲۴۹۷s = i4 - 1;
                H.e(objArr, q() + ((long) (this.f۱۲۴۹۶r + this.f۱۲۴۹۷s)), null);
            }
        }
    }

    public final void n() {
        AbstractC۰۰۰۳d[] r3;
        Object[] objArr = this.f۱۲۴۹۳o;
        j.c(objArr);
        H.e(objArr, q(), null);
        this.f۱۲۴۹۶r--;
        long jQ = q() + 1;
        if (this.f۱۲۴۹۴p < jQ) {
            this.f۱۲۴۹۴p = jQ;
        }
        if (this.f۱۲۴۹۵q < jQ) {
            if (this.f۱۰۶i != 0 && (r3 = this.f۱۰۵h) != null) {
                for (AbstractC۰۰۰۳d r5 : r3) {
                    if (r5 != null) {
                        I i3 = (I) r5;
                        long j3 = i3.f۱۲۵۰۱a;
                        if (j3 >= 0 && j3 < jQ) {
                            i3.f۱۲۵۰۱a = jQ;
                        }
                    }
                }
            }
            this.f۱۲۴۹۵q = jQ;
        }
    }

    public final void o(Object obj) {
        int i3 = this.f۱۲۴۹۶r + this.f۱۲۴۹۷s;
        Object[] objArrR = this.f۱۲۴۹۳o;
        if (objArrR == null) {
            objArrR = r(null, 0, 2);
        } else if (i3 >= objArrR.length) {
            objArrR = r(objArrR, i3, objArrR.length * 2);
        }
        H.e(objArrR, q() + ((long) i3), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [c2.d[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final d[] p(d[] dVarArr) {
        AbstractC۰۰۰۳d[] r3;
        I i3;
        C۰۸۶۵g r5;
        int length = dVarArr.length;
        if (this.f۱۰۶i != 0 && (r3 = this.f۱۰۵h) != null) {
            int length2 = r3.length;
            int i4 = 0;
            dVarArr = dVarArr;
            while (i4 < length2) {
                AbstractC۰۰۰۳d r4 = r3[i4];
                if (r4 != null && (r5 = (i3 = (I) r4).f۱۲۵۰۲b) != null && t(i3) >= 0) {
                    int length3 = dVarArr.length;
                    dVarArr = dVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) dVarArr, Math.max(2, dVarArr.length * 2));
                        j.e(objArrCopyOf, "copyOf(this, newSize)");
                        dVarArr = objArrCopyOf;
                    }
                    ((d[]) dVarArr)[length] = r5;
                    i3.f۱۲۵۰۲b = null;
                    length++;
                }
                i4++;
                dVarArr = dVarArr;
            }
        }
        return (d[]) dVarArr;
    }

    public final long q() {
        return Math.min(this.f۱۲۴۹۵q, this.f۱۲۴۹۴p);
    }

    public final Object[] r(Object[] objArr, int i3, int i4) {
        if (i4 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i4];
        this.f۱۲۴۹۳o = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jQ = q();
        for (int i5 = 0; i5 < i3; i5++) {
            long j3 = ((long) i5) + jQ;
            H.e(objArr2, j3, objArr[((int) j3) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean s(Object obj) {
        int i3 = this.f۱۰۶i;
        int i4 = this.f۱۲۴۹۰l;
        if (i3 == 0) {
            if (i4 != 0) {
                o(obj);
                int i5 = this.f۱۲۴۹۶r + 1;
                this.f۱۲۴۹۶r = i5;
                if (i5 > i4) {
                    n();
                }
                this.f۱۲۴۹۵q = q() + ((long) this.f۱۲۴۹۶r);
            }
            return true;
        }
        int i6 = this.f۱۲۴۹۶r;
        int i7 = this.f۱۲۴۹۱m;
        if (i6 >= i7 && this.f۱۲۴۹۵q <= this.f۱۲۴۹۴p) {
            int iC = AbstractC۰۶۲۱j.c(this.f۱۲۴۹۲n);
            if (iC == 0) {
                return false;
            }
            if (iC == 2) {
                return true;
            }
        }
        o(obj);
        int i8 = this.f۱۲۴۹۶r + 1;
        this.f۱۲۴۹۶r = i8;
        if (i8 > i7) {
            n();
        }
        long jQ = q() + ((long) this.f۱۲۴۹۶r);
        long j3 = this.f۱۲۴۹۴p;
        if (((int) (jQ - j3)) > i4) {
            v(j3 + 1, this.f۱۲۴۹۵q, q() + ((long) this.f۱۲۴۹۶r), q() + ((long) this.f۱۲۴۹۶r) + ((long) this.f۱۲۴۹۷s));
        }
        return true;
    }

    public final long t(I i3) {
        long j3 = i3.f۱۲۵۰۱a;
        if (j3 < q() + ((long) this.f۱۲۴۹۶r)) {
            return j3;
        }
        if (this.f۱۲۴۹۱m <= 0 && j3 <= q() && this.f۱۲۴۹۷s != 0) {
            return j3;
        }
        return -1L;
    }

    public final Object u(I i3) {
        Object obj;
        d[] dVarArrW = AbstractC۰۰۰۲c.f۱۰۹a;
        synchronized (this) {
            try {
                long jT = t(i3);
                if (jT < 0) {
                    obj = H.f۱۲۴۹۸a;
                } else {
                    long j3 = i3.f۱۲۵۰۱a;
                    Object[] objArr = this.f۱۲۴۹۳o;
                    j.c(objArr);
                    Object obj2 = objArr[((int) jT) & (objArr.length - 1)];
                    if (obj2 instanceof E) {
                        obj2 = ((E) obj2).f۱۲۴۸۱j;
                    }
                    i3.f۱۲۵۰۱a = jT + 1;
                    Object obj3 = obj2;
                    dVarArrW = w(j3);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (d dVar : dVarArrW) {
            if (dVar != null) {
                dVar.resumeWith(n.f۶۷۷۲a);
            }
        }
        return obj;
    }

    public final void v(long j3, long j4, long j5, long j6) {
        long jMin = Math.min(j4, j3);
        for (long jQ = q(); jQ < jMin; jQ++) {
            Object[] objArr = this.f۱۲۴۹۳o;
            j.c(objArr);
            H.e(objArr, jQ, null);
        }
        this.f۱۲۴۹۴p = j3;
        this.f۱۲۴۹۵q = j4;
        this.f۱۲۴۹۶r = (int) (j5 - jMin);
        this.f۱۲۴۹۷s = (int) (j6 - j5);
    }

    public final d[] w(long j3) {
        long j4;
        long j5;
        d[] dVarArr;
        long j6;
        AbstractC۰۰۰۳d[] r8;
        long j7 = this.f۱۲۴۹۵q;
        d[] dVarArr2 = AbstractC۰۰۰۲c.f۱۰۹a;
        if (j3 > j7) {
            return dVarArr2;
        }
        long jQ = q();
        long j8 = ((long) this.f۱۲۴۹۶r) + jQ;
        int i3 = this.f۱۲۴۹۱m;
        if (i3 == 0 && this.f۱۲۴۹۷s > 0) {
            j8++;
        }
        if (this.f۱۰۶i != 0 && (r8 = this.f۱۰۵h) != null) {
            for (AbstractC۰۰۰۳d r13 : r8) {
                if (r13 != null) {
                    long j9 = ((I) r13).f۱۲۵۰۱a;
                    if (j9 >= 0 && j9 < j8) {
                        j8 = j9;
                    }
                }
            }
        }
        if (j8 <= this.f۱۲۴۹۵q) {
            return dVarArr2;
        }
        long jQ2 = q() + ((long) this.f۱۲۴۹۶r);
        int iMin = this.f۱۰۶i > 0 ? Math.min(this.f۱۲۴۹۷s, i3 - ((int) (jQ2 - j8))) : this.f۱۲۴۹۷s;
        long j10 = ((long) this.f۱۲۴۹۷s) + jQ2;
        x xVar = H.f۱۲۴۹۸a;
        if (iMin > 0) {
            d[] dVarArr3 = new d[iMin];
            Object[] objArr = this.f۱۲۴۹۳o;
            j.c(objArr);
            long j11 = jQ2;
            int i4 = 0;
            while (true) {
                if (jQ2 >= j10) {
                    j4 = j8;
                    j5 = j10;
                    break;
                }
                j4 = j8;
                Object obj = objArr[((int) jQ2) & (objArr.length - 1)];
                if (obj != xVar) {
                    j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    E e3 = (E) obj;
                    int i5 = i4 + 1;
                    j5 = j10;
                    dVarArr3[i4] = e3.f۱۲۴۸۲k;
                    H.e(objArr, jQ2, xVar);
                    H.e(objArr, j11, e3.f۱۲۴۸۱j);
                    j6 = 1;
                    j11++;
                    if (i5 >= iMin) {
                        break;
                    }
                    i4 = i5;
                } else {
                    j5 = j10;
                    j6 = 1;
                }
                jQ2 += j6;
                j8 = j4;
                j10 = j5;
            }
            dVarArr = dVarArr3;
            jQ2 = j11;
        } else {
            j4 = j8;
            j5 = j10;
            dVarArr = dVarArr2;
        }
        int i6 = (int) (jQ2 - jQ);
        long j12 = this.f۱۰۶i == 0 ? jQ2 : j4;
        long jMax = Math.max(this.f۱۲۴۹۴p, jQ2 - ((long) Math.min(this.f۱۲۴۹۰l, i6)));
        if (i3 == 0 && jMax < j5) {
            Object[] objArr2 = this.f۱۲۴۹۳o;
            j.c(objArr2);
            if (j.a(objArr2[((int) jMax) & (objArr2.length - 1)], xVar)) {
                jQ2++;
                jMax++;
            }
        }
        v(jMax, j12, jQ2, j5);
        l();
        return (dVarArr.length == 0) ^ true ? p(dVarArr) : dVarArr;
    }
}
