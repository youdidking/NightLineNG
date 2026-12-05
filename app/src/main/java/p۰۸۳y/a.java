package p۰۸۳y;

import Y1.n;
import c2.d;
import p۰۱۵e2.h;
import p۰۴۱l2.e;
import p۰۴۳m0.A;
import p۰۴۳m0.i;
import p۰۴۳m0.r;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r f۱۲۱۶۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f۱۲۱۶۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۱۲۱۶۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۱۶۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۱۲۱۶۴m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, d dVar) {
        super(dVar);
        this.f۱۲۱۶۴m = cVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        a aVar = new a(this.f۱۲۱۶۴m, dVar);
        aVar.f۱۲۱۶۳l = obj;
        return aVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:56:0x0106  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00f6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c6 -> B:41:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0156 -> B:69:0x0159). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۸۳y.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
