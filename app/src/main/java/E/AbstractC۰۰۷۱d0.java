package E;

import B.C۰۰۰۴a;
import D.C۰۰۶۰h;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import androidx.compose.material3.MinimumInteractiveModifier;
import java.util.ArrayList;
import p۰۴۶n.C۰۶۵۸t;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.InterfaceC۰۸۱۸f;

/* JADX INFO: renamed from: E.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۷۱d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M0 f۱۳۷۰a = new M0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۰۶۰h f۱۳۷۱b = new C۰۰۶۰h(0.16f, 0.1f, 0.08f, 0.1f);

    public static final void a(p۰۴۱l2.a aVar, T.q qVar, boolean z3, p۰۰۱a0.O o3, C۰۰۸۵i r29, AbstractC۰۰۷۱d0 r30, C۰۶۵۸t r31, p۰۵۸r.M m3, p۰۵۵q.l lVar, P.a aVar2, C۰۲۰۷q r35, int i3) {
        int i4;
        p۰۵۵q.l lVar2;
        r35.b0(650121315);
        if ((i3 & 6) == 0) {
            i4 = i3 | (r35.i(aVar) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r35.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r35.h(z3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r35.g(o3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r35.g(r29) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r35.g(r30) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= r35.g(r31) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= r35.g(m3) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= r35.g(lVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            i4 |= r35.i(aVar2) ? 536870912 : 268435456;
        }
        if ((i4 & 306783379) == 306783378 && r35.F()) {
            r35.U();
        } else {
            r35.W();
            if ((i3 & 1) != 0 && !r35.D()) {
                r35.U();
            }
            r35.s();
            r35.Z(-239156623);
            H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
            if (lVar == null) {
                Object objP = r35.P();
                if (objP == x3) {
                    objP = new p۰۵۵q.l();
                    r35.j0(objP);
                }
                lVar2 = (p۰۵۵q.l) objP;
            } else {
                lVar2 = lVar;
            }
            r35.r(false);
            long j3 = z3 ? r29.f۱۴۹۱a : r29.f۱۴۹۳c;
            long j4 = z3 ? r29.f۱۴۹۲b : r29.f۱۴۹۴d;
            r35.Z(-239150048);
            r35.r(false);
            T.q qVarA = p۰۸۸z0.l.a(qVar, false, C۰۱۰۰n.f۱۵۷۵j);
            P.a aVarC = P.b.c(956488494, new C۰۱۰۶p(j4, m3, aVar2, 0), r35);
            H.A a3 = b2.f۱۲۹۵a;
            float f3 = ((N0.e) r35.l(a3)).f۴۵۹۷h + 0;
            C۰۱۸۱d.b(new C۰۲۱۱s0[]{A.f۸۸۹a.a(new p۰۰۱a0.u(j4)), a3.a(new N0.e(f3))}, P.b.c(1279702876, new a2(qVarA, o3, j3, f3, r31, lVar2, z3, aVar, 0, aVarC), r35), r35, 56);
        }
        C۰۲۱۵u0 r13 = r35.v();
        if (r13 != null) {
            r13.f۲۸۶۳d = new C۰۱۰۹q(aVar, qVar, z3, o3, r29, r30, r31, m3, lVar, aVar2, i3, 0);
        }
    }

    public static final void b(K1 k2, T.q qVar, p۰۴۱l2.f fVar, C۰۲۰۷q r24, int i3) {
        r24.b0(-1316639904);
        int i4 = (i3 & 6) == 0 ? (r24.g(k2) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= r24.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r24.i(fVar) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r24.F()) {
            r24.U();
        } else {
            Object objP = r24.P();
            Object obj = objP;
            if (objP == C۰۱۹۹m.f۲۷۷۱a) {
                I i5 = new I();
                i5.f۹۶۵a = new Object();
                i5.f۹۶۶b = new ArrayList();
                r24.j0(i5);
                obj = i5;
            }
            I i6 = (I) obj;
            r24.Z(-1256811491);
            boolean zA = p۰۴۵m2.j.a(k2, i6.f۹۶۵a);
            ArrayList arrayList = i6.f۹۶۶b;
            if (!zA) {
                i6.f۹۶۵a = k2;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    arrayList2.add((K1) ((H) arrayList.get(i7)).f۹۵۳a);
                }
                ArrayList arrayListA0 = Z1.n.A0(arrayList2);
                if (!arrayListA0.contains(k2)) {
                    arrayListA0.add(k2);
                }
                arrayList.clear();
                ArrayList arrayList3 = new ArrayList(arrayListA0.size());
                int size2 = arrayListA0.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    Object obj2 = arrayListA0.get(i8);
                    if (obj2 != null) {
                        arrayList3.add(obj2);
                    }
                }
                int i9 = 0;
                for (int size3 = arrayList3.size(); i9 < size3; size3 = size3) {
                    K1 k3 = (K1) arrayList3.get(i9);
                    arrayList.add(new H(k3, P.b.c(-1654683077, new G1(k3, k2, arrayListA0, i6, 0), r24)));
                    i9++;
                }
            }
            r24.r(false);
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
            int i10 = r24.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r3 = r24.n();
            T.q qVarD = T.a.d(r24, qVar);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            p۰۴۱l2.a aVar = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r24.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r24.d0();
            if (r24.f۲۸۰۹O) {
                r24.m(aVar);
            } else {
                r24.m0();
            }
            C۰۱۸۱d.V(r24, hE, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r24, r3, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r4 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r24.f۲۸۰۹O || !p۰۴۵m2.j.a(r24.P(), Integer.valueOf(i10))) {
                A.k.p(i10, r24, i10, r4);
            }
            C۰۱۸۱d.V(r24, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            C۰۲۱۵u0 r5 = r24.C();
            if (r5 == null) {
                throw new IllegalStateException("no recompose scope found".toString());
            }
            r5.f۲۸۶۰a |= 1;
            i6.f۹۶۷c = r5;
            r24.Z(1748085441);
            int size4 = arrayList.size();
            for (int i11 = 0; i11 < size4; i11++) {
                H h3 = (H) arrayList.get(i11);
                K1 k4 = (K1) h3.f۹۵۳a;
                r24.V(1201076541, 0, k4, null);
                h3.f۹۵۴b.f(P.b.c(-1135367807, new C۰۱۰۳o(fVar, k4), r24), r24, 6);
                r24.r(false);
            }
            r24.r(false);
            r24.r(true);
        }
        C۰۲۱۵u0 r9 = r24.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new C۰۰۰۴a(k2, qVar, fVar, i3, 1);
        }
    }

    public static final void c(T.q qVar, float f3, long j3, C۰۲۰۷q r17, int i3) {
        T.q qVar2;
        T.q qVar3;
        r17.b0(75144485);
        int i4 = i3 | 6;
        if ((i3 & 48) == 0) {
            i4 |= r17.d(f3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r17.f(j3) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r17.F()) {
            r17.U();
            qVar3 = qVar;
        } else {
            r17.W();
            if ((i3 & 1) == 0 || r17.D()) {
                qVar2 = T.n.f۶۴۶۹b;
            } else {
                r17.U();
                qVar2 = qVar;
            }
            r17.s();
            T.q qVarE = androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.c(qVar2, 1.0f), f3);
            boolean z3 = true;
            boolean z4 = (i4 & 112) == 32;
            if ((((i4 & 896) ^ 384) <= 256 || !r17.f(j3)) && (i4 & 384) != 256) {
                z3 = false;
            }
            boolean z5 = z4 | z3;
            Object objP = r17.P();
            if (z5 || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new E(f3, j3);
                r17.j0(objP);
            }
            X.k.a(qVarE, (p۰۴۱l2.c) objP, r17, 0);
            qVar3 = qVar2;
        }
        C۰۲۱۵u0 r6 = r17.v();
        if (r6 != null) {
            r6.f۲۸۶۳d = new F(qVar3, f3, j3, i3);
        }
    }

    public static final void d(p۰۴۱l2.a aVar, T.q qVar, boolean z3, J j3, p۰۵۵q.l lVar, P.a aVar2, C۰۲۰۷q r35, int i3) {
        int i4;
        int i5;
        T.q qVar2;
        J j4;
        p۰۵۵q.l lVar2;
        boolean z4;
        boolean z5;
        J j5;
        p۰۵۵q.l lVar3;
        T.q qVar3;
        r35.b0(-1142896114);
        if ((i3 & 6) == 0) {
            i4 = (r35.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        int i6 = i4 | 432;
        if ((i3 & 3072) == 0) {
            i6 = i4 | 1456;
        }
        int i7 = i6 | 24576;
        if ((196608 & i3) == 0) {
            i7 |= r35.i(aVar2) ? 131072 : 65536;
        }
        if ((74899 & i7) == 74898 && r35.F()) {
            r35.U();
            qVar3 = qVar;
            z5 = z3;
            j5 = j3;
            lVar3 = lVar;
        } else {
            r35.W();
            int i8 = 0;
            if ((i3 & 1) == 0 || r35.D()) {
                T.n nVar = T.n.f۶۴۶۹b;
                r35.Z(-1519621781);
                long j6 = ((p۰۰۱a0.u) r35.l(A.f۸۸۹a)).f۶۹۸۴a;
                r rVar = (r) r35.l(AbstractC۰۱۱۷t.f۱۷۱۰a);
                J j7 = rVar.f۱۶۳۷L;
                if (j7 == null) {
                    long j8 = p۰۰۱a0.u.f۶۹۸۱f;
                    j7 = new J(j8, j6, j8, p۰۰۱a0.u.b(0.38f, j6));
                    rVar.f۱۶۳۷L = j7;
                }
                long j9 = j7.f۹۹۰b;
                if (p۰۰۱a0.u.c(j9, j6)) {
                    r35.r(false);
                } else {
                    long jB = p۰۰۱a0.u.b(0.38f, j6);
                    long j10 = j6 != 16 ? j6 : j9;
                    if (jB == 16) {
                        jB = j7.f۹۹۲d;
                    }
                    J j11 = new J(j7.f۹۸۹a, j10, j7.f۹۹۱c, jB);
                    r35.r(false);
                    j7 = j11;
                }
                i5 = i7 & (-7169);
                qVar2 = nVar;
                j4 = j7;
                lVar2 = null;
                z4 = true;
            } else {
                r35.U();
                qVar2 = qVar;
                z4 = z3;
                lVar2 = lVar;
                i5 = i7 & (-7169);
                j4 = j3;
            }
            r35.s();
            H.Z0 z6 = O.f۱۰۴۴a;
            T.q qVarJ = qVar2.j(MinimumInteractiveModifier.f۷۱۸۱b);
            float f3 = G.e.f۲۲۱۴b;
            T.q qVarC = androidx.compose.foundation.a.c(androidx.compose.foundation.a.a(X.d.o(androidx.compose.foundation.layout.c.i(qVarJ, f3), AbstractC۰۱۳۴y1.a(5, r35)), z4 ? j4.f۹۸۹a : j4.f۹۹۱c, p۰۰۱a0.K.f۶۸۹۷a), lVar2, AbstractC۰۱۰۵o1.a(false, f3 / 2, r35, 54, 4), z4, new p۰۸۸z0.g(i8), aVar, 8);
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۵l, false);
            int i9 = r35.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r9 = r35.n();
            T.q qVarD = T.a.d(r35, qVarC);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r10 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r35.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r35.d0();
            if (r35.f۲۸۰۹O) {
                r35.m(r10);
            } else {
                r35.m0();
            }
            C۰۱۸۱d.V(r35, hE, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r35, r9, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r4 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r35.f۲۸۰۹O || !p۰۴۵m2.j.a(r35.P(), Integer.valueOf(i9))) {
                A.k.p(i9, r35, i9, r4);
            }
            C۰۱۸۱d.V(r35, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            C۰۱۸۱d.a(A.f۸۸۹a.a(new p۰۰۱a0.u(z4 ? j4.f۹۹۰b : j4.f۹۹۲d)), aVar2, r35, ((i5 >> 12) & 112) | 8);
            r35.r(true);
            z5 = z4;
            j5 = j4;
            lVar3 = lVar2;
            qVar3 = qVar2;
        }
        C۰۲۱۵u0 r8 = r35.v();
        if (r8 != null) {
            r8.f۲۸۶۳d = new K(aVar, qVar3, z5, j5, lVar3, aVar2, i3);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ??, still in use, count: 1, list:
          (r0v29 ?? I:java.lang.Object) from 0x0193: INVOKE (r28v0 ?? I:H.q), (r0v29 ?? I:java.lang.Object) VIRTUAL call: H.q.j0(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:404)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void e(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ??, still in use, count: 1, list:
          (r0v29 ?? I:java.lang.Object) from 0x0193: INVOKE (r28v0 ?? I:H.q), (r0v29 ?? I:java.lang.Object) VIRTUAL call: H.q.j0(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:404)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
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
        */

    public static final void f(N1 n3, T.q qVar, p۰۴۱l2.f fVar, C۰۲۰۷q r11, int i3) {
        int i4;
        r11.b0(464178177);
        if ((i3 & 6) == 0) {
            i4 = (r11.g(n3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        int i5 = i4 | 48;
        if ((i3 & 384) == 0) {
            i5 |= r11.i(fVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && r11.F()) {
            r11.U();
        } else {
            qVar = T.n.f۶۴۶۹b;
            K1 k2 = (K1) n3.f۱۰۴۳b.getValue();
            InterfaceC۰۸۱۸f r3 = (InterfaceC۰۸۱۸f) r11.l(AbstractC۰۸۲۷j0.f۱۱۲۵۴a);
            boolean zG = r11.g(k2) | r11.i(r3);
            Object objP = r11.P();
            if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new H1(k2, r3, null);
                r11.j0(objP);
            }
            C۰۱۸۱d.e(r11, k2, (p۰۴۱l2.e) objP);
            b((K1) n3.f۱۰۴۳b.getValue(), qVar, fVar, r11, i5 & 1008);
        }
        T.q qVar2 = qVar;
        C۰۲۱۵u0 r9 = r11.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new C۰۰۰۴a(n3, qVar2, fVar, i3, 2);
        }
    }

    public static final void g(p۰۴۱l2.a aVar, T.q qVar, boolean z3, p۰۰۱a0.O o3, C۰۰۸۵i r28, AbstractC۰۰۷۱d0 r29, C۰۶۵۸t r30, p۰۵۸r.M m3, p۰۵۵q.l lVar, P.a aVar2, C۰۲۰۷q r34, int i3) {
        int i4;
        boolean z4;
        int i5;
        T.q qVar2;
        p۰۰۱a0.O oA;
        p۰۵۸r.M m4;
        AbstractC۰۰۷۱d0 r19;
        C۰۶۵۸t r20;
        p۰۵۵q.l lVar2;
        T.q qVar3;
        boolean z5;
        p۰۰۱a0.O o4;
        AbstractC۰۰۷۱d0 r6;
        C۰۶۵۸t r7;
        p۰۵۸r.M m5;
        p۰۵۵q.l lVar3;
        r34.b0(-2106428362);
        if ((i3 & 6) == 0) {
            i4 = (r34.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        int i6 = i4 | 432;
        if ((i3 & 3072) == 0) {
            i6 = i4 | 1456;
        }
        if ((i3 & 24576) == 0) {
            i6 |= r34.g(r28) ? 16384 : 8192;
        }
        int i7 = 115015680 | i6;
        if ((805306368 & i3) == 0) {
            i7 |= r34.i(aVar2) ? 536870912 : 268435456;
        }
        if ((306783379 & i7) == 306783378 && r34.F()) {
            r34.U();
            qVar3 = qVar;
            z5 = z3;
            o4 = o3;
            r6 = r29;
            r7 = r30;
            m5 = m3;
            lVar3 = lVar;
        } else {
            r34.W();
            if ((i3 & 1) == 0 || r34.D()) {
                T.n nVar = T.n.f۶۴۶۹b;
                p۰۵۸r.N n3 = AbstractC۰۰۸۸j.f۱۵۲۸a;
                z4 = true;
                i5 = i7 & (-7169);
                qVar2 = nVar;
                oA = AbstractC۰۱۳۴y1.a(5, r34);
                m4 = AbstractC۰۰۸۸j.f۱۵۲۸a;
                r19 = null;
                r20 = null;
                lVar2 = null;
            } else {
                r34.U();
                i5 = i7 & (-7169);
                qVar2 = qVar;
                z4 = z3;
                oA = o3;
                r19 = r29;
                r20 = r30;
                m4 = m3;
                lVar2 = lVar;
            }
            r34.s();
            a(aVar, qVar2, z4, oA, r28, r19, r20, m4, lVar2, aVar2, r34, i5 & 2147483646);
            qVar3 = qVar2;
            z5 = z4;
            o4 = oA;
            r6 = r19;
            r7 = r20;
            m5 = m4;
            lVar3 = lVar2;
        }
        C۰۲۱۵u0 r12 = r34.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new C۰۱۰۹q(aVar, qVar3, z5, o4, r28, r6, r7, m5, lVar3, aVar2, i3, 1);
        }
    }

    public static r h(C۰۲۰۷q r3) {
        return (r) r3.l(AbstractC۰۱۱۷t.f۱۷۱۰a);
    }

    public static Q0 i(r rVar) {
        Q0 q3 = rVar.f۱۶۳۹N;
        if (q3 != null) {
            return q3;
        }
        float f3 = G.h.f۲۲۲۸a;
        long jC = AbstractC۰۱۱۷t.c(rVar, 15);
        long jC2 = AbstractC۰۱۱۷t.c(rVar, 18);
        long jC3 = AbstractC۰۱۱۷t.c(rVar, 32);
        int i3 = G.h.f۲۲۳۲e;
        long jC4 = AbstractC۰۱۱۷t.c(rVar, i3);
        int i4 = G.h.f۲۲۳۳f;
        Q0 q4 = new Q0(jC, jC2, jC3, jC4, AbstractC۰۱۱۷t.c(rVar, i4), p۰۰۱a0.u.b(0.38f, AbstractC۰۱۱۷t.c(rVar, i3)), p۰۰۱a0.u.b(0.38f, AbstractC۰۱۱۷t.c(rVar, i4)));
        rVar.f۱۶۳۹N = q4;
        return q4;
    }

    public static i2 j(C۰۲۰۷q r3) {
        return (i2) r3.l(j2.f۱۵۳۵a);
    }
}
