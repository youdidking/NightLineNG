package p۰۲۹i1;

import E2.d;
import E2.e;
import F2.g;
import F2.k;
import F2.o;
import Y1.n;
import Z1.l;
import java.io.IOException;
import p۰۲۲g1.InterfaceC۰۵۶۱a;
import p۰۲۲g1.O;
import p۰۲۲g1.Z;
import p۰۲۲g1.c0;
import p۰۳۷k1.h;
import p۰۴۱l2.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC۰۵۶۱a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f۸۵۳۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f۸۵۳۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f۸۵۳۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z f۸۵۳۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f۸۵۳۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f۸۵۳۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f۸۵۳۶g;

    public i(k kVar, o oVar, Z z3, e eVar) {
        h hVar = h.f۸۷۲۹a;
        j.f(kVar, "fileSystem");
        j.f(oVar, "path");
        j.f(z3, "coordinator");
        this.f۸۵۳۰a = kVar;
        this.f۸۵۳۱b = oVar;
        this.f۸۵۳۲c = hVar;
        this.f۸۵۳۳d = z3;
        this.f۸۵۳۴e = eVar;
        this.f۸۵۳۵f = new a();
        this.f۸۵۳۶g = e.a();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f A[Catch: all -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:33:0x007f, B:42:0x0090, B:41:0x008d, B:38:0x0088), top: B:51:0x0020, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [i1.i] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [i1.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [i1.i] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [i1.i] */
    /* JADX WARN: Type inference failed for: r9v0, types: [g1.c0] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final Object a(c0 c0Var, c2.d dVar) throws Throwable {
        ?? gVar;
        c cVar;
        Throwable th;
        ?? r3;
        ?? r9;
        if (dVar instanceof g) {
            g gVar2 = (g) dVar;
            int i3 = gVar2.f۸۵۲۲m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gVar2.f۸۵۲۲m = i3 - Integer.MIN_VALUE;
                gVar = gVar2;
            } else {
                gVar = new g(this, dVar);
            }
        } else {
            gVar = new g(this, dVar);
        }
        Object obj = gVar.f۸۵۲۰k;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = gVar.f۸۵۲۲m;
        try {
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0Var = gVar.f۸۵۱۹j;
                cVar = gVar.f۸۵۱۸i;
                gVar = gVar.f۸۵۱۷h;
                try {
                    Y0.d.T(obj);
                    r3 = gVar;
                    r9 = c0Var;
                    try {
                        cVar.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        r3.f۸۵۳۶g.e(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        cVar.close();
                    } catch (Throwable th4) {
                        X.d.k(th, th4);
                    }
                    throw th;
                }
            }
            Y0.d.T(obj);
            if (!(!this.f۸۵۳۵f.f۸۴۹۸a.get())) {
                throw new IllegalStateException("StorageConnection has already been disposed.".toString());
            }
            boolean zD = this.f۸۵۳۶g.d(null);
            try {
                c cVar2 = new c((k) this.f۸۵۳۰a, this.f۸۵۳۱b);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zD);
                    gVar.f۸۵۱۷h = this;
                    gVar.f۸۵۱۸i = cVar2;
                    gVar.f۸۵۱۹j = zD;
                    gVar.f۸۵۲۲m = 1;
                    Object objF = c0Var.f(cVar2, boolValueOf, gVar);
                    if (objF == aVar) {
                        return aVar;
                    }
                    r3 = this;
                    cVar = cVar2;
                    obj = objF;
                    r9 = zD;
                    cVar.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        r3.f۸۵۳۶g.e(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    gVar = this;
                    cVar = cVar2;
                    th = th5;
                    c0Var = zD;
                    cVar.close();
                    throw th;
                }
            } catch (Throwable th6) {
                gVar = this;
                th = th6;
                c0Var = zD;
                if (c0Var != 0) {
                    gVar.f۸۵۳۶g.e(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00fe A[Catch: all -> 0x010e, IOException -> 0x0111, TRY_ENTER, TryCatch #9 {IOException -> 0x0111, all -> 0x010e, blocks: (B:49:0x00fe, B:51:0x0106, B:59:0x011e, B:66:0x012d, B:65:0x012a), top: B:95:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0106 A[Catch: all -> 0x010e, IOException -> 0x0111, TRY_LEAVE, TryCatch #9 {IOException -> 0x0111, all -> 0x010e, blocks: (B:49:0x00fe, B:51:0x0106, B:59:0x011e, B:66:0x012d, B:65:0x012a), top: B:95:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x011e A[Catch: all -> 0x010e, IOException -> 0x0111, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x0111, all -> 0x010e, blocks: (B:49:0x00fe, B:51:0x0106, B:59:0x011e, B:66:0x012d, B:65:0x012a), top: B:95:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3, types: [F2.g] */
    /* JADX WARN: Type inference failed for: r0v5, types: [F2.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [i1.i] */
    /* JADX WARN: Type inference failed for: r11v19, types: [F2.g] */
    /* JADX WARN: Type inference failed for: r11v22, types: [F2.g] */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [F2.o] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [F2.o] */
    /* JADX WARN: Type inference failed for: r2v5, types: [F2.o] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [i1.i] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [i1.i] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r8v2, types: [F2.g] */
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
    public final Object b(O o3, c2.d dVar) throws Throwable {
        h hVar;
        ?? r12;
        ?? r6;
        ?? D3;
        o oVarC;
        p۰۴۱l2.e eVar;
        ?? r8;
        k kVar;
        Throwable th;
        InterfaceC۰۵۶۱a r11;
        ?? r3;
        ?? r4;
        ?? r5;
        if (dVar instanceof h) {
            hVar = (h) dVar;
            int i3 = hVar.f۸۵۲۹n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hVar.f۸۵۲۹n = i3 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, dVar);
            }
        } else {
            hVar = new h(this, dVar);
        }
        Object obj = hVar.f۸۵۲۷l;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        ?? r7 = hVar.f۸۵۲۹n;
        try {
            try {
                try {
                    try {
                        if (r7 == 0) {
                            Y0.d.T(obj);
                            if (!(!this.f۸۵۳۵f.f۸۴۹۸a.get())) {
                                throw new IllegalStateException("StorageConnection has already been disposed.".toString());
                            }
                            oVarC = this.f۸۵۳۱b.c();
                            if (oVarC == null) {
                                throw new IllegalStateException("must have a parent path".toString());
                            }
                            g gVar = this.f۸۵۳۰a;
                            gVar.getClass();
                            l<o> lVar = new l();
                            for (o oVarC2 = oVarC; oVarC2 != null && !gVar.d(oVarC2); oVarC2 = oVarC2.c()) {
                                lVar.g(oVarC2);
                            }
                            for (o oVar : lVar) {
                                j.f(oVar, "dir");
                                gVar.b(oVar);
                            }
                            hVar.f۸۵۲۳h = this;
                            hVar.f۸۵۲۴i = o3;
                            hVar.f۸۵۲۵j = oVarC;
                            d dVar2 = this.f۸۵۳۶g;
                            hVar.f۸۵۲۶k = dVar2;
                            hVar.f۸۵۲۹n = 1;
                            if (dVar2.c(hVar, null) == aVar) {
                                return aVar;
                            }
                            r6 = this;
                            eVar = o3;
                            r12 = dVar2;
                        } else {
                            if (r7 != 1) {
                                if (r7 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                r11 = (InterfaceC۰۵۶۱a) hVar.f۸۵۲۶k;
                                o oVar2 = hVar.f۸۵۲۵j;
                                E2.a aVar2 = (E2.a) hVar.f۸۵۲۴i;
                                i iVar = hVar.f۸۵۲۳h;
                                try {
                                    Y0.d.T(obj);
                                    r4 = iVar;
                                    r3 = oVar2;
                                    r5 = aVar2;
                                    try {
                                        r11.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r4.f۸۵۳۰a.d(r3)) {
                                        r4.f۸۵۳۰a.a(r3, r4.f۸۵۳۱b);
                                    }
                                    ((d) r5).e(null);
                                    return n.f۶۷۷۲a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        r11.close();
                                    } catch (Throwable th4) {
                                        X.d.k(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            E2.a aVar3 = (E2.a) hVar.f۸۵۲۶k;
                            oVarC = hVar.f۸۵۲۵j;
                            p۰۴۱l2.e eVar2 = (p۰۴۱l2.e) hVar.f۸۵۲۴i;
                            i iVar2 = hVar.f۸۵۲۳h;
                            Y0.d.T(obj);
                            r12 = aVar3;
                            eVar = eVar2;
                            r6 = iVar2;
                        }
                        hVar.f۸۵۲۳h = r6;
                        hVar.f۸۵۲۴i = r12;
                        hVar.f۸۵۲۵j = D3;
                        hVar.f۸۵۲۶k = kVar;
                        hVar.f۸۵۲۹n = 2;
                        if (eVar.invoke(kVar, hVar) == aVar) {
                            return aVar;
                        }
                        r3 = D3;
                        r11 = kVar;
                        r4 = r6;
                        r5 = r12;
                        r11.close();
                        th = null;
                        if (th == null) {
                            throw th;
                        }
                        if (r4.f۸۵۳۰a.d(r3)) {
                            r4.f۸۵۳۰a.a(r3, r4.f۸۵۳۱b);
                        }
                        ((d) r5).e(null);
                        return n.f۶۷۷۲a;
                    } catch (Throwable th5) {
                        th = th5;
                        r11 = kVar;
                        r11.close();
                        throw th;
                    }
                    r8.c(D3);
                    j.f(r6.f۸۵۳۲c, "serializer");
                    kVar = new k((k) r8, D3);
                } catch (IOException e3) {
                    e = e3;
                    if (r6.f۸۵۳۰a.d(D3)) {
                        try {
                            ?? r9 = r6.f۸۵۳۰a;
                            r9.getClass();
                            r9.c(D3);
                        } catch (IOException unused) {
                        }
                    }
                    throw e;
                }
                StringBuilder sb = new StringBuilder();
                o oVar3 = r6.f۸۵۳۱b;
                r8 = r6.f۸۵۳۰a;
                sb.append(oVar3.b());
                sb.append(".tmp");
                D3 = oVarC.d(sb.toString());
            } catch (Throwable th6) {
                th = th6;
                ((d) r12).e(null);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            r6 = hVar;
            r12 = r7;
            D3 = aVar;
        } catch (Throwable th7) {
            th = th7;
            r12 = r7;
            ((d) r12).e(null);
            throw th;
        }
    }

    @Override // p۰۲۲g1.InterfaceC۰۵۶۱a
    public final void close() {
        this.f۸۵۳۵f.f۸۴۹۸a.set(true);
        this.f۸۵۳۴e.invoke();
    }
}
