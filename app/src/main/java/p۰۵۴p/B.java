package p۰۵۴p;

import Y1.n;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۳m0.p;
import p۰۴۳m0.r;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class B extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۶۳۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f۹۶۳۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(e eVar, int i3) {
        super(1);
        this.f۹۶۳۷i = i3;
        this.f۹۶۳۸j = eVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۹۶۳۷i) {
            case 0:
                r rVar = (r) obj;
                this.f۹۶۳۸j.invoke(rVar, new Z.c(p.h(rVar, false)));
                rVar.a();
                break;
            default:
                this.f۹۶۳۸j.invoke((p۰۰۱a0.r) obj, null);
                break;
        }
        return n.f۶۷۷۲a;
    }
}
