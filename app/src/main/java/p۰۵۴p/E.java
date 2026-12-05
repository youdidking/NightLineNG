package p۰۵۴p;

import c2.d;
import java.util.List;
import p۰۱۱d2.a;
import p۰۴۱l2.e;
import p۰۴۳m0.A;
import p۰۴۳m0.h;
import p۰۴۳m0.j;
import p۰۴۳m0.q;
import p۰۴۳m0.r;
import p۰۴۵m2.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f۹۶۶۱a = ((float) 0.125d) / 18;

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[LOOP:0: B:22:0x0064->B:26:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x007c A[EDGE_INSN: B:52:0x007c->B:28:0x007c BREAK  A[LOOP:0: B:22:0x0064->B:26:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0057 -> B:21:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(long r12, c2.d r14, p۰۴۳m0.A r15) {
        /*
            boolean r0 = r14 instanceof p۰۵۴p.C۰۷۰۸w
            if (r0 == 0) goto L13
            r0 = r14
            p.w r0 = (p۰۵۴p.C۰۷۰۸w) r0
            int r1 = r0.f۹۹۶۳k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f۹۹۶۳k = r1
            goto L18
        L13:
            p.w r0 = new p.w
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f۹۹۶۲j
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۹۹۶۳k
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            m2.t r12 = r0.f۹۹۶۱i
            m0.A r13 = r0.f۹۹۶۰h
            Y0.d.T(r14)
            r15 = r13
            goto L5a
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            Y0.d.T(r14)
            m0.C r14 = r15.f۹۲۰۲l
            m0.h r14 = r14.f۹۲۱۳z
            boolean r14 = d(r14, r12)
            if (r14 == 0) goto L43
            return r4
        L43:
            m2.t r14 = new m2.t
            r14.<init>()
            r14.f۹۳۱۱h = r12
            r12 = r14
        L4b:
            r0.f۹۹۶۰h = r15
            r0.f۹۹۶۱i = r12
            r0.f۹۹۶۳k = r3
            m0.i r13 = p۰۴۳m0.i.f۹۲۳۹i
            java.lang.Object r14 = r15.c(r13, r0)
            if (r14 != r1) goto L5a
            return r1
        L5a:
            m0.h r14 = (p۰۴۳m0.h) r14
            java.util.List r13 = r14.f۹۲۳۵a
            int r2 = r13.size()
            r5 = 0
            r6 = r5
        L64:
            if (r6 >= r2) goto L7b
            java.lang.Object r7 = r13.get(r6)
            r8 = r7
            m0.r r8 = (p۰۴۳m0.r) r8
            long r8 = r8.f۹۲۵۱a
            long r10 = r12.f۹۳۱۱h
            boolean r8 = p۰۴۳m0.q.a(r8, r10)
            if (r8 == 0) goto L78
            goto L7c
        L78:
            int r6 = r6 + 1
            goto L64
        L7b:
            r7 = r4
        L7c:
            m0.r r7 = (p۰۴۳m0.r) r7
            if (r7 != 0) goto L82
            r7 = r4
            goto Lb7
        L82:
            boolean r13 = p۰۴۳m0.p.c(r7)
            if (r13 == 0) goto Laa
            java.util.List r13 = r14.f۹۲۳۵a
            int r14 = r13.size()
        L8e:
            if (r5 >= r14) goto L9f
            java.lang.Object r2 = r13.get(r5)
            r6 = r2
            m0.r r6 = (p۰۴۳m0.r) r6
            boolean r6 = r6.f۹۲۵۴d
            if (r6 == 0) goto L9c
            goto La0
        L9c:
            int r5 = r5 + 1
            goto L8e
        L9f:
            r2 = r4
        La0:
            m0.r r2 = (p۰۴۳m0.r) r2
            if (r2 != 0) goto La5
            goto Lb7
        La5:
            long r13 = r2.f۹۲۵۱a
            r12.f۹۳۱۱h = r13
            goto L4b
        Laa:
            long r13 = p۰۴۳m0.p.h(r7, r3)
            r5 = 0
            boolean r13 = Z.c.b(r13, r5)
            r13 = r13 ^ r3
            if (r13 == 0) goto L4b
        Lb7:
            if (r7 == 0) goto Lc0
            boolean r12 = r7.b()
            if (r12 != 0) goto Lc0
            r4 = r7
        Lc0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۵۴p.E.a(long, c2.d, m0.A):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final Object b(long j3, d dVar, A a3) {
        C۰۷۱۰x r3;
        Object obj;
        r rVar;
        if (dVar instanceof C۰۷۱۰x) {
            r3 = (C۰۷۱۰x) dVar;
            int i3 = r3.f۹۹۷۵k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۹۹۷۵k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۷۱۰x(dVar);
            }
        } else {
            r3 = new C۰۷۱۰x(dVar);
        }
        Object obj2 = r3.f۹۹۷۴j;
        Object obj3 = a.f۸۰۵۰h;
        int i4 = r3.f۹۹۷۵k;
        try {
            if (i4 == 0) {
                Y0.d.T(obj2);
                if (d(a3.f۹۲۰۲l.f۹۲۱۳z, j3)) {
                    return null;
                }
                List list = a3.f۹۲۰۲l.f۹۲۱۳z.f۹۲۳۵a;
                int size = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i5);
                    if (q.a(((r) obj).f۹۲۵۱a, j3)) {
                        break;
                    }
                    i5++;
                }
                rVar = (r) obj;
                if (rVar == null) {
                    return null;
                }
                u uVar = new u();
                u uVar2 = new u();
                uVar2.f۹۳۱۲h = rVar;
                long jF = a3.e().f();
                e eVar = new C۰۷۱۲y(uVar2, uVar, null);
                r3.f۹۹۷۲h = rVar;
                r3.f۹۹۷۳i = uVar;
                r3.f۹۹۷۵k = 1;
                Object objG = a3.g(jF, eVar, r3);
                j3 = objG;
                if (objG == obj3) {
                    return obj3;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u uVar3 = r3.f۹۹۷۳i;
                rVar = r3.f۹۹۷۲h;
                Y0.d.T(obj2);
                j3 = uVar3;
            }
            return null;
        } catch (j unused) {
            r rVar2 = (r) j3.f۹۳۱۲h;
            return rVar2 == null ? rVar : rVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(p۰۴۳m0.A r4, long r5, p۰۴۱l2.c r7, c2.d r8) {
        /*
            boolean r0 = r8 instanceof p۰۵۴p.D
            if (r0 == 0) goto L13
            r0 = r8
            p.D r0 = (p۰۵۴p.D) r0
            int r1 = r0.f۹۶۵۷k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f۹۶۵۷k = r1
            goto L18
        L13:
            p.D r0 = new p.D
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f۹۶۵۶j
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۹۶۵۷k
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            l2.c r4 = r0.f۹۶۵۵i
            m0.A r5 = r0.f۹۶۵۴h
            Y0.d.T(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            Y0.d.T(r8)
        L38:
            r0.f۹۶۵۴h = r4
            r0.f۹۶۵۵i = r7
            r0.f۹۶۵۷k = r3
            java.lang.Object r8 = a(r5, r0, r4)
            if (r8 != r1) goto L45
            return r1
        L45:
            m0.r r8 = (p۰۴۳m0.r) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = p۰۴۳m0.p.c(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.i(r8)
            long r5 = r8.f۹۲۵۱a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۵۴p.E.c(m0.A, long, l2.c, c2.d):java.lang.Object");
    }

    public static final boolean d(h hVar, long j3) {
        Object obj;
        List list = hVar.f۹۲۳۵a;
        int size = list.size();
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (q.a(((r) obj).f۹۲۵۱a, j3)) {
                break;
            }
            i3++;
        }
        r rVar = (r) obj;
        if (rVar != null && rVar.f۹۲۵۴d) {
            z3 = true;
        }
        return true ^ z3;
    }
}
