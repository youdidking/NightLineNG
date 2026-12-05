package p۰۵۶q0;

import p۰۶۲s0.E;
import p۰۶۲s0.H;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class C implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۰۱۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۰۱۷b;

    public C(D d3, Object obj) {
        this.f۱۰۰۱۶a = d3;
        this.f۱۰۰۱۷b = obj;
    }

    @Override // p۰۵۶q0.W
    public final void a() {
        D d3 = this.f۱۰۰۱۶a;
        d3.e();
        E e3 = (E) d3.f۱۰۰۲۷q.remove(this.f۱۰۰۱۷b);
        if (e3 != null) {
            if (d3.f۱۰۰۳۲v <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose".toString());
            }
            E e4 = d3.f۱۰۰۱۸h;
            int iIndexOf = e4.p().indexOf(e3);
            int size = e4.p().size();
            int i3 = d3.f۱۰۰۳۲v;
            if (iIndexOf < size - i3) {
                throw new IllegalStateException("Item is not in pre-composed item range".toString());
            }
            d3.f۱۰۰۳۱u++;
            d3.f۱۰۰۳۲v = i3 - 1;
            int size2 = (e4.p().size() - d3.f۱۰۰۳۲v) - d3.f۱۰۰۳۱u;
            e4.f۱۰۴۹۰r = true;
            e4.H(iIndexOf, size2, 1);
            e4.f۱۰۴۹۰r = false;
            d3.d(size2);
        }
    }

    @Override // p۰۵۶q0.W
    public final void b(int i3, long j3) {
        D d3 = this.f۱۰۰۱۶a;
        E e3 = (E) d3.f۱۰۰۲۷q.get(this.f۱۰۰۱۷b);
        if (e3 == null || !e3.D()) {
            return;
        }
        int size = e3.n().size();
        if (i3 < 0 || i3 >= size) {
            throw new IndexOutOfBoundsException("Index (" + i3 + ") is out of bound of [0, " + size + ')');
        }
        if (!(!e3.E())) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed".toString());
        }
        E e4 = d3.f۱۰۰۱۸h;
        e4.f۱۰۴۹۰r = true;
        ((C۰۸۴۵t) H.a(e3)).u((E) e3.n().get(i3), j3);
        e4.f۱۰۴۹۰r = false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:61:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[LOOP:0: B:14:0x0033->B:64:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ad A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x005a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [m0.k] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [T.p] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0048 -> B:12:0x002c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004b -> B:12:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۵۶q0.W
    public final void c(p۰۴۳m0.k r13) {
        /*
            r12 = this;
            q0.D r0 = r12.f۱۰۰۱۶a
            java.util.HashMap r0 = r0.f۱۰۰۲۷q
            java.lang.Object r1 = r12.f۱۰۰۱۷b
            java.lang.Object r0 = r0.get(r1)
            s0.E r0 = (p۰۶۲s0.E) r0
            if (r0 == 0) goto Lbb
            H.u r0 = r0.C
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r0.f۲۸۵۶f
            T.p r0 = (T.p) r0
            if (r0 == 0) goto Lbb
            T.p r0 = r0.f۶۴۷۰h
            boolean r1 = r0.f۶۴۸۲t
            r2 = 0
            if (r1 == 0) goto Lb5
            J.d r1 = new J.d
            r3 = 16
            T.p[] r4 = new T.p[r3]
            r1.<init>(r4)
            T.p r4 = r0.f۶۴۷۵m
            if (r4 != 0) goto L30
        L2c:
            p۰۶۲s0.AbstractC۰۷۷۲g.b(r1, r0)
            goto L33
        L30:
            r1.b(r4)
        L33:
            boolean r0 = r1.m()
            if (r0 == 0) goto Lbb
            int r0 = r1.f۴۰۱۵j
            r4 = 1
            int r0 = r0 - r4
            java.lang.Object r0 = r1.o(r0)
            T.p r0 = (T.p) r0
            int r5 = r0.f۶۴۷۳k
            r6 = 262144(0x40000, float:3.67342E-40)
            r5 = r5 & r6
            if (r5 == 0) goto L2c
            r5 = r0
        L4b:
            if (r5 == 0) goto L2c
            int r7 = r5.f۶۴۷۲j
            r7 = r7 & r6
            if (r7 == 0) goto Lb2
            r8 = r2
            r7 = r5
        L54:
            if (r7 == 0) goto Lb2
            boolean r9 = r7 instanceof p۰۶۲s0.r0
            if (r9 == 0) goto L79
            s0.r0 r7 = (p۰۶۲s0.r0) r7
            java.lang.Object r9 = r7.x()
            java.lang.String r10 = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"
            boolean r9 = r10.equals(r9)
            s0.q0 r10 = p۰۶۲s0.q0.f۱۰۷۱۸i
            if (r9 == 0) goto L6f
            r13.i(r7)
            r7 = r10
            goto L71
        L6f:
            s0.q0 r7 = p۰۶۲s0.q0.f۱۰۷۱۷h
        L71:
            s0.q0 r9 = p۰۶۲s0.q0.f۱۰۷۱۹j
            if (r7 != r9) goto L76
            goto Lbb
        L76:
            if (r7 == r10) goto L33
            goto Lad
        L79:
            int r9 = r7.f۶۴۷۲j
            r9 = r9 & r6
            if (r9 == 0) goto Lad
            boolean r9 = r7 instanceof p۰۶۲s0.AbstractC۰۷۷۹n
            if (r9 == 0) goto Lad
            r9 = r7
            s0.n r9 = (p۰۶۲s0.AbstractC۰۷۷۹n) r9
            T.p r9 = r9.f۱۰۷۱۲v
            r10 = 0
        L88:
            if (r9 == 0) goto Laa
            int r11 = r9.f۶۴۷۲j
            r11 = r11 & r6
            if (r11 == 0) goto La7
            int r10 = r10 + 1
            if (r10 != r4) goto L95
            r7 = r9
            goto La7
        L95:
            if (r8 != 0) goto L9e
            J.d r8 = new J.d
            T.p[] r11 = new T.p[r3]
            r8.<init>(r11)
        L9e:
            if (r7 == 0) goto La4
            r8.b(r7)
            r7 = r2
        La4:
            r8.b(r9)
        La7:
            T.p r9 = r9.f۶۴۷۵m
            goto L88
        Laa:
            if (r10 != r4) goto Lad
            goto L54
        Lad:
            T.p r7 = p۰۶۲s0.AbstractC۰۷۷۲g.f(r8)
            goto L54
        Lb2:
            T.p r5 = r5.f۶۴۷۵m
            goto L4b
        Lb5:
            java.lang.String r13 = "visitSubtreeIf called on an unattached node"
            Y0.d.R(r13)
            throw r2
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۵۶q0.C.c(m0.k):void");
    }

    @Override // p۰۵۶q0.W
    public final int d() {
        E e3 = (E) this.f۱۰۰۱۶a.f۱۰۰۲۷q.get(this.f۱۰۰۱۷b);
        if (e3 != null) {
            return e3.n().size();
        }
        return 0;
    }
}
