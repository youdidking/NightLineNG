package p۰۴۶n;

import Y1.n;
import c2.d;
import p۰۱۵e2.h;
import p۰۴۱l2.e;
import p۰۴۳m0.A;

/* JADX INFO: renamed from: n.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۵۰k extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۴۴۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۴۴۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۶۵۲m f۹۴۴۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۵۰k(C۰۶۵۲m r3, d dVar) {
        super(dVar);
        this.f۹۴۴۵k = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۵۰k r3 = new C۰۶۵۰k(this.f۹۴۴۵k, dVar);
        r3.f۹۴۴۴j = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۵۰k) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x009d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0057 -> B:17:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x006f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۴۶n.C۰۶۵۰k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
