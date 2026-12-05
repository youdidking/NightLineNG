package p۰۵۶q0;

import N0.a;

/* JADX INFO: renamed from: q0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۲۷l implements G {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۰۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G f۱۰۰۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۱۰۰۸۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f۱۰۰۸۸k;

    public /* synthetic */ C۰۷۲۷l(G g3, int i3, int i4, int i5) {
        this.f۱۰۰۸۵h = i5;
        this.f۱۰۰۸۶i = g3;
        this.f۱۰۰۸۷j = i3;
        this.f۱۰۰۸۸k = i4;
    }

    @Override // p۰۵۶q0.G
    public final int A(int i3) {
        switch (this.f۱۰۰۸۵h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f۱۰۰۸۶i.A(i3);
    }

    @Override // p۰۵۶q0.G
    public final int M(int i3) {
        switch (this.f۱۰۰۸۵h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f۱۰۰۸۶i.M(i3);
    }

    @Override // p۰۵۶q0.G
    public final int V(int i3) {
        switch (this.f۱۰۰۸۵h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f۱۰۰۸۶i.V(i3);
    }

    @Override // p۰۵۶q0.G
    public final P a(long j3) {
        switch (this.f۱۰۰۸۵h) {
            case 0:
                int i3 = this.f۱۰۰۸۸k;
                int i4 = this.f۱۰۰۸۷j;
                G g3 = this.f۱۰۰۸۶i;
                if (i3 == 1) {
                    int iG = a.g(j3);
                    return new C۰۷۲۸m(i4 == 2 ? g3.M(iG) : g3.A(iG), a.c(j3) ? a.g(j3) : 32767, 0);
                }
                int iH = a.h(j3);
                return new C۰۷۲۸m(a.d(j3) ? a.h(j3) : 32767, i4 == 2 ? g3.c(iH) : g3.V(iH), 0);
            case 1:
                int i5 = this.f۱۰۰۸۸k;
                int i6 = this.f۱۰۰۸۷j;
                G g4 = this.f۱۰۰۸۶i;
                if (i5 == 1) {
                    int iG2 = a.g(j3);
                    return new C۰۷۲۸m(i6 == 2 ? g4.M(iG2) : g4.A(iG2), a.c(j3) ? a.g(j3) : 32767, 1);
                }
                int iH2 = a.h(j3);
                return new C۰۷۲۸m(a.d(j3) ? a.h(j3) : 32767, i6 == 2 ? g4.c(iH2) : g4.V(iH2), 1);
            default:
                int i7 = this.f۱۰۰۸۸k;
                int i8 = this.f۱۰۰۸۷j;
                G g5 = this.f۱۰۰۸۶i;
                if (i7 == 1) {
                    int iG3 = a.g(j3);
                    return new C۰۷۲۸m(i8 == 2 ? g5.M(iG3) : g5.A(iG3), a.c(j3) ? a.g(j3) : 32767, 2);
                }
                int iH3 = a.h(j3);
                return new C۰۷۲۸m(a.d(j3) ? a.h(j3) : 32767, i8 == 2 ? g5.c(iH3) : g5.V(iH3), 2);
        }
    }

    @Override // p۰۵۶q0.G
    public final int c(int i3) {
        switch (this.f۱۰۰۸۵h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f۱۰۰۸۶i.c(i3);
    }

    @Override // p۰۵۶q0.G
    public final Object q() {
        switch (this.f۱۰۰۸۵h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f۱۰۰۸۶i.q();
    }
}
