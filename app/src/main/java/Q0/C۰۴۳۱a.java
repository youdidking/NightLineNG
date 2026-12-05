package Q0;

import E.N0;

/* JADX INFO: renamed from: Q0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۳۱a extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f۶۱۷۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۴۳۱a(t tVar, int i3) {
        super(1);
        this.f۶۱۷۲i = i3;
        this.f۶۱۷۳j = tVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۶۱۷۲i) {
            case 0:
                t tVar = this.f۶۱۷۳j;
                tVar.show();
                return new N0(1, tVar);
            default:
                t tVar2 = this.f۶۱۷۳j;
                tVar2.f۶۲۲۹l.getClass();
                tVar2.f۶۲۲۸k.invoke();
                return Y1.n.f۶۷۷۲a;
        }
    }
}
