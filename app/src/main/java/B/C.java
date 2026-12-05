package B;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p۰۱۵e2.h implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۶۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۱۶۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۱۶۹k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(p۰۴۱l2.c cVar, c2.d dVar) {
        super(dVar);
        this.f۱۶۹k = cVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C c3 = new C(this.f۱۶۹k, dVar);
        c3.f۱۶۸j = obj;
        return c3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((C) create((p۰۴۳m0.A) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
        return p۰۱۱d2.a.f۸۰۵۰h;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r4.f۱۶۷i
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f۱۶۸j
            m0.A r1 = (p۰۴۳m0.A) r1
            Y0.d.T(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            Y0.d.T(r5)
            java.lang.Object r5 = r4.f۱۶۸j
            m0.A r5 = (p۰۴۳m0.A) r5
            r1 = r5
        L21:
            m0.i r5 = p۰۴۳m0.i.f۹۲۳۸h
            r4.f۱۶۸j = r1
            r4.f۱۶۷i = r2
            java.lang.Object r5 = r1.c(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            m0.h r5 = (p۰۴۳m0.h) r5
            boolean r5 = p۰۵۳o2.a.d0(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            l2.c r3 = r4.f۱۶۹k
            r3.i(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
