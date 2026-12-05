package H;

import android.os.Looper;

/* JADX INFO: renamed from: H.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۷۵a extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۱۷۵a f۲۷۳۲j = new C۰۱۷۵a(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۱۷۵a f۲۷۳۳k = new C۰۱۷۵a(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۷۳۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۱۷۵a(int i3, int i4) {
        super(i3);
        this.f۲۷۳۴i = i4;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۲۷۳۴i) {
            case 0:
                return Looper.getMainLooper() != null ? E.f۲۵۸۸h : F0.f۲۵۹۸h;
            default:
                C۰۱۸۱d.z("Unexpected call to default provider");
                throw null;
        }
    }
}
