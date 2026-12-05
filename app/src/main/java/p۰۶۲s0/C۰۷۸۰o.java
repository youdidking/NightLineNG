package p۰۶۲s0;

import java.util.LinkedHashMap;
import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: s0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۸۰o extends k implements a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۷۸۰o f۱۰۷۱۳j = new C۰۷۸۰o(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۷۸۰o f۱۰۷۱۴k = new C۰۷۸۰o(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۷۱۵i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۷۸۰o(int i3, int i4) {
        super(i3);
        this.f۱۰۷۱۵i = i4;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۱۰۷۱۵i) {
            case 0:
                return new LinkedHashMap();
            default:
                return new E(3, 0, false);
        }
    }
}
