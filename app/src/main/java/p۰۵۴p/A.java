package p۰۵۴p;

import Y1.n;
import c2.d;
import java.io.Serializable;
import p۰۱۵e2.h;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۳m0.r;
import p۰۴۵m2.t;

/* JADX INFO: loaded from: classes.dex */
public final class A extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۹۶۱۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Serializable f۹۶۱۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p۰۴۳m0.A f۹۶۱۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t f۹۶۱۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a1 f۹۶۱۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r f۹۶۱۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f۹۶۱۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f۹۶۱۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۹۶۱۹q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f۹۶۲۰r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ a f۹۶۲۱s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ X f۹۶۲۲t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e f۹۶۲۳u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ e f۹۶۲۴v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ a f۹۶۲۵w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ c f۹۶۲۶x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(a aVar, X x3, e eVar, e eVar2, a aVar2, c cVar, d dVar) {
        super(dVar);
        this.f۹۶۲۱s = aVar;
        this.f۹۶۲۲t = x3;
        this.f۹۶۲۳u = eVar;
        this.f۹۶۲۴v = eVar2;
        this.f۹۶۲۵w = aVar2;
        this.f۹۶۲۶x = cVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        A a3 = new A(this.f۹۶۲۱s, this.f۹۶۲۲t, this.f۹۶۲۳u, this.f۹۶۲۴v, this.f۹۶۲۵w, this.f۹۶۲۶x, dVar);
        a3.f۹۶۲۰r = obj;
        return a3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A) create((p۰۴۳m0.A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:184:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0148  */
    /* JADX WARN: Code duplicated, block: B:45:0x0161 A[LOOP:2: B:41:0x0146->B:45:0x0161, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x02aa -> B:104:0x02ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x0325 -> B:124:0x0328). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x026f -> B:107:0x02b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 1013
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۵۴p.A.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
