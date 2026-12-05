package p۰۰۳b;

import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class w extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۷۰۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f۷۷۰۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(D d3, int i3) {
        super(1);
        this.f۷۷۰۰i = i3;
        this.f۷۷۰۱j = d3;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v5 java.lang.Object, still in use, count: 2, list:
          (r1v5 java.lang.Object) from 0x0058: PHI (r1 I:??) = (r1v2 java.lang.Object), (r1v5 java.lang.Object) binds: [B:22:0x0057, B:32:0x0058] A[DONT_GENERATE, DONT_INLINE]
          (r1v5 java.lang.Object) from 0x0050: CHECK_CAST (b.v) (r1v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p۰۴۱l2.c
    public final java.lang.Object i(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.f۷۷۰۰i
            b.b r4 = (p۰۰۳b.C۰۵۱۶b) r4
            switch(r0) {
                case 0: goto L34;
                default: goto L7;
            }
        L7:
            java.lang.String r0 = "backEvent"
            p۰۴۵m2.j.f(r4, r0)
            b.D r4 = r3.f۷۷۰۱j
            b.v r0 = r4.f۷۶۳۰c
            if (r0 != 0) goto L31
            Z1.l r4 = r4.f۷۶۲۹b
            int r0 = r4.size()
            java.util.ListIterator r4 = r4.listIterator(r0)
        L1c:
            boolean r0 = r4.hasPrevious()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r4.previous()
            r1 = r0
            b.v r1 = (p۰۰۳b.v) r1
            boolean r1 = r1.f۷۶۹۷a
            if (r1 == 0) goto L1c
            goto L2f
        L2e:
            r0 = 0
        L2f:
            b.v r0 = (p۰۰۳b.v) r0
        L31:
            Y1.n r4 = Y1.n.f۶۷۷۲a
            return r4
        L34:
            java.lang.String r0 = "backEvent"
            p۰۴۵m2.j.f(r4, r0)
            b.D r4 = r3.f۷۷۰۱j
            Z1.l r0 = r4.f۷۶۲۹b
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L45:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L57
            java.lang.Object r1 = r0.previous()
            r2 = r1
            b.v r2 = (p۰۰۳b.v) r2
            boolean r2 = r2.f۷۶۹۷a
            if (r2 == 0) goto L45
            goto L58
        L57:
            r1 = 0
        L58:
            b.v r1 = (p۰۰۳b.v) r1
            b.v r0 = r4.f۷۶۳۰c
            if (r0 == 0) goto L61
            r4.c()
        L61:
            r4.f۷۶۳۰c = r1
            Y1.n r4 = Y1.n.f۶۷۷۲a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۰۳b.w.i(java.lang.Object):java.lang.Object");
    }
}
