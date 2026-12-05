package A;

import p۰۵۶q0.O;
import p۰۵۶q0.P;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۵۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f۵۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(P p3, int i3) {
        super(1);
        this.f۵۴i = i3;
        this.f۵۵j = p3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        long jC;
        O o3 = (O) obj;
        switch (this.f۵۴i) {
            case 0:
                O.d(o3, this.f۵۵j, 0, 0);
                break;
            case 1:
                O.d(o3, this.f۵۵j, 0, 0);
                break;
            case 2:
                O.f(o3, this.f۵۵j, 0, 0);
                break;
            case 3:
                O.f(o3, this.f۵۵j, 0, 0);
                break;
            case 4:
                O.d(o3, this.f۵۵j, 0, 0);
                break;
            case 5:
                O.d(o3, this.f۵۵j, 0, 0);
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                O.g(o3, this.f۵۵j, 0, 0);
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                O.f(o3, this.f۵۵j, 0, 0);
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                N0.k kVarB = o3.b();
                N0.k kVar = N0.k.f۴۶۰۷h;
                P p3 = this.f۵۵j;
                if (kVarB == kVar || o3.c() == 0) {
                    O.a(o3, p3);
                    jC = N0.h.c(0L, p3.f۱۰۰۴۸l);
                } else {
                    int i3 = (int) 0;
                    long j3 = p۰۵۳o2.a.j((o3.c() - p3.f۱۰۰۴۴h) - i3, i3);
                    O.a(o3, p3);
                    jC = N0.h.c(j3, p3.f۱۰۰۴۸l);
                }
                p3.e0(jC, 0.0f, null);
                break;
            case 9:
                O.f(o3, this.f۵۵j, 0, 0);
                break;
            case 10:
                O.f(o3, this.f۵۵j, 0, 0);
                break;
            default:
                O.f(o3, this.f۵۵j, 0, 0);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
