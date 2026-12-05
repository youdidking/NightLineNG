package p۰۵۶q0;

import N0.k;
import p۰۶۲s0.P;
import p۰۶۲s0.h0;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class E extends O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۰۳۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۱۰۰۳۵c;

    public /* synthetic */ E(int i3, Object obj) {
        this.f۱۰۰۳۴b = i3;
        this.f۱۰۰۳۵c = obj;
    }

    @Override // p۰۵۶q0.O
    public final k b() {
        switch (this.f۱۰۰۳۴b) {
            case 0:
                return ((P) this.f۱۰۰۳۵c).getLayoutDirection();
            default:
                return ((C۰۸۴۵t) ((h0) this.f۱۰۰۳۵c)).getLayoutDirection();
        }
    }

    @Override // p۰۵۶q0.O
    public final int c() {
        switch (this.f۱۰۰۳۴b) {
            case 0:
                return ((P) this.f۱۰۰۳۵c).c0();
            default:
                return ((C۰۸۴۵t) ((h0) this.f۱۰۰۳۵c)).getRoot().f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۰۴۴h;
        }
    }
}
