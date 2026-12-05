package p۰۸۴y0;

import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f۱۲۱۸۸j = new d(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f۱۲۱۸۹k = new d(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f۱۲۱۹۰l = new d(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۱۹۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i3, int i4) {
        super(i3);
        this.f۱۲۱۹۱i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۲۱۹۱i) {
            case 0:
                ((Number) obj).longValue();
                return n.f۶۷۷۲a;
            case 1:
                return Integer.valueOf(((l) obj).f۱۲۲۱۱b);
            default:
                return Integer.valueOf(((l) obj).f۱۲۲۱۲c.a());
        }
    }
}
