package androidx.compose.ui.focus;

import B.T;
import F.K;
import H.C۰۲۱۴u;
import I1.C۰۲۷۸i1;
import I1.C۰۲۸۱j1;
import J.d;
import N0.k;
import T.p;
import T.q;
import Y.f;
import Y.g;
import Y.i;
import Y.l;
import Y.o;
import Y.s;
import android.view.KeyEvent;
import java.util.ArrayList;
import p۰۳۱j.t;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۴۵m2.u;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.E;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.U;
import p۰۶۲s0.p0;
import p۰۶۵t0.C۰۸۳۴n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f۷۲۰۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۲۰۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p۰۴۱l2.a f۷۲۰۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p۰۴۱l2.a f۷۲۰۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۴۱l2.a f۷۲۰۸e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y.e f۷۲۱۰g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t f۷۲۱۳j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f۷۲۰۹f = new s();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final T f۷۲۱۱h = new T(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f۷۲۱۲i = new FocusPropertiesElement(new l()).j(new U() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.f۷۲۰۱b.f۷۲۰۹f.hashCode();
        }

        @Override // p۰۶۲s0.U
        public final p l() {
            return this.f۷۲۰۱b.f۷۲۰۹f;
        }

        @Override // p۰۶۲s0.U
        public final /* bridge */ /* synthetic */ void m(p pVar) {
        }
    });

    public b(C۰۲۷۸i1 r9, C۰۸۳۴n r10, C۰۲۷۸i1 r11, C۰۲۸۱j1 r12, C۰۲۸۱j1 r13, K k2) {
        this.f۷۲۰۴a = r10;
        this.f۷۲۰۵b = r11;
        this.f۷۲۰۶c = r12;
        this.f۷۲۰۷d = r13;
        this.f۷۲۰۸e = k2;
        this.f۷۲۱۰g = new Y.e(r9, new C۰۲۸۱j1(0, this, b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 2));
    }

    public final boolean a(int i3, boolean z3, boolean z4) {
        int iC;
        T t3 = this.f۷۲۱۱h;
        f fVar = f.f۶۷۲۰k;
        try {
            if (t3.f۲۱۵b) {
                T.a(t3);
            }
            t3.f۲۱۵b = true;
            ((d) t3.f۲۱۷d).b(fVar);
            s sVar = this.f۷۲۰۹f;
            boolean zE = (z3 || !((iC = AbstractC۰۶۲۱j.c(Y.d.u(sVar, i3))) == 1 || iC == 2 || iC == 3)) ? Y.d.e(sVar, z3, true) : false;
            T.b(t3);
            if (zE && z4) {
                this.f۷۲۰۶c.invoke();
            }
            return zE;
        } catch (Throwable th) {
            T.b(t3);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:129:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:133:0x02db  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e7 A[ADDED_TO_REGION, LOOP:18: B:135:0x02e7->B:165:0x033c, LOOP_START, PHI: r3
  0x02e7: PHI (r3v21 T.p) = (r3v15 T.p), (r3v22 T.p) binds: [B:134:0x02e5, B:165:0x033c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:140:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:168:0x0345  */
    /* JADX WARN: Code duplicated, block: B:175:0x0355  */
    /* JADX WARN: Code duplicated, block: B:176:0x035a  */
    /* JADX WARN: Code duplicated, block: B:308:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:373:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x02b9 A[EDGE_INSN: B:374:0x02b9->B:124:0x02b9 BREAK  A[LOOP:13: B:83:0x0241->B:378:0x0241, LOOP_LABEL: LOOP:13: B:83:0x0241->B:378:0x0241], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x0350 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x0351 A[EDGE_INSN: B:396:0x0351->B:173:0x0351 BREAK  A[LOOP:17: B:132:0x02d9->B:400:0x02d9, LOOP_LABEL: LOOP:17: B:132:0x02d9->B:400:0x02d9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x034e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x0337 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0235 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0237  */
    /* JADX WARN: Code duplicated, block: B:82:0x023d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0243  */
    /* JADX WARN: Code duplicated, block: B:86:0x024f A[ADDED_TO_REGION, LOOP:14: B:86:0x024f->B:116:0x02a4, LOOP_START, PHI: r7
  0x024f: PHI (r7v32 T.p) = (r7v26 T.p), (r7v33 T.p) binds: [B:85:0x024d, B:116:0x02a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0251  */
    /* JADX WARN: Code duplicated, block: B:89:0x0257  */
    /* JADX WARN: Code duplicated, block: B:91:0x025b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0261  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24, types: [J.d] */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r2v23, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v24, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v48, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [T.p] */
    /* JADX WARN: Type inference failed for: r3v32, types: [T.p] */
    /* JADX WARN: Type inference failed for: r3v38, types: [T.p] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v45, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [T.p] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31, types: [T.p] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Type inference failed for: r8v55 */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Type inference failed for: r8v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v65 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v68 */
    public final boolean b(KeyEvent keyEvent, p۰۴۱l2.a aVar) {
        int iNumberOfTrailingZeros;
        p pVar;
        p pVar2;
        E eT;
        ?? F3;
        InterfaceC۰۷۷۸m r7;
        p pVar3;
        C۰۲۱۴u r3;
        ?? r8;
        p pVar4;
        E eT2;
        ?? F4;
        InterfaceC۰۷۷۸m r9;
        C۰۲۱۴u r10;
        ?? r11;
        int size;
        C۰۲۱۴u r4;
        long j3;
        int iNumberOfTrailingZeros2;
        if (!(!this.f۷۲۱۰g.a())) {
            throw new IllegalStateException("Dispatching key event while focus system is invalidated.".toString());
        }
        long jD0 = p۰۳۶k0.c.d0(keyEvent);
        int iI0 = p۰۳۶k0.c.i0(keyEvent);
        if (X.d.w(iI0, 2)) {
            t tVar = this.f۷۲۱۳j;
            if (tVar == null) {
                tVar = new t(3);
                this.f۷۲۱۳j = tVar;
            }
            t tVar2 = tVar;
            int iHashCode = Long.hashCode(jD0) * (-862048943);
            int i3 = iHashCode ^ (iHashCode << 16);
            int i4 = i3 >>> 7;
            int i5 = i3 & 127;
            int i6 = tVar2.f۸۶۲۵c;
            int i7 = i4 & i6;
            int i8 = 0;
            loop0: while (true) {
                long[] jArr = tVar2.f۸۶۲۳a;
                int i9 = i7 >> 3;
                int i10 = (i7 & 7) << 3;
                long j4 = (jArr[i9] >>> i10) | ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63));
                long j5 = i5;
                j3 = jD0;
                long j6 = j4 ^ (j5 * 72340172838076673L);
                for (long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                    iNumberOfTrailingZeros2 = (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
                    if (tVar2.f۸۶۲۴b[iNumberOfTrailingZeros2] == j3) {
                        break loop0;
                    }
                }
                if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                    int iB = tVar2.b(i4);
                    if (tVar2.f۸۶۲۷e == 0 && ((tVar2.f۸۶۲۳a[iB >> 3] >> ((iB & 7) << 3)) & 255) != 254) {
                        int i11 = tVar2.f۸۶۲۵c;
                        if (i11 > 8) {
                            Long.compare((((long) tVar2.f۸۶۲۶d) * 32) ^ Long.MIN_VALUE, (((long) i11) * 25) ^ Long.MIN_VALUE);
                        }
                        tVar2.d(p۰۳۱j.E.b(tVar2.f۸۶۲۵c));
                        iB = tVar2.b(i4);
                    }
                    iNumberOfTrailingZeros2 = iB;
                    tVar2.f۸۶۲۶d++;
                    int i12 = tVar2.f۸۶۲۷e;
                    long[] jArr2 = tVar2.f۸۶۲۳a;
                    int i13 = iNumberOfTrailingZeros2 >> 3;
                    long j8 = jArr2[i13];
                    int i14 = (iNumberOfTrailingZeros2 & 7) << 3;
                    tVar2.f۸۶۲۷e = i12 - (((j8 >> i14) & 255) == 128 ? 1 : 0);
                    jArr2[i13] = (j8 & (~(255 << i14))) | (j5 << i14);
                    int i15 = tVar2.f۸۶۲۵c;
                    int i16 = ((iNumberOfTrailingZeros2 - 7) & i15) + (i15 & 7);
                    int i17 = i16 >> 3;
                    int i18 = (i16 & 7) << 3;
                    jArr2[i17] = (jArr2[i17] & (~(255 << i18))) | (j5 << i18);
                    break;
                }
                i8 += 8;
                i7 = (i7 + i8) & i6;
                jD0 = j3;
            }
            tVar2.f۸۶۲۴b[iNumberOfTrailingZeros2] = j3;
        } else if (X.d.w(iI0, 1)) {
            t tVar3 = this.f۷۲۱۳j;
            if (tVar3 == null || !tVar3.a(jD0)) {
                return false;
            }
            t tVar4 = this.f۷۲۱۳j;
            if (tVar4 != null) {
                int iHashCode2 = Long.hashCode(jD0) * (-862048943);
                int i19 = iHashCode2 ^ (iHashCode2 << 16);
                int i20 = i19 & 127;
                int i21 = tVar4.f۸۶۲۵c;
                int i22 = (i19 >>> 7) & i21;
                int i23 = 0;
                loop21: while (true) {
                    long[] jArr3 = tVar4.f۸۶۲۳a;
                    int i24 = i22 >> 3;
                    int i25 = (i22 & 7) << 3;
                    long j9 = (jArr3[i24] >>> i25) | ((jArr3[i24 + 1] << (64 - i25)) & ((-i25) >> 63));
                    long j10 = (((long) i20) * 72340172838076673L) ^ j9;
                    for (long j11 = (j10 - 72340172838076673L) & (~j10) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                        iNumberOfTrailingZeros = (i22 + (Long.numberOfTrailingZeros(j11) >> 3)) & i21;
                        if (tVar4.f۸۶۲۴b[iNumberOfTrailingZeros] == jD0) {
                            break loop21;
                        }
                    }
                    if ((j9 & ((~j9) << 6) & (-9187201950435737472L)) != 0) {
                        iNumberOfTrailingZeros = -1;
                        break;
                    }
                    i23 += 8;
                    i22 = (i22 + i23) & i21;
                }
                if (iNumberOfTrailingZeros >= 0) {
                    tVar4.f۸۶۲۶d--;
                    long[] jArr4 = tVar4.f۸۶۲۳a;
                    int i26 = iNumberOfTrailingZeros >> 3;
                    int i27 = (iNumberOfTrailingZeros & 7) << 3;
                    jArr4[i26] = (jArr4[i26] & (~(255 << i27))) | (254 << i27);
                    int i28 = tVar4.f۸۶۲۵c;
                    int i29 = ((iNumberOfTrailingZeros - 7) & i28) + (i28 & 7);
                    int i30 = i29 >> 3;
                    int i31 = (i29 & 7) << 3;
                    jArr4[i30] = (jArr4[i30] & (~(255 << i31))) | (254 << i31);
                }
            }
        }
        s sVar = this.f۷۲۰۹f;
        s sVarG = Y.d.g(sVar);
        if (sVarG != null) {
            p pVar5 = sVarG.f۶۴۷۰h;
            if (!pVar5.f۶۴۸۲t) {
                Y0.d.R("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((pVar5.f۶۴۷۳k & 9216) != 0) {
                pVar3 = null;
                for (p pVar6 = pVar5.f۶۴۷۵m; pVar6 != null; pVar6 = pVar6.f۶۴۷۵m) {
                    int i32 = pVar6.f۶۴۷۲j;
                    if ((i32 & 9216) != 0) {
                        if ((i32 & 1024) != 0) {
                            break;
                        }
                        pVar3 = pVar6;
                    }
                }
            } else {
                pVar3 = null;
            }
            if (pVar3 == null) {
                if (sVarG != null) {
                    pVar4 = sVarG.f۶۴۷۰h;
                    if (pVar4.f۶۴۸۲t) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    eT2 = AbstractC۰۷۷۲g.t(sVarG);
                    loop13: while (true) {
                        if (eT2 != null) {
                            F4 = 0;
                            break;
                        }
                        if ((((p) eT2.C.f۲۸۵۶f).f۶۴۷۳k & 8192) != 0) {
                            while (pVar4 != null) {
                                if ((pVar4.f۶۴۷۲j & 8192) != 0) {
                                    r11 = 0;
                                    F4 = pVar4;
                                    while (F4 != 0) {
                                        if (F4 instanceof p۰۳۶k0.d) {
                                            break loop13;
                                        }
                                        if ((F4.f۶۴۷۲j & 8192) == 0 && (F4 instanceof AbstractC۰۷۷۹n)) {
                                            p pVar7 = ((AbstractC۰۷۷۹n) F4).f۱۰۷۱۲v;
                                            ?? dVar = r11;
                                            ?? r12 = F4;
                                            int i33 = 0;
                                            while (pVar7 != null) {
                                                if ((pVar7.f۶۴۷۲j & 8192) != 0) {
                                                    i33++;
                                                    dVar = dVar;
                                                    if (i33 == 1) {
                                                        r12 = pVar7;
                                                    } else {
                                                        if (dVar == 0) {
                                                            dVar = new d(new p[16]);
                                                        }
                                                        if (r12 != 0) {
                                                            dVar.b(r12);
                                                            r12 = 0;
                                                        }
                                                        dVar.b(pVar7);
                                                    }
                                                }
                                                pVar7 = pVar7.f۶۴۷۵m;
                                                r12 = r12;
                                                dVar = dVar;
                                            }
                                            if (i33 == 1) {
                                                F4 = r12;
                                                r11 = dVar;
                                            } else {
                                                r11 = dVar;
                                            }
                                        }
                                        F4 = AbstractC۰۷۷۲g.f(r11);
                                    }
                                }
                                pVar4 = pVar4.f۶۴۷۴l;
                            }
                        }
                        eT2 = eT2.s();
                        pVar4 = (eT2 != null || (r10 = eT2.C) == null) ? null : (p0) r10.f۲۸۵۵e;
                    }
                    r9 = (p۰۳۶k0.d) F4;
                    if (r9 != null) {
                        pVar3 = ((p) r9).f۶۴۷۰h;
                    } else {
                        pVar = sVar.f۶۴۷۰h;
                        if (pVar.f۶۴۸۲t) {
                            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                        }
                        pVar2 = pVar.f۶۴۷۴l;
                        eT = AbstractC۰۷۷۲g.t(sVar);
                        loop17: while (true) {
                            if (eT != null) {
                                F3 = 0;
                                break;
                            }
                            if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 8192) != 0) {
                                while (pVar2 != null) {
                                    if ((pVar2.f۶۴۷۲j & 8192) != 0) {
                                        F3 = pVar2;
                                        r8 = 0;
                                        while (F3 != 0) {
                                            if (F3 instanceof p۰۳۶k0.d) {
                                                break loop17;
                                            }
                                            if ((F3.f۶۴۷۲j & 8192) == 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                                p pVar8 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                                ?? dVar2 = r8;
                                                ?? r13 = F3;
                                                int i34 = 0;
                                                while (pVar8 != null) {
                                                    if ((pVar8.f۶۴۷۲j & 8192) != 0) {
                                                        i34++;
                                                        dVar2 = dVar2;
                                                        if (i34 == 1) {
                                                            r13 = pVar8;
                                                        } else {
                                                            if (dVar2 == 0) {
                                                                dVar2 = new d(new p[16]);
                                                            }
                                                            if (r13 != 0) {
                                                                dVar2.b(r13);
                                                                r13 = 0;
                                                            }
                                                            dVar2.b(pVar8);
                                                        }
                                                    }
                                                    pVar8 = pVar8.f۶۴۷۵m;
                                                    r13 = r13;
                                                    dVar2 = dVar2;
                                                }
                                                if (i34 == 1) {
                                                    F3 = r13;
                                                    r8 = dVar2;
                                                } else {
                                                    r8 = dVar2;
                                                }
                                            }
                                            F3 = AbstractC۰۷۷۲g.f(r8);
                                        }
                                    }
                                    pVar2 = pVar2.f۶۴۷۴l;
                                }
                            }
                            eT = eT.s();
                            pVar2 = (eT != null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
                        }
                        r7 = (p۰۳۶k0.d) F3;
                        if (r7 != null) {
                            pVar3 = ((p) r7).f۶۴۷۰h;
                        } else {
                            pVar3 = null;
                        }
                    }
                } else {
                    pVar = sVar.f۶۴۷۰h;
                    if (pVar.f۶۴۸۲t) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    pVar2 = pVar.f۶۴۷۴l;
                    eT = AbstractC۰۷۷۲g.t(sVar);
                    loop17: while (true) {
                        if (eT != null) {
                            F3 = 0;
                            break;
                        }
                        if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 8192) != 0) {
                            while (pVar2 != null) {
                                if ((pVar2.f۶۴۷۲j & 8192) != 0) {
                                    F3 = pVar2;
                                    r8 = 0;
                                    while (F3 != 0) {
                                        if (F3 instanceof p۰۳۶k0.d) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((F3.f۶۴۷۲j & 8192) == 0) {
                                        }
                                        F3 = AbstractC۰۷۷۲g.f(r8);
                                    }
                                }
                                pVar2 = pVar2.f۶۴۷۴l;
                            }
                        }
                        eT = eT.s();
                        if (eT != null) {
                        }
                    }
                    r7 = (p۰۳۶k0.d) F3;
                    if (r7 != null) {
                        pVar3 = ((p) r7).f۶۴۷۰h;
                    } else {
                        pVar3 = null;
                    }
                }
            }
        } else if (sVarG != null) {
            pVar4 = sVarG.f۶۴۷۰h;
            if (pVar4.f۶۴۸۲t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            eT2 = AbstractC۰۷۷۲g.t(sVarG);
            loop13: while (true) {
                if (eT2 != null) {
                    F4 = 0;
                    break;
                }
                if ((((p) eT2.C.f۲۸۵۶f).f۶۴۷۳k & 8192) != 0) {
                    while (pVar4 != null) {
                        if ((pVar4.f۶۴۷۲j & 8192) != 0) {
                            r11 = 0;
                            F4 = pVar4;
                            while (F4 != 0) {
                                if (F4 instanceof p۰۳۶k0.d) {
                                    break loop13;
                                    break loop13;
                                }
                                if ((F4.f۶۴۷۲j & 8192) == 0) {
                                }
                                F4 = AbstractC۰۷۷۲g.f(r11);
                            }
                        }
                        pVar4 = pVar4.f۶۴۷۴l;
                    }
                }
                eT2 = eT2.s();
                if (eT2 != null) {
                }
            }
            r9 = (p۰۳۶k0.d) F4;
            if (r9 != null) {
                pVar3 = ((p) r9).f۶۴۷۰h;
            } else {
                pVar = sVar.f۶۴۷۰h;
                if (pVar.f۶۴۸۲t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                pVar2 = pVar.f۶۴۷۴l;
                eT = AbstractC۰۷۷۲g.t(sVar);
                loop17: while (true) {
                    if (eT != null) {
                        F3 = 0;
                        break;
                    }
                    if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 8192) != 0) {
                        while (pVar2 != null) {
                            if ((pVar2.f۶۴۷۲j & 8192) != 0) {
                                F3 = pVar2;
                                r8 = 0;
                                while (F3 != 0) {
                                    if (F3 instanceof p۰۳۶k0.d) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((F3.f۶۴۷۲j & 8192) == 0) {
                                    }
                                    F3 = AbstractC۰۷۷۲g.f(r8);
                                }
                            }
                            pVar2 = pVar2.f۶۴۷۴l;
                        }
                    }
                    eT = eT.s();
                    if (eT != null) {
                    }
                }
                r7 = (p۰۳۶k0.d) F3;
                if (r7 != null) {
                    pVar3 = ((p) r7).f۶۴۷۰h;
                } else {
                    pVar3 = null;
                }
            }
        } else {
            pVar = sVar.f۶۴۷۰h;
            if (pVar.f۶۴۸۲t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            pVar2 = pVar.f۶۴۷۴l;
            eT = AbstractC۰۷۷۲g.t(sVar);
            loop17: while (true) {
                if (eT != null) {
                    F3 = 0;
                    break;
                }
                if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 8192) != 0) {
                    while (pVar2 != null) {
                        if ((pVar2.f۶۴۷۲j & 8192) != 0) {
                            F3 = pVar2;
                            r8 = 0;
                            while (F3 != 0) {
                                if (F3 instanceof p۰۳۶k0.d) {
                                    break loop17;
                                    break loop17;
                                }
                                if ((F3.f۶۴۷۲j & 8192) == 0) {
                                }
                                F3 = AbstractC۰۷۷۲g.f(r8);
                            }
                        }
                        pVar2 = pVar2.f۶۴۷۴l;
                    }
                }
                eT = eT.s();
                if (eT != null) {
                }
            }
            r7 = (p۰۳۶k0.d) F3;
            if (r7 != null) {
                pVar3 = ((p) r7).f۶۴۷۰h;
            } else {
                pVar3 = null;
            }
        }
        if (pVar3 == null) {
            return false;
        }
        p pVar9 = pVar3.f۶۴۷۰h;
        if (!pVar9.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        p pVar10 = pVar9.f۶۴۷۴l;
        E eT3 = AbstractC۰۷۷۲g.t(pVar3);
        ArrayList arrayList = null;
        while (eT3 != null) {
            if ((((p) eT3.C.f۲۸۵۶f).f۶۴۷۳k & 8192) != 0) {
                while (pVar10 != null) {
                    if ((pVar10.f۶۴۷۲j & 8192) != 0) {
                        p pVarF = pVar10;
                        d dVar3 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof p۰۳۶k0.d) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(pVarF);
                            } else if ((pVarF.f۶۴۷۲j & 8192) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                d dVar4 = dVar3;
                                p pVar11 = pVarF;
                                int i35 = 0;
                                for (p pVar12 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar12 != null; pVar12 = pVar12.f۶۴۷۵m) {
                                    if ((pVar12.f۶۴۷۲j & 8192) != 0) {
                                        i35++;
                                        if (i35 == 1) {
                                            pVar11 = pVar12;
                                        } else {
                                            if (dVar4 == null) {
                                                dVar4 = new d(new p[16]);
                                            }
                                            if (pVar11 != null) {
                                                dVar4.b(pVar11);
                                                pVar11 = null;
                                            }
                                            dVar4.b(pVar12);
                                        }
                                    }
                                }
                                if (i35 == 1) {
                                    pVarF = pVar11;
                                    dVar3 = dVar4;
                                } else {
                                    dVar3 = dVar4;
                                }
                            }
                            pVarF = AbstractC۰۷۷۲g.f(dVar3);
                        }
                    }
                    pVar10 = pVar10.f۶۴۷۴l;
                }
            }
            eT3 = eT3.s();
            pVar10 = (eT3 == null || (r4 = eT3.C) == null) ? null : (p0) r4.f۲۸۵۵e;
        }
        if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
            while (true) {
                int i36 = size - 1;
                if (((p۰۳۶k0.d) arrayList.get(size)).p(keyEvent)) {
                    return true;
                }
                if (i36 < 0) {
                    break;
                }
                size = i36;
            }
        }
        ?? F5 = pVar3.f۶۴۷۰h;
        ?? r5 = 0;
        while (F5 != 0) {
            if (F5 instanceof p۰۳۶k0.d) {
                if (((p۰۳۶k0.d) F5).p(keyEvent)) {
                    return true;
                }
            } else if ((F5.f۶۴۷۲j & 8192) != 0 && (F5 instanceof AbstractC۰۷۷۹n)) {
                p pVar13 = ((AbstractC۰۷۷۹n) F5).f۱۰۷۱۲v;
                ?? dVar5 = r5;
                ?? r6 = F5;
                int i37 = 0;
                while (pVar13 != null) {
                    if ((pVar13.f۶۴۷۲j & 8192) != 0) {
                        i37++;
                        dVar5 = dVar5;
                        if (i37 == 1) {
                            r6 = pVar13;
                        } else {
                            if (dVar5 == 0) {
                                dVar5 = new d(new p[16]);
                            }
                            if (r6 != 0) {
                                dVar5.b(r6);
                                r6 = 0;
                            }
                            dVar5.b(pVar13);
                        }
                    }
                    pVar13 = pVar13.f۶۴۷۵m;
                    r6 = r6;
                    dVar5 = dVar5;
                }
                if (i37 == 1) {
                    F5 = r6;
                    r5 = dVar5;
                } else {
                    r5 = dVar5;
                }
            }
            F5 = AbstractC۰۷۷۲g.f(r5);
        }
        if (((Boolean) aVar.invoke()).booleanValue()) {
            return true;
        }
        boolean z3 = true;
        ?? F6 = pVar3.f۶۴۷۰h;
        ?? r14 = 0;
        while (F6 != 0) {
            if (F6 instanceof p۰۳۶k0.d) {
                if (((p۰۳۶k0.d) F6).t(keyEvent)) {
                    return z3;
                }
            } else if ((F6.f۶۴۷۲j & 8192) != 0 && (F6 instanceof AbstractC۰۷۷۹n)) {
                ?? dVar6 = r14;
                ?? r15 = F6;
                p pVar14 = ((AbstractC۰۷۷۹n) F6).f۱۰۷۱۲v;
                int i38 = 0;
                while (pVar14 != null) {
                    if ((pVar14.f۶۴۷۲j & 8192) != 0) {
                        i38++;
                        dVar6 = dVar6;
                        if (i38 == 1) {
                            r15 = pVar14;
                        } else {
                            if (dVar6 == 0) {
                                dVar6 = new d(new p[16]);
                            }
                            if (r15 != 0) {
                                dVar6.b(r15);
                                r15 = 0;
                            }
                            dVar6.b(pVar14);
                        }
                    }
                    pVar14 = pVar14.f۶۴۷۵m;
                    r15 = r15;
                    dVar6 = dVar6;
                }
                if (i38 == 1) {
                    z3 = true;
                    F6 = r15;
                    r14 = dVar6;
                } else {
                    r14 = dVar6;
                }
            }
            F6 = AbstractC۰۷۷۲g.f(r14);
            z3 = true;
        }
        if (arrayList == null) {
            return false;
        }
        int size2 = arrayList.size();
        for (int i39 = 0; i39 < size2; i39++) {
            if (((p۰۳۶k0.d) arrayList.get(i39)).t(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[PHI: r10
  0x0070: PHI (r10v14 Y.o) = (r10v11 Y.o), (r10v18 Y.o) binds: [B:43:0x0090, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final Boolean c(int i3, Z.d dVar, c cVar) {
        s sVar;
        s sVar2;
        C۰۲۱۴u r3;
        boolean zA;
        o oVar;
        o oVar2;
        s sVar3 = this.f۷۲۰۹f;
        s sVarG = Y.d.g(sVar3);
        int i4 = 4;
        p۰۴۱l2.a aVar = this.f۷۲۰۸e;
        if (sVarG != null) {
            k kVar = (k) aVar.invoke();
            Y.k kVarI0 = sVarG.I0();
            if (Y.b.a(i3, 1)) {
                oVar = kVarI0.f۶۷۳۱b;
            } else if (Y.b.a(i3, 2)) {
                oVar = kVarI0.f۶۷۳۲c;
            } else if (Y.b.a(i3, 5)) {
                oVar = kVarI0.f۶۷۳۳d;
            } else if (Y.b.a(i3, 6)) {
                oVar = kVarI0.f۶۷۳۴e;
            } else if (Y.b.a(i3, 3)) {
                int iOrdinal = kVar.ordinal();
                if (iOrdinal == 0) {
                    oVar2 = kVarI0.f۶۷۳۷h;
                } else {
                    if (iOrdinal != 1) {
                        throw new B1.c();
                    }
                    oVar2 = kVarI0.f۶۷۳۸i;
                }
                if (oVar2 == o.f۶۷۴۳b) {
                    oVar2 = null;
                }
                if (oVar2 == null) {
                    oVar = kVarI0.f۶۷۳۵f;
                } else {
                    oVar = oVar2;
                }
            } else if (Y.b.a(i3, 4)) {
                int iOrdinal2 = kVar.ordinal();
                if (iOrdinal2 == 0) {
                    oVar2 = kVarI0.f۶۷۳۸i;
                } else {
                    if (iOrdinal2 != 1) {
                        throw new B1.c();
                    }
                    oVar2 = kVarI0.f۶۷۳۷h;
                }
                if (oVar2 == o.f۶۷۴۳b) {
                    oVar2 = null;
                }
                if (oVar2 == null) {
                    oVar = kVarI0.f۶۷۳۶g;
                } else {
                    oVar = oVar2;
                }
            } else if (Y.b.a(i3, 7)) {
                kVarI0.f۶۷۳۹j.getClass();
                oVar = o.f۶۷۴۳b;
            } else {
                if (!Y.b.a(i3, 8)) {
                    throw new IllegalStateException("invalid FocusDirection".toString());
                }
                kVarI0.f۶۷۴۰k.getClass();
                oVar = o.f۶۷۴۳b;
            }
            if (j.a(oVar, o.f۶۷۴۴c)) {
                return null;
            }
            sVar = null;
            if (!j.a(oVar, o.f۶۷۴۳b)) {
                return Boolean.valueOf(oVar.a(cVar));
            }
        } else {
            sVar = null;
            sVarG = null;
        }
        k kVar2 = (k) aVar.invoke();
        B2.q qVar = new B2.q(sVarG, this, cVar);
        if (Y.b.a(i3, 1) ? true : Y.b.a(i3, 2)) {
            if (Y.b.a(i3, 1)) {
                zA = Y.d.k(sVar3, qVar);
            } else {
                if (!Y.b.a(i3, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
                }
                zA = Y.d.a(sVar3, qVar);
            }
            return Boolean.valueOf(zA);
        }
        if (Y.b.a(i3, 3) ? true : Y.b.a(i3, 4) ? true : Y.b.a(i3, 5) ? true : Y.b.a(i3, 6)) {
            return Y.d.L(i3, qVar, sVar3, dVar);
        }
        if (Y.b.a(i3, 7)) {
            int iOrdinal3 = kVar2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    throw new B1.c();
                }
                i4 = 3;
            }
            s sVarG2 = Y.d.g(sVar3);
            return sVarG2 != null ? Y.d.L(i4, qVar, sVarG2, dVar) : sVar;
        }
        if (!Y.b.a(i3, 8)) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) Y.b.b(i3))).toString());
        }
        s sVarG3 = Y.d.g(sVar3);
        boolean zBooleanValue = false;
        if (sVarG3 == null) {
            sVar2 = sVar;
            break;
        }
        p pVar = sVarG3.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        p pVar2 = pVar.f۶۴۷۴l;
        E eT = AbstractC۰۷۷۲g.t(sVarG3);
        loop0: while (true) {
            if (eT == null) {
                sVar2 = sVar;
                break;
            }
            if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 1024) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 1024) != 0) {
                        p pVarF = pVar2;
                        ?? dVar2 = sVar;
                        while (pVarF != null) {
                            if (pVarF instanceof s) {
                                s sVar4 = (s) pVarF;
                                if (sVar4.I0().f۶۷۳۰a) {
                                    sVar2 = sVar4;
                                    break loop0;
                                }
                            } else if ((pVarF.f۶۴۷۲j & 1024) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                                p pVar3 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v;
                                int i5 = 0;
                                dVar2 = dVar2;
                                while (pVar3 != null) {
                                    if ((pVar3.f۶۴۷۲j & 1024) != 0) {
                                        i5++;
                                        dVar2 = dVar2;
                                        if (i5 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar2 == 0) {
                                                dVar2 = new d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.b(pVarF);
                                                pVarF = sVar;
                                            }
                                            dVar2.b(pVar3);
                                        }
                                    }
                                    pVar3 = pVar3.f۶۴۷۵m;
                                    dVar2 = dVar2;
                                }
                                if (i5 == 1) {
                                }
                            }
                            pVarF = AbstractC۰۷۷۲g.f(dVar2);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r3 = eT.C) == null) ? sVar : (p0) r3.f۲۸۵۵e;
        }
        if (sVar2 != null && !sVar2.equals(sVar3)) {
            zBooleanValue = ((Boolean) qVar.i(sVar2)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final boolean d(int i3) {
        u uVar = new u();
        uVar.f۹۳۱۲h = Boolean.FALSE;
        Boolean boolC = c(i3, (Z.d) this.f۷۲۰۷d.invoke(), new R.q(i3, 1, uVar));
        if (boolC == null || uVar.f۹۳۱۲h == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (boolC.equals(bool) && j.a(uVar.f۹۳۱۲h, bool)) {
            return true;
        }
        if (!(Y.b.a(i3, 1) ? true : Y.b.a(i3, 2))) {
            return ((Boolean) this.f۷۲۰۵b.i(new Y.b(i3))).booleanValue();
        }
        if (!a(i3, false, false)) {
            return false;
        }
        Boolean boolC2 = c(i3, null, new i(i3, 0));
        return boolC2 != null ? boolC2.booleanValue() : false;
    }
}
