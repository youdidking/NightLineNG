package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.Iterator;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class w2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۴۵m2.u f۵۹۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p۰۴۵m2.s f۵۹۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Iterator f۵۹۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public H1.z f۵۹۹۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۵۹۹۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f۶۰۰۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f۶۰۰۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۶۰۰۲o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۰۰۳p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۰۰۴q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(String str, String str2, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, c2.d dVar) {
        super(2, dVar);
        this.f۶۰۰۰m = str;
        this.f۶۰۰۱n = str2;
        this.f۶۰۰۲o = r3;
        this.f۶۰۰۳p = r4;
        this.f۶۰۰۴q = r5;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new w2(this.f۶۰۰۰m, this.f۶۰۰۱n, (InterfaceC۰۱۸۲d0) this.f۶۰۰۲o, this.f۶۰۰۳p, this.f۶۰۰۴q, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    /* JADX WARN: Code duplicated, block: B:13:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0082  */
    /* JADX WARN: Code duplicated, block: B:17:0x008e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x006a -> B:14:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: O1.w2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
