package p۰۴۲m;

import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۴۵m2.u;

/* JADX INFO: loaded from: classes.dex */
public final class V extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f۸۹۹۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۸۹۹۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۲۰i f۹۰۰۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r f۹۰۰۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C۰۶۲۴m f۹۰۰۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f۹۰۰۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f۹۰۰۴o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(u uVar, Object obj, InterfaceC۰۶۲۰i r3, r rVar, C۰۶۲۴m r5, float f3, c cVar) {
        super(1);
        this.f۸۹۹۸i = uVar;
        this.f۸۹۹۹j = obj;
        this.f۹۰۰۰k = r3;
        this.f۹۰۰۱l = rVar;
        this.f۹۰۰۲m = r5;
        this.f۹۰۰۳n = f3;
        this.f۹۰۰۴o = cVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC۰۶۲۰i r3 = this.f۹۰۰۰k;
        m0 m0VarD = r3.d();
        Object objE = r3.e();
        U u3 = new U(this.f۹۰۰۲m, 0);
        C۰۶۲۲k r13 = new C۰۶۲۲k(this.f۸۹۹۹j, m0VarD, this.f۹۰۰۱l, jLongValue, objE, jLongValue, u3);
        AbstractC۰۶۱۶e.f(r13, jLongValue, this.f۹۰۰۳n, this.f۹۰۰۰k, this.f۹۰۰۲m, this.f۹۰۰۴o);
        this.f۸۹۹۸i.f۹۳۱۲h = r13;
        return n.f۶۷۷۲a;
    }
}
