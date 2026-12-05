package p۰۳۸l;

import B.C۰۰۱۵l;
import Y1.n;
import p۰۰۰a.a;
import p۰۳۱j.v;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۵۶q0.O;
import p۰۵۶q0.P;
import p۰۶۱s.f;
import p۰۶۴t.C۰۸۰۳f;
import p۰۶۴t.C۰۸۰۵h;

/* JADX INFO: renamed from: l.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۰۱f extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۷۸۵i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۸۷۸۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۸۷۸۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۸۷۸۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۸۷۸۹m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۰۱f(int i3, int i4, v vVar, C۰۰۱۵l r5) {
        super(1);
        this.f۸۷۸۶j = i3;
        this.f۸۷۸۷k = i4;
        this.f۸۷۸۸l = vVar;
        this.f۸۷۸۹m = r5;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0030  */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Object objI;
        switch (this.f۸۷۸۵i) {
            case 0:
                O o3 = (O) obj;
                for (P p3 : (P[]) this.f۸۷۸۸l) {
                    if (p3 != null) {
                        long jA = ((C۰۶۰۲g) this.f۸۷۸۹m).f۸۷۹۰a.f۸۷۹۹b.a(a.m(p3.f۱۰۰۴۴h, p3.f۱۰۰۴۵i), a.m(this.f۸۷۸۶j, this.f۸۷۸۷k), N0.k.f۴۶۰۷h);
                        O.d(o3, p3, (int) (jA >> 32), (int) (jA & 4294967295L));
                    }
                }
                break;
            default:
                C۰۸۰۵h r12 = (C۰۸۰۵h) obj;
                c cVar = ((f) r12.f۱۰۹۵۳c).f۱۰۳۳۰a;
                int i3 = this.f۸۷۸۶j;
                int i4 = r12.f۱۰۹۵۱a;
                int iMax = Math.max(i3, i4);
                int iMin = Math.min(this.f۸۷۸۷k, (r12.f۱۰۹۵۲b + i4) - 1);
                if (iMax <= iMin) {
                    while (true) {
                        if (cVar == null) {
                            objI = new C۰۸۰۳f(iMax);
                        } else {
                            objI = cVar.i(Integer.valueOf(iMax - i4));
                            if (objI == null) {
                                objI = new C۰۸۰۳f(iMax);
                            }
                        }
                        ((v) this.f۸۷۸۸l).g(iMax, objI);
                        C۰۰۱۵l r4 = (C۰۰۱۵l) this.f۸۷۸۹m;
                        ((Object[]) r4.f۳۲۲c)[iMax - r4.f۳۲۰a] = objI;
                        if (iMax != iMin) {
                            iMax++;
                        }
                    }
                }
                break;
        }
        return n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۰۱f(P[] pArr, C۰۶۰۲g r3, int i3, int i4) {
        super(1);
        this.f۸۷۸۸l = pArr;
        this.f۸۷۸۹m = r3;
        this.f۸۷۸۶j = i3;
        this.f۸۷۸۷k = i4;
    }
}
