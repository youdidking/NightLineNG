package p۰۵۴p;

import Y1.n;
import c2.d;
import c2.i;
import p۰۱۵e2.h;
import p۰۴۱l2.e;
import p۰۴۳m0.A;

/* JADX INFO: loaded from: classes.dex */
public final class W extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۷۷۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۸۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f۹۷۸۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f۹۷۸۲l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(i iVar, e eVar, d dVar) {
        super(dVar);
        this.f۹۷۸۱k = iVar;
        this.f۹۷۸۲l = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        W w3 = new W(this.f۹۷۸۱k, this.f۹۷۸۲l, dVar);
        w3.f۹۷۸۰j = obj;
        return w3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((W) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, m0.A] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, m0.A] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [l2.e] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006c -> B:12:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r8.f۹۷۷۹i
            c2.i r2 = r8.f۹۷۸۱k
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.f۹۷۸۰j
            m0.A r1 = (p۰۴۳m0.A) r1
            Y0.d.T(r9)
            goto L28
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f۹۷۸۰j
            m0.A r1 = (p۰۴۳m0.A) r1
            Y0.d.T(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
        L28:
            r9 = r1
            goto L3b
        L2a:
            r9 = move-exception
            goto L5e
        L2c:
            java.lang.Object r1 = r8.f۹۷۸۰j
            m0.A r1 = (p۰۴۳m0.A) r1
            Y0.d.T(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            goto L4f
        L34:
            Y0.d.T(r9)
            java.lang.Object r9 = r8.f۹۷۸۰j
            m0.A r9 = (p۰۴۳m0.A) r9
        L3b:
            boolean r1 = p۰۷۸w2.AbstractC۰۸۸۳z.o(r2)
            if (r1 == 0) goto L70
            l2.e r1 = r8.f۹۷۸۲l     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f۹۷۸۰j = r9     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f۹۷۷۹i = r5     // Catch: java.util.concurrent.CancellationException -> L5a
            java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5a
            if (r1 != r0) goto L4e
            return r0
        L4e:
            r1 = r9
        L4f:
            r8.f۹۷۸۰j = r1     // Catch: java.util.concurrent.CancellationException -> L2a
            r8.f۹۷۷۹i = r4     // Catch: java.util.concurrent.CancellationException -> L2a
            java.lang.Object r9 = X.k.l(r1, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            if (r9 != r0) goto L28
            return r0
        L5a:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L5e:
            boolean r6 = p۰۷۸w2.AbstractC۰۸۸۳z.o(r2)
            if (r6 == 0) goto L6f
            r8.f۹۷۸۰j = r1
            r8.f۹۷۷۹i = r3
            java.lang.Object r9 = X.k.l(r1, r8)
            if (r9 != r0) goto L28
            return r0
        L6f:
            throw r9
        L70:
            Y1.n r9 = Y1.n.f۶۷۷۲a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۵۴p.W.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
