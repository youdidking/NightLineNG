package B;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class P extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f۲۰۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P(int i3, List list) {
        super(1);
        this.f۲۰۷i = i3;
        this.f۲۰۸j = list;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۲۰۷i) {
            case 0:
                p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
                List list = this.f۲۰۸j;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    p۰۵۶q0.O.d(o3, (p۰۵۶q0.P) list.get(i3), 0, 0);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                this.f۲۰۸j.get(((Number) obj).intValue());
                return null;
            case 2:
                this.f۲۰۸j.get(((Number) obj).intValue());
                return null;
            case 3:
                this.f۲۰۸j.get(((Number) obj).intValue());
                return null;
            case 4:
                p۰۵۶q0.O o4 = (p۰۵۶q0.O) obj;
                List list2 = this.f۲۰۸j;
                int size2 = list2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    p۰۵۶q0.O.f(o4, (p۰۵۶q0.P) list2.get(i4), 0, 0);
                }
                return Y1.n.f۶۷۷۲a;
            case 5:
                p۰۵۶q0.O o5 = (p۰۵۶q0.O) obj;
                List list3 = this.f۲۰۸j;
                int iR = Z1.o.R(list3);
                if (iR >= 0) {
                    int i5 = 0;
                    while (true) {
                        p۰۵۶q0.O.f(o5, (p۰۵۶q0.P) list3.get(i5), 0, 0);
                        if (i5 != iR) {
                            i5++;
                        }
                    }
                }
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                List list4 = this.f۲۰۸j;
                int size3 = list4.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    ((p۰۴۱l2.c) list4.get(i6)).i(obj);
                }
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                p۰۵۶q0.O o6 = (p۰۵۶q0.O) obj;
                List list5 = this.f۲۰۸j;
                int size4 = list5.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    p۰۵۶q0.O.d(o6, (p۰۵۶q0.P) list5.get(i7), 0, 0);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                p۰۵۶q0.O o7 = (p۰۵۶q0.O) obj;
                List list6 = this.f۲۰۸j;
                int size5 = list6.size();
                for (int i8 = 0; i8 < size5; i8++) {
                    p۰۵۶q0.O.g(o7, (p۰۵۶q0.P) list6.get(i8), 0, 0);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
