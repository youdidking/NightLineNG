package V;

import B0.C۰۰۳۴f;
import B0.F;
import B0.G;
import D.t;
import I1.C۰۲۷۴h0;
import I1.C۰۲۸۱j1;
import N0.m;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.lifecycle.InterfaceC۰۴۹۲e;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import p۰۳۱j.AbstractC۰۵۹۴i;
import p۰۳۱j.C۰۵۹۱f;
import p۰۳۱j.q;
import p۰۳۱j.r;
import p۰۴۵m2.j;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.E;
import p۰۶۲s0.b0;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۶۵t0.G0;
import p۰۶۵t0.K;
import p۰۶۵t0.M;
import p۰۶۵t0.N0;
import p۰۶۸u.k;
import p۰۷۶w0.d;
import p۰۷۶w0.h;
import p۰۸۶y2.i;
import p۰۸۸z0.g;
import p۰۸۸z0.n;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC۰۴۹۲e, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۸۴۵t f۶۵۵۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p۰۴۱l2.a f۶۵۵۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f۶۵۵۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f۶۵۵۹k = new q();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f۶۵۶۰l = new r();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f۶۵۶۱m = 100;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۶۵۶۲n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f۶۵۶۳o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C۰۵۹۱f f۶۵۶۴p = new C۰۵۹۱f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p۰۸۶y2.b f۶۵۶۵q = i.a(1, 0, 6);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f۶۵۶۶r = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public q f۶۵۶۷s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f۶۵۶۸t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final q f۶۵۶۹u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public N0 f۶۵۷۰v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۶۵۷۱w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final t f۶۵۷۲x;

    public c(C۰۸۴۵t r3, C۰۲۸۱j1 r4) {
        this.f۶۵۵۶h = r3;
        this.f۶۵۵۷i = r4;
        q qVar = AbstractC۰۵۹۴i.f۸۵۸۳a;
        j.d(qVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f۶۵۶۷s = qVar;
        this.f۶۵۶۹u = new q();
        n nVarA = r3.getSemanticsOwner().a();
        j.d(qVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f۶۵۷۰v = new N0(nVarA, qVar);
        this.f۶۵۷۲x = new t(3, this);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006c A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008d -> B:25:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(c2.d r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof V.b
            if (r0 == 0) goto L13
            r0 = r9
            V.b r0 = (V.b) r0
            int r1 = r0.f۶۵۵۵l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f۶۵۵۵l = r1
            goto L18
        L13:
            V.b r0 = new V.b
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f۶۵۵۳j
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۶۵۵۵l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            y2.a r2 = r0.f۶۵۵۲i
            V.c r5 = r0.f۶۵۵۱h
            Y0.d.T(r9)     // Catch: java.lang.Throwable -> L2e
            goto L4e
        L2e:
            r9 = move-exception
            goto L9c
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            y2.a r2 = r0.f۶۵۵۲i
            V.c r5 = r0.f۶۵۵۱h
            Y0.d.T(r9)     // Catch: java.lang.Throwable -> L2e
            goto L5b
        L40:
            Y0.d.T(r9)
            y2.b r9 = r8.f۶۵۶۵q     // Catch: java.lang.Throwable -> L9a
            r9.getClass()     // Catch: java.lang.Throwable -> L9a
            y2.a r2 = new y2.a     // Catch: java.lang.Throwable -> L9a
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L9a
            r5 = r8
        L4e:
            r0.f۶۵۵۱h = r5     // Catch: java.lang.Throwable -> L2e
            r0.f۶۵۵۲i = r2     // Catch: java.lang.Throwable -> L2e
            r0.f۶۵۵۵l = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r2.a(r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L5b
            return r1
        L5b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L90
            r2.c()     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r5.h()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L6f
            r5.i()     // Catch: java.lang.Throwable -> L2e
        L6f:
            boolean r9 = r5.f۶۵۷۱w     // Catch: java.lang.Throwable -> L2e
            if (r9 != 0) goto L7c
            r5.f۶۵۷۱w = r4     // Catch: java.lang.Throwable -> L2e
            android.os.Handler r9 = r5.f۶۵۶۶r     // Catch: java.lang.Throwable -> L2e
            D.t r6 = r5.f۶۵۷۲x     // Catch: java.lang.Throwable -> L2e
            r9.post(r6)     // Catch: java.lang.Throwable -> L2e
        L7c:
            j.f r9 = r5.f۶۵۶۴p     // Catch: java.lang.Throwable -> L2e
            r9.clear()     // Catch: java.lang.Throwable -> L2e
            long r6 = r5.f۶۵۶۱m     // Catch: java.lang.Throwable -> L2e
            r0.f۶۵۵۱h = r5     // Catch: java.lang.Throwable -> L2e
            r0.f۶۵۵۲i = r2     // Catch: java.lang.Throwable -> L2e
            r0.f۶۵۵۵l = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = p۰۷۸w2.AbstractC۰۸۸۳z.f(r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L4e
            return r1
        L90:
            j.f r9 = r5.f۶۵۶۴p
            r9.clear()
            Y1.n r9 = Y1.n.f۶۷۷۲a
            return r9
        L98:
            r5 = r8
            goto L9c
        L9a:
            r9 = move-exception
            goto L98
        L9c:
            j.f r0 = r5.f۶۵۶۴p
            r0.clear()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: V.c.a(c2.d):java.lang.Object");
    }

    public final void c(int i3) {
        int iNumberOfTrailingZeros;
        q qVar = this.f۶۵۵۹k;
        if (!qVar.c(i3)) {
            this.f۶۵۶۰l.a(i3);
            return;
        }
        qVar.getClass();
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = qVar.f۸۶۰۹d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = qVar.f۸۶۰۶a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (qVar.f۸۶۰۷b[iNumberOfTrailingZeros] == i3) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i8 += 8;
                i7 = (i7 + i8) & i6;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            qVar.f۸۶۱۰e--;
            long[] jArr2 = qVar.f۸۶۰۶a;
            int i11 = iNumberOfTrailingZeros >> 3;
            int i12 = (iNumberOfTrailingZeros & 7) << 3;
            jArr2[i11] = (jArr2[i11] & (~(255 << i12))) | (254 << i12);
            int i13 = qVar.f۸۶۰۹d;
            int i14 = ((iNumberOfTrailingZeros - 7) & i13) + (i13 & 7);
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            jArr2[i15] = (jArr2[i15] & (~(255 << i16))) | (254 << i16);
            Object[] objArr = qVar.f۸۶۰۸c;
            Object obj = objArr[iNumberOfTrailingZeros];
            objArr[iNumberOfTrailingZeros] = null;
        }
    }

    public final q d() {
        if (this.f۶۵۶۳o) {
            this.f۶۵۶۳o = false;
            this.f۶۵۶۷s = M.p(this.f۶۵۵۶h.getSemanticsOwner());
            this.f۶۵۶۸t = System.currentTimeMillis();
        }
        return this.f۶۵۶۷s;
    }

    @Override // androidx.lifecycle.InterfaceC۰۴۹۲e
    public final void f(InterfaceC۰۵۰۶t r3) {
        n(this.f۶۵۵۶h.getSemanticsOwner().a());
        i();
        this.f۶۵۵۸j = null;
    }

    @Override // androidx.lifecycle.InterfaceC۰۴۹۲e
    public final void g(InterfaceC۰۵۰۶t r3) {
        this.f۶۵۵۸j = (d) this.f۶۵۵۷i.invoke();
        m(this.f۶۵۵۶h.getSemanticsOwner().a());
        i();
    }

    public final boolean h() {
        return this.f۶۵۵۸j != null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[LOOP:0: B:13:0x0034->B:24:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0081 A[EDGE_INSN: B:77:0x0081->B:26:0x0081 BREAK  A[LOOP:0: B:13:0x0034->B:24:0x0075], SYNTHETIC] */
    public final void i() {
        String str;
        String str2;
        d dVar = this.f۶۵۵۸j;
        if (dVar != null && Build.VERSION.SDK_INT >= 29) {
            q qVar = this.f۶۵۵۹k;
            int i3 = qVar.f۸۶۱۰e;
            Object obj = dVar.f۱۱۶۴۴a;
            String str3 = "TREAT_AS_VIEW_TREE_APPEARED";
            char c3 = 7;
            long j3 = -9187201950435737472L;
            int i4 = 0;
            View view = dVar.f۱۱۶۴۵b;
            if (i3 != 0) {
                ArrayList arrayList = new ArrayList();
                Object[] objArr = qVar.f۸۶۰۸c;
                long[] jArr = qVar.f۸۶۰۶a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr[i5];
                        str2 = str3;
                        if ((((~j4) << 7) & j4 & j3) != j3) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j4 & 255) < 128) {
                                    arrayList.add((p۰۷۶w0.i) objArr[(i5 << 3) + i7]);
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                            if (i5 != length) {
                                break;
                            }
                            i5++;
                            str3 = str2;
                            j3 = -9187201950435737472L;
                        } else if (i5 != length) {
                            break;
                            break;
                        } else {
                            i5++;
                            str3 = str2;
                            j3 = -9187201950435737472L;
                        }
                    }
                } else {
                    str2 = "TREAT_AS_VIEW_TREE_APPEARED";
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    arrayList2.add(((p۰۷۶w0.i) arrayList.get(i8)).f۱۱۶۴۶a);
                }
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 34) {
                    p۰۷۶w0.c.a(G0.b(obj), arrayList2);
                } else {
                    if (i9 >= 29) {
                        ViewStructure viewStructureB = p۰۷۶w0.b.b(G0.b(obj), view);
                        p۰۷۶w0.a.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                        p۰۷۶w0.b.d(G0.b(obj), viewStructureB);
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            p۰۷۶w0.b.d(G0.b(obj), (ViewStructure) arrayList2.get(i10));
                        }
                        ViewStructure viewStructureB2 = p۰۷۶w0.b.b(G0.b(obj), view);
                        str3 = str2;
                        p۰۷۶w0.a.a(viewStructureB2).putBoolean(str3, true);
                        p۰۷۶w0.b.d(G0.b(obj), viewStructureB2);
                    }
                    qVar.a();
                }
                str3 = str2;
                qVar.a();
            }
            r rVar = this.f۶۵۶۰l;
            if (rVar.f۸۶۱۵d != 0) {
                ArrayList arrayList3 = new ArrayList();
                int[] iArr = rVar.f۸۶۱۳b;
                long[] jArr2 = rVar.f۸۶۱۲a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j5 = jArr2[i11];
                        long[] jArr3 = jArr2;
                        str = str3;
                        if ((((~j5) << c3) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length2)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j5 & 255) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i11 << 3) + i13]));
                                }
                                j5 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            }
                        }
                        if (i11 == length2) {
                            break;
                        }
                        i11++;
                        jArr2 = jArr3;
                        str3 = str;
                        c3 = 7;
                    }
                } else {
                    str = str3;
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i14)).intValue()));
                }
                long[] jArr4 = new long[arrayList4.size()];
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    jArr4[i4] = ((Number) it.next()).longValue();
                    i4++;
                }
                int i15 = Build.VERSION.SDK_INT;
                if (i15 >= 34) {
                    ContentCaptureSession contentCaptureSessionB = G0.b(obj);
                    C۰۲۷۴h0 r3 = p۰۶۹u0.a.f(view);
                    Objects.requireNonNull(r3);
                    p۰۷۶w0.b.f(contentCaptureSessionB, K.a(r3.f۳۷۲۹h), jArr4);
                } else if (i15 >= 29) {
                    ViewStructure viewStructureB3 = p۰۷۶w0.b.b(G0.b(obj), view);
                    p۰۷۶w0.a.a(viewStructureB3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    p۰۷۶w0.b.d(G0.b(obj), viewStructureB3);
                    ContentCaptureSession contentCaptureSessionB2 = G0.b(obj);
                    C۰۲۷۴h0 r6 = p۰۶۹u0.a.f(view);
                    Objects.requireNonNull(r6);
                    p۰۷۶w0.b.f(contentCaptureSessionB2, K.a(r6.f۳۷۲۹h), jArr4);
                    ViewStructure viewStructureB4 = p۰۷۶w0.b.b(G0.b(obj), view);
                    p۰۷۶w0.a.a(viewStructureB4).putBoolean(str, true);
                    p۰۷۶w0.b.d(G0.b(obj), viewStructureB4);
                }
                rVar.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0083 A[LOOP:1: B:14:0x0044->B:26:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0086 A[EDGE_INSN: B:45:0x0086->B:27:0x0086 BREAK  A[LOOP:1: B:14:0x0044->B:26:0x0083], SYNTHETIC] */
    public final void j(n nVar, N0 n3) {
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        for (int i3 = 0; i3 < size; i3++) {
            n nVar2 = (n) listH.get(i3);
            if (d().b(nVar2.f۱۲۴۰۰g) && !n3.f۱۱۱۳۷b.c(nVar2.f۱۲۴۰۰g)) {
                m(nVar2);
            }
        }
        q qVar = this.f۶۵۶۹u;
        int[] iArr = qVar.f۸۶۰۷b;
        long[] jArr = qVar.f۸۶۰۶a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j3 = jArr[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j3) < 128) {
                            int i7 = iArr[(i4 << 3) + i6];
                            if (!d().b(i7)) {
                                c(i7);
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        List listH2 = n.h(nVar, true, 4);
        int size2 = listH2.size();
        for (int i8 = 0; i8 < size2; i8++) {
            n nVar3 = (n) listH2.get(i8);
            if (d().b(nVar3.f۱۲۴۰۰g)) {
                int i9 = nVar3.f۱۲۴۰۰g;
                if (qVar.b(i9)) {
                    Object objF = qVar.f(i9);
                    if (objF == null) {
                        Y0.d.S("node not present in pruned tree before this change");
                        throw null;
                    }
                    j(nVar3, (N0) objF);
                } else {
                    continue;
                }
            }
        }
    }

    public final void k(int i3, String str) {
        d dVar;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29 && (dVar = this.f۶۵۵۸j) != null) {
            AutofillId autofillIdA = dVar.a(i3);
            if (autofillIdA == null) {
                Y0.d.S("Invalid content capture ID");
                throw null;
            }
            if (i4 >= 29) {
                p۰۷۶w0.b.e(G0.b(dVar.f۱۱۶۴۴a), autofillIdA, str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[LOOP:1: B:18:0x0058->B:36:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0 A[EDGE_INSN: B:53:0x00a0->B:34:0x00a0 BREAK  A[LOOP:1: B:18:0x0058->B:36:0x00a5], SYNTHETIC] */
    public final void l(n nVar, N0 n3) {
        r rVar = new r();
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        int i3 = 0;
        while (true) {
            p۰۸۶y2.b bVar = this.f۶۵۶۵q;
            Y1.n nVar2 = Y1.n.f۶۷۷۲a;
            C۰۵۹۱f r12 = this.f۶۵۶۴p;
            E e3 = nVar.f۱۲۳۹۶c;
            if (i3 >= size) {
                r rVar2 = n3.f۱۱۱۳۷b;
                int[] iArr = rVar2.f۸۶۱۳b;
                long[] jArr = rVar2.f۸۶۱۲a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j3 = jArr[i4];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j3 & 255) < 128) {
                                    if (!rVar.c(iArr[(i4 << 3) + i7])) {
                                        if (r12.add(e3)) {
                                            bVar.j(nVar2);
                                            return;
                                        }
                                        return;
                                    }
                                    i5 = 8;
                                }
                                j3 >>= i5;
                            }
                            if (i6 != i5) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                List listH2 = n.h(nVar, true, 4);
                int size2 = listH2.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    n nVar3 = (n) listH2.get(i8);
                    if (d().b(nVar3.f۱۲۴۰۰g)) {
                        Object objF = this.f۶۵۶۹u.f(nVar3.f۱۲۴۰۰g);
                        if (objF == null) {
                            Y0.d.S("node not present in pruned tree before this change");
                            throw null;
                        }
                        l(nVar3, (N0) objF);
                    }
                }
                return;
            }
            n nVar4 = (n) listH.get(i3);
            if (d().b(nVar4.f۱۲۴۰۰g)) {
                r rVar3 = n3.f۱۱۱۳۷b;
                int i9 = nVar4.f۱۲۴۰۰g;
                if (!rVar3.c(i9)) {
                    if (r12.add(e3)) {
                        bVar.j(nVar2);
                        return;
                    }
                    return;
                }
                rVar.a(i9);
            }
            i3++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(n nVar) {
        p۰۴۱l2.c cVar;
        Boolean bool;
        int iNumberOfTrailingZeros;
        int i3;
        C۰۲۷۴h0 r10;
        AutofillId autofillIdA;
        b0 b0VarC;
        String strB;
        if (h()) {
            p۰۸۸z0.j jVar = nVar.f۱۲۳۹۷d;
            Boolean bool2 = (Boolean) k.e(jVar, p۰۸۸z0.q.f۱۲۴۴۴w);
            int i4 = this.f۶۵۶۲n;
            int i5 = 1;
            Object obj = null;
            obj = null;
            obj = null;
            obj = null;
            obj = null;
            obj = null;
            LinkedHashMap linkedHashMap = jVar.f۱۲۳۸۹h;
            if (i4 == 1 && j.a(bool2, Boolean.TRUE)) {
                Object obj2 = linkedHashMap.get(p۰۸۸z0.i.f۱۲۳۷۳k);
                if (obj2 == null) {
                    obj2 = null;
                }
                p۰۸۸z0.a aVar = (p۰۸۸z0.a) obj2;
                if (aVar != null && (cVar = (p۰۴۱l2.c) aVar.f۱۲۳۴۸b) != null) {
                    bool = Boolean.FALSE;
                }
            } else if (this.f۶۵۶۲n == 2 && j.a(bool2, Boolean.FALSE)) {
                Object obj3 = linkedHashMap.get(p۰۸۸z0.i.f۱۲۳۷۳k);
                if (obj3 == null) {
                    obj3 = null;
                }
                p۰۸۸z0.a aVar2 = (p۰۸۸z0.a) obj3;
                if (aVar2 != null && (cVar = (p۰۴۱l2.c) aVar2.f۱۲۳۴۸b) != null) {
                    bool = Boolean.TRUE;
                }
            }
            d dVar = this.f۶۵۵۸j;
            int i6 = nVar.f۱۲۴۰۰g;
            if (dVar != null && (i3 = Build.VERSION.SDK_INT) >= 29 && (r10 = p۰۶۹u0.a.f(this.f۶۵۵۶h)) != null) {
                n nVarJ = nVar.j();
                if (nVarJ != null) {
                    autofillIdA = dVar.a(nVarJ.f۱۲۴۰۰g);
                    if (autofillIdA != null) {
                    }
                } else {
                    autofillIdA = K.a(r10.f۳۷۲۹h);
                }
                p۰۷۶w0.i iVar = i3 >= 29 ? new p۰۷۶w0.i(p۰۷۶w0.b.c(G0.b(dVar.f۱۱۶۴۴a), autofillIdA, i6)) : null;
                if (iVar != null) {
                    p۰۸۸z0.t tVar = p۰۸۸z0.q.C;
                    p۰۸۸z0.j jVar2 = nVar.f۱۲۳۹۷d;
                    if (!jVar2.f۱۲۳۸۹h.containsKey(tVar)) {
                        ViewStructure viewStructure = iVar.f۱۱۶۴۶a;
                        Bundle bundleA = h.a(viewStructure);
                        if (bundleA != null) {
                            bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f۶۵۶۸t);
                        }
                        p۰۸۸z0.t tVar2 = p۰۸۸z0.q.f۱۲۴۴۱t;
                        LinkedHashMap linkedHashMap2 = jVar2.f۱۲۳۸۹h;
                        Object obj4 = linkedHashMap2.get(tVar2);
                        if (obj4 == null) {
                            obj4 = null;
                        }
                        String str = (String) obj4;
                        if (str != null) {
                            viewStructure.setId(i6, null, null, str);
                        }
                        Object obj5 = linkedHashMap2.get(p۰۸۸z0.q.f۱۲۴۴۲u);
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        List list = (List) obj5;
                        ViewStructure viewStructure2 = iVar.f۱۱۶۴۶a;
                        if (list != null) {
                            h.b(viewStructure2, "android.widget.TextView");
                            h.e(viewStructure2, p۰۳۶k0.c.Y(list, "\n", null, 62));
                        }
                        Object obj6 = linkedHashMap2.get(p۰۸۸z0.q.f۱۲۴۴۵x);
                        if (obj6 == null) {
                            obj6 = null;
                        }
                        C۰۰۳۴f r3 = (C۰۰۳۴f) obj6;
                        if (r3 != null) {
                            h.b(viewStructure2, "android.widget.EditText");
                            h.e(viewStructure2, r3);
                        }
                        Object obj7 = linkedHashMap2.get(p۰۸۸z0.q.f۱۲۴۲۲a);
                        if (obj7 == null) {
                            obj7 = null;
                        }
                        List list2 = (List) obj7;
                        if (list2 != null) {
                            h.c(viewStructure, p۰۳۶k0.c.Y(list2, "\n", null, 62));
                        }
                        Object obj8 = linkedHashMap2.get(p۰۸۸z0.q.f۱۲۴۴۰s);
                        if (obj8 == null) {
                            obj8 = null;
                        }
                        g gVar = (g) obj8;
                        if (gVar != null && (strB = M.B(gVar.f۱۲۳۵۸a)) != null) {
                            h.b(viewStructure2, strB);
                        }
                        G gR = M.r(jVar2);
                        if (gR != null) {
                            F f3 = gR.f۴۲۶a;
                            float fC = m.c(f3.f۴۱۷b.f۴۴۰a.f۳۹۵b);
                            N0.b bVar = f3.f۴۲۲g;
                            h.f(viewStructure, bVar.r() * bVar.b() * fC, 0, 0, 0);
                        }
                        n nVarJ2 = nVar.j();
                        Z.d dVarY = Z.d.f۶۷۹۵e;
                        if (nVarJ2 != null && (b0VarC = nVar.c()) != null) {
                            b0 b0Var = b0VarC.Q0().f۶۴۸۲t ? b0VarC : null;
                            if (b0Var != null) {
                                dVarY = AbstractC۰۷۷۲g.r(nVarJ2.f۱۲۳۹۴a, 8).Y(b0Var, true);
                            }
                        }
                        h.d(viewStructure, (int) dVarY.f۶۷۹۶a, (int) dVarY.f۶۷۹۷b, 0, 0, (int) dVarY.d(), (int) dVarY.c());
                        obj = iVar;
                    }
                }
            }
            if (obj != null) {
                r rVar = this.f۶۵۶۰l;
                if (rVar.c(i6)) {
                    int iHashCode = Integer.hashCode(i6) * (-862048943);
                    int i7 = iHashCode ^ (iHashCode << 16);
                    int i8 = i7 & 127;
                    int i9 = rVar.f۸۶۱۴c;
                    int i10 = (i7 >>> 7) & i9;
                    int i11 = 0;
                    loop0: while (true) {
                        long[] jArr = rVar.f۸۶۱۲a;
                        int i12 = i10 >> 3;
                        int i13 = (i10 & 7) << 3;
                        long j3 = (((-i13) >> 63) & (jArr[i12 + i5] << (64 - i13))) | (jArr[i12] >>> i13);
                        long j4 = (((long) i8) * 72340172838076673L) ^ j3;
                        for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i10) & i9;
                            if (rVar.f۸۶۱۳b[iNumberOfTrailingZeros] == i6) {
                                break loop0;
                            }
                        }
                        if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        } else {
                            i11 += 8;
                            i10 = (i10 + i11) & i9;
                            i5 = 1;
                        }
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        rVar.f(iNumberOfTrailingZeros);
                    }
                } else {
                    this.f۶۵۵۹k.i(i6, obj);
                }
            }
            List listH = n.h(nVar, true, 4);
            int size = listH.size();
            for (int i14 = 0; i14 < size; i14++) {
                m((n) listH.get(i14));
            }
        }
    }

    public final void n(n nVar) {
        if (h()) {
            c(nVar.f۱۲۴۰۰g);
            List listK = nVar.k();
            int size = listK.size();
            for (int i3 = 0; i3 < size; i3++) {
                n((n) listK.get(i3));
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f۶۵۶۶r.removeCallbacks(this.f۶۵۷۲x);
        this.f۶۵۵۸j = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
