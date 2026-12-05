package p۰۵۹r0;

import A.h;
import p۰۶۲s0.C۰۷۶۹d;
import p۰۶۲s0.E;
import p۰۶۲s0.h0;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f۱۰۲۸۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J.d f۱۰۲۸۷b = new J.d(new C۰۷۶۹d[16]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J.d f۱۰۲۸۸c = new J.d(new h[16]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J.d f۱۰۲۸۹d = new J.d(new E[16]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J.d f۱۰۲۹۰e = new J.d(new h[16]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۰۲۹۱f;

    public d(h0 h0Var) {
        this.f۱۰۲۸۶a = h0Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:0: B:8:0x001b->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x009e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [T.p] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [T.p] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002f -> B:6:0x0014). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0032 -> B:6:0x0014). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void b(T.p r10, p۰۵۹r0.h r11, java.util.HashSet r12) {
        /*
            T.p r10 = r10.f۶۴۷۰h
            boolean r0 = r10.f۶۴۸۲t
            r1 = 0
            if (r0 == 0) goto La7
            J.d r0 = new J.d
            r2 = 16
            T.p[] r3 = new T.p[r2]
            r0.<init>(r3)
            T.p r3 = r10.f۶۴۷۵m
            if (r3 != 0) goto L18
        L14:
            p۰۶۲s0.AbstractC۰۷۷۲g.b(r0, r10)
            goto L1b
        L18:
            r0.b(r3)
        L1b:
            boolean r10 = r0.m()
            if (r10 == 0) goto La6
            int r10 = r0.f۴۰۱۵j
            r3 = 1
            int r10 = r10 - r3
            java.lang.Object r10 = r0.o(r10)
            T.p r10 = (T.p) r10
            int r4 = r10.f۶۴۷۳k
            r4 = r4 & 32
            if (r4 == 0) goto L14
            r4 = r10
        L32:
            if (r4 == 0) goto L14
            int r5 = r4.f۶۴۷۲j
            r5 = r5 & 32
            if (r5 == 0) goto La3
            r6 = r1
            r5 = r4
        L3c:
            if (r5 == 0) goto La3
            boolean r7 = r5 instanceof p۰۵۹r0.e
            if (r7 == 0) goto L68
            r0.e r5 = (p۰۵۹r0.e) r5
            boolean r7 = r5 instanceof p۰۶۲s0.C۰۷۶۹d
            if (r7 == 0) goto L5c
            r7 = r5
            s0.d r7 = (p۰۶۲s0.C۰۷۶۹d) r7
            T.o r8 = r7.f۱۰۶۶۵u
            boolean r8 = r8 instanceof p۰۵۹r0.c
            if (r8 == 0) goto L5c
            java.util.HashSet r7 = r7.f۱۰۶۶۷w
            boolean r7 = r7.contains(r11)
            if (r7 == 0) goto L5c
            r12.add(r5)
        L5c:
            Y0.d r5 = r5.m()
            boolean r5 = r5.n(r11)
            r5 = r5 ^ r3
            if (r5 != 0) goto L9e
            goto L1b
        L68:
            int r7 = r5.f۶۴۷۲j
            r7 = r7 & 32
            if (r7 == 0) goto L9e
            boolean r7 = r5 instanceof p۰۶۲s0.AbstractC۰۷۷۹n
            if (r7 == 0) goto L9e
            r7 = r5
            s0.n r7 = (p۰۶۲s0.AbstractC۰۷۷۹n) r7
            T.p r7 = r7.f۱۰۷۱۲v
            r8 = 0
        L78:
            if (r7 == 0) goto L9b
            int r9 = r7.f۶۴۷۲j
            r9 = r9 & 32
            if (r9 == 0) goto L98
            int r8 = r8 + 1
            if (r8 != r3) goto L86
            r5 = r7
            goto L98
        L86:
            if (r6 != 0) goto L8f
            J.d r6 = new J.d
            T.p[] r9 = new T.p[r2]
            r6.<init>(r9)
        L8f:
            if (r5 == 0) goto L95
            r6.b(r5)
            r5 = r1
        L95:
            r6.b(r7)
        L98:
            T.p r7 = r7.f۶۴۷۵m
            goto L78
        L9b:
            if (r8 != r3) goto L9e
            goto L3c
        L9e:
            T.p r5 = p۰۶۲s0.AbstractC۰۷۷۲g.f(r6)
            goto L3c
        La3:
            T.p r4 = r4.f۶۴۷۵m
            goto L32
        La6:
            return
        La7:
            java.lang.String r10 = "visitSubtreeIf called on an unattached node"
            Y0.d.R(r10)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۵۹r0.d.b(T.p, r0.h, java.util.HashSet):void");
    }

    public final void a() {
        if (this.f۱۰۲۹۱f) {
            return;
        }
        this.f۱۰۲۹۱f = true;
        h hVar = new h(27, this);
        J.d dVar = ((C۰۸۴۵t) this.f۱۰۲۸۶a).f۱۱۴۰۰w0;
        if (dVar.i(hVar)) {
            return;
        }
        dVar.b(hVar);
    }
}
