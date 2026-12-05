package I1;

import android.content.Context;
import java.util.Iterator;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Iterator f۳۵۵۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۳۵۵۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۵۵۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۵۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f۳۵۵۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۳۵۵۷l = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        O0 o3 = new O0(this.f۳۵۵۷l, dVar);
        o3.f۳۵۵۶k = obj;
        return o3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:6:0x0011, B:23:0x005a, B:15:0x0036, B:17:0x003c, B:20:0x004b, B:24:0x005f, B:13:0x002a), top: B:29:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x005f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0057 -> B:23:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x003c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r6.f۳۵۵۵j
            r2 = 1
            if (r1 == 0) goto L23
            if (r1 != r2) goto L1b
            int r1 = r6.f۳۵۵۴i
            java.util.Iterator r3 = r6.f۳۵۵۳h
            java.lang.Object r4 = r6.f۳۵۵۶k
            android.content.Context r4 = (android.content.Context) r4
            Y0.d.T(r7)     // Catch: java.lang.Throwable -> L19
            Y1.j r7 = (Y1.j) r7     // Catch: java.lang.Throwable -> L19
            java.lang.Object r7 = r7.f۶۷۶۴h     // Catch: java.lang.Throwable -> L19
            goto L5a
        L19:
            r7 = move-exception
            goto L65
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L23:
            Y0.d.T(r7)
            java.lang.Object r7 = r6.f۳۵۵۶k
            w2.y r7 = (p۰۷۸w2.InterfaceC۰۸۸۲y) r7
            java.util.List r7 = I1.X0.f۳۶۳۶b     // Catch: java.lang.Throwable -> L19
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L19
            android.content.Context r1 = r6.f۳۵۵۷l
            r3 = 0
            r4 = r1
            r1 = r3
            r3 = r7
        L36:
            boolean r7 = r3.hasNext()     // Catch: java.lang.Throwable -> L19
            if (r7 == 0) goto L5f
            java.lang.Object r7 = r3.next()     // Catch: java.lang.Throwable -> L19
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L19
            I1.n r5 = I1.C۰۲۹۱n.f۳۸۳۸a     // Catch: java.lang.Throwable -> L19
            I1.e r7 = I1.C۰۲۹۱n.b(r7)     // Catch: java.lang.Throwable -> L19
            if (r7 != 0) goto L4b
            goto L36
        L4b:
            r6.f۳۵۵۶k = r4     // Catch: java.lang.Throwable -> L19
            r6.f۳۵۵۳h = r3     // Catch: java.lang.Throwable -> L19
            r6.f۳۵۵۴i = r1     // Catch: java.lang.Throwable -> L19
            r6.f۳۵۵۵j = r2     // Catch: java.lang.Throwable -> L19
            java.lang.Object r7 = r5.c(r7, r4, r6)     // Catch: java.lang.Throwable -> L19
            if (r7 != r0) goto L5a
            return r0
        L5a:
            Y0.d.T(r7)     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + r2
            goto L36
        L5f:
            java.lang.Integer r7 = new java.lang.Integer     // Catch: java.lang.Throwable -> L19
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L19
            goto L69
        L65:
            Y1.i r7 = Y0.d.s(r7)
        L69:
            Y1.j r0 = new Y1.j
            r0.<init>(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.O0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
