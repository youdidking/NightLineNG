package I1;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۱۲u0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۹۴۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۹۴۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۳۹۴۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۳۲۴z0 f۳۹۴۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۱۲u0(int i3, AbstractC۰۳۲۴z0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۳۹۴۷j = i3;
        this.f۳۹۴۸k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۳۱۲u0 r3 = new C۰۳۱۲u0(this.f۳۹۴۷j, this.f۳۹۴۸k, dVar);
        r3.f۳۹۴۶i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۱۲u0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:17:0x0040, B:18:0x0043, B:20:0x004c, B:22:0x0052, B:23:0x0054, B:25:0x005e, B:26:0x0066), top: B:38:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x005e A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:17:0x0040, B:18:0x0043, B:20:0x004c, B:22:0x0052, B:23:0x0054, B:25:0x005e, B:26:0x0066), top: B:38:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0054 A[ADDED_TO_REGION, EDGE_INSN: B:40:0x0054->B:23:0x0054 BREAK  A[LOOP:0: B:18:0x0043->B:22:0x0052], REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0036 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r7.f۳۹۴۵h
            if (r2 == 0) goto L19
            if (r2 != r0) goto L11
            java.lang.Object r2 = r7.f۳۹۴۶i
            w2.y r2 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r2
            Y0.d.T(r8)
            goto L39
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            Y0.d.T(r8)
            java.lang.Object r8 = r7.f۳۹۴۶i
            w2.y r8 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r8
            r2 = r8
        L21:
            boolean r8 = p۰۷۸w2.AbstractC۰۸۸۳z.p(r2)
            if (r8 == 0) goto L9e
            int r8 = r7.f۳۹۴۷j
            long r3 = (long) r8
            r5 = 60000(0xea60, double:2.9644E-319)
            long r3 = r3 * r5
            r7.f۳۹۴۶i = r2
            r7.f۳۹۴۵h = r0
            java.lang.Object r8 = p۰۷۸w2.AbstractC۰۸۸۳z.f(r3, r7)
            if (r8 != r1) goto L39
            return r1
        L39:
            I1.z0 r8 = r7.f۳۹۴۸k
            K1.k r8 = r8.f۳۹۸۹n
            if (r8 == 0) goto L9e
            r8 = 0
            java.util.concurrent.ConcurrentHashMap r3 = K1.k.f۴۳۰۶p     // Catch: java.lang.Throwable -> L6c
            r3 = r8
        L43:
            java.util.concurrent.ConcurrentLinkedQueue r4 = K1.k.f۴۳۰۷q     // Catch: java.lang.Throwable -> L6c
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L6c
            r6 = 4
            if (r5 <= r6) goto L54
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L6c
            if (r4 == 0) goto L54
            int r3 = r3 + r0
            goto L43
        L54:
            java.util.concurrent.ConcurrentHashMap r4 = K1.k.f۴۳۰۶p     // Catch: java.lang.Throwable -> L6c
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L6c
            r6 = 64
            if (r5 <= r6) goto L66
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L6c
            int r3 = r3 + r5
            r4.clear()     // Catch: java.lang.Throwable -> L6c
        L66:
            java.lang.Integer r4 = new java.lang.Integer     // Catch: java.lang.Throwable -> L6c
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L6c
            goto L71
        L6c:
            r3 = move-exception
            Y1.i r4 = Y0.d.s(r3)
        L71:
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r8)
            boolean r8 = r4 instanceof Y1.i
            if (r8 == 0) goto L7b
            r4 = r3
        L7b:
            java.lang.Number r4 = (java.lang.Number) r4
            int r8 = r4.intValue()
            if (r8 <= 0) goto L21
            I1.L r3 = I1.L.f۳۵۲۶a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Memory guard: trimmed bridge caches (freed "
            r4.<init>(r5)
            r4.append(r8)
            java.lang.String r8 = ")"
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            java.lang.String r4 = "ALAN"
            r3.b(r4, r8)
            goto L21
        L9e:
            Y1.n r8 = Y1.n.f۶۷۷۲a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.C۰۳۱۲u0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
