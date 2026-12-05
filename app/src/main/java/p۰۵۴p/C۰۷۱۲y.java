package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۵e2.h;
import p۰۴۱l2.e;
import p۰۴۳m0.A;
import p۰۴۵m2.u;

/* JADX INFO: renamed from: p.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۱۲y extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p۰۴۳m0.h f۹۹۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۹۹۷۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۹۹۷۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f۹۹۸۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u f۹۹۸۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u f۹۹۸۲n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۱۲y(u uVar, u uVar2, d dVar) {
        super(dVar);
        this.f۹۹۸۱m = uVar;
        this.f۹۹۸۲n = uVar2;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۷۱۲y r3 = new C۰۷۱۲y(this.f۹۹۸۱m, this.f۹۹۸۲n, dVar);
        r3.f۹۹۸۰l = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۷۱۲y) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[LOOP:2: B:16:0x0057->B:20:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x006a A[EDGE_INSN: B:71:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x0057->B:20:0x0066], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:35:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۵۴p.C۰۷۱۲y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
