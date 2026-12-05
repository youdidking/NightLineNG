package O1;

import H.C۰۲۰۷q;
import com.youdidking.nightlineng.R;

/* JADX INFO: loaded from: classes.dex */
public final class J1 implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۳۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۴۰i;

    public J1(int i3, int i4) {
        this.f۴۹۳۹h = i3;
        this.f۴۹۴۰i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r5 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r5.F()) {
            r5.U();
        } else if (this.f۴۹۳۹h == this.f۴۹۴۰i) {
            E.N.a(p۰۶۷t2.i.i(R.drawable.nl_ic_check, r5, 0), null, androidx.compose.foundation.layout.c.i(T.n.f۶۴۶۹b, G1.b.f۲۴۷۵c), 0L, r5, 48, 8);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
