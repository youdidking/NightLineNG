package R;

import G0.C۰۱۷۲l;
import java.util.Collection;
import java.util.List;
import p۰۶۴t.H;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۳۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۶۳۳۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۶۳۳۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i3, int i4, Object obj) {
        super(1);
        this.f۶۳۳۳i = i4;
        this.f۶۳۳۵k = obj;
        this.f۶۳۳۴j = i3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۶۳۳۳i) {
            case 0:
                return Boolean.valueOf(((List) obj).addAll(this.f۶۳۳۴j, (Collection) this.f۶۳۳۵k));
            case 1:
                Boolean boolC = Y.d.C((Y.s) obj, this.f۶۳۳۴j);
                ((p۰۴۵m2.u) this.f۶۳۳۵k).f۹۳۱۲h = boolC;
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : false);
            default:
                p۰۶۴t.w wVar = (p۰۶۴t.w) obj;
                p۰۶۱s.a aVar = ((p۰۶۱s.v) this.f۶۳۳۵k).f۱۰۴۳۷a;
                g gVarC = s.c();
                s.f(gVarC, s.d(gVarC), gVarC != null ? gVarC.f() : null);
                for (int i3 = 0; i3 < aVar.f۱۰۳۰۹a; i3++) {
                    int i4 = this.f۶۳۳۴j + i3;
                    wVar.getClass();
                    long j3 = p۰۶۴t.z.f۱۰۹۹۴a;
                    p۰۶۴t.y yVar = wVar.f۱۰۹۹۰b;
                    C۰۱۷۲l r4 = yVar.f۱۰۹۹۳c;
                    if (r4 != null) {
                        wVar.f۱۰۹۸۹a.add(new H(r4, i4, j3, yVar.f۱۰۹۹۲b));
                    }
                }
                return Y1.n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(int i3, Collection collection) {
        super(1);
        this.f۶۳۳۳i = 0;
        this.f۶۳۳۴j = i3;
        this.f۶۳۳۵k = collection;
    }
}
