package Q;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f۶۱۴۵j = new e(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f۶۱۴۶k = new e(1, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۴۷i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i3, int i4) {
        super(i3);
        this.f۶۱۴۷i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۶۱۴۷i) {
            case 0:
                return new h((Map) obj);
            default:
                return obj;
        }
    }
}
