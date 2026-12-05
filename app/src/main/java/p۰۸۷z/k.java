package p۰۸۷z;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۲۹۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X f۱۲۲۹۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ m f۱۲۲۹۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(X x3, m mVar, d dVar) {
        super(2, dVar);
        this.f۱۲۲۹۵i = x3;
        this.f۱۲۲۹۶j = mVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new k(this.f۱۲۲۹۵i, this.f۱۲۲۹۶j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((k) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0049
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r9.f۱۲۲۹۴h
            r2 = 0
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 3
            r6 = 2
            r7 = 1
            z.m r8 = r9.f۱۲۲۹۶j
            if (r1 == 0) goto L2a
            if (r1 == r7) goto L26
            if (r1 == r6) goto L22
            if (r1 != r5) goto L1a
            Y0.d.T(r10)     // Catch: java.lang.Throwable -> L18
            goto L3a
        L18:
            r10 = move-exception
            goto L58
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            Y0.d.T(r10)     // Catch: java.lang.Throwable -> L18
            goto L4a
        L26:
            Y0.d.T(r10)
            goto L3a
        L2a:
            Y0.d.T(r10)
            w2.X r10 = r9.f۱۲۲۹۵i
            if (r10 == 0) goto L3a
            r9.f۱۲۲۹۴h = r7
            java.lang.Object r10 = p۰۷۸w2.AbstractC۰۸۸۳z.d(r10, r9)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            H.h0 r10 = r8.f۱۲۳۰۰b     // Catch: java.lang.Throwable -> L18
            r1 = 1065353216(0x3f800000, float:1.0)
            r10.i(r1)     // Catch: java.lang.Throwable -> L18
            r9.f۱۲۲۹۴h = r6     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = p۰۷۸w2.AbstractC۰۸۸۳z.f(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L4a
            return r0
        L4a:
            H.h0 r10 = r8.f۱۲۳۰۰b     // Catch: java.lang.Throwable -> L18
            r10.i(r2)     // Catch: java.lang.Throwable -> L18
            r9.f۱۲۲۹۴h = r5     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = p۰۷۸w2.AbstractC۰۸۸۳z.f(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L3a
            return r0
        L58:
            H.h0 r0 = r8.f۱۲۳۰۰b
            r0.i(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۸۷z.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
