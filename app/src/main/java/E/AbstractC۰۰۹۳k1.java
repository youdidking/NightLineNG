package E;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۲۰۶p0;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۵t0.AbstractC۰۸۲۷j0;

/* JADX INFO: renamed from: E.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۹۳k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f۱۵۳۸a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f۱۵۳۹b;

    static {
        long j3 = G.m.f۲۳۳۹l;
        if (!(!p۰۳۶k0.c.l0(j3))) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        f۱۵۳۹b = p۰۳۶k0.c.q0(N0.m.c(j3) / 2, 1095216660480L & j3);
    }

    public static final void a(String str, p۰۴۱l2.c cVar, T.q qVar, boolean z3, boolean z4, B0.J j3, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, p۰۴۱l2.e eVar3, p۰۴۱l2.e eVar4, p۰۴۱l2.e eVar5, p۰۴۱l2.e eVar6, p۰۴۱l2.e eVar7, boolean z5, H0.J j4, p۰۷۹x.N n3, p۰۷۹x.M m3, boolean z6, int i3, int i4, p۰۵۵q.l lVar, p۰۰۱a0.O o3, c2 c2Var, C۰۲۰۷q r71, int i5, int i6, int i7) {
        int i8;
        p۰۷۹x.N n4;
        boolean z7;
        boolean z8;
        p۰۷۹x.M m4;
        boolean z9;
        int i9;
        p۰۴۱l2.e eVar8;
        p۰۴۱l2.e eVar9;
        p۰۴۱l2.e eVar10;
        p۰۴۱l2.e eVar11;
        p۰۴۱l2.e eVar12;
        p۰۴۱l2.e eVar13;
        p۰۴۱l2.e eVar14;
        p۰۵۵q.l lVar2;
        p۰۵۵q.l lVar3;
        p۰۴۱l2.e eVar15;
        p۰۴۱l2.e eVar16;
        p۰۴۱l2.e eVar17;
        p۰۴۱l2.e eVar18;
        p۰۴۱l2.e eVar19;
        p۰۴۱l2.e eVar20;
        p۰۴۱l2.e eVar21;
        boolean z10;
        p۰۷۹x.N n5;
        p۰۷۹x.M m5;
        int i10;
        p۰۵۵q.l lVar4;
        r71.b0(-1922450045);
        if ((i5 & 6) == 0) {
            i8 = (r71.g(str) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            i8 |= r71.i(cVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i8 |= r71.g(qVar) ? 256 : 128;
        }
        int i11 = i8 | 27648;
        if ((196608 & i5) == 0) {
            i11 |= r71.g(j3) ? 131072 : 65536;
        }
        int i12 = i11 | 920125440;
        int i13 = i6 | 3510;
        if ((i6 & 24576) == 0) {
            i13 |= r71.g(j4) ? 16384 : 8192;
        }
        int i14 = i13 | 1769472;
        if ((i6 & 12582912) == 0) {
            i14 |= r71.h(z6) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i14 |= 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i14 |= r71.e(i4) ? 536870912 : 268435456;
        }
        int i15 = i7 | 6;
        if ((i7 & 48) == 0) {
            i15 |= r71.g(o3) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i15 |= r71.g(c2Var) ? 256 : 128;
        }
        int i16 = i15;
        if ((i12 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i16 & 147) == 146 && r71.F()) {
            r71.U();
            z9 = z3;
            z7 = z4;
            eVar15 = eVar;
            eVar16 = eVar2;
            eVar17 = eVar3;
            eVar18 = eVar4;
            eVar19 = eVar5;
            eVar20 = eVar6;
            eVar21 = eVar7;
            z10 = z5;
            n5 = n3;
            m5 = m3;
            i10 = i3;
            lVar4 = lVar;
        } else {
            r71.W();
            if ((i5 & 1) == 0 || r71.D()) {
                n4 = p۰۷۹x.N.f۱۱۸۰۹g;
                z7 = false;
                z8 = false;
                m4 = p۰۷۹x.M.f۱۱۸۰۲g;
                z9 = true;
                i9 = z6 ? 1 : Integer.MAX_VALUE;
                eVar8 = null;
                eVar9 = null;
                eVar10 = null;
                eVar11 = null;
                eVar12 = null;
                eVar13 = null;
                eVar14 = null;
                lVar2 = null;
            } else {
                r71.U();
                z9 = z3;
                z7 = z4;
                eVar8 = eVar;
                eVar9 = eVar2;
                eVar10 = eVar3;
                eVar11 = eVar4;
                eVar12 = eVar5;
                eVar13 = eVar6;
                eVar14 = eVar7;
                z8 = z5;
                n4 = n3;
                m4 = m3;
                i9 = i3;
                lVar2 = lVar;
            }
            r71.s();
            r71.Z(30062948);
            if (lVar2 == null) {
                Object objP = r71.P();
                if (objP == C۰۱۹۹m.f۲۷۷۱a) {
                    objP = new p۰۵۵q.l();
                    r71.j0(objP);
                }
                lVar3 = (p۰۵۵q.l) objP;
            } else {
                lVar3 = lVar2;
            }
            r71.r(false);
            r71.Z(30069058);
            long jB = j3.b();
            if (jB == 16) {
                boolean zBooleanValue = ((Boolean) X.d.r(lVar3, r71, 0).getValue()).booleanValue();
                if (!z9) {
                    jB = c2Var.f۱۳۴۵c;
                } else if (z8) {
                    jB = c2Var.f۱۳۴۶d;
                } else {
                    jB = zBooleanValue ? c2Var.f۱۳۴۳a : c2Var.f۱۳۴۴b;
                }
            }
            long j5 = jB;
            r71.r(false);
            C۰۱۸۱d.a(B.k0.f۳۱۸a.a(c2Var.f۱۳۵۳k), P.b.c(-1886965181, new C۰۰۸۱g1(qVar, eVar8, (N0.b) r71.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f), z8, c2Var, str, cVar, z9, z7, j3.d(new B0.J(j5, 0L, null, null, 0L, 0, 0L, 16777214)), n4, m4, z6, i9, i4, j4, lVar3, eVar9, eVar10, eVar11, eVar12, eVar13, eVar14, o3), r71), r71, 56);
            eVar15 = eVar8;
            eVar16 = eVar9;
            eVar17 = eVar10;
            eVar18 = eVar11;
            eVar19 = eVar12;
            eVar20 = eVar13;
            eVar21 = eVar14;
            z10 = z8;
            n5 = n4;
            m5 = m4;
            i10 = i9;
            lVar4 = lVar2;
        }
        C۰۲۱۵u0 r15 = r71.v();
        if (r15 != null) {
            r15.f۲۸۶۳d = new C۰۰۸۴h1(str, cVar, qVar, z9, z7, j3, eVar15, eVar16, eVar17, eVar18, eVar19, eVar20, eVar21, z10, j4, n5, m5, z6, i10, i4, lVar4, o3, c2Var, i5, i6, i7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    public static final void b(p۰۴۱l2.e eVar, P.a aVar, P.a aVar2, P.a aVar3, P.a aVar4, P.a aVar5, P.a aVar6, boolean z3, float f3, p۰۴۱l2.c cVar, P.a aVar7, P.a aVar8, p۰۵۸r.M m3, C۰۲۰۷q r52, int i3, int i4) {
        int i5;
        int i6;
        p۰۵۸r.M m4;
        ?? r3;
        C۰۷۸۰o r11;
        boolean z4;
        T.n nVar = T.n.f۶۴۶۹b;
        r52.b0(1408290209);
        if ((i3 & 6) == 0) {
            i5 = (r52.g(nVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= r52.i(eVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= r52.i(aVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= r52.i(aVar2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= r52.i(aVar3) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= r52.i(aVar4) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i5 |= r52.i(aVar5) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i5 |= r52.i(aVar6) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i5 |= r52.h(z3) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            i5 |= r52.d(f3) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = (r52.i(cVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= r52.i(aVar7) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= r52.i(aVar8) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            m4 = m3;
            i6 |= r52.g(m4) ? 2048 : 1024;
        } else {
            m4 = m3;
        }
        if ((i5 & 306783379) == 306783378 && (i6 & 1171) == 1170 && r52.F()) {
            r52.U();
        } else {
            boolean z5 = ((i6 & 14) == 4) | ((234881024 & i5) == 67108864) | ((1879048192 & i5) == 536870912) | ((i6 & 7168) == 2048);
            Object objP = r52.P();
            if (z5 || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new C۰۰۹۹m1(cVar, z3, f3, m4);
                r52.j0(objP);
            }
            C۰۰۹۹m1 r4 = (C۰۰۹۹m1) objP;
            N0.k kVar = (N0.k) r52.l(AbstractC۰۸۲۷j0.f۱۱۲۶۵l);
            int i7 = r52.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r8 = r52.n();
            T.q qVarD = T.a.d(r52, 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0190: INVOKE (r10v1 'qVarD' T.q) = (r52v0 'r52' H.q), (r23v0 ?? I:??[OBJECT, ARRAY]) STATIC call: T.a.d(H.q, T.q):T.q A[DECLARE_VAR, MD:(H.q, T.q):T.q (m)] (LINE:5) in method: E.k1.b(l2.e, P.a, P.a, P.a, P.a, P.a, P.a, boolean, float, l2.c, P.a, P.a, r.M, H.q, int, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1495
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: E.AbstractC۰۰۹۳k1.b(l2.e, P.a, P.a, P.a, P.a, P.a, P.a, boolean, float, l2.c, P.a, P.a, r.M, H.q, int, int):void");
        }

        public static final int c(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f3, long j3, float f4, p۰۵۸r.M m3) {
            int[] iArr = {i9, i5, i6, p۰۵۳o2.a.g0(f3, i8, 0)};
            for (int i11 = 0; i11 < 4; i11++) {
                i7 = Math.max(i7, iArr[i11]);
            }
            float fD = m3.d() * f4;
            return Math.max(N0.a.i(j3), Math.max(i3, Math.max(i4, p۰۵۳o2.a.r0(p۰۵۳o2.a.f0(fD, Math.max(fD, i8 / 2.0f), f3) + i7 + (m3.b() * f4)))) + i10);
        }

        public static final int d(int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f3, long j3, float f4, p۰۵۸r.M m3) {
            int i10 = i5 + i6;
            int iMax = Math.max(i7 + i10, Math.max(i9 + i10, p۰۵۳o2.a.g0(f3, i8, 0))) + i3 + i4;
            N0.k kVar = N0.k.f۴۶۰۷h;
            return Math.max(iMax, Math.max(p۰۵۳o2.a.r0((i8 + ((m3.a(kVar) + m3.c(kVar)) * f4)) * f3), N0.a.j(j3)));
        }

        public static final int e(boolean z3, int i3, int i4, p۰۵۶q0.P p3, p۰۵۶q0.P p4) {
            if (z3) {
                i4 = Math.round((1 + 0.0f) * ((i3 - p4.f۱۰۰۴۵i) / 2.0f));
            }
            return Math.max(i4, F.U.e(p3) / 2);
        }
    }
