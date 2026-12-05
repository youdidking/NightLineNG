package Q;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f۶۱۵۹j = new i(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f۶۱۶۰k = new i(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۶۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i3, int i4) {
        super(i3);
        this.f۶۱۶۱i = i4;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۶۱۶۱i) {
            case 0:
                return new h(new LinkedHashMap());
            default:
                return null;
        }
    }
}
