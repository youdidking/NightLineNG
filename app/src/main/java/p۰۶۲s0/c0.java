package p۰۶۲s0;

import T.o;
import T.p;
import X.f;
import Y.m;
import Y.s;
import Y0.d;
import p۰۳۱j.C;
import p۰۳۱j.v;
import p۰۳۸l.C۰۶۰۴i;
import p۰۵۱o0.a;
import p۰۵۶q0.InterfaceC۰۷۳۴t;
import p۰۵۹r0.c;
import p۰۵۹r0.e;
import p۰۶۴t.C۰۸۰۱d;
import p۰۸۸z0.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f۱۰۶۶۴a;

    static {
        v vVar = C.f۸۵۵۰a;
        f۱۰۶۶۴a = new v();
    }

    public static final void a(p pVar) {
        if (pVar.f۶۴۸۲t) {
            b(pVar, -1, 1);
        } else {
            d.R("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void b(p pVar, int i3, int i4) {
        if (!(pVar instanceof AbstractC۰۷۷۹n)) {
            c(pVar, i3 & pVar.f۶۴۷۲j, i4);
            return;
        }
        AbstractC۰۷۷۹n r3 = (AbstractC۰۷۷۹n) pVar;
        c(pVar, r3.f۱۰۷۱۱u & i3, i4);
        int i5 = (~r3.f۱۰۷۱۱u) & i3;
        for (p pVar2 = r3.f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
            b(pVar2, i5, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ff  */
    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x010c -> B:71:0x00f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void c(T.p r9, int r10, int r11) {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۶۲s0.c0.c(T.p, int, int):void");
    }

    public static final void d(p pVar) {
        if (pVar.f۶۴۸۲t) {
            b(pVar, -1, 0);
        } else {
            d.R("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int e(o oVar) {
        int i3 = oVar instanceof InterfaceC۰۷۳۴t ? 3 : 1;
        if (oVar instanceof f) {
            i3 |= 4;
        }
        if (oVar instanceof k) {
            i3 |= 8;
        }
        if ((oVar instanceof c) || (oVar instanceof p۰۵۹r0.f)) {
            i3 |= 32;
        }
        if (oVar instanceof C۰۸۰۱d) {
            i3 |= 256;
        }
        return oVar instanceof C۰۶۰۴i ? i3 | 64 : i3;
    }

    public static final int f(p pVar) {
        int i3 = pVar.f۶۴۷۲j;
        if (i3 != 0) {
            return i3;
        }
        Class<?> cls = pVar.getClass();
        v vVar = f۱۰۶۶۴a;
        int iC = vVar.c(cls);
        if (iC >= 0) {
            return vVar.f۸۶۳۶c[iC];
        }
        int i4 = pVar instanceof InterfaceC۰۷۸۸x ? 3 : 1;
        if (pVar instanceof InterfaceC۰۷۸۱p) {
            i4 |= 4;
        }
        if (pVar instanceof o0) {
            i4 |= 8;
        }
        if (pVar instanceof m0) {
            i4 |= 16;
        }
        if (pVar instanceof e) {
            i4 |= 32;
        }
        if (pVar instanceof k0) {
            i4 |= 64;
        }
        if (pVar instanceof InterfaceC۰۷۸۷w) {
            i4 |= 128;
        }
        if (pVar instanceof InterfaceC۰۷۸۲q) {
            i4 |= 256;
        }
        if (pVar instanceof s) {
            i4 |= 1024;
        }
        if (pVar instanceof m) {
            i4 |= 2048;
        }
        if (pVar instanceof Y.c) {
            i4 |= 4096;
        }
        if (pVar instanceof p۰۳۶k0.d) {
            i4 |= 8192;
        }
        if (pVar instanceof a) {
            i4 |= 16384;
        }
        if (pVar instanceof InterfaceC۰۷۷۷l) {
            i4 |= 32768;
        }
        int i5 = pVar instanceof r0 ? 262144 | i4 : i4;
        vVar.g(i5, cls);
        return i5;
    }

    public static final int g(p pVar) {
        if (!(pVar instanceof AbstractC۰۷۷۹n)) {
            return f(pVar);
        }
        AbstractC۰۷۷۹n r3 = (AbstractC۰۷۷۹n) pVar;
        int iG = r3.f۱۰۷۱۱u;
        for (p pVar2 = r3.f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
            iG |= g(pVar2);
        }
        return iG;
    }

    public static final boolean h(int i3) {
        return (i3 & 128) != 0;
    }
}
