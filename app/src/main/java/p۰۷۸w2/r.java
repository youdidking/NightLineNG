package p۰۷۸w2;

import c2.g;
import c2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class r extends k implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final r f۱۱۷۴۸j = new r(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final r f۱۱۷۴۹k = new r(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۷۵۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i3, int i4) {
        super(i3);
        this.f۱۱۷۵۰i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۱۱۷۵۰i) {
            case 0:
                return ((i) obj).k((g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((i) obj).k((g) obj2);
        }
    }
}
