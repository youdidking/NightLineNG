package J;

import Y1.n;
import p۰۱۵e2.h;
import p۰۶۷t2.g;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f۴۰۱۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f۴۰۱۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۴۰۱۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۴۰۱۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۴۰۲۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۴۰۲۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f۴۰۲۲o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f۴۰۲۳p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f۴۰۲۴q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ f f۴۰۲۵r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, c2.d dVar) {
        super(dVar);
        this.f۴۰۲۵r = fVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        e eVar = new e(this.f۴۰۲۵r, dVar);
        eVar.f۴۰۲۴q = obj;
        return eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((g) obj, (c2.d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0095  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:19:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = 1
            d2.a r2 = p۰۱۱d2.a.f۸۰۵۰h
            int r3 = r0.f۴۰۲۳p
            r4 = 0
            r5 = 8
            if (r3 == 0) goto L2c
            if (r3 != r1) goto L24
            int r3 = r0.f۴۰۲۱n
            int r6 = r0.f۴۰۲۰m
            long r7 = r0.f۴۰۲۲o
            int r9 = r0.f۴۰۱۹l
            int r10 = r0.f۴۰۱۸k
            long[] r11 = r0.f۴۰۱۷j
            java.lang.Object[] r12 = r0.f۴۰۱۶i
            java.lang.Object r13 = r0.f۴۰۲۴q
            t2.g r13 = (p۰۶۷t2.g) r13
            Y0.d.T(r21)
            goto L8a
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2c:
            Y0.d.T(r21)
            java.lang.Object r3 = r0.f۴۰۲۴q
            t2.g r3 = (p۰۶۷t2.g) r3
            J.f r6 = r0.f۴۰۲۵r
            j.B r6 = r6.f۴۰۲۶h
            java.lang.Object[] r7 = r6.f۸۵۴۶b
            long[] r6 = r6.f۸۵۴۵a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L97
            r9 = r4
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L93
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r3
            r3 = r4
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L62:
            if (r3 >= r6) goto L8d
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L8a
            int r4 = r9 << 3
            int r4 = r4 + r3
            r4 = r12[r4]
            r0.f۴۰۲۴q = r13
            r0.f۴۰۱۶i = r12
            r0.f۴۰۱۷j = r11
            r0.f۴۰۱۸k = r10
            r0.f۴۰۱۹l = r9
            r0.f۴۰۲۲o = r7
            r0.f۴۰۲۰m = r6
            r0.f۴۰۲۱n = r3
            r0.f۴۰۲۳p = r1
            r13.c(r0, r4)
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            return r2
        L8a:
            long r7 = r7 >> r5
            int r3 = r3 + r1
            goto L62
        L8d:
            if (r6 != r5) goto L97
            r8 = r10
            r6 = r11
            r7 = r12
            r3 = r13
        L93:
            if (r9 == r8) goto L97
            int r9 = r9 + r1
            goto L41
        L97:
            Y1.n r1 = Y1.n.f۶۷۷۲a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: J.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
