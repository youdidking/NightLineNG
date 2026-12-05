package I1;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class E1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۴۵۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۴۵۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ F1 f۳۴۵۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E1(F1 f3, c2.d dVar) {
        super(2, dVar);
        this.f۳۴۵۵j = f3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        E1 e3 = new E1(this.f۳۴۵۵j, dVar);
        e3.f۳۴۵۴i = obj;
        return e3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0032 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۳۴۵۳h
            r3 = 1
            if (r2 == 0) goto L1b
            if (r2 != r3) goto L13
            java.lang.Object r2 = r0.f۳۴۵۴i
            w2.y r2 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r2
            Y0.d.T(r22)
            goto L35
        L13:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1b:
            Y0.d.T(r22)
            java.lang.Object r2 = r0.f۳۴۵۴i
            w2.y r2 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r2
        L22:
            boolean r4 = p۰۷۸w2.AbstractC۰۸۸۳z.p(r2)
            if (r4 == 0) goto Lc3
            r0.f۳۴۵۴i = r2
            r0.f۳۴۵۳h = r3
            r4 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r4 = p۰۷۸w2.AbstractC۰۸۸۳z.f(r4, r0)
            if (r4 != r1) goto L35
            return r1
        L35:
            I1.F1 r4 = r0.f۳۴۵۵j
            boolean r5 = r4.f۳۴۶۸e
            if (r5 != 0) goto L3e
        L3b:
            r15 = r1
            goto Lbd
        L3e:
            z2.V r5 = I1.E.f۳۴۴۱g
            java.lang.Object r5 = r5.getValue()
            I1.D r5 = (I1.D) r5
            boolean r6 = r5 instanceof I1.C۰۳۲۳z
            if (r6 != 0) goto L4b
            goto L3b
        L4b:
            z2.V r6 = I1.E.f۳۴۴۲h
            java.lang.Object r6 = r6.getValue()
            Y1.g r6 = (Y1.g) r6
            java.lang.Object r7 = r6.f۶۷۶۱h
            java.lang.Number r7 = (java.lang.Number) r7
            long r7 = r7.longValue()
            java.lang.Object r6 = r6.f۶۷۶۲i
            java.lang.Number r6 = (java.lang.Number) r6
            long r9 = r6.longValue()
            long r11 = java.lang.System.currentTimeMillis()
            long r13 = r4.f۳۴۷۴k
            long r13 = r11 - r13
            r15 = 0
            int r6 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r6 > 0) goto L72
            goto L3b
        L72:
            r15 = r1
            long r0 = r4.f۳۴۷۲i
            int r6 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r16 = 4652007308841189376(0x408f400000000000, double:1000.0)
            r18 = 0
            if (r6 < 0) goto L89
            long r0 = r7 - r0
            double r0 = (double) r0
            double r0 = r0 * r16
            r6 = r4
            double r3 = (double) r13
            double r0 = r0 / r3
            goto L8c
        L89:
            r6 = r4
            r0 = r18
        L8c:
            long r3 = r6.f۳۴۷۳j
            int r20 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r20 < 0) goto L9b
            long r3 = r9 - r3
            double r3 = (double) r3
            double r3 = r3 * r16
            double r13 = (double) r13
            double r3 = r3 / r13
            r13 = r3
            goto L9d
        L9b:
            r13 = r18
        L9d:
            r6.f۳۴۷۲i = r7
            r6.f۳۴۷۳j = r9
            r6.f۳۴۷۴k = r11
            int r3 = (r0 > r18 ? 1 : (r0 == r18 ? 0 : -1))
            if (r3 != 0) goto Lad
            int r3 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r3 != 0) goto Lad
            r3 = 1
            goto Lae
        Lad:
            r3 = 0
        Lae:
            if (r3 == 0) goto Lb5
            boolean r4 = r6.f۳۴۷۵l
            if (r4 == 0) goto Lb5
            goto Lbd
        Lb5:
            r6.f۳۴۷۵l = r3
            r4 = r6
            r6 = r0
            r8 = r13
            r4.e(r5, r6, r8)
        Lbd:
            r0 = r21
            r1 = r15
            r3 = 1
            goto L22
        Lc3:
            Y1.n r0 = Y1.n.f۶۷۷۲a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.E1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
