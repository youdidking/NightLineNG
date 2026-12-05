package androidx.room;

import java.util.concurrent.Callable;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: androidx.room.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۱۲c extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۸۶y2.a f۷۵۴۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۷۵۴۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۷۵۴۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۸۷z.s f۷۵۴۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۸۶y2.f f۷۵۵۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Callable f۷۵۵۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p۰۸۶y2.f f۷۵۵۲n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۱۲c(u uVar, p۰۸۷z.s sVar, p۰۸۶y2.b bVar, Callable callable, p۰۸۶y2.b bVar2, c2.d dVar) {
        super(2, dVar);
        this.f۷۵۴۸j = uVar;
        this.f۷۵۴۹k = sVar;
        this.f۷۵۵۰l = bVar;
        this.f۷۵۵۱m = callable;
        this.f۷۵۵۲n = bVar2;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۵۱۲c(this.f۷۵۴۸j, this.f۷۵۴۹k, (p۰۸۶y2.b) this.f۷۵۵۰l, this.f۷۵۵۱m, (p۰۸۶y2.b) this.f۷۵۵۲n, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۵۱۲c) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:18:0x0037, B:22:0x0045, B:24:0x004d, B:14:0x0023, B:17:0x0031), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0060 -> B:8:0x0015). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r8.f۷۵۴۷i
            r2 = 2
            r3 = 1
            z.s r4 = r8.f۷۵۴۹k
            androidx.room.u r5 = r8.f۷۵۴۸j
            if (r1 == 0) goto L27
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            y2.a r1 = r8.f۷۵۴۶h
            Y0.d.T(r9)     // Catch: java.lang.Throwable -> L17
        L15:
            r9 = r1
            goto L37
        L17:
            r9 = move-exception
            goto L6d
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            y2.a r1 = r8.f۷۵۴۶h
            Y0.d.T(r9)     // Catch: java.lang.Throwable -> L17
            goto L45
        L27:
            Y0.d.T(r9)
            androidx.room.p r9 = r5.getInvalidationTracker()
            r9.a(r4)
            y2.f r9 = r8.f۷۵۵۰l     // Catch: java.lang.Throwable -> L17
            y2.a r9 = r9.iterator()     // Catch: java.lang.Throwable -> L17
        L37:
            r8.f۷۵۴۶h = r9     // Catch: java.lang.Throwable -> L17
            r8.f۷۵۴۷i = r3     // Catch: java.lang.Throwable -> L17
            java.lang.Object r1 = r9.a(r8)     // Catch: java.lang.Throwable -> L17
            if (r1 != r0) goto L42
            return r0
        L42:
            r7 = r1
            r1 = r9
            r9 = r7
        L45:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L17
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L17
            if (r9 == 0) goto L63
            r1.c()     // Catch: java.lang.Throwable -> L17
            java.util.concurrent.Callable r9 = r8.f۷۵۵۱m     // Catch: java.lang.Throwable -> L17
            java.lang.Object r9 = r9.call()     // Catch: java.lang.Throwable -> L17
            y2.f r6 = r8.f۷۵۵۲n     // Catch: java.lang.Throwable -> L17
            r8.f۷۵۴۶h = r1     // Catch: java.lang.Throwable -> L17
            r8.f۷۵۴۷i = r2     // Catch: java.lang.Throwable -> L17
            java.lang.Object r9 = r6.c(r8, r9)     // Catch: java.lang.Throwable -> L17
            if (r9 != r0) goto L15
            return r0
        L63:
            androidx.room.p r9 = r5.getInvalidationTracker()
            r9.c(r4)
            Y1.n r9 = Y1.n.f۶۷۷۲a
            return r9
        L6d:
            androidx.room.p r0 = r5.getInvalidationTracker()
            r0.c(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C۰۵۱۲c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
