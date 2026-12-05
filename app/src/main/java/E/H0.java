package E;

import F.AbstractC۰۱۵۶t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import com.youdidking.nightlineng.R;
import p۰۴۲m.C۰۶۱۵d;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۶۰u;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class H0 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۹۵۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۹۵۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۹۵۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ D1 f۹۵۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۹۵۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۹۶۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.f f۹۶۱o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(p۰۴۱l2.e eVar, C۰۶۱۵d r3, p۰۴۱l2.e eVar2, D1 d3, p۰۴۱l2.a aVar, B2.e eVar3, P.a aVar2) {
        super(2);
        this.f۹۵۵i = eVar;
        this.f۹۵۶j = r3;
        this.f۹۵۷k = eVar2;
        this.f۹۵۸l = d3;
        this.f۹۵۹m = aVar;
        this.f۹۶۰n = eVar3;
        this.f۹۶۱o = aVar2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        boolean z3;
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r3.F()) {
            r3.U();
        } else {
            T.q qVarC = androidx.compose.foundation.layout.c.c(T.n.f۶۴۶۹b, 1.0f);
            p۰۵۸r.Z z4 = (p۰۵۸r.Z) this.f۹۵۵i.invoke(r3, 0);
            p۰۵۹r0.h hVar = p۰۵۸r.c0.f۱۰۲۲۱a;
            T.q qVarB = T.a.b(qVarC, new B.h0(4, z4));
            C۰۶۱۵d r4 = this.f۹۵۶j;
            boolean zI = r3.i(r4);
            Object objP = r3.P();
            H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
            if (zI || objP == x3) {
                objP = new C0(0, r4);
                r3.j0(objP);
            }
            T.q qVarA = androidx.compose.ui.graphics.a.a(qVarB, (p۰۴۱l2.c) objP);
            C۰۷۴۴d r5 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
            C۰۷۶۰u r6 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r3, 0);
            int i3 = r3.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r7 = r3.n();
            T.q qVarD = T.a.d(r3, qVarA);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r8 = C۰۷۷۵j.f۱۰۶۹۵b;
            boolean z5 = r3.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
            if (!z5) {
                C۰۱۸۱d.J();
                throw null;
            }
            r3.d0();
            if (r3.f۲۸۰۹O) {
                r3.m(r8);
            } else {
                r3.m0();
            }
            C۰۷۷۴i r11 = C۰۷۷۵j.f۱۰۶۹۸e;
            C۰۱۸۱d.V(r3, r6, r11);
            C۰۷۷۴i r9 = C۰۷۷۵j.f۱۰۶۹۷d;
            C۰۱۸۱d.V(r3, r7, r9);
            C۰۷۷۴i r10 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r3, i3, r10);
            }
            C۰۷۷۴i r12 = C۰۷۷۵j.f۱۰۶۹۶c;
            C۰۱۸۱d.V(r3, qVarD, r12);
            C۰۷۶۱v r13 = C۰۷۶۱v.f۱۰۲۷۶a;
            r3.Z(-1636564008);
            p۰۴۱l2.e eVar = this.f۹۵۷k;
            if (eVar != null) {
                String strB = AbstractC۰۱۵۶t.b(R.string.m3c_bottom_sheet_collapse_description, r3);
                String strB2 = AbstractC۰۱۵۶t.b(R.string.m3c_bottom_sheet_dismiss_description, r3);
                String strB3 = AbstractC۰۱۵۶t.b(R.string.m3c_bottom_sheet_expand_description, r3);
                HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(T.b.f۶۴۵۴u);
                D1 d3 = this.f۹۵۸l;
                boolean zG = r3.g(d3) | r3.g(strB2);
                p۰۴۱l2.a aVar = this.f۹۵۹m;
                boolean zG2 = zG | r3.g(aVar) | r3.g(strB3);
                InterfaceC۰۸۸۲y r15 = this.f۹۶۰n;
                boolean zI2 = zG2 | r3.i(r15) | r3.g(strB);
                Object objP2 = r3.P();
                if (zI2 || objP2 == x3) {
                    objP2 = new G0(d3, strB2, strB3, strB, aVar, (B2.e) r15, 0);
                    r3.j0(objP2);
                }
                T.q qVarA2 = p۰۸۸z0.l.a(horizontalAlignElement, true, (p۰۴۱l2.c) objP2);
                p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
                int i4 = r3.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r14 = r3.n();
                T.q qVarD2 = T.a.d(r3, qVarA2);
                if (!z5) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r3.d0();
                if (r3.f۲۸۰۹O) {
                    r3.m(r8);
                } else {
                    r3.m0();
                }
                C۰۱۸۱d.V(r3, hE, r11);
                C۰۱۸۱d.V(r3, r14, r9);
                if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), Integer.valueOf(i4))) {
                    A.k.p(i4, r3, i4, r10);
                }
                C۰۱۸۱d.V(r3, qVarD2, r12);
                z3 = false;
                eVar.invoke(r3, 0);
                r3.r(true);
            } else {
                z3 = false;
            }
            r3.r(z3);
            this.f۹۶۱o.f(r13, r3, 6);
            r3.r(true);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
