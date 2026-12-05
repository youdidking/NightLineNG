package E1;

import com.youdidking.nightlineng.NightLineApp;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۸۶۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ NightLineApp f۱۸۶۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(NightLineApp nightLineApp, c2.d dVar) {
        super(2, dVar);
        this.f۱۸۶۸i = nightLineApp;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new t(this.f۱۸۶۸i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((t) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
        return p۰۱۱d2.a.f۸۰۵۰h;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:12:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            r16 = this;
            r0 = r16
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۱۸۶۷h
            r3 = 1
            if (r2 == 0) goto L17
            if (r2 != r3) goto Lf
            Y0.d.T(r17)
            goto L25
        Lf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L17:
            Y0.d.T(r17)
        L1a:
            r0.f۱۸۶۷h = r3
            r4 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r2 = p۰۷۸w2.AbstractC۰۸۸۳z.f(r4, r0)
            if (r2 != r1) goto L25
            return r1
        L25:
            l2.c r2 = I1.E.f۳۴۳۵a
            z2.V r2 = I1.E.f۳۴۴۱g
            java.lang.Object r2 = r2.getValue()
            I1.D r2 = (I1.D) r2
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = I1.E.f۳۴۴۶l
            long r8 = I1.E.f۳۴۴۷m
            java.lang.String r10 = "state"
            p۰۴۵m2.j.f(r2, r10)
            boolean r10 = r2 instanceof I1.C۰۳۲۳z
            if (r10 == 0) goto L47
            I1.o1 r2 = I1.EnumC۰۲۹۶o1.f۳۸۷۲j
            r10 = 12000(0x2ee0, double:5.929E-320)
            r12 = 8000(0x1f40, double:3.9525E-320)
            goto L51
        L47:
            boolean r2 = r2 instanceof I1.A
            if (r2 == 0) goto L57
            I1.o1 r2 = I1.EnumC۰۲۹۶o1.f۳۸۷۳k
            r10 = 20000(0x4e20, double:9.8813E-320)
            r12 = 10000(0x2710, double:4.9407E-320)
        L51:
            r14 = 0
            int r14 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r14 > 0) goto L5a
        L57:
            I1.o1 r2 = I1.EnumC۰۲۹۶o1.f۳۸۷۰h
            goto L6d
        L5a:
            long r14 = r4 - r6
            int r10 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r10 > 0) goto L61
            goto L57
        L61:
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 > 0) goto L68
            I1.o1 r2 = I1.EnumC۰۲۹۶o1.f۳۸۷۱i
            goto L6d
        L68:
            long r4 = r4 - r8
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r4 < 0) goto L57
        L6d:
            int r2 = r2.ordinal()
            if (r2 == 0) goto L1a
            if (r2 == r3) goto Lb9
            r4 = 0
            r5 = 2
            java.lang.String r6 = "VPN"
            if (r2 == r5) goto La9
            r5 = 3
            if (r2 != r5) goto La3
            I1.L r2 = I1.L.f۳۵۲۶a
            java.lang.String r5 = "Engine service stopped answering during start; connection timed out"
            r2.b(r6, r5)
            z.s r2 = I1.J1.f۳۵۱۲b
            r2.f۱۲۳۰۶j = r4
            I1.E.f۳۴۴۸n = r4
            I1.C r2 = new I1.C
            com.youdidking.nightlineng.NightLineApp r4 = r0.f۱۸۶۸i
            r5 = 2131493145(0x7f0c0119, float:1.8609762E38)
            java.lang.String r4 = r4.getString(r5)
            java.lang.String r5 = "getString(...)"
            p۰۴۵m2.j.e(r4, r5)
            r2.<init>(r4)
        L9e:
            I1.E.m(r2)
            goto L1a
        La3:
            B1.c r1 = new B1.c
            r1.<init>()
            throw r1
        La9:
            I1.L r2 = I1.L.f۳۵۲۶a
            java.lang.String r5 = "Engine service stopped answering; showing Disconnected"
            r2.b(r6, r5)
            z.s r2 = I1.J1.f۳۵۱۲b
            r2.f۱۲۳۰۶j = r4
            I1.E.f۳۴۴۸n = r4
            I1.B r2 = I1.B.f۳۴۰۵a
            goto L9e
        Lb9:
            boolean r2 = I1.J1.f۳۵۱۱a
            com.youdidking.nightlineng.NightLineApp r2 = r0.f۱۸۶۸i
            I1.J1.a(r2)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
