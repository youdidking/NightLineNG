package p۰۴۲m;

import H.InterfaceC۰۱۸۲d0;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.r;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class G extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f۸۹۴۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۹۴۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۸۹۴۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۸۹۴۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H f۸۹۵۰l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(InterfaceC۰۱۸۲d0 r3, H h3, d dVar) {
        super(2, dVar);
        this.f۸۹۴۹k = r3;
        this.f۸۹۵۰l = h3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        G g3 = new G(this.f۸۹۴۹k, this.f۸۹۵۰l, dVar);
        g3.f۸۹۴۸j = obj;
        return g3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((G) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:18:0x008d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x006e -> B:11:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x008b -> B:11:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r11.f۸۹۴۷i
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2a
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L17
            m2.r r1 = r11.f۸۹۴۶h
            java.lang.Object r4 = r11.f۸۹۴۸j
            w2.y r4 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r4
            Y0.d.T(r12)
            r12 = r4
            goto L3a
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1f:
            m2.r r1 = r11.f۸۹۴۶h
            java.lang.Object r4 = r11.f۸۹۴۸j
            w2.y r4 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r4
            Y0.d.T(r12)
            r12 = r4
            goto L69
        L2a:
            Y0.d.T(r12)
            java.lang.Object r12 = r11.f۸۹۴۸j
            w2.y r12 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r12
            m2.r r1 = new m2.r
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.f۹۳۰۹h = r4
        L3a:
            m.a r4 = new m.a
            H.d0 r6 = r11.f۸۹۴۹k
            m.H r7 = r11.f۸۹۵۰l
            r10 = 1
            r5 = r4
            r8 = r1
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r11.f۸۹۴۸j = r12
            r11.f۸۹۴۶h = r1
            r11.f۸۹۴۷i = r2
            c2.i r5 = r11.getContext()
            t0.u0 r6 = p۰۶۵t0.C۰۸۴۸u0.f۱۱۴۲۸h
            c2.g r5 = r5.O(r6)
            p۰۴۲m.AbstractC۰۶۲۱j.b(r5)
            c2.i r5 = r11.getContext()
            H.Y r5 = H.C۰۱۸۱d.I(r5)
            java.lang.Object r4 = r5.i(r4, r11)
            if (r4 != r0) goto L69
            return r0
        L69:
            float r4 = r1.f۹۳۰۹h
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3a
            A.h r4 = new A.h
            r5 = 22
            r4.<init>(r5, r12)
            m.q0 r4 = H.C۰۱۸۱d.W(r4)
            m.F r5 = new m.F
            r6 = 0
            r5.<init>(r3, r6)
            r11.f۸۹۴۸j = r12
            r11.f۸۹۴۶h = r1
            r11.f۸۹۴۷i = r3
            java.lang.Object r4 = p۰۹۰z2.H.k(r4, r5, r11)
            if (r4 != r0) goto L3a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۴۲m.G.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
