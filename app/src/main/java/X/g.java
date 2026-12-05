package X;

import android.view.KeyEvent;
import p۰۷۹x.H;
import p۰۷۹x.V;

/* JADX INFO: loaded from: classes.dex */
public final class g implements H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۴۱l2.c f۶۶۶۵h;

    @Override // p۰۷۹x.H
    public int l(KeyEvent keyEvent) {
        p۰۳۶k0.b bVar = new p۰۳۶k0.b(keyEvent);
        p۰۴۱l2.c cVar = this.f۶۶۶۵h;
        if (!((Boolean) cVar.i(bVar)).booleanValue() || !keyEvent.isShiftPressed()) {
            if (((Boolean) cVar.i(new p۰۳۶k0.b(keyEvent))).booleanValue()) {
                long jD0 = p۰۳۶k0.c.d0(keyEvent);
                if (!(p۰۳۶k0.a.a(jD0, V.f۱۱۸۵۷b) ? true : p۰۳۶k0.a.a(jD0, V.f۱۱۸۷۲q))) {
                    if (!p۰۳۶k0.a.a(jD0, V.f۱۱۸۵۹d)) {
                        if (!p۰۳۶k0.a.a(jD0, V.f۱۱۸۶۱f)) {
                            if (p۰۳۶k0.a.a(jD0, V.f۱۱۸۵۶a)) {
                                return 26;
                            }
                            if (!p۰۳۶k0.a.a(jD0, V.f۱۱۸۶۰e)) {
                                return p۰۳۶k0.a.a(jD0, V.f۱۱۸۶۲g) ? 46 : 0;
                            }
                        }
                        return 19;
                    }
                    return 18;
                }
                return 17;
            }
            if (keyEvent.isCtrlPressed()) {
                return 0;
            }
            if (keyEvent.isShiftPressed()) {
                long jD = k.d(keyEvent.getKeyCode());
                if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۴i)) {
                    return 27;
                }
                if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۵j)) {
                    return 28;
                }
                if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۶k)) {
                    return 29;
                }
                if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۷l)) {
                    return 30;
                }
                if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۸m)) {
                    return 31;
                }
                if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۹n)) {
                    return 32;
                }
                if (p۰۳۶k0.a.a(jD, V.f۱۱۸۷۰o)) {
                    return 39;
                }
                if (p۰۳۶k0.a.a(jD, V.f۱۱۸۷۱p)) {
                    return 40;
                }
                if (!p۰۳۶k0.a.a(jD, V.f۱۱۸۷۲q)) {
                    return 0;
                }
            } else {
                long jD2 = k.d(keyEvent.getKeyCode());
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۴i)) {
                    return 1;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۵j)) {
                    return 2;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۶k)) {
                    return 11;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۷l)) {
                    return 12;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۸m)) {
                    return 13;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۹n)) {
                    return 14;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۰o)) {
                    return 7;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۱p)) {
                    return 8;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۳r)) {
                    return 44;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۴s)) {
                    return 20;
                }
                if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۵t)) {
                    return 21;
                }
                if (!p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۶u)) {
                    if (!p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۷v)) {
                        if (!p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۸w)) {
                            return p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۹x) ? 45 : 0;
                        }
                        return 17;
                    }
                    return 19;
                }
            }
            return 18;
        }
        if (!p۰۳۶k0.a.a(k.d(keyEvent.getKeyCode()), V.f۱۱۸۶۲g)) {
            return 0;
        }
        return 47;
    }
}
