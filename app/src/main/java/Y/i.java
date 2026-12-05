package Y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۷۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۶۷۲۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i3, int i4) {
        super(1);
        this.f۶۷۲۸i = i4;
        this.f۶۷۲۹j = i3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        s sVar = (s) obj;
        switch (this.f۶۷۲۸i) {
            case 0:
                Boolean boolC = d.C(sVar, this.f۶۷۲۹j);
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : false);
            default:
                Boolean boolC2 = d.C(sVar, this.f۶۷۲۹j);
                return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : false);
        }
    }
}
