package p۰۳۱j;

import N.c;
import Y1.n;
import c2.d;
import p۰۱۵e2.h;
import p۰۴۱l2.e;
import p۰۶۷t2.g;

/* JADX INFO: loaded from: classes.dex */
public final class z extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f۸۶۵۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public B f۸۶۵۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f۸۶۵۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۸۶۵۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۸۶۵۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۸۶۵۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۸۶۶۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f۸۶۶۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۸۶۶۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f۸۶۶۳r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B f۸۶۶۴s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c f۸۶۶۵t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(B b3, c cVar, d dVar) {
        super(dVar);
        this.f۸۶۶۴s = b3;
        this.f۸۶۶۵t = cVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        z zVar = new z(this.f۸۶۶۴s, this.f۸۶۶۵t, dVar);
        zVar.f۸۶۶۳r = obj;
        return zVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((g) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:22:0x009e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:19:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = 1
            d2.a r2 = p۰۱۱d2.a.f۸۰۵۰h
            int r3 = r0.f۸۶۶۲q
            r4 = 0
            r5 = 8
            if (r3 == 0) goto L2f
            if (r3 != r1) goto L27
            int r3 = r0.f۸۶۶۰o
            int r6 = r0.f۸۶۵۹n
            long r7 = r0.f۸۶۶۱p
            int r9 = r0.f۸۶۵۸m
            int r10 = r0.f۸۶۵۷l
            long[] r11 = r0.f۸۶۵۶k
            j.B r12 = r0.f۸۶۵۵j
            N.c r13 = r0.f۸۶۵۴i
            java.lang.Object r14 = r0.f۸۶۶۳r
            t2.g r14 = (p۰۶۷t2.g) r14
            Y0.d.T(r22)
            goto L93
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            Y0.d.T(r22)
            java.lang.Object r3 = r0.f۸۶۶۳r
            t2.g r3 = (p۰۶۷t2.g) r3
            j.B r6 = r0.f۸۶۶۴s
            long[] r7 = r6.f۸۵۴۵a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La2
            N.c r9 = r0.f۸۶۶۵t
            r10 = r4
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9e
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r3
            r3 = r4
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r3 >= r6) goto L96
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L93
            int r4 = r9 << 3
            int r4 = r4 + r3
            r13.f۴۵۸۸i = r4
            java.lang.Object[] r5 = r12.f۸۵۴۶b
            r4 = r5[r4]
            r0.f۸۶۶۳r = r14
            r0.f۸۶۵۴i = r13
            r0.f۸۶۵۵j = r12
            r0.f۸۶۵۶k = r11
            r0.f۸۶۵۷l = r10
            r0.f۸۶۵۸m = r9
            r0.f۸۶۶۱p = r7
            r0.f۸۶۵۹n = r6
            r0.f۸۶۶۰o = r3
            r0.f۸۶۶۲q = r1
            r14.c(r0, r4)
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            return r2
        L93:
            long r7 = r7 >> r5
            int r3 = r3 + r1
            goto L65
        L96:
            if (r6 != r5) goto La2
            r8 = r10
            r7 = r11
            r6 = r12
            r3 = r14
            r10 = r9
            r9 = r13
        L9e:
            if (r10 == r8) goto La2
            int r10 = r10 + r1
            goto L42
        La2:
            Y1.n r1 = Y1.n.f۶۷۷۲a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۳۱j.z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
