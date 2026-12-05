package p۰۷۹x;

import Y1.n;
import c2.d;
import p۰۱۵e2.h;
import p۰۴۱l2.e;
import p۰۴۳m0.A;
import p۰۴۳m0.r;

/* JADX INFO: loaded from: classes.dex */
public final class U extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r f۱۱۸۵۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۱۸۵۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۸۵۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ X f۱۱۸۵۵l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(X x3, d dVar) {
        super(dVar);
        this.f۱۱۸۵۵l = x3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        U u3 = new U(this.f۱۱۸۵۵l, dVar);
        u3.f۱۱۸۵۴k = obj;
        return u3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0050 -> B:17:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0073
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r12.f۱۱۸۵۳j
            r2 = 1
            r3 = 2
            x.X r4 = r12.f۱۱۸۵۵l
            if (r1 == 0) goto L28
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            m0.r r1 = r12.f۱۱۸۵۲i
            java.lang.Object r2 = r12.f۱۱۸۵۴k
            m0.A r2 = (p۰۴۳m0.A) r2
            Y0.d.T(r13)
            goto L53
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            java.lang.Object r1 = r12.f۱۱۸۵۴k
            m0.A r1 = (p۰۴۳m0.A) r1
            Y0.d.T(r13)
            goto L3b
        L28:
            Y0.d.T(r13)
            java.lang.Object r13 = r12.f۱۱۸۵۴k
            r1 = r13
            m0.A r1 = (p۰۴۳m0.A) r1
            r12.f۱۱۸۵۴k = r1
            r12.f۱۱۸۵۳j = r2
            java.lang.Object r13 = p۰۵۴p.Z0.c(r1, r12, r3)
            if (r13 != r0) goto L3b
            return r0
        L3b:
            m0.r r13 = (p۰۴۳m0.r) r13
            long r5 = r13.f۹۲۵۳c
            r4.e()
            r2 = r1
            r1 = r13
        L44:
            r12.f۱۱۸۵۴k = r2
            r12.f۱۱۸۵۲i = r1
            r12.f۱۱۸۵۳j = r3
            m0.i r13 = p۰۴۳m0.i.f۹۲۳۹i
            java.lang.Object r13 = r2.c(r13, r12)
            if (r13 != r0) goto L53
            return r0
        L53:
            m0.h r13 = (p۰۴۳m0.h) r13
            java.util.List r13 = r13.f۹۲۳۵a
            int r5 = r13.size()
            r6 = 0
        L5c:
            if (r6 >= r5) goto L76
            java.lang.Object r7 = r13.get(r6)
            m0.r r7 = (p۰۴۳m0.r) r7
            long r8 = r7.f۹۲۵۱a
            long r10 = r1.f۹۲۵۱a
            boolean r8 = p۰۴۳m0.q.a(r8, r10)
            if (r8 == 0) goto L73
            boolean r7 = r7.f۹۲۵۴d
            if (r7 == 0) goto L73
            goto L44
        L73:
            int r6 = r6 + 1
            goto L5c
        L76:
            r4.b()
            Y1.n r13 = Y1.n.f۶۷۷۲a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۷۹x.U.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
