package p۰۶۴t;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import H.Y0;
import X.k;
import p۰۶۰r2.d;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Y0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۹۸۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۰۹۸۱i;

    public t(int i3) {
        int i4 = (i3 / 30) * 30;
        this.f۱۰۹۸۰h = C۰۱۸۱d.O(k.P(Math.max(i4 - 100, 0), i4 + 130), X.f۲۷۲۶m);
        this.f۱۰۹۸۱i = i3;
    }

    @Override // H.Y0
    public final Object getValue() {
        return (d) this.f۱۰۹۸۰h.getValue();
    }
}
