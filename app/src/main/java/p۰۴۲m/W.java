package p۰۴۲m;

import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۴۵m2.u;

/* JADX INFO: loaded from: classes.dex */
public final class W extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f۹۰۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۹۰۰۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۲۰i f۹۰۰۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C۰۶۲۴m f۹۰۰۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۹۰۰۹m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(u uVar, float f3, InterfaceC۰۶۲۰i r3, C۰۶۲۴m r4, c cVar) {
        super(1);
        this.f۹۰۰۵i = uVar;
        this.f۹۰۰۶j = f3;
        this.f۹۰۰۷k = r3;
        this.f۹۰۰۸l = r4;
        this.f۹۰۰۹m = cVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f۹۰۰۵i.f۹۳۱۲h;
        j.c(obj2);
        AbstractC۰۶۱۶e.f((C۰۶۲۲k) obj2, jLongValue, this.f۹۰۰۶j, this.f۹۰۰۷k, this.f۹۰۰۸l, this.f۹۰۰۹m);
        return n.f۶۷۷۲a;
    }
}
