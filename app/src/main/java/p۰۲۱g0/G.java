package p۰۲۱g0;

import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.K;
import p۰۰۱a0.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f۸۱۲۱a = 0;

    static {
        int i3 = u.f۶۹۸۳h;
    }

    public static final boolean a(C۰۴۵۶m r4) {
        if (r4 instanceof C۰۴۵۶m) {
            if (K.o(r4.f۶۹۶۹c, 5) || K.o(r4.f۶۹۶۹c, 3)) {
                return true;
            }
        } else if (r4 == null) {
            return true;
        }
        return false;
    }
}
