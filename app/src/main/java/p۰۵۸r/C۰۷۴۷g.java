package p۰۵۸r;

import N0.b;
import N0.k;

/* JADX INFO: renamed from: r.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۴۷g implements InterfaceC۰۷۴۸h, InterfaceC۰۷۵۰j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۲۳۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۱۰۲۴۰b;

    public C۰۷۴۷g(int i3) {
        this.f۱۰۲۳۹a = i3;
        switch (i3) {
            case 1:
                this.f۱۰۲۴۰b = 0;
                break;
            case 2:
                this.f۱۰۲۴۰b = 0;
                break;
            case 3:
                this.f۱۰۲۴۰b = 0;
                break;
            default:
                this.f۱۰۲۴۰b = 0;
                break;
        }
    }

    @Override // p۰۵۸r.InterfaceC۰۷۴۸h, p۰۵۸r.InterfaceC۰۷۵۰j
    public final float a() {
        switch (this.f۱۰۲۳۹a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f۱۰۲۴۰b;
    }

    @Override // p۰۵۸r.InterfaceC۰۷۴۸h
    public final void b(b bVar, int i3, int[] iArr, k kVar, int[] iArr2) {
        switch (this.f۱۰۲۳۹a) {
            case 0:
                AbstractC۰۷۵۲l.a(i3, iArr, iArr2, kVar != k.f۴۶۰۷h);
                break;
            case 1:
                AbstractC۰۷۵۲l.d(i3, iArr, iArr2, kVar != k.f۴۶۰۷h);
                break;
            case 2:
                AbstractC۰۷۵۲l.e(i3, iArr, iArr2, kVar != k.f۴۶۰۷h);
                break;
            default:
                AbstractC۰۷۵۲l.f(i3, iArr, iArr2, kVar != k.f۴۶۰۷h);
                break;
        }
    }

    @Override // p۰۵۸r.InterfaceC۰۷۵۰j
    public final void c(b bVar, int i3, int[] iArr, int[] iArr2) {
        switch (this.f۱۰۲۳۹a) {
            case 0:
                AbstractC۰۷۵۲l.a(i3, iArr, iArr2, false);
                break;
            case 1:
                AbstractC۰۷۵۲l.d(i3, iArr, iArr2, false);
                break;
            case 2:
                AbstractC۰۷۵۲l.e(i3, iArr, iArr2, false);
                break;
            default:
                AbstractC۰۷۵۲l.f(i3, iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f۱۰۲۳۹a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
