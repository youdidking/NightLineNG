package O1;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.C۰۲۲۴z;
import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import java.util.Map;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۳۵۷f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۵۴۳۵a = Z1.o.S("account", "package", "storage", "security", "worker", "publish", "verify");

    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 H.q, new type: H.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    public static final void a(final p۰۴۱l2.a aVar, p۰۴۱l2.a aVar2, C۰۲۰۷q r27, int i3) {
        int i4;
        final InterfaceC۰۱۸۲d0 r23;
        InterfaceC۰۱۸۲d0 r3;
        p۰۴۵m2.j.f(aVar, "onBack");
        p۰۴۵m2.j.f(aVar2, "onOpenSubscriptions");
        r27.b0(-7997790);
        if ((i3 & 6) == 0) {
            i4 = (r27.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r27.i(aVar2) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && r27.F()) {
            r27.U();
        } else {
            final Context context = (Context) r27.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b);
            final InterfaceC۰۸۱۹f0 r10 = (InterfaceC۰۸۱۹f0) r27.l(AbstractC۰۸۲۷j0.f۱۱۲۵۷d);
            Object objP = r27.P();
            H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == x3) {
                C۰۲۲۴z r4 = new C۰۲۲۴z(C۰۱۸۱d.B(r27));
                r27.j0(r4);
                objP = r4;
            }
            InterfaceC۰۸۸۲y r8 = ((C۰۲۲۴z) objP).f۲۹۰۹h;
            r27.Z(1104833985);
            Object objP2 = r27.P();
            H.X x4 = H.X.f۲۷۲۶m;
            if (objP2 == x3) {
                objP2 = C۰۱۸۱d.O(0, x4);
                r27.j0(objP2);
            }
            final InterfaceC۰۱۸۲d0 r5 = (InterfaceC۰۱۸۲d0) objP2;
            Object objC = A.k.c(1104839938, r27, false);
            if (objC == x3) {
                objC = C۰۱۸۱d.O("", x4);
                r27.j0(objC);
            }
            final InterfaceC۰۱۸۲d0 r16 = (InterfaceC۰۱۸۲d0) objC;
            Object objC2 = A.k.c(1104841573, r27, false);
            if (objC2 == x3) {
                objC2 = C۰۱۸۱d.O(Boolean.FALSE, x4);
                r27.j0(objC2);
            }
            final InterfaceC۰۱۸۲d0 r6 = (InterfaceC۰۱۸۲d0) objC2;
            Object objC3 = A.k.c(1104843297, r27, false);
            if (objC3 == x3) {
                objC3 = C۰۱۸۱d.O(0, x4);
                r27.j0(objC3);
            }
            final InterfaceC۰۱۸۲d0 r17 = (InterfaceC۰۱۸۲d0) objC3;
            Object objC4 = A.k.c(1104845059, r27, false);
            if (objC4 == x3) {
                objC4 = C۰۱۸۱d.O(Z1.x.f۶۸۷۸h, x4);
                r27.j0(objC4);
            }
            final InterfaceC۰۱۸۲d0 r18 = (InterfaceC۰۱۸۲d0) objC4;
            Object objC5 = A.k.c(1104847661, r27, false);
            if (objC5 == x3) {
                objC5 = C۰۱۸۱d.O(null, x4);
                r27.j0(objC5);
            }
            final InterfaceC۰۱۸۲d0 r19 = (InterfaceC۰۱۸۲d0) objC5;
            Object objC6 = A.k.c(1104849633, r27, false);
            if (objC6 == x3) {
                objC6 = C۰۱۸۱d.O(null, x4);
                r27.j0(objC6);
            }
            final InterfaceC۰۱۸۲d0 r20 = (InterfaceC۰۱۸۲d0) objC6;
            Object objC7 = A.k.c(1104852421, r27, false);
            if (objC7 == x3) {
                objC7 = C۰۱۸۱d.O(Boolean.FALSE, x4);
                r27.j0(objC7);
            }
            InterfaceC۰۱۸۲d0 r7 = (InterfaceC۰۱۸۲d0) objC7;
            Object objC8 = A.k.c(1104854213, r27, false);
            if (objC8 == x3) {
                objC8 = C۰۱۸۱d.O(Boolean.FALSE, x4);
                r27.j0(objC8);
            }
            InterfaceC۰۱۸۲d0 r21 = (InterfaceC۰۱۸۲d0) objC8;
            r27.r(false);
            r27.Z(1104969252);
            boolean zI = ((i4 & 14) == 4) | r27.i(context) | r27.i(r8) | r27.i(r10);
            Object objP3 = r27.P();
            if (zI || objP3 == x3) {
                final B2.e eVar = (B2.e) r8;
                r23 = r7;
                p۰۴۱l2.c cVar = new p۰۴۱l2.c() { // from class: O1.S0
                    @Override // p۰۴۱l2.c
                    public final Object i(Object obj) {
                        InterfaceC۰۱۸۲d0 r110;
                        Context context2;
                        String str;
                        p۰۶۱s.g gVar = (p۰۶۱s.g) obj;
                        p۰۴۵m2.j.f(gVar, "$this$DeskPage");
                        p۰۶۱s.g.a(gVar, null, new P.a(1808541240, new C۰۳۵۵f(aVar, 7), true), 3);
                        InterfaceC۰۱۸۲d0 r9 = r20;
                        L1.e eVar2 = (L1.e) r9.getValue();
                        Context context3 = context;
                        InterfaceC۰۱۸۲d0 r14 = r17;
                        InterfaceC۰۱۸۲d0 r13 = r18;
                        if (eVar2 == null) {
                            r110 = r13;
                            p۰۶۱s.g.a(gVar, null, new P.a(790661309, new V0(context3, (B2.e) eVar, r5, r6, r16, r19, r14, r9, r110, r23, 1), true), 3);
                        } else {
                            r110 = r13;
                        }
                        if (!((Map) r110.getValue()).isEmpty()) {
                            p۰۶۱s.g.a(gVar, null, new P.a(181738918, new W0(r110, r14, 1), true), 3);
                        }
                        L1.e eVar3 = (L1.e) r9.getValue();
                        if (eVar3 != null) {
                            context2 = context3;
                            str = null;
                            p۰۶۱s.g.a(gVar, null, new P.a(-267155508, new Y0(eVar3, r10, context2, 1), true), 3);
                        } else {
                            context2 = context3;
                            str = null;
                        }
                        p۰۶۱s.g.a(gVar, str, new P.a(-888190879, new Z0(context2, 1), true), 3);
                        p۰۶۱s.g.a(gVar, str, AbstractC۰۳۳۶a0.f۵۳۲۰a, 3);
                        return Y1.n.f۶۷۷۲a;
                    }
                };
                r27.j0(cVar);
                objP3 = cVar;
            } else {
                r23 = r7;
            }
            r27.r(r7);
            p۰۰۰a.a.f((p۰۴۱l2.c) objP3, r27, r7);
            if (((Boolean) r23.getValue()).booleanValue()) {
                r27.Z(1105273756);
                Object objP4 = r27.P();
                if (objP4 == x3) {
                    r3 = r23;
                    objP4 = new N0(1, r3);
                    r27.j0(objP4);
                } else {
                    r3 = r23;
                }
                r27.r(false);
                p۰۰۰a.a.u((p۰۴۱l2.a) objP4, P.b.c(-2144480625, new C۰۳۳۷a1((B2.e) r8, r3, r20, r21, context, aVar2), r27), r27, 54);
            }
        }
        C۰۲۱۵u0 r9 = r27.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new N1.f(i3, 4, aVar, aVar2);
        }
    }

    public static final boolean b(InterfaceC۰۱۸۲d0 r3) {
        return ((Boolean) r3.getValue()).booleanValue();
    }

    public static final void c(Context context, String str) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Throwable th) {
            Y0.d.s(th);
        }
    }
}
