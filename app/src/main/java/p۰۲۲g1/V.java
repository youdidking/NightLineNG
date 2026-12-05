package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class V extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f۸۳۶۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۳۶۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H2.e f۸۳۷۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(H2.e eVar, d dVar) {
        super(2, dVar);
        this.f۸۳۷۰j = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new V(this.f۸۳۷۰j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((V) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0059 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r6.f۸۳۶۹i
            r2 = 2
            r3 = 1
            H2.e r4 = r6.f۸۳۷۰j
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            Y0.d.T(r7)
            goto L5c
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            l2.e r1 = r6.f۸۳۶۸h
            Y0.d.T(r7)
            goto L50
        L20:
            Y0.d.T(r7)
            java.lang.Object r7 = r4.f۳۳۳۷l
            B.X r7 = (B.X) r7
            java.lang.Object r7 = r7.f۲۳۱h
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.get()
            if (r7 <= 0) goto L6d
        L31:
            java.lang.Object r7 = r4.f۳۳۳۵j
            w2.y r7 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r7
            c2.i r7 = r7.l()
            p۰۷۸w2.AbstractC۰۸۸۳z.g(r7)
            java.lang.Object r7 = r4.f۳۳۳۴i
            r1 = r7
            l2.e r1 = (p۰۴۱l2.e) r1
            r6.f۸۳۶۸h = r1
            r6.f۸۳۶۹i = r3
            java.lang.Object r7 = r4.f۳۳۳۶k
            y2.b r7 = (p۰۸۶y2.b) r7
            java.lang.Object r7 = r7.o(r6)
            if (r7 != r0) goto L50
            return r0
        L50:
            r5 = 0
            r6.f۸۳۶۸h = r5
            r6.f۸۳۶۹i = r2
            java.lang.Object r7 = r1.invoke(r7, r6)
            if (r7 != r0) goto L5c
            return r0
        L5c:
            java.lang.Object r7 = r4.f۳۳۳۷l
            B.X r7 = (B.X) r7
            java.lang.Object r7 = r7.f۲۳۱h
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.decrementAndGet()
            if (r7 != 0) goto L31
            Y1.n r7 = Y1.n.f۶۷۷۲a
            return r7
        L6d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۲۲g1.V.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
