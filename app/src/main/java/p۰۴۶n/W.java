package p۰۴۶n;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class W extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۳۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X f۹۳۶۶i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(X x3, d dVar) {
        super(2, dVar);
        this.f۹۳۶۶i = x3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new W(this.f۹۳۶۶i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((W) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0048 -> B:21:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0032
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r7.f۹۳۶۵h
            r2 = 2
            r3 = 1
            n.X r4 = r7.f۹۳۶۶i
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            Y0.d.T(r8)
            goto L4b
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            Y0.d.T(r8)
            goto L2e
        L1e:
            Y0.d.T(r8)
        L21:
            y2.b r8 = r4.f۹۳۷۷L
            if (r8 == 0) goto L2e
            r7.f۹۳۶۵h = r3
            java.lang.Object r8 = r8.o(r7)
            if (r8 != r0) goto L2e
            return r0
        L2e:
            n.h0 r8 = r4.f۹۳۷۲G
            if (r8 == 0) goto L21
            n.q r8 = p۰۴۶n.C۰۶۵۶q.f۹۴۷۹k
            r7.f۹۳۶۵h = r2
            c2.i r1 = r7.getContext()
            H.Y r1 = H.C۰۱۸۱d.I(r1)
            H.Z r5 = new H.Z
            r6 = 0
            r5.<init>(r6, r8)
            java.lang.Object r8 = r1.i(r5, r7)
            if (r8 != r0) goto L4b
            return r0
        L4b:
            n.h0 r8 = r4.f۹۳۷۲G
            if (r8 == 0) goto L21
            n.j0 r8 = (p۰۴۶n.j0) r8
            r8.d()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۴۶n.W.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
