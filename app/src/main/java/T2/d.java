package T2;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۵۰۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y2.d f۶۵۰۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f۶۵۰۸c;

    public /* synthetic */ d(f fVar, Y2.d dVar, int i3) {
        this.f۶۵۰۶a = i3;
        this.f۶۵۰۸c = fVar;
        this.f۶۵۰۷b = dVar;
    }

    @Override // T2.g
    public final M2.e a() {
        int i3 = 18;
        Y2.d dVar = this.f۶۵۰۷b;
        f fVar = this.f۶۵۰۸c;
        int i4 = 0;
        int i5 = 1;
        int i6 = 4;
        switch (this.f۶۵۰۶a) {
            case 0:
                boolean zC = ((X2.c) fVar.f۶۵۱۳a).c(22);
                X2.b bVar = fVar.f۶۵۱۳a;
                if (zC) {
                    fVar.f۶۵۱۷e = new d(fVar, dVar, i4);
                    return f.b(fVar, (Y2.e) ((X2.c) bVar).j());
                }
                if (((X2.c) bVar).c(4, 3)) {
                    fVar.f۶۵۱۷e = new b(fVar, i6);
                    return f.a(fVar, dVar.f۶۷۸۷b);
                }
                fVar.f۶۵۱۵c.c(new b(fVar, i6));
                HashMap map = f.f۶۵۱۲g;
                return fVar.e(true, false);
            default:
                boolean zC2 = ((X2.c) fVar.f۶۵۱۳a).c(22);
                X2.b bVar2 = fVar.f۶۵۱۳a;
                if (zC2) {
                    fVar.f۶۵۱۷e = new d(fVar, dVar, i5);
                    return f.b(fVar, (Y2.e) ((X2.c) bVar2).j());
                }
                if (((X2.c) bVar2).c(4, 15, 20, 3)) {
                    fVar.f۶۵۱۷e = new b(fVar, i3);
                    return f.a(fVar, dVar.f۶۷۸۷b);
                }
                fVar.f۶۵۱۵c.c(new b(fVar, i3));
                HashMap map2 = f.f۶۵۱۲g;
                return fVar.e(true, false);
        }
    }
}
