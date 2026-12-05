package p۰۹۰z2;

import A2.B;
import I1.C۰۲۷۴h0;
import p۰۴۲m.q0;

/* JADX INFO: loaded from: classes.dex */
public final class M implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۵۰۹a;

    @Override // p۰۹۰z2.L
    public final InterfaceC۰۹۱۶e a(B b3) {
        switch (this.f۱۲۵۰۹a) {
            case 0:
                J j3 = J.f۱۲۵۰۳h;
                C۰۲۷۴h0 r3 = new C۰۲۷۴h0();
                r3.f۳۷۲۹h = j3;
                return r3;
            default:
                return new q0(new O(b3, null));
        }
    }

    public final String toString() {
        switch (this.f۱۲۵۰۹a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
