package p۰۷۹x;

import X.k;
import android.view.KeyEvent;
import p۰۳۶k0.a;

/* JADX INFO: loaded from: classes.dex */
public final class K implements H {
    @Override // p۰۷۹x.H
    public final int l(KeyEvent keyEvent) {
        int i3 = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long jD = k.d(keyEvent.getKeyCode());
            if (a.a(jD, V.f۱۱۸۶۴i)) {
                i3 = 41;
            } else if (a.a(jD, V.f۱۱۸۶۵j)) {
                i3 = 42;
            } else if (a.a(jD, V.f۱۱۸۶۶k)) {
                i3 = 33;
            } else if (a.a(jD, V.f۱۱۸۶۷l)) {
                i3 = 34;
            }
        } else if (keyEvent.isAltPressed()) {
            long jD2 = k.d(keyEvent.getKeyCode());
            if (a.a(jD2, V.f۱۱۸۶۴i)) {
                i3 = 9;
            } else if (a.a(jD2, V.f۱۱۸۶۵j)) {
                i3 = 10;
            } else if (a.a(jD2, V.f۱۱۸۶۶k)) {
                i3 = 15;
            } else if (a.a(jD2, V.f۱۱۸۶۷l)) {
                i3 = 16;
            }
        }
        return i3 == 0 ? J.f۱۱۷۹۹a.l(keyEvent) : i3;
    }
}
