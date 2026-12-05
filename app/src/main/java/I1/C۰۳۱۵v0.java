package I1;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۱۵v0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۹۵۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۹۵۴i;

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۳۱۵v0 r3 = new C۰۳۱۵v0(2, dVar);
        r3.f۳۹۵۴i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۱۵v0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0031 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r7.f۳۹۵۳h
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r7.f۳۹۵۴i
            w2.y r1 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r1
            Y0.d.T(r8)
            goto L34
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            Y0.d.T(r8)
            java.lang.Object r8 = r7.f۳۹۵۴i
            w2.y r8 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r8
            r1 = r8
        L21:
            boolean r8 = p۰۷۸w2.AbstractC۰۸۸۳z.p(r1)
            if (r8 == 0) goto L57
            r7.f۳۹۵۴i = r1
            r7.f۳۹۵۳h = r2
            r3 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r8 = p۰۷۸w2.AbstractC۰۸۸۳z.f(r3, r7)
            if (r8 != r0) goto L34
            return r0
        L34:
            com.youdidking.nightlineng.engine.mihomo.ClashEngine r8 = com.youdidking.nightlineng.engine.mihomo.ClashEngine.INSTANCE
            Y1.g r8 = r8.trafficTotals()
            if (r8 == 0) goto L51
            l2.c r3 = I1.E.f۳۴۳۵a
            java.lang.Object r3 = r8.f۶۷۶۱h
            java.lang.Number r3 = (java.lang.Number) r3
            long r3 = r3.longValue()
            java.lang.Object r8 = r8.f۶۷۶۲i
            java.lang.Number r8 = (java.lang.Number) r8
            long r5 = r8.longValue()
            I1.E.n(r3, r5)
        L51:
            l2.c r8 = I1.E.f۳۴۳۵a
            I1.E.f()
            goto L21
        L57:
            Y1.n r8 = Y1.n.f۶۷۷۲a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.C۰۳۱۵v0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
