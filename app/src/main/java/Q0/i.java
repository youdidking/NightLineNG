package Q0;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۶۲۰۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۶۲۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f۶۲۰۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(w wVar, c2.d dVar) {
        super(2, dVar);
        this.f۶۲۰۷j = wVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        i iVar = new i(this.f۶۲۰۷j, dVar);
        iVar.f۶۲۰۶i = obj;
        return iVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0046 -> B:14:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x005b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r8.f۶۲۰۵h
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f۶۲۰۶i
            w2.y r1 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r1
            Y0.d.T(r9)
            goto L49
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            Y0.d.T(r9)
            java.lang.Object r9 = r8.f۶۲۰۶i
            w2.y r9 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r9
            r1 = r9
        L21:
            boolean r9 = p۰۷۸w2.AbstractC۰۸۸۳z.p(r1)
            if (r9 == 0) goto L63
            Q0.c r9 = Q0.c.f۶۱۸۱k
            r8.f۶۲۰۶i = r1
            r8.f۶۲۰۵h = r2
            c2.i r3 = r8.getContext()
            t0.u0 r4 = p۰۶۵t0.C۰۸۴۸u0.f۱۱۴۲۸h
            c2.g r3 = r3.O(r4)
            p۰۴۲m.AbstractC۰۶۲۱j.b(r3)
            c2.i r3 = r8.getContext()
            H.Y r3 = H.C۰۱۸۱d.I(r3)
            java.lang.Object r9 = r3.i(r9, r8)
            if (r9 != r0) goto L49
            return r0
        L49:
            Q0.w r9 = r8.f۶۲۰۷j
            int[] r3 = r9.f۶۲۴۶H
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f۶۲۵۰s
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L5f
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L5f:
            r9.l()
            goto L21
        L63:
            Y1.n r9 = Y1.n.f۶۷۷۲a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Q0.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
