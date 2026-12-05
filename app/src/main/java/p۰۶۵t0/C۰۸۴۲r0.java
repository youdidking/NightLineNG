package p۰۶۵t0;

import Y1.n;
import c2.d;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۶y2.a;
import p۰۸۶y2.b;
import p۰۸۶y2.f;
import p۰۸۶y2.p;

/* JADX INFO: renamed from: t0.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۴۲r0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f۱۱۳۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f۱۱۳۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۱۳۲۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f۱۱۳۲۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۸۴۲r0(b bVar, d dVar) {
        super(2, dVar);
        this.f۱۱۳۲۷k = bVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۸۴۲r0((b) this.f۱۱۳۲۷k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۸۴۲r0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003b A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0033, B:19:0x003b, B:20:0x0049, B:28:0x0060, B:14:0x0026, B:30:0x0063, B:31:0x0067, B:32:0x0068, B:13:0x0021, B:21:0x004a, B:23:0x0056), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #2 {, blocks: (B:21:0x004a, B:23:0x0056), top: B:48:0x004a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0033, B:19:0x003b, B:20:0x0049, B:28:0x0060, B:14:0x0026, B:30:0x0063, B:31:0x0067, B:32:0x0068, B:13:0x0021, B:21:0x004a, B:23:0x0056), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:17:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r7.f۱۱۳۲۶j
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            y2.a r1 = r7.f۱۱۳۲۵i
            y2.p r4 = r7.f۱۱۳۲۴h
            Y0.d.T(r8)     // Catch: java.lang.Throwable -> L12
            goto L33
        L12:
            r8 = move-exception
            goto L6f
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            Y0.d.T(r8)
            y2.f r4 = r7.f۱۱۳۲۷k
            y2.a r8 = r4.iterator()     // Catch: java.lang.Throwable -> L12
            r1 = r8
        L26:
            r7.f۱۱۳۲۴h = r4     // Catch: java.lang.Throwable -> L12
            r7.f۱۱۳۲۵i = r1     // Catch: java.lang.Throwable -> L12
            r7.f۱۱۳۲۶j = r3     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = r1.a(r7)     // Catch: java.lang.Throwable -> L12
            if (r8 != r0) goto L33
            return r0
        L33:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L12
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L69
            java.lang.Object r8 = r1.c()     // Catch: java.lang.Throwable -> L12
            Y1.n r8 = (Y1.n) r8     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicBoolean r8 = p۰۶۵t0.AbstractC۰۸۴۴s0.f۱۱۳۳۳b     // Catch: java.lang.Throwable -> L12
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = R.n.f۶۳۲۰b     // Catch: java.lang.Throwable -> L12
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicReference r6 = R.n.f۶۳۲۷i     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L5e
            R.b r6 = (R.C۰۴۳۳b) r6     // Catch: java.lang.Throwable -> L5e
            j.B r6 = r6.f۶۲۸۳h     // Catch: java.lang.Throwable -> L5e
            if (r6 == 0) goto L60
            boolean r6 = r6.h()     // Catch: java.lang.Throwable -> L5e
            if (r6 != r3) goto L60
            r5 = r3
            goto L60
        L5e:
            r0 = move-exception
            goto L67
        L60:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L26
            R.n.a()     // Catch: java.lang.Throwable -> L12
            goto L26
        L67:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            throw r0     // Catch: java.lang.Throwable -> L12
        L69:
            r4.b(r2)
            Y1.n r8 = Y1.n.f۶۷۷۲a
            return r8
        L6f:
            throw r8     // Catch: java.lang.Throwable -> L70
        L70:
            r0 = move-exception
            boolean r1 = r8 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L78
            r2 = r8
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L78:
            if (r2 != 0) goto L84
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Channel was consumed, consumer had failed"
            r2.<init>(r1)
            r2.initCause(r8)
        L84:
            r4.b(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۶۵t0.C۰۸۴۲r0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
