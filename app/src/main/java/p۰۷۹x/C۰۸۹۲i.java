package p۰۷۹x;

import H.C۰۲۰۷q;
import android.R;
import p۰۴۱l2.e;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: x.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۹۲i extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۹۹۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۸۹۲i(int i3) {
        super(2);
        this.f۱۱۹۹۰i = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3;
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        ((Number) obj2).intValue();
        r3.Z(-1451087197);
        int i4 = this.f۱۱۹۹۰i;
        if (i4 == 1) {
            i3 = R.string.cut;
        } else if (i4 == 2) {
            i3 = R.string.copy;
        } else if (i4 == 3) {
            i3 = R.string.paste;
        } else {
            if (i4 != 4) {
                throw null;
            }
            i3 = R.string.selectAll;
        }
        String strL = p۰۶۸u.k.l(i3, r3);
        r3.r(false);
        return strL;
    }
}
