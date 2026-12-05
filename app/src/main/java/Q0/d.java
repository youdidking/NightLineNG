package Q0;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f۶۱۸۷j = new d(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f۶۱۸۸k = new d(0, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f۶۱۸۹l = new d(0, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۹۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i3, int i4) {
        super(i3);
        this.f۶۱۹۰i = i4;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۶۱۹۰i) {
            case 0:
                return UUID.randomUUID();
            case 1:
                return "DEFAULT_TEST_TAG";
            default:
                return UUID.randomUUID();
        }
    }
}
