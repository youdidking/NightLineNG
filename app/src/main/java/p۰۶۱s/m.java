package p۰۶۱s;

import Y1.n;
import java.util.List;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m f۱۰۳۸۲j = new m(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m f۱۰۳۸۳k = new m(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final m f۱۰۳۸۴l = new m(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۳۸۵i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i3, int i4) {
        super(i3);
        this.f۱۰۳۸۵i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۰۳۸۵i) {
            case 0:
                return n.f۶۷۷۲a;
            case 1:
                ((Number) obj).intValue();
                return null;
            default:
                List list = (List) obj;
                return new v(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }
    }
}
