package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۵e2.h;
import p۰۴۱l2.e;
import p۰۴۳m0.A;
import p۰۴۳m0.r;

/* JADX INFO: loaded from: classes.dex */
public final class C0 extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f۹۶۵۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۹۶۵۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f۹۶۵۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r f۹۶۵۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(r rVar, d dVar) {
        super(dVar);
        this.f۹۶۵۳l = rVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C0 c3 = new C0(this.f۹۶۵۳l, dVar);
        c3.f۹۶۵۲k = obj;
        return c3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r7.f۹۶۵۱j
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f۹۶۵۰i
            java.lang.Object r1 = r7.f۹۶۵۲k
            m0.A r1 = (p۰۴۳m0.A) r1
            Y0.d.T(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            Y0.d.T(r8)
            java.lang.Object r8 = r7.f۹۶۵۲k
            m0.A r8 = (p۰۴۳m0.A) r8
            m0.r r1 = r7.f۹۶۵۳l
            long r3 = r1.f۹۲۵۲b
            t0.T0 r1 = r8.e()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L32:
            r7.f۹۶۵۲k = r1
            r7.f۹۶۵۰i = r3
            r7.f۹۶۵۱j = r2
            r8 = 3
            java.lang.Object r8 = p۰۵۴p.Z0.c(r1, r7, r8)
            if (r8 != r0) goto L40
            return r0
        L40:
            m0.r r8 = (p۰۴۳m0.r) r8
            long r5 = r8.f۹۲۵۲b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L32
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۵۴p.C0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
