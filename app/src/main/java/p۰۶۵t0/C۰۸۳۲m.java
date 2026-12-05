package p۰۶۵t0;

import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: t0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۳۲m extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۸۳۲m f۱۱۲۸۹j = new C۰۸۳۲m(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۸۳۲m f۱۱۲۹۰k = new C۰۸۳۲m(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C۰۸۳۲m f۱۱۲۹۱l = new C۰۸۳۲m(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C۰۸۳۲m f۱۱۲۹۲m = new C۰۸۳۲m(1, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۲۹۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۸۳۲m(int i3, int i4) {
        super(i3);
        this.f۱۱۲۹۳i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۱۲۹۳i) {
            case 0:
                return n.f۶۷۷۲a;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            default:
                return Boolean.valueOf(M.n(obj));
        }
    }
}
