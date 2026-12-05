package H;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.C۰۷۶۹d;
import p۰۶۲s0.C۰۷۸۵u;
import p۰۶۲s0.C۰۷۹۰z;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: renamed from: H.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۱۴u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۲۸۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۲۸۵۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۲۸۵۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f۲۸۵۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f۲۸۵۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f۲۸۵۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f۲۸۵۷g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۲۸۵۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۲۸۵۹i;

    public C۰۲۱۴u(Set set) {
        this.f۲۸۵۱a = 0;
        this.f۲۸۵۲b = set;
        this.f۲۸۵۳c = new ArrayList();
        this.f۲۸۵۴d = new ArrayList();
        this.f۲۸۵۵e = new ArrayList();
        this.f۲۸۵۶f = new ArrayList();
        this.f۲۸۵۸h = new p۰۳۱j.p();
        this.f۲۸۵۹i = new p۰۳۱j.p();
    }

    public static final void a(C۰۲۱۴u r3, T.p pVar, p۰۶۲s0.b0 b0Var) {
        r3.getClass();
        for (T.p pVar2 = pVar.f۶۴۷۴l; pVar2 != null; pVar2 = pVar2.f۶۴۷۴l) {
            if (pVar2 == p۰۶۲s0.Y.f۱۰۶۱۸a) {
                p۰۶۲s0.E eS = ((p۰۶۲s0.E) r3.f۲۸۵۲b).s();
                b0Var.f۱۰۶۵۷v = eS != null ? (C۰۷۸۵u) eS.C.f۲۸۵۳c : null;
                r3.f۲۸۵۴d = b0Var;
                return;
            } else {
                if ((pVar2.f۶۴۷۲j & 2) != 0) {
                    return;
                }
                pVar2.H0(b0Var);
            }
        }
    }

    public static T.p b(T.o oVar, T.p pVar) {
        T.p pVarL;
        if (oVar instanceof p۰۶۲s0.U) {
            pVarL = ((p۰۶۲s0.U) oVar).l();
            pVarL.f۶۴۷۲j = p۰۶۲s0.c0.g(pVarL);
        } else {
            C۰۷۶۹d r3 = new C۰۷۶۹d();
            r3.f۶۴۷۲j = p۰۶۲s0.c0.e(oVar);
            r3.f۱۰۶۶۵u = oVar;
            r3.f۱۰۶۶۷w = new HashSet();
            pVarL = r3;
        }
        if (!(!pVarL.f۶۴۸۲t)) {
            Y0.d.R("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        pVarL.f۶۴۷۸p = true;
        T.p pVar2 = pVar.f۶۴۷۵m;
        if (pVar2 != null) {
            pVar2.f۶۴۷۴l = pVarL;
            pVarL.f۶۴۷۵m = pVar2;
        }
        pVar.f۶۴۷۵m = pVarL;
        pVarL.f۶۴۷۴l = pVar;
        return pVarL;
    }

    public static T.p c(T.p pVar) {
        boolean z3 = pVar.f۶۴۸۲t;
        if (z3) {
            p۰۳۱j.v vVar = p۰۶۲s0.c0.f۱۰۶۶۴a;
            if (!z3) {
                Y0.d.R("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            p۰۶۲s0.c0.b(pVar, -1, 2);
            pVar.F0();
            pVar.z0();
        }
        T.p pVar2 = pVar.f۶۴۷۵m;
        T.p pVar3 = pVar.f۶۴۷۴l;
        if (pVar2 != null) {
            pVar2.f۶۴۷۴l = pVar3;
            pVar.f۶۴۷۵m = null;
        }
        if (pVar3 != null) {
            pVar3.f۶۴۷۵m = pVar2;
            pVar.f۶۴۷۴l = null;
        }
        p۰۴۵m2.j.c(pVar3);
        return pVar3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r4.f۶۴۸۲t != false) goto L۸;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r4.f۶۴۸۲t != false) goto L۸;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        p۰۶۲s0.c0.d(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r4.f۶۴۷۹q = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(T.o r2, T.o r3, T.p r4) {
        /*
            boolean r2 = r2 instanceof p۰۶۲s0.U
            r0 = 1
            if (r2 == 0) goto L20
            boolean r2 = r3 instanceof p۰۶۲s0.U
            if (r2 == 0) goto L20
            s0.U r3 = (p۰۶۲s0.U) r3
            s0.X r2 = p۰۶۲s0.Y.f۱۰۶۱۸a
            java.lang.String r2 = "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe"
            p۰۴۵m2.j.d(r4, r2)
            r3.m(r4)
            boolean r2 = r4.f۶۴۸۲t
            if (r2 == 0) goto L1d
        L19:
            p۰۶۲s0.c0.d(r4)
            goto L43
        L1d:
            r4.f۶۴۷۹q = r0
            goto L43
        L20:
            boolean r2 = r4 instanceof p۰۶۲s0.C۰۷۶۹d
            if (r2 == 0) goto L44
            r2 = r4
            s0.d r2 = (p۰۶۲s0.C۰۷۶۹d) r2
            boolean r1 = r2.f۶۴۸۲t
            if (r1 == 0) goto L2e
            r2.J0()
        L2e:
            r2.f۱۰۶۶۵u = r3
            int r3 = p۰۶۲s0.c0.e(r3)
            r2.f۶۴۷۲j = r3
            boolean r3 = r2.f۶۴۸۲t
            if (r3 == 0) goto L3e
            r3 = 0
            r2.I0(r3)
        L3e:
            boolean r2 = r4.f۶۴۸۲t
            if (r2 == 0) goto L1d
            goto L19
        L43:
            return
        L44:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Unknown Modifier.Node type"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: H.C۰۲۱۴u.l(T.o, T.o, T.p):void");
    }

    public void d() {
        Set set = (Set) this.f۲۸۵۲b;
        if (!set.isEmpty()) {
            Trace.beginSection("Compose:abandons");
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C0 c3 = (C0) it.next();
                    it.remove();
                    c3.d();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public void e() {
        g(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.f۲۸۵۴d;
        boolean z3 = !arrayList.isEmpty();
        Set set = (Set) this.f۲۸۵۲b;
        if (z3) {
            Trace.beginSection("Compose:onForgotten");
            try {
                p۰۳۱j.B b3 = (p۰۳۱j.B) this.f۲۸۵۷g;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof C0) {
                        set.remove(obj);
                        ((C0) obj).b();
                    }
                    if (obj instanceof InterfaceC۰۱۹۵k) {
                        if (b3 == null || !b3.c(obj)) {
                            ((InterfaceC۰۱۹۵k) obj).a();
                        } else {
                            ((InterfaceC۰۱۹۵k) obj).c();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f۲۸۵۳c;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onRemembered");
            try {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    C0 c3 = (C0) arrayList2.get(i3);
                    set.remove(c3);
                    c3.c();
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    public boolean f(int i3) {
        return (i3 & ((T.p) this.f۲۸۵۶f).f۶۴۷۳k) != 0;
    }

    public void g(int i3) {
        ArrayList arrayList = (ArrayList) this.f۲۸۵۶f;
        if (!arrayList.isEmpty()) {
            int i4 = 0;
            ArrayList arrayListT = null;
            int i5 = 0;
            p۰۳۱j.p pVar = null;
            p۰۳۱j.p pVar2 = null;
            while (true) {
                p۰۳۱j.p pVar3 = (p۰۳۱j.p) this.f۲۸۵۹i;
                if (i5 >= pVar3.f۸۶۰۵b) {
                    break;
                }
                if (i3 <= pVar3.c(i5)) {
                    Object objRemove = arrayList.remove(i5);
                    int iD = pVar3.d(i5);
                    int iD2 = ((p۰۳۱j.p) this.f۲۸۵۸h).d(i5);
                    if (arrayListT == null) {
                        arrayListT = Z1.o.T(objRemove);
                        pVar2 = new p۰۳۱j.p();
                        pVar2.a(iD);
                        pVar = new p۰۳۱j.p();
                    } else {
                        p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        p۰۴۵m2.j.d(pVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        arrayListT.add(objRemove);
                        pVar2.a(iD);
                    }
                    pVar.a(iD2);
                } else {
                    i5++;
                }
            }
            if (arrayListT != null) {
                p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                p۰۴۵m2.j.d(pVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int size = arrayListT.size() - 1;
                while (i4 < size) {
                    int i6 = i4 + 1;
                    int size2 = arrayListT.size();
                    for (int i7 = i6; i7 < size2; i7++) {
                        int iC = pVar2.c(i4);
                        int iC2 = pVar2.c(i7);
                        if (iC < iC2 || (iC2 == iC && pVar.c(i4) < pVar.c(i7))) {
                            Object obj = arrayListT.get(i4);
                            arrayListT.set(i4, arrayListT.get(i7));
                            arrayListT.set(i7, obj);
                            int iC3 = pVar.c(i4);
                            pVar.e(i4, pVar.c(i7));
                            pVar.e(i7, iC3);
                            int iC4 = pVar2.c(i4);
                            pVar2.e(i4, pVar2.c(i7));
                            pVar2.e(i7, iC4);
                        }
                    }
                    i4 = i6;
                }
                ((ArrayList) this.f۲۸۵۴d).addAll(arrayListT);
            }
        }
    }

    public void h(Object obj, int i3, int i4, int i5) {
        g(i3);
        if (i5 < 0 || i5 >= i3) {
            ((ArrayList) this.f۲۸۵۴d).add(obj);
            return;
        }
        ((ArrayList) this.f۲۸۵۶f).add(obj);
        ((p۰۳۱j.p) this.f۲۸۵۸h).a(i4);
        ((p۰۳۱j.p) this.f۲۸۵۹i).a(i5);
    }

    public void i() {
        for (T.p pVar = (T.p) this.f۲۸۵۶f; pVar != null; pVar = pVar.f۶۴۷۵m) {
            pVar.E0();
            if (pVar.f۶۴۷۸p) {
                p۰۶۲s0.c0.a(pVar);
            }
            if (pVar.f۶۴۷۹q) {
                p۰۶۲s0.c0.d(pVar);
            }
            pVar.f۶۴۷۸p = false;
            pVar.f۶۴۷۹q = false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:H.u A[IMMUTABLE_TYPE, THIS]) (LINE:33) H.u.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void j(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:H.u A[IMMUTABLE_TYPE, THIS]) (LINE:33) H.u.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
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

    public void k() {
        p۰۶۲s0.E e3;
        C۰۷۹۰z r4;
        p۰۶۲s0.g0 g0Var;
        T.p pVar = ((p۰۶۲s0.p0) this.f۲۸۵۵e).f۶۴۷۴l;
        p۰۶۲s0.b0 b0Var = (C۰۷۸۵u) this.f۲۸۵۳c;
        while (true) {
            e3 = (p۰۶۲s0.E) this.f۲۸۵۲b;
            if (pVar == null) {
                break;
            }
            InterfaceC۰۷۸۸x r3 = AbstractC۰۷۷۲g.g(pVar);
            if (r3 != null) {
                p۰۶۲s0.b0 b0Var2 = pVar.f۶۴۷۷o;
                if (b0Var2 != null) {
                    r4 = (C۰۷۹۰z) b0Var2;
                    InterfaceC۰۷۸۸x r5 = r4.f۱۰۷۴۶S;
                    r4.q1(r3);
                    if (r5 != pVar && (g0Var = r4.f۱۰۶۵۲L) != null) {
                        g0Var.invalidate();
                    }
                } else {
                    r4 = new C۰۷۹۰z(e3, r3);
                    pVar.H0(r4);
                }
                b0Var.f۱۰۶۵۷v = r4;
                r4.f۱۰۶۵۶u = b0Var;
                b0Var = r4;
            } else {
                pVar.H0(b0Var);
            }
            pVar = pVar.f۶۴۷۴l;
        }
        p۰۶۲s0.E eS = e3.s();
        b0Var.f۱۰۶۵۷v = eS != null ? (C۰۷۸۵u) eS.C.f۲۸۵۳c : null;
        this.f۲۸۵۴d = b0Var;
    }

    public String toString() {
        switch (this.f۲۸۵۱a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                T.p pVar = (T.p) this.f۲۸۵۶f;
                p۰۶۲s0.p0 p0Var = (p۰۶۲s0.p0) this.f۲۸۵۵e;
                if (pVar == p0Var) {
                    sb.append("]");
                } else {
                    while (pVar != null && pVar != p0Var) {
                        sb.append(String.valueOf(pVar));
                        if (pVar.f۶۴۷۵m == p0Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            pVar = pVar.f۶۴۷۵m;
                        }
                    }
                }
                String string = sb.toString();
                p۰۴۵m2.j.e(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public C۰۲۱۴u(p۰۶۲s0.E e3) {
        this.f۲۸۵۱a = 1;
        this.f۲۸۵۲b = e3;
        C۰۷۸۵u r3 = new C۰۷۸۵u(e3);
        this.f۲۸۵۳c = r3;
        this.f۲۸۵۴d = r3;
        p۰۶۲s0.p0 p0Var = r3.f۱۰۷۳۳S;
        this.f۲۸۵۵e = p0Var;
        this.f۲۸۵۶f = p0Var;
    }
}
