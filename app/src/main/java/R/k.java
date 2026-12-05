package R;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p۰۱۵e2.h implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f۶۳۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۳۰۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۳۰۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۶۳۰۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f۶۳۰۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ l f۶۳۱۰n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, c2.d dVar) {
        super(dVar);
        this.f۶۳۱۰n = lVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        k kVar = new k(this.f۶۳۱۰n, dVar);
        kVar.f۶۳۰۹m = obj;
        return kVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((p۰۶۷t2.g) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:27:0x0098). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00cd -> B:39:0x00ce). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x009d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: R.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
