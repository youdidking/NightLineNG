package p۰۵۸r;

import N0.b;

/* JADX INFO: renamed from: r.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۴۶f implements InterfaceC۰۷۵۰j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۲۳۵a = 1;

    @Override // p۰۵۸r.InterfaceC۰۷۵۰j
    public final void c(b bVar, int i3, int[] iArr, int[] iArr2) {
        switch (this.f۱۰۲۳۵a) {
            case 0:
                AbstractC۰۷۵۲l.c(i3, iArr, iArr2, false);
                break;
            default:
                AbstractC۰۷۵۲l.b(iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f۱۰۲۳۵a) {
            case 0:
                return "Arrangement#Bottom";
            default:
                return "Arrangement#Top";
        }
    }
}
