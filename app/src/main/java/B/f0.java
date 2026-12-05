package B;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۲۹۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0() {
        super(1);
        this.f۲۹۴i = 4;
        this.f۲۹۵j = p۰۱۲e.f.f۸۰۷۰i;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        boolean z3;
        switch (this.f۲۹۴i) {
            case 0:
                return new Z.c(((Z.c) this.f۲۹۵j.invoke()).f۶۷۹۴a);
            case 1:
                this.f۲۹۵j.invoke();
                return Y1.n.f۶۷۷۲a;
            case 2:
                long j3 = ((Z.c) obj).f۶۷۹۴a;
                this.f۲۹۵j.invoke();
                return Y1.n.f۶۷۷۲a;
            case 3:
                this.f۲۹۵j.invoke();
                return Y1.n.f۶۷۷۲a;
            case 4:
                p۰۴۵m2.j.f(obj, "it");
                return this.f۲۹۵j.invoke();
            default:
                List list = (List) obj;
                Float f3 = (Float) this.f۲۹۵j.invoke();
                if (f3 == null) {
                    z3 = false;
                } else {
                    list.add(f3);
                    z3 = true;
                }
                return Boolean.valueOf(z3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(p۰۴۱l2.a aVar, int i3) {
        super(1);
        this.f۲۹۴i = i3;
        this.f۲۹۵j = aVar;
    }
}
