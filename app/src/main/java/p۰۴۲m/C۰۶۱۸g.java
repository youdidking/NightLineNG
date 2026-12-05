package p۰۴۲m;

import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import Y1.n;
import c2.d;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۶y2.a;
import p۰۸۶y2.f;

/* JADX INFO: renamed from: m.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۱۸g extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f۹۱۰۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۱۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۱۰۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f۹۱۰۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۹۱۰۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y0 f۹۱۱۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Y0 f۹۱۱۱n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۱۸g(f fVar, C۰۶۱۵d r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, d dVar) {
        super(2, dVar);
        this.f۹۱۰۸k = fVar;
        this.f۹۱۰۹l = r3;
        this.f۹۱۱۰m = r4;
        this.f۹۱۱۱n = r5;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۱۸g r6 = new C۰۶۱۸g(this.f۹۱۰۸k, this.f۹۱۰۹l, (InterfaceC۰۱۸۲d0) this.f۹۱۱۰m, (InterfaceC۰۱۸۲d0) this.f۹۱۱۱n, dVar);
        r6.f۹۱۰۷j = obj;
        return r6;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۱۸g) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r14.f۹۱۰۶i
            y2.f r2 = r14.f۹۱۰۸k
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            y2.a r1 = r14.f۹۱۰۵h
            java.lang.Object r4 = r14.f۹۱۰۷j
            w2.y r4 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r4
            Y0.d.T(r15)
            goto L36
        L15:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1d:
            Y0.d.T(r15)
            java.lang.Object r15 = r14.f۹۱۰۷j
            w2.y r15 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r15
            y2.a r1 = r2.iterator()
            r4 = r15
        L29:
            r14.f۹۱۰۷j = r4
            r14.f۹۱۰۵h = r1
            r14.f۹۱۰۶i = r3
            java.lang.Object r15 = r1.a(r14)
            if (r15 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L6b
            java.lang.Object r15 = r1.c()
            java.lang.Object r5 = r2.d()
            boolean r6 = r5 instanceof p۰۸۶y2.h
            r7 = 0
            if (r6 != 0) goto L4c
            goto L4d
        L4c:
            r5 = r7
        L4d:
            if (r5 != 0) goto L51
            r9 = r15
            goto L52
        L51:
            r9 = r5
        L52:
            m.f r15 = new m.f
            H.Y0 r5 = r14.f۹۱۱۰m
            r11 = r5
            H.d0 r11 = (H.InterfaceC۰۱۸۲d0) r11
            H.Y0 r5 = r14.f۹۱۱۱n
            r12 = r5
            H.d0 r12 = (H.InterfaceC۰۱۸۲d0) r12
            m.d r10 = r14.f۹۱۰۹l
            r13 = 0
            r8 = r15
            r8.<init>(r9, r10, r11, r12, r13)
            r5 = 3
            r6 = 0
            p۰۷۸w2.AbstractC۰۸۸۳z.r(r4, r7, r6, r15, r5)
            goto L29
        L6b:
            Y1.n r15 = Y1.n.f۶۷۷۲a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۴۲m.C۰۶۱۸g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
