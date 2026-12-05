package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.youdidking.nightlineng.R;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۲۹۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ L1.e f۵۳۰۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۱۹f0 f۵۳۰۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f۵۳۰۲k;

    public /* synthetic */ Y0(L1.e eVar, InterfaceC۰۸۱۹f0 r3, Context context, int i3) {
        this.f۵۲۹۹h = i3;
        this.f۵۳۰۰i = eVar;
        this.f۵۳۰۱j = r3;
        this.f۵۳۰۲k = context;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        H.Z0 z3;
        boolean z4;
        C۰۲۰۷q r15;
        C۰۷۷۴i r6;
        C۰۷۷۴i r7;
        switch (this.f۵۲۹۹h) {
            case 0:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    T.n nVar = T.n.f۶۴۶۹b;
                    T.q qVarC = androidx.compose.foundation.layout.c.c(nVar, 1.0f);
                    p۰۵۸r.T tA = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۷d, T.b.f۶۴۵۱r, r3, 54);
                    int i3 = r3.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r8 = r3.n();
                    T.q qVarD = T.a.d(r3, qVarC);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r16 = C۰۷۷۵j.f۱۰۶۹۵b;
                    boolean z5 = r3.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
                    if (!z5) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r3.d0();
                    if (r3.f۲۸۰۹O) {
                        r3.m(r16);
                    } else {
                        r3.m0();
                    }
                    C۰۷۷۴i r13 = C۰۷۷۵j.f۱۰۶۹۸e;
                    C۰۱۸۱d.V(r3, tA, r13);
                    C۰۷۷۴i r11 = C۰۷۷۵j.f۱۰۶۹۷d;
                    C۰۱۸۱d.V(r3, r8, r11);
                    C۰۷۷۴i r12 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), Integer.valueOf(i3))) {
                        A.k.p(i3, r3, i3, r12);
                    }
                    C۰۷۷۴i r10 = C۰۷۷۵j.f۱۰۶۹۶c;
                    C۰۱۸۱d.V(r3, qVarD, r10);
                    String strL = p۰۶۸u.k.l(R.string.install_result_title, r3);
                    H.Z0 z6 = E.j2.f۱۵۳۵a;
                    B0.J j3 = ((E.i2) r3.l(z6)).f۱۵۲۰h;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    E.h2.b(strL, new LayoutWeightElement(X.k.p(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j3, r3, 0, 0, 65532);
                    r3.Z(-948010387);
                    final L1.e eVar = this.f۵۳۰۰i;
                    if (eVar.f۴۴۲۴h) {
                        p۰۰۰a.a.c(p۰۶۸u.k.l(R.string.install_verified_badge, r3), N1.e.f۴۶۳۲i, r3, 48);
                    }
                    r3.r(false);
                    r3.r(true);
                    r3.Z(1892853164);
                    if (eVar.f۴۴۲۴h) {
                        z3 = z6;
                        z4 = false;
                        r15 = r3;
                    } else {
                        z3 = z6;
                        E.h2.b(A.k.t(nVar, 6, r3, R.string.install_unverified, r3), null, ((E.r) r3.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۶۳w, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r3.l(z6)).f۱۵۲۴l, r3, 0, 0, 65530);
                        r15 = r3;
                        z4 = false;
                    }
                    r15.r(z4);
                    float f3 = 6;
                    p۰۰۰a.a.l(A.k.t(nVar, f3, r15, R.string.install_panel_url_label, r15), eVar.f۴۴۱۸b, false, null, r15, 0, 12);
                    float f4 = 8;
                    C۰۷۴۹i r4 = new C۰۷۴۹i(f4);
                    T.h hVar = T.b.f۶۴۵۰q;
                    p۰۵۸r.T tA2 = p۰۵۸r.S.a(r4, hVar, r15, 6);
                    int i4 = r15.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r5 = r15.n();
                    T.q qVarD2 = T.a.d(r15, nVar);
                    if (!z5) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r15.d0();
                    if (r15.f۲۸۰۹O) {
                        r15.m(r16);
                    } else {
                        r15.m0();
                    }
                    C۰۱۸۱d.V(r15, tA2, r13);
                    C۰۱۸۱d.V(r15, r5, r11);
                    if (r15.f۲۸۰۹O || !p۰۴۵m2.j.a(r15.P(), Integer.valueOf(i4))) {
                        r6 = r12;
                        A.k.p(i4, r15, i4, r6);
                    } else {
                        r6 = r12;
                    }
                    C۰۱۸۱d.V(r15, qVarD2, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0240: INVOKE (r15v4 'r15' H.q), (r5v5 'qVarD2' T.q), (r30v0 ?? I:??[OBJECT, ARRAY]) STATIC call: H.d.V(H.q, java.lang.Object, l2.e):void A[MD:(H.q, java.lang.Object, l2.e):void (m)] (LINE:577) in method: O1.Y0.f(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1238
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: O1.Y0.f(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }
