package B2;

/* JADX INFO: loaded from: classes.dex */
public final class z extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z f۶۴۱j = new z(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z f۶۴۲k = new z(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final z f۶۴۳l = new z(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۴۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i3, int i4) {
        super(i3);
        this.f۶۴۴i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۶۴۴i) {
            case 0:
                c2.g gVar = (c2.g) obj2;
                if (!(gVar instanceof A)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? gVar : Integer.valueOf(iIntValue + 1);
            case 1:
                A a3 = (A) obj;
                c2.g gVar2 = (c2.g) obj2;
                if (a3 != null) {
                    return a3;
                }
                if (gVar2 instanceof A) {
                    return (A) gVar2;
                }
                return null;
            default:
                D d3 = (D) obj;
                c2.g gVar3 = (c2.g) obj2;
                if (gVar3 instanceof A) {
                    A a4 = (A) gVar3;
                    Object objD = a4.d(d3.f۵۸۴a);
                    int i3 = d3.f۵۸۷d;
                    d3.f۵۸۵b[i3] = objD;
                    d3.f۵۸۷d = i3 + 1;
                    d3.f۵۸۶c[i3] = a4;
                }
                return d3;
        }
    }
}
