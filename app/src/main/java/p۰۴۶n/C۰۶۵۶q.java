package p۰۴۶n;

import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۶۲s0.G;

/* JADX INFO: renamed from: n.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۵۶q extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۶۵۶q f۹۴۷۸j = new C۰۶۵۶q(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۶۵۶q f۹۴۷۹k = new C۰۶۵۶q(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C۰۶۵۶q f۹۴۸۰l = new C۰۶۵۶q(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۴۸۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۶۵۶q(int i3, int i4) {
        super(i3);
        this.f۹۴۸۱i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۹۴۸۱i) {
            case 0:
                ((G) obj).a();
                return n.f۶۷۷۲a;
            case 1:
                ((Number) obj).longValue();
                return n.f۶۷۷۲a;
            default:
                return new s0(((Number) obj).intValue());
        }
    }
}
